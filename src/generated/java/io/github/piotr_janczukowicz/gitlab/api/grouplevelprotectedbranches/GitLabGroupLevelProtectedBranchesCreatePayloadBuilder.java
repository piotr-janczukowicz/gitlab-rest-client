package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupLevelProtectedBranchesCreatePayloadBuilder {

    private String name;
    private GitLabProtectedRefAccessLevel pushAccessLevel;
    private GitLabProtectedRefAccessLevel mergeAccessLevel;
    private Boolean allowForcePush;
    private GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel unprotectAccessLevel;
    private List<Map<String, Object>> allowedToPush;
    private List<Map<String, Object>> allowedToMerge;
    private List<Map<String, Object>> allowedToUnprotect;
    private Boolean codeOwnerApprovalRequired;

    private GitLabGroupLevelProtectedBranchesCreatePayloadBuilder() {}

    public static GitLabGroupLevelProtectedBranchesCreatePayloadBuilder builder() {
        return new GitLabGroupLevelProtectedBranchesCreatePayloadBuilder();
    }

    public static GitLabGroupLevelProtectedBranchesCreatePayloadBuilder builder(final GitLabGroupLevelProtectedBranchesCreatePayload from) {
        return new GitLabGroupLevelProtectedBranchesCreatePayloadBuilder()
                .name(from.name())
                .pushAccessLevel(from.pushAccessLevel())
                .mergeAccessLevel(from.mergeAccessLevel())
                .allowForcePush(from.allowForcePush())
                .unprotectAccessLevel(from.unprotectAccessLevel())
                .allowedToPush(from.allowedToPush())
                .allowedToMerge(from.allowedToMerge())
                .allowedToUnprotect(from.allowedToUnprotect())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired());
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder pushAccessLevel(final GitLabProtectedRefAccessLevel pushAccessLevel) {
        this.pushAccessLevel = pushAccessLevel;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder mergeAccessLevel(final GitLabProtectedRefAccessLevel mergeAccessLevel) {
        this.mergeAccessLevel = mergeAccessLevel;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder unprotectAccessLevel(final GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel unprotectAccessLevel) {
        this.unprotectAccessLevel = unprotectAccessLevel;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder allowedToPush(final List<Map<String, Object>> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder allowedToMerge(final List<Map<String, Object>> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder allowedToUnprotect(final List<Map<String, Object>> allowedToUnprotect) {
        this.allowedToUnprotect = allowedToUnprotect;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayloadBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesCreatePayload build() {
        return new GitLabGroupLevelProtectedBranchesCreatePayload(name, pushAccessLevel, mergeAccessLevel, allowForcePush, unprotectAccessLevel, allowedToPush, allowedToMerge, allowedToUnprotect, codeOwnerApprovalRequired);
    }
}
