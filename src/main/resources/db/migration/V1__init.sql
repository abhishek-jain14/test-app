--============================================================
-- QAGenie Backend — full schema (single application, single schema)
-- Applied automatically by Flyway on startup.
--============================================================

CREATE TABLE users (
    user_id         NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    email           VARCHAR2(255) NOT NULL UNIQUE,
    full_name       VARCHAR2(150),
    password_hash   VARCHAR2(255),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL
);

CREATE TABLE applications (
    application_id  NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    owner_user_id   NUMBER NOT NULL,
    app_name        VARCHAR2(150) NOT NULL,
    description     VARCHAR2(1000),
    environment     VARCHAR2(50) DEFAULT 'QA',
    base_url        VARCHAR2(500),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_app_owner FOREIGN KEY (owner_user_id) REFERENCES users(user_id)
);

CREATE TABLE app_specs (
    spec_id         NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    spec_type       VARCHAR2(20) NOT NULL,
    file_name       VARCHAR2(255) NOT NULL,
    file_path       VARCHAR2(1000) NOT NULL,
    parse_status    VARCHAR2(20) DEFAULT 'PENDING' NOT NULL,
    parse_error     VARCHAR2(2000),
    uploaded_at     TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_spec_app FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE,
    CONSTRAINT ck_spec_type CHECK (spec_type IN ('SWAGGER','DOM','GRAPHQL','RAML')),
    CONSTRAINT ck_spec_status CHECK (parse_status IN ('PENDING','PARSED','FAILED'))
);

CREATE TABLE endpoints (
    endpoint_id     NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    spec_id         NUMBER,
    http_method     VARCHAR2(10) NOT NULL,
    path            VARCHAR2(500) NOT NULL,
    summary         VARCHAR2(500),
    request_schema  CLOB,
    response_schema CLOB,
    tags            VARCHAR2(255),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_ep_app  FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE,
    CONSTRAINT fk_ep_spec FOREIGN KEY (spec_id) REFERENCES app_specs(spec_id) ON DELETE SET NULL,
    CONSTRAINT ck_ep_req_json  CHECK (request_schema  IS JSON),
    CONSTRAINT ck_ep_resp_json CHECK (response_schema IS JSON)
);

CREATE TABLE feature_files (
    feature_file_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    file_name       VARCHAR2(255) NOT NULL,
    feature_title   VARCHAR2(255),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_ff_app FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE,
    CONSTRAINT uq_ff_app_name UNIQUE (application_id, file_name)
);

CREATE TABLE datasets (
    dataset_id      NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    dataset_name    VARCHAR2(150) NOT NULL,
    description     VARCHAR2(1000),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_ds_app FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE,
    CONSTRAINT uq_ds_app_name UNIQUE (application_id, dataset_name)
);

CREATE TABLE dataset_records (
    record_id       NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    dataset_id      NUMBER NOT NULL,
    record_name     VARCHAR2(150),
    record_status   VARCHAR2(20) DEFAULT 'VALID',
    field_values    CLOB NOT NULL,
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_dr_dataset FOREIGN KEY (dataset_id) REFERENCES datasets(dataset_id) ON DELETE CASCADE,
    CONSTRAINT ck_dr_status CHECK (record_status IN ('VALID','WARN','INVALID')),
    CONSTRAINT ck_dr_json CHECK (field_values IS JSON)
);

-- Core linking table: every scenario belongs to a feature_file, and optionally
-- to an endpoint and a dataset.
CREATE TABLE scenarios (
    scenario_id     NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    feature_file_id NUMBER NOT NULL,
    endpoint_id     NUMBER,
    dataset_id      NUMBER,
    name            VARCHAR2(255) NOT NULL,
    scenario_type   VARCHAR2(20) DEFAULT 'POSITIVE' NOT NULL,
    source          VARCHAR2(20) DEFAULT 'MANUAL' NOT NULL,
    status          VARCHAR2(20) DEFAULT 'DRAFT' NOT NULL,
    description     VARCHAR2(1000),
    expected_status_code VARCHAR2(10),
    jira_ticket_key VARCHAR2(50),
    gherkin_text    CLOB,
    created_by      NUMBER,
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_sc_feature  FOREIGN KEY (feature_file_id) REFERENCES feature_files(feature_file_id) ON DELETE CASCADE,
    CONSTRAINT fk_sc_endpoint FOREIGN KEY (endpoint_id) REFERENCES endpoints(endpoint_id) ON DELETE SET NULL,
    CONSTRAINT fk_sc_dataset  FOREIGN KEY (dataset_id) REFERENCES datasets(dataset_id) ON DELETE SET NULL,
    CONSTRAINT fk_sc_user     FOREIGN KEY (created_by) REFERENCES users(user_id),
    CONSTRAINT ck_sc_type   CHECK (scenario_type IN ('POSITIVE','NEGATIVE')),
    CONSTRAINT ck_sc_source CHECK (source IN ('AI','MANUAL','JIRA')),
    CONSTRAINT ck_sc_status CHECK (status IN ('DRAFT','READY','DEPRECATED'))
);

