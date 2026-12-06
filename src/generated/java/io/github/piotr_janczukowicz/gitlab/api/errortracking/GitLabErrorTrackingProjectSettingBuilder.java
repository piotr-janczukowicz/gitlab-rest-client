package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabErrorTrackingProjectSettingBuilder {

    private Boolean active;
    private String projectName;
    private String sentryExternalUrl;
    private String apiUrl;
    private Boolean integrated;

    private GitLabErrorTrackingProjectSettingBuilder() {}

    public static GitLabErrorTrackingProjectSettingBuilder builder() {
        return new GitLabErrorTrackingProjectSettingBuilder();
    }

    public static GitLabErrorTrackingProjectSettingBuilder builder(final GitLabErrorTrackingProjectSetting from) {
        return new GitLabErrorTrackingProjectSettingBuilder()
                .active(from.active())
                .projectName(from.projectName())
                .sentryExternalUrl(from.sentryExternalUrl())
                .apiUrl(from.apiUrl())
                .integrated(from.integrated());
    }

    public GitLabErrorTrackingProjectSettingBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabErrorTrackingProjectSettingBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabErrorTrackingProjectSettingBuilder sentryExternalUrl(final String sentryExternalUrl) {
        this.sentryExternalUrl = sentryExternalUrl;
        return this;
    }

    public GitLabErrorTrackingProjectSettingBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabErrorTrackingProjectSettingBuilder integrated(final Boolean integrated) {
        this.integrated = integrated;
        return this;
    }

    public GitLabErrorTrackingProjectSetting build() {
        return new GitLabErrorTrackingProjectSetting(active, projectName, sentryExternalUrl, apiUrl, integrated);
    }
}
