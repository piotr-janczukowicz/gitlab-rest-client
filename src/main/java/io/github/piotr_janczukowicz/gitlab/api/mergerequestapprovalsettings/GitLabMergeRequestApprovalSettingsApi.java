package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabMergeRequestApprovalSettingsApi {

    private final LazyValue<GitLabGroupMergeRequestApprovalSettingsApi> group;
    private final LazyValue<GitLabProjectMergeRequestApprovalSettingsApi> project;

    public GitLabMergeRequestApprovalSettingsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupMergeRequestApprovalSettingsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectMergeRequestApprovalSettingsApi(caller));
    }

    public GitLabGroupMergeRequestApprovalSettingsApi group() {
        return group.get();
    }

    public GitLabProjectMergeRequestApprovalSettingsApi project() {
        return project.get();
    }
}
