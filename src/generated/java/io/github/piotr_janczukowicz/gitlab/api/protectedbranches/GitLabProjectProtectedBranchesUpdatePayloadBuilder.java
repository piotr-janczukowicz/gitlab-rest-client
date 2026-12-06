package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectProtectedBranchesUpdatePayloadBuilder {

    private Boolean allowForcePush;
    private List<Map<String, Object>> allowedToPush;
    private GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel unprotectAccessLevel;
    private List<Map<String, Object>> allowedToMerge;
    private List<Map<String, Object>> allowedToUnprotect;
    private Boolean codeOwnerApprovalRequired;

    private GitLabProjectProtectedBranchesUpdatePayloadBuilder() {}

    public static GitLabProjectProtectedBranchesUpdatePayloadBuilder builder() {
        return new GitLabProjectProtectedBranchesUpdatePayloadBuilder();
    }

    public static GitLabProjectProtectedBranchesUpdatePayloadBuilder builder(final GitLabProjectProtectedBranchesUpdatePayload from) {
        return new GitLabProjectProtectedBranchesUpdatePayloadBuilder()
                .allowForcePush(from.allowForcePush())
                .allowedToPush(from.allowedToPush())
                .unprotectAccessLevel(from.unprotectAccessLevel())
                .allowedToMerge(from.allowedToMerge())
                .allowedToUnprotect(from.allowedToUnprotect())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired());
    }

    public GitLabProjectProtectedBranchesUpdatePayloadBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabProjectProtectedBranchesUpdatePayloadBuilder allowedToPush(final List<Map<String, Object>> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabProjectProtectedBranchesUpdatePayloadBuilder unprotectAccessLevel(final GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel unprotectAccessLevel) {
        this.unprotectAccessLevel = unprotectAccessLevel;
        return this;
    }

    public GitLabProjectProtectedBranchesUpdatePayloadBuilder allowedToMerge(final List<Map<String, Object>> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabProjectProtectedBranchesUpdatePayloadBuilder allowedToUnprotect(final List<Map<String, Object>> allowedToUnprotect) {
        this.allowedToUnprotect = allowedToUnprotect;
        return this;
    }

    public GitLabProjectProtectedBranchesUpdatePayloadBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabProjectProtectedBranchesUpdatePayload build() {
        return new GitLabProjectProtectedBranchesUpdatePayload(allowForcePush, allowedToPush, unprotectAccessLevel, allowedToMerge, allowedToUnprotect, codeOwnerApprovalRequired);
    }
}
