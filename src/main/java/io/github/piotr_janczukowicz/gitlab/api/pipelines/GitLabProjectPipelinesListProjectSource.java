package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPipelinesListProjectSource {
    UNKNOWN("unknown"),
    PUSH("push"),
    WEB("web"),
    TRIGGER("trigger"),
    SCHEDULE("schedule"),
    API("api"),
    EXTERNAL("external"),
    PIPELINE("pipeline"),
    CHAT("chat"),
    WEBIDE("webide"),
    MERGE_REQUEST_EVENT("merge_request_event"),
    EXTERNAL_PULL_REQUEST_EVENT("external_pull_request_event"),
    PARENT_PIPELINE("parent_pipeline"),
    ONDEMAND_DAST_SCAN("ondemand_dast_scan"),
    ONDEMAND_DAST_VALIDATION("ondemand_dast_validation"),
    SECURITY_ORCHESTRATION_POLICY("security_orchestration_policy"),
    CONTAINER_REGISTRY_PUSH("container_registry_push"),
    DUO_WORKFLOW("duo_workflow"),
    PIPELINE_EXECUTION_POLICY_SCHEDULE("pipeline_execution_policy_schedule"),
    DEPENDENCY_MANAGEMENT_SECURITY_UPDATE("dependency_management_security_update"),
    ENVIRONMENT_SERVICE("environment_service");

    private static final EnumUtils.ValueIndex<GitLabProjectPipelinesListProjectSource> VALUE_INDEX = EnumUtils.index(
            GitLabProjectPipelinesListProjectSource.class, GitLabProjectPipelinesListProjectSource::value);

    private final String value;

    GitLabProjectPipelinesListProjectSource(final String value) {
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
    public static GitLabProjectPipelinesListProjectSource of(final String value) {
        return VALUE_INDEX.require(value, "project pipelines list project source");
    }
}
