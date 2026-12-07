package io.github.piotr_janczukowicz.gitlab.api.vscode;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder {

    private String content;
    private String machines;
    private Integer version;
    private String machineId;

    private GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder() {}

    public static GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder builder() {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder();
    }

    public static GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder builder(final GitLabApiVsCodeSettingsEntitiesVsCodeSetting from) {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder()
                .content(from.content())
                .machines(from.machines())
                .version(from.version())
                .machineId(from.machineId());
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder machines(final String machines) {
        this.machines = machines;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder version(final Integer version) {
        this.version = version;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder machineId(final String machineId) {
        this.machineId = machineId;
        return this;
    }

    public GitLabApiVsCodeSettingsEntitiesVsCodeSetting build() {
        return new GitLabApiVsCodeSettingsEntitiesVsCodeSetting(content, machines, version, machineId);
    }
}
