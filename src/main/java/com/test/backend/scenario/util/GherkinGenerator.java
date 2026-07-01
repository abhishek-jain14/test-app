package com.test.backend.scenario.util;

import com.test.backend.scenario.entity.Scenario;
import com.test.backend.scenario.entity.ScenarioField;
import com.test.backend.scenario.entity.ScenarioValidation;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Renders a Scenario Outline block (Given/When/Then + Examples header):
 * included request fields become payload-table rows, validations become
 * Then/And assertions, and every placeholder column feeds the Examples
 * header so values can be bound to a linked dataset at execution time.
 */
public final class GherkinGenerator {

    private GherkinGenerator() {}

    public static String generate(String featureName, Scenario scenario, String httpMethod, String path,
                                   List<ScenarioField> fields, List<ScenarioValidation> validations,
                                   String linkedDatasetName) {
        StringBuilder sb = new StringBuilder();
        Set<String> columns = new LinkedHashSet<>();

        sb.append("Feature: ").append(featureName).append('\n');
        sb.append("  Scenario Outline: ").append(scenario.getName()).append('\n');
        sb.append("    Given a valid authenticated session\n");

        List<ScenarioField> included = fields.stream().filter(f -> f.getIsIncluded() != null && f.getIsIncluded() == 1).toList();
        if (!included.isEmpty()) {
            sb.append("    And the request payload contains:\n");
            for (ScenarioField f : included) {
                sb.append("      | ").append(f.getFieldName()).append(" | <").append(f.getFieldName()).append("> |\n");
                columns.add(f.getFieldName());
            }
        }

        sb.append("    When a ").append(httpMethod).append(" request is sent to ").append(path).append('\n');
        String status = scenario.getExpectedStatusCode() != null ? scenario.getExpectedStatusCode()
                : ("NEGATIVE".equalsIgnoreCase(scenario.getScenarioType()) ? "400" : "200");
        sb.append("    Then the response status should be ").append(status).append('\n');

        for (ScenarioValidation v : validations) {
            if ("DATABASE".equalsIgnoreCase(v.getSourceType())) {
                String table = v.getDbTableName() != null ? v.getDbTableName() : "table";
                String column = v.getDbColumnName() != null ? v.getDbColumnName() : "column";
                sb.append("    And database table \"").append(table).append("\" column \"").append(column)
                        .append("\" should equal <").append(column).append(">\n");
                columns.add(column);
            } else {
                String field = v.getFieldName() != null ? v.getFieldName() : "field";
                sb.append("    And the response field \"").append(field).append("\" should equal <").append(field).append(">\n");
                columns.add(field);
            }
        }

        if (!columns.isEmpty()) {
            sb.append('\n');
            boolean hasDataset = linkedDatasetName != null && !linkedDatasetName.isBlank();
            sb.append("    Examples:").append(hasDataset ? " bound to dataset \"" + linkedDatasetName + "\"" : " values supplied by linked dataset").append('\n');
            sb.append("      | ").append(String.join(" | ", columns)).append(" |\n");
        }

        return sb.toString();
    }
}
