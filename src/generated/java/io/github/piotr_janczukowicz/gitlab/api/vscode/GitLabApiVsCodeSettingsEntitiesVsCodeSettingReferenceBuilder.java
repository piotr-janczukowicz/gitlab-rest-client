package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder {

    private String url;
    private Integer created;

    private GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder() {}

    public static GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder builder() {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder();
    }

    public static GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder builder(final GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference from) {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder()
                .url(from.url())
                .created(from.created());
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder created(final Integer created) {
        this.created = created;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference build() {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference(url, created);
    }
}
