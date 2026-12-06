package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccess;
import java.util.List;

@Generated
public final class GitLabGroupProtectedBranchBuilder {

    private Long id;
    private String name;
    private List<GitLabProtectedRefAccess> pushAccessLevels;
    private List<GitLabProtectedRefAccess> mergeAccessLevels;
    private Boolean allowForcePush;
    private List<GitLabProtectedRefAccess> unprotectAccessLevels;
    private Boolean codeOwnerApprovalRequired;

    private GitLabGroupProtectedBranchBuilder() {}

    public static GitLabGroupProtectedBranchBuilder builder() {
        return new GitLabGroupProtectedBranchBuilder();
    }

    public static GitLabGroupProtectedBranchBuilder builder(final GitLabGroupProtectedBranch from) {
        return new GitLabGroupProtectedBranchBuilder()
                .id(from.id())
                .name(from.name())
                .pushAccessLevels(from.pushAccessLevels())
                .mergeAccessLevels(from.mergeAccessLevels())
                .allowForcePush(from.allowForcePush())
                .unprotectAccessLevels(from.unprotectAccessLevels())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired());
    }

    public GitLabGroupProtectedBranchBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupProtectedBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupProtectedBranchBuilder pushAccessLevels(final List<GitLabProtectedRefAccess> pushAccessLevels) {
        this.pushAccessLevels = pushAccessLevels;
        return this;
    }

    public GitLabGroupProtectedBranchBuilder mergeAccessLevels(final List<GitLabProtectedRefAccess> mergeAccessLevels) {
        this.mergeAccessLevels = mergeAccessLevels;
        return this;
    }

    public GitLabGroupProtectedBranchBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabGroupProtectedBranchBuilder unprotectAccessLevels(final List<GitLabProtectedRefAccess> unprotectAccessLevels) {
        this.unprotectAccessLevels = unprotectAccessLevels;
        return this;
    }

    public GitLabGroupProtectedBranchBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabGroupProtectedBranch build() {
        return new GitLabGroupProtectedBranch(id, name, pushAccessLevels, mergeAccessLevels, allowForcePush, unprotectAccessLevels, codeOwnerApprovalRequired);
    }
}
