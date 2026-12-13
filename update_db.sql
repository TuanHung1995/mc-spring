/* Update iam_users */
/* Add created_by, updated_by column */
ALTER TABLE iam_users
ADD COLUMN created_by VARCHAR(255) DEFAULT NULL;
ALTER TABLE iam_users
    ADD COLUMN updated_by VARCHAR(255) DEFAULT NULL;

/*  18/11/2026 */
/* Done 12:41 PM (same day) */
/* Add created_at, updated_at, deleted_at column */
ALTER TABLE org_team_members
    ADD COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE org_team_members
    ADD COLUMN updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP;
ALTER TABLE org_team_members
    ADD COLUMN deleted_at DATETIME DEFAULT NULL;
/*  18/11/2026 (done 12:55 PM) */
ALTER TABLE org_team_members
    ADD COLUMN is_deleted BOOLEAN DEFAULT FALSE;

/* 20/11/2026 */
/* Add updated_by column (done) */
ALTER TABLE work_board_columns
    ADD COLUMN updated_by BINARY(16) NOT NULL;

# 09/12/2026
/* work_task_members table */
CREATE TABLE work_task_members (
    id BINARY(16) PRIMARY KEY,
    task_id BINARY(16) NOT NULL,
    user_id BINARY(16) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted_at DATETIME DEFAULT NULL,
    is_deleted BOOLEAN DEFAULT FALSE
);
/* update work_task_members */
ALTER TABLE work_task_members
    ADD COLUMN created_by BINARY(16) NOT NULL;
ALTER TABLE work_task_members
    ADD COLUMN updated_by BINARY(16) NOT NULL;
ALTER TABLE work_task_members
    ADD COLUMN deleted_by BINARY(16) DEFAULT NULL;
ALTER TABLE work_task_members
    ADD COLUMN joined_at DATETIME DEFAULT CURRENT_TIMESTAMP;

/* 11/12/2026 */
/* update task_members table (Done) */
ALTER TABLE work_task_members
    ADD COLUMN col_val_id BINARY(16) NOT NULL;
ALTER TABLE work_task_members
    ADD COLUMN column_id BINARY(16) NOT NULL;



