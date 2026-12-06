package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder {

    private Boolean allowForcePush;
    private GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel unprotectAccessLevel;
    private List<Map<String, Object>> allowedToPush;
    private List<Map<String, Object>> allowedToMerge;
    private List<Map<String, Object>> allowedToUnprotect;
    private Boolean codeOwnerApprovalRequired;

    private GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder() {}

    public static GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder builder() {
        return new GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder();
    }

    public static GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder builder(final GitLabGroupLevelProtectedBranchesUpdatePayload from) {
        return new GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder()
                .allowForcePush(from.allowForcePush())
                .unprotectAccessLevel(from.unprotectAccessLevel())
                .allowedToPush(from.allowedToPush())
                .allowedToMerge(from.allowedToMerge())
                .allowedToUnprotect(from.allowedToUnprotect())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired());
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder unprotectAccessLevel(final GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel unprotectAccessLevel) {
        this.unprotectAccessLevel = unprotectAccessLevel;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder allowedToPush(final List<Map<String, Object>> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder allowedToMerge(final List<Map<String, Object>> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder allowedToUnprotect(final List<Map<String, Object>> allowedToUnprotect) {
        this.allowedToUnprotect = allowedToUnprotect;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesUpdatePayload build() {
        return new GitLabGroupLevelProtectedBranchesUpdatePayload(allowForcePush, unprotectAccessLevel, allowedToPush, allowedToMerge, allowedToUnprotect, codeOwnerApprovalRequired);
    }
}