CREATE TABLE scenario_fields (
    scenario_field_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    scenario_id     NUMBER NOT NULL,
    field_name      VARCHAR2(150) NOT NULL,
    field_type      VARCHAR2(30),
    is_mandatory    NUMBER(1) DEFAULT 0 NOT NULL,
    is_included     NUMBER(1) DEFAULT 1 NOT NULL,
    default_value   VARCHAR2(500),
    display_order   NUMBER,
    CONSTRAINT fk_scf_scenario FOREIGN KEY (scenario_id) REFERENCES scenarios(scenario_id) ON DELETE CASCADE,
    CONSTRAINT ck_scf_mand CHECK (is_mandatory IN (0,1)),
    CONSTRAINT ck_scf_incl CHECK (is_included  IN (0,1))
);

CREATE TABLE scenario_validations (
    validation_id   NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    scenario_id     NUMBER NOT NULL,
    source_type     VARCHAR2(20) NOT NULL,
    field_name      VARCHAR2(150),
    db_table_name   VARCHAR2(150),
    db_column_name  VARCHAR2(150),
    expected_value  VARCHAR2(500),
    display_order   NUMBER,
    CONSTRAINT fk_scv_scenario FOREIGN KEY (scenario_id) REFERENCES scenarios(scenario_id) ON DELETE CASCADE,
    CONSTRAINT ck_scv_source CHECK (source_type IN ('RESPONSE','DATABASE'))
);

CREATE TABLE test_flows (
    flow_id         NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    flow_name       VARCHAR2(255) NOT NULL,
    description     VARCHAR2(1000),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_tf_app FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE
);

CREATE TABLE flow_steps (
    flow_step_id    NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    flow_id         NUMBER NOT NULL,
    scenario_id     NUMBER NOT NULL,
    step_order      NUMBER NOT NULL,
    run_condition   VARCHAR2(20) DEFAULT 'ALWAYS',
    CONSTRAINT fk_fs_flow FOREIGN KEY (flow_id) REFERENCES test_flows(flow_id) ON DELETE CASCADE,
    CONSTRAINT fk_fs_scenario FOREIGN KEY (scenario_id) REFERENCES scenarios(scenario_id),
    CONSTRAINT ck_fs_cond CHECK (run_condition IN ('ALWAYS','ON_SUCCESS','ON_FAILURE')),
    CONSTRAINT uq_fs_flow_order UNIQUE (flow_id, step_order)
);

CREATE TABLE flow_step_fields (
    flow_step_field_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    flow_step_id    NUMBER NOT NULL,
    field_name      VARCHAR2(150) NOT NULL,
    field_type      VARCHAR2(30),
    direction       VARCHAR2(10) NOT NULL,
    default_value   VARCHAR2(500),
    CONSTRAINT fk_fsf_step FOREIGN KEY (flow_step_id) REFERENCES flow_steps(flow_step_id) ON DELETE CASCADE,
    CONSTRAINT ck_fsf_dir CHECK (direction IN ('INPUT','OUTPUT'))
);

CREATE TABLE flow_step_mappings (
    mapping_id      NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    flow_step_id    NUMBER NOT NULL,
    target_field    VARCHAR2(150) NOT NULL,
    source_type     VARCHAR2(20) NOT NULL,
    source_flow_step_id NUMBER,
    source_field    VARCHAR2(150),
    static_value    VARCHAR2(500),
    CONSTRAINT fk_fsm_step FOREIGN KEY (flow_step_id) REFERENCES flow_steps(flow_step_id) ON DELETE CASCADE,
    CONSTRAINT fk_fsm_src_step FOREIGN KEY (source_flow_step_id) REFERENCES flow_steps(flow_step_id),
    CONSTRAINT ck_fsm_src CHECK (source_type IN ('LINKED','STATIC'))
);

CREATE TABLE test_suites (
    suite_id        NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    suite_name      VARCHAR2(255) NOT NULL,
    description     VARCHAR2(1000),
    created_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_ts_app FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE
);

