package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWebhooksCreateTestTrigger {
    CONFIDENTIAL_ISSUES_EVENTS("confidential_issues_events"),
    CONFIDENTIAL_NOTE_EVENTS("confidential_note_events"),
    DEPLOYMENT_EVENTS("deployment_events"),
    EMOJI_EVENTS("emoji_events"),
    FEATURE_FLAG_EVENTS("feature_flag_events"),
    ISSUES_EVENTS("issues_events"),
    JOB_EVENTS("job_events"),
    MERGE_REQUESTS_EVENTS("merge_requests_events"),
    MILESTONE_EVENTS("milestone_events"),
    NOTE_EVENTS("note_events"),
    PIPELINE_EVENTS("pipeline_events"),
    PUSH_EVENTS("push_events"),
    RELEASES_EVENTS("releases_events"),
    RESOURCE_ACCESS_TOKEN_EVENTS("resource_access_token_events"),
    RESOURCE_DEPLOY_TOKEN_EVENTS("resource_deploy_token_events"),
    TAG_PUSH_EVENTS("tag_push_events"),
    WIKI_PAGE_EVENTS("wiki_page_events"),
    VULNERABILITY_EVENTS("vulnerability_events");

    private static final EnumUtils.ValueIndex<GitLabGroupWebhooksCreateTestTrigger> VALUE_INDEX =
            EnumUtils.index(GitLabGroupWebhooksCreateTestTrigger.class, GitLabGroupWebhooksCreateTestTrigger::value);

    private final String value;

    GitLabGroupWebhooksCreateTestTrigger(final String value) {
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
    public static GitLabGroupWebhooksCreateTestTrigger of(final String value) {
        return VALUE_INDEX.require(value, "group webhooks create test trigger");
    }
}
