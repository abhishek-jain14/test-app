package com.test.backend.execution.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;

@Entity
@Table(name = "TEST_SUITE_SCENARIOS")
@Getter
@Setter
public class TestSuiteScenario {

    @EmbeddedId
    private Id id = new Id();

    @Embeddable
    @Getter
    @Setter
    public static class Id implements Serializable {
        @Column(name = "SUITE_ID")
        private Long suiteId;

        @Column(name = "SCENARIO_ID")
        private Long scenarioId;
    }

    public TestSuiteScenario() {}

    public TestSuiteScenario(Long suiteId, Long scenarioId) {
        this.id.setSuiteId(suiteId);
        this.id.setScenarioId(scenarioId);
    }
}