CREATE TABLE test_suite_scenarios (
    suite_id        NUMBER NOT NULL,
    scenario_id     NUMBER NOT NULL,
    CONSTRAINT pk_tss PRIMARY KEY (suite_id, scenario_id),
    CONSTRAINT fk_tss_suite FOREIGN KEY (suite_id) REFERENCES test_suites(suite_id) ON DELETE CASCADE,
    CONSTRAINT fk_tss_scenario FOREIGN KEY (scenario_id) REFERENCES scenarios(scenario_id) ON DELETE CASCADE
);

CREATE TABLE executions (
    execution_id    NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id  NUMBER NOT NULL,
    execution_type  VARCHAR2(20) NOT NULL,
    flow_id         NUMBER,
    suite_id        NUMBER,
    scenario_id     NUMBER,
    triggered_by    NUMBER,
    status          VARCHAR2(20) DEFAULT 'RUNNING' NOT NULL,
    started_at      TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    finished_at     TIMESTAMP,
    CONSTRAINT fk_ex_app FOREIGN KEY (application_id) REFERENCES applications(application_id) ON DELETE CASCADE,
    CONSTRAINT fk_ex_flow FOREIGN KEY (flow_id) REFERENCES test_flows(flow_id),
    CONSTRAINT fk_ex_suite FOREIGN KEY (suite_id) REFERENCES test_suites(suite_id),
    CONSTRAINT fk_ex_scenario FOREIGN KEY (scenario_id) REFERENCES scenarios(scenario_id),
    CONSTRAINT fk_ex_user FOREIGN KEY (triggered_by) REFERENCES users(user_id),
    CONSTRAINT ck_ex_type CHECK (execution_type IN ('FLOW','SUITE','SCENARIO')),
    CONSTRAINT ck_ex_status CHECK (status IN ('RUNNING','PASSED','FAILED','STOPPED'))
);

CREATE TABLE execution_steps (
    execution_step_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    execution_id    NUMBER NOT NULL,
    scenario_id     NUMBER,
    step_order      NUMBER NOT NULL,
    step_name       VARCHAR2(255),
    is_success      NUMBER(1) DEFAULT 0 NOT NULL,
    duration_ms     NUMBER,
    request_payload CLOB,
    response_payload CLOB,
    error_message   VARCHAR2(2000),
    executed_at     TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT fk_es_execution FOREIGN KEY (execution_id) REFERENCES executions(execution_id) ON DELETE CASCADE,
    CONSTRAINT fk_es_scenario FOREIGN KEY (scenario_id) REFERENCES scenarios(scenario_id),
    CONSTRAINT ck_es_success CHECK (is_success IN (0,1)),
    CONSTRAINT ck_es_req_json  CHECK (request_payload  IS JSON),
    CONSTRAINT ck_es_resp_json CHECK (response_payload IS JSON)
);

--------------------------------------------------------------
-- INDEXES
--------------------------------------------------------------
CREATE INDEX idx_apps_owner        ON applications(owner_user_id);
CREATE INDEX idx_specs_app         ON app_specs(application_id);
CREATE INDEX idx_endpoints_app     ON endpoints(application_id);
CREATE INDEX idx_endpoints_spec    ON endpoints(spec_id);
CREATE INDEX idx_ff_app            ON feature_files(application_id);
CREATE INDEX idx_scenarios_ff      ON scenarios(feature_file_id);
CREATE INDEX idx_scenarios_ep      ON scenarios(endpoint_id);
CREATE INDEX idx_scenarios_ds      ON scenarios(dataset_id);
CREATE INDEX idx_scfields_sc       ON scenario_fields(scenario_id);
CREATE INDEX idx_scval_sc          ON scenario_validations(scenario_id);
CREATE INDEX idx_datasets_app      ON datasets(application_id);
CREATE INDEX idx_dsrecords_ds      ON dataset_records(dataset_id);
CREATE INDEX idx_flows_app         ON test_flows(application_id);
CREATE INDEX idx_flowsteps_flow    ON flow_steps(flow_id);
CREATE INDEX idx_flowsteps_sc      ON flow_steps(scenario_id);
CREATE INDEX idx_fsfields_step     ON flow_step_fields(flow_step_id);
CREATE INDEX idx_fsmap_step        ON flow_step_mappings(flow_step_id);
CREATE INDEX idx_suites_app        ON test_suites(application_id);
CREATE INDEX idx_executions_app    ON executions(application_id);
CREATE INDEX idx_executions_flow   ON executions(flow_id);
CREATE INDEX idx_execsteps_exec    ON execution_steps(execution_id);
