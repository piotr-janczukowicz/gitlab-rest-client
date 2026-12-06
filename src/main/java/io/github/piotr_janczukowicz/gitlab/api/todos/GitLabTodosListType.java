package io.github.piotr_janczukowicz.gitlab.api.todos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTodosListType {
    COMMIT("Commit"),
    ISSUE("Issue"),
    WORK_ITEM("WorkItem"),
    MERGE_REQUEST("MergeRequest"),
    DESIGN_MANAGEMENT_DESIGN("DesignManagement::Design"),
    ALERT_MANAGEMENT_ALERT("AlertManagement::Alert"),
    NAMESPACE("Namespace"),
    PROJECT("Project"),
    KEY("Key"),
    WIKI_PAGE_META("WikiPage::Meta"),
    EPIC("Epic"),
    VULNERABILITY("Vulnerability"),
    USER("User"),
    COMPLIANCE_MANAGEMENT_PROJECTS_COMPLIANCE_VIOLATION("ComplianceManagement::Projects::ComplianceViolation"),
    AI_DUO_WORKFLOWS_WORKFLOW("Ai::DuoWorkflows::Workflow");

    private static final EnumUtils.ValueIndex<GitLabTodosListType> VALUE_INDEX =
            EnumUtils.index(GitLabTodosListType.class, GitLabTodosListType::value);

    private final String value;

    GitLabTodosListType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabTodosListType of(final String value) {
        return VALUE_INDEX.require(value, "todos list type");
    }
}
