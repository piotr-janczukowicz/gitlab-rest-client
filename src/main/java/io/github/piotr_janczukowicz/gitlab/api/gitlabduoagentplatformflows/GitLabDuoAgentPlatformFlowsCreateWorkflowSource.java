package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoAgentPlatformFlowsCreateWorkflowSource {
    MERGE_REQUEST_CODE_CONFLICT("merge_request_code_conflict"),
    MERGE_REQUEST_DEPENDENCY_BUMP("merge_request_dependency_bump"),
    MERGE_REQUEST_FIX_PIPELINE("merge_request_fix_pipeline"),
    MERGE_REQUEST_RESOLVE_DISCUSSION("merge_request_resolve_discussion"),
    WORK_ITEM_TO_MERGE_REQUEST("work_item_to_merge_request"),
    FIX_PIPELINE("fix_pipeline"),
    CONVERT_PLATFORM_CI_PIPELINE("convert_platform_ci_pipeline"),
    DUO_CLI_INTERACTIVE("duo_cli_interactive"),
    DUO_CLI_RUN("duo_cli_run"),
    DUO_CLI_ACP("duo_cli_acp"),
    IDE_EXTENSION("ide_extension"),
    WORK_ITEM_PLAN_TO_MERGE_REQUEST("work_item_plan_to_merge_request"),
    WEB_CHAT("web_chat"),
    VULNERABILITY_LEAKED_TOKEN_ROTATION("vulnerability_leaked_token_rotation"),
    MOBILE_CHAT("mobile_chat"),
    WORK_ITEM_UPDATE_IMPLEMENTATION("work_item_update_implementation");

    private static final EnumUtils.ValueIndex<GitLabDuoAgentPlatformFlowsCreateWorkflowSource> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDuoAgentPlatformFlowsCreateWorkflowSource.class,
                    GitLabDuoAgentPlatformFlowsCreateWorkflowSource::value);

    private final String value;

    GitLabDuoAgentPlatformFlowsCreateWorkflowSource(final String value) {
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
    public static GitLabDuoAgentPlatformFlowsCreateWorkflowSource of(final String value) {
        return VALUE_INDEX.require(value, "duo agent platform flows create workflow source");
    }
}
