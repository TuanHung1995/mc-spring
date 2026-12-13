package com.mc.controller.work.http;

import com.mc.application.work.dto.request.*;
import com.mc.application.work.dto.response.BoardMemberResponse;
import com.mc.application.work.dto.response.BoardResponse;
import com.mc.application.work.dto.response.ColumnValueResponse;
import com.mc.application.work.service.BoardAppService;
import com.mc.application.work.usecase.SearchBoardMembersUseCase;
import com.mc.domain.core.port.in.UserContextPort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;
import java.util.UUID;

/**
 * BoardController — HTTP Adapter (Work Context)
 *
 * <p>Exposes Board CRUD, inline-edit, drag-and-drop reorder, and invite endpoints.
 * All {@code @PreAuthorize} checks are kept at the controller boundary (Spring Security best practice).
 * User identity is resolved internally via {@link UserContextPort}.</p>
 */
@RestController
@RequestMapping("/api/v2/boards")
@RequiredArgsConstructor
@Slf4j
public class BoardController {

    private final BoardAppService boardAppService;
    private final SearchBoardMembersUseCase searchBoardMembersUseCase;

    // =================================================================
    // BOARD CRUD
    // =================================================================

    @PostMapping
    @PreAuthorize("@workSecurity.canAccessWorkspace(#request.workspaceId, 'BOARD:CREATE')")
    public ResponseEntity<BoardResponse> createBoard(@Valid @RequestBody CreateBoardRequest request) {
        log.info("Creating board in workspace {}", request.getWorkspaceId());
        return ResponseEntity.ok(boardAppService.createBoard(request));
    }

    @GetMapping("/{boardId}")
    @PreAuthorize("@workSecurity.canAccessBoard(#boardId, 'BOARD:VIEW')")
    public ResponseEntity<BoardResponse> getBoard(@PathVariable UUID boardId) {
        return ResponseEntity.ok(boardAppService.getBoardById(boardId));
    }

    @GetMapping
    public ResponseEntity<List<BoardResponse>> getMyBoards() {
        return ResponseEntity.ok(boardAppService.getBoardsForCurrentUser());
    }

    /**
     * Soft-trashes (moves to Trash bin) a board.
     * POST kept instead of DELETE for semantic clarity — trash is reversible.
     */
    @PostMapping("/{boardId}/trash")
    @PreAuthorize("@workSecurity.canAccessBoard(#boardId, 'BOARD:TRASH')")
    public ResponseEntity<Void> trashBoard(@PathVariable UUID boardId) {
        boardAppService.trashBoard(boardId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Permanently removes a board and all its data. Irreversible.
     */
    @DeleteMapping("/{boardId}/permanent")
    @PreAuthorize("@workSecurity.canAccessBoard(#boardId, 'BOARD:DELETE')")
    public ResponseEntity<Void> deleteBoardPermanently(@PathVariable UUID boardId) {
        boardAppService.deleteBoardPermanently(boardId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Search for members on a board.
     */
    @GetMapping("/{boardId}/members/search")
    public ResponseEntity<List<BoardMemberResponse>> searchMembers(
            @PathVariable UUID boardId,
            @RequestParam(required = false, defaultValue = "") String email) {
        return ResponseEntity.ok(searchBoardMembersUseCase.execute(boardId, email));
    }

    // =================================================================
    // INLINE ELEMENT EDIT
    // =================================================================

    /**
     * Inline-edit a single field on any board element (group title, column title, item name).
     * Uses a discriminator type field ("TASK_GROUP" | "COLUMN" | "ITEM").
     */
    @PutMapping("/{boardId}/elements")
    @PreAuthorize("@workSecurity.canAccessBoard(#boardId, 'BOARD:EDIT')")
    public ResponseEntity<Void> updateBoardElement(
            @PathVariable UUID boardId,
            @RequestBody UpdateBoardElementRequest request) {
        boardAppService.updateBoardElement(request, boardId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/col-values/{boardId}")
    @PreAuthorize("@workSecurity.canAccessBoard(#boardId, 'BOARD:VIEW')")
    public ResponseEntity<List<ColumnValueResponse>> getColumnValuesByBoard(@PathVariable UUID boardId) {
        return ResponseEntity.ok(boardAppService.getColumnValuesByBoardId(boardId));
    }

    // =================================================================
    // DRAG-AND-DROP REORDER
    // =================================================================

    /**
     * Reorders task groups within a board (drag-and-drop).
     */
    @PutMapping("/groups/reorder")
    @PreAuthorize("@workSecurity.canAccessGroup(#request.targetId, 'BOARD:EDIT')")
    public ResponseEntity<Void> reorderGroup(@RequestBody ReorderRequest request) {
        boardAppService.reorderGroup(request);
        return ResponseEntity.noContent().build();
    }

    /**
     * Reorders columns within a board (drag-and-drop).
     */
    @PutMapping("/columns/reorder")
    @PreAuthorize("@workSecurity.canAccessColumn(#request.targetId, 'BOARD:EDIT')")
    public ResponseEntity<Void> reorderColumn(@RequestBody ReorderColumnRequest request) {
        boardAppService.reorderColumn(request);
        return ResponseEntity.noContent().build();
    }

    /**
     * Reorders items within or across task groups (drag-and-drop).
     */
    @PutMapping("/items/reorder")
    @PreAuthorize("@workSecurity.canAccessItem(#request.targetId, 'BOARD:EDIT')")
    public ResponseEntity<Void> reorderItem(@RequestBody ReorderRequest request) {
        boardAppService.reorderItem(request);
        return ResponseEntity.noContent().build();
    }
}
