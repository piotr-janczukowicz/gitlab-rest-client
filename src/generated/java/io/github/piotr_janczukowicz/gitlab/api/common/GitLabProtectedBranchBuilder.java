package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProtectedBranchBuilder {

    private Long id;
    private String name;
    private List<GitLabProtectedRefAccess> pushAccessLevels;
    private List<GitLabProtectedRefAccess> mergeAccessLevels;
    private Boolean allowForcePush;
    private List<GitLabProtectedRefAccess> unprotectAccessLevels;
    private Boolean codeOwnerApprovalRequired;
    private Boolean inherited;

    private GitLabProtectedBranchBuilder() {}

    public static GitLabProtectedBranchBuilder builder() {
        return new GitLabProtectedBranchBuilder();
    }

    public static GitLabProtectedBranchBuilder builder(final GitLabProtectedBranch from) {
        return new GitLabProtectedBranchBuilder()
                .id(from.id())
                .name(from.name())
                .pushAccessLevels(from.pushAccessLevels())
                .mergeAccessLevels(from.mergeAccessLevels())
                .allowForcePush(from.allowForcePush())
                .unprotectAccessLevels(from.unprotectAccessLevels())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired())
                .inherited(from.inherited());
    }

    public GitLabProtectedBranchBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProtectedBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProtectedBranchBuilder pushAccessLevels(final List<GitLabProtectedRefAccess> pushAccessLevels) {
        this.pushAccessLevels = pushAccessLevels;
        return this;
    }

    public GitLabProtectedBranchBuilder mergeAccessLevels(final List<GitLabProtectedRefAccess> mergeAccessLevels) {
        this.mergeAccessLevels = mergeAccessLevels;
        return this;
    }

    public GitLabProtectedBranchBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabProtectedBranchBuilder unprotectAccessLevels(final List<GitLabProtectedRefAccess> unprotectAccessLevels) {
        this.unprotectAccessLevels = unprotectAccessLevels;
        return this;
    }

    public GitLabProtectedBranchBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabProtectedBranchBuilder inherited(final Boolean inherited) {
        this.inherited = inherited;
        return this;
    }

    public GitLabProtectedBranch build() {
        return new GitLabProtectedBranch(id, name, pushAccessLevels, mergeAccessLevels, allowForcePush, unprotectAccessLevels, codeOwnerApprovalRequired, inherited);
    }
}
