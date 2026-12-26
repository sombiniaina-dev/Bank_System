ALTER TABLE app_user
    ALTER COLUMN active SET DEFAULT true ,
    ADD COLUMN deleted_at TIMESTAMPTZ;

ALTER TABLE agency
    ALTER COLUMN active SET DEFAULT true ,
    ADD COLUMN deleted_at TIMESTAMPTZ;

ALTER TABLE account
    ADD COLUMN deleted_at TIMESTAMPTZ;

ALTER TABLE customer
    DROP CONSTRAINT customer_id_fkey,
    ADD CONSTRAINT customer_id_fkey FOREIGN KEY (id) REFERENCES app_user (id) ON DELETE RESTRICT;

ALTER TABLE employee
    DROP CONSTRAINT employee_id_fkey,
    ADD CONSTRAINT employee_id_fkey FOREIGN KEY (id) REFERENCES app_user (id) ON DELETE RESTRICT;

ALTER TABLE employee
    DROP CONSTRAINT employee_agency_id_fkey,
    ADD CONSTRAINT employee_agency_id_fkey FOREIGN KEY (agency_id) REFERENCES agency (id) ON DELETE RESTRICT;

ALTER TABLE account
    DROP CONSTRAINT account_customer_id_fkey,
    ADD CONSTRAINT account_customer_id_fkey FOREIGN KEY (customer_id) REFERENCES customer (id) ON DELETE RESTRICT;

ALTER TABLE beneficiary
    DROP CONSTRAINT beneficiary_beneficiary_account_id_fkey,
    ADD CONSTRAINT beneficiary_beneficiary_account_id_fkey FOREIGN KEY (beneficiary_account_id) REFERENCES account (id) ON DELETE RESTRICT;

ALTER TABLE beneficiary
    DROP CONSTRAINT beneficiary_owner_customer_id_fkey,
    ADD CONSTRAINT beneficiary_owner_customer_id_fkey FOREIGN KEY (owner_customer_id) REFERENCES customer (id) ON DELETE RESTRICT;

ALTER TABLE transaction
    DROP CONSTRAINT transaction_source_account_id_fkey,
    ADD CONSTRAINT transaction_source_account_id_fkey FOREIGN KEY (source_account_id) REFERENCES account (id) ON DELETE RESTRICT;

ALTER TABLE transaction
    DROP CONSTRAINT transaction_destination_account_id_fkey,
    ADD CONSTRAINT transaction_destination_account_id_fkey FOREIGN KEY (destination_account_id) REFERENCES account (id) ON DELETE RESTRICT;

ALTER TABLE transaction
    ALTER COLUMN source_account_id DROP NOT NULL ,
    ALTER COLUMN destination_account_id DROP NOT NULL;

ALTER TABLE transaction
    ADD CONSTRAINT transaction_accounts_chk CHECK (
        (type = 'DEPOSIT' AND source_account_id IS NULL AND destination_account_id IS NOT NULL) OR
        (type = 'WITHDRAWAL' AND source_account_id IS NOT NULL AND destination_account_id IS NULL) OR
        (type = 'TRANSFER' AND source_account_id IS NOT NULL AND destination_account_id IS NOT NULL AND source_account_id <> destination_account_id)
    );

UPDATE account SET balance = 0 WHERE balance IS NULL;

ALTER TABLE account
    ALTER COLUMN balance SET DEFAULT 0 ,
    ALTER COLUMN balance SET NOT NULL ,
    ADD CONSTRAINT account_balance_non_negative CHECK (balance >= 0);

UPDATE transaction SET amount = 0 WHERE amount IS NULL;

ALTER TABLE transaction
    ALTER COLUMN amount SET NOT NULL ,
    ADD CONSTRAINT transaction_amount_positive CHECK (amount > 0);

UPDATE audit_log SET created_at = now() WHERE created_at IS NULL;

ALTER TABLE audit_log
    ALTER COLUMN created_at SET DEFAULT now() ,
    ALTER COLUMN created_at SET NOT NULL ,
    DROP CONSTRAINT audit_log_actor_email_key ,
    ADD COLUMN entity_id uuid ,
    ADD CONSTRAINT audit_log_actor_id_fkey FOREIGN KEY (actor_id) REFERENCES app_user (id) ON DELETE SET NULL;
