package io.github.piotr_janczukowicz.gitlab.api.integrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIntegrationsDeleteServiceSlug {
    APPLE_APP_STORE("apple-app-store"),
    ASANA("asana"),
    ASSEMBLA("assembla"),
    BAMBOO("bamboo"),
    BUGZILLA("bugzilla"),
    BUILDKITE("buildkite"),
    CAMPFIRE("campfire"),
    CONFLUENCE("confluence"),
    CUSTOM_ISSUE_TRACKER("custom-issue-tracker"),
    DATADOG("datadog"),
    DIFFBLUE_COVER("diffblue-cover"),
    DISCORD("discord"),
    DRONE_CI("drone-ci"),
    EMAILS_ON_PUSH("emails-on-push"),
    EXTERNAL_WIKI("external-wiki"),
    GITLAB_SLACK_APPLICATION("gitlab-slack-application"),
    GOOGLE_PLAY("google-play"),
    HANGOUTS_CHAT("hangouts-chat"),
    HARBOR("harbor"),
    IRKER("irker"),
    JENKINS("jenkins"),
    JIRA("jira"),
    JIRA_CLOUD_APP("jira-cloud-app"),
    LINEAR("linear"),
    MATRIX("matrix"),
    MATTERMOST_SLASH_COMMANDS("mattermost-slash-commands"),
    PACKAGIST("packagist"),
    PHORGE("phorge"),
    PIPELINES_EMAIL("pipelines-email"),
    PIVOTALTRACKER("pivotaltracker"),
    PUMBLE("pumble"),
    PUSHOVER("pushover"),
    REDMINE("redmine"),
    EWM("ewm"),
    YOUTRACK("youtrack"),
    CLICKUP("clickup"),
    SLACK("slack"),
    MICROSOFT_TEAMS("microsoft-teams"),
    MATTERMOST("mattermost"),
    TEAMCITY("teamcity"),
    TELEGRAM("telegram"),
    UNIFY_CIRCUIT("unify-circuit"),
    WEBEX_TEAMS("webex-teams"),
    ZENTAO("zentao"),
    SQUASH_TM("squash-tm"),
    GITHUB("github"),
    GIT_GUARDIAN("git-guardian"),
    GOOGLE_CLOUD_PLATFORM_ARTIFACT_REGISTRY("google-cloud-platform-artifact-registry"),
    GOOGLE_CLOUD_PLATFORM_WORKLOAD_IDENTITY_FEDERATION("google-cloud-platform-workload-identity-federation"),
    WORKDAY("workday"),
    MOCK_CI("mock-ci"),
    MOCK_MONITORING("mock-monitoring");

    private static final EnumUtils.ValueIndex<GitLabProjectIntegrationsDeleteServiceSlug> VALUE_INDEX = EnumUtils.index(
            GitLabProjectIntegrationsDeleteServiceSlug.class, GitLabProjectIntegrationsDeleteServiceSlug::value);

    private final String value;

    GitLabProjectIntegrationsDeleteServiceSlug(final String value) {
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
    public static GitLabProjectIntegrationsDeleteServiceSlug of(final String value) {
        return VALUE_INDEX.require(value, "project integrations delete service slug");
    }
}
