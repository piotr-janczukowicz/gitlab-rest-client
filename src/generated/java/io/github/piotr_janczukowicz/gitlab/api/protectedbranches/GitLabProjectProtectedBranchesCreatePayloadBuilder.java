package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectProtectedBranchesCreatePayloadBuilder {

    private String name;
    private GitLabProtectedRefAccessLevel pushAccessLevel;
    private GitLabProtectedRefAccessLevel mergeAccessLevel;
    private Boolean allowForcePush;
    private List<Map<String, Object>> allowedToPush;
    private GitLabProjectProtectedBranchesCreateUnprotectAccessLevel unprotectAccessLevel;
    private List<Map<String, Object>> allowedToMerge;
    private List<Map<String, Object>> allowedToUnprotect;
    private Boolean codeOwnerApprovalRequired;

    private GitLabProjectProtectedBranchesCreatePayloadBuilder() {}

    public static GitLabProjectProtectedBranchesCreatePayloadBuilder builder() {
        return new GitLabProjectProtectedBranchesCreatePayloadBuilder();
    }

    public static GitLabProjectProtectedBranchesCreatePayloadBuilder builder(final GitLabProjectProtectedBranchesCreatePayload from) {
        return new GitLabProjectProtectedBranchesCreatePayloadBuilder()
                .name(from.name())
                .pushAccessLevel(from.pushAccessLevel())
                .mergeAccessLevel(from.mergeAccessLevel())
                .allowForcePush(from.allowForcePush())
                .allowedToPush(from.allowedToPush())
                .unprotectAccessLevel(from.unprotectAccessLevel())
                .allowedToMerge(from.allowedToMerge())
                .allowedToUnprotect(from.allowedToUnprotect())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired());
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder pushAccessLevel(final GitLabProtectedRefAccessLevel pushAccessLevel) {
        this.pushAccessLevel = pushAccessLevel;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder mergeAccessLevel(final GitLabProtectedRefAccessLevel mergeAccessLevel) {
        this.mergeAccessLevel = mergeAccessLevel;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder allowedToPush(final List<Map<String, Object>> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder unprotectAccessLevel(final GitLabProjectProtectedBranchesCreateUnprotectAccessLevel unprotectAccessLevel) {
        this.unprotectAccessLevel = unprotectAccessLevel;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder allowedToMerge(final List<Map<String, Object>> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder allowedToUnprotect(final List<Map<String, Object>> allowedToUnprotect) {
        this.allowedToUnprotect = allowedToUnprotect;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayloadBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabProjectProtectedBranchesCreatePayload build() {
        return new GitLabProjectProtectedBranchesCreatePayload(name, pushAccessLevel, mergeAccessLevel, allowForcePush, allowedToPush, unprotectAccessLevel, allowedToMerge, allowedToUnprotect, codeOwnerApprovalRequired);
    }
}
