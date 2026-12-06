package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabNotificationSettingsApi {

    private final LazyValue<GitLabInstanceNotificationSettingsApi> instance;
    private final LazyValue<GitLabGroupNotificationSettingsApi> group;
    private final LazyValue<GitLabProjectNotificationSettingsApi> project;

    public GitLabNotificationSettingsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceNotificationSettingsApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupNotificationSettingsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectNotificationSettingsApi(caller));
    }

    public GitLabInstanceNotificationSettingsApi instance() {
        return instance.get();
    }

    public GitLabGroupNotificationSettingsApi group() {
        return group.get();
    }

    public GitLabProjectNotificationSettingsApi project() {
        return project.get();
    }
}
