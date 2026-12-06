package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNoNullElements;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLevelProtectedBranchesUpdatePayload(
        @Nullable Boolean allowForcePush,
        @Nullable GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel unprotectAccessLevel,

        @Nullable List<Map<String, Object>> allowedToPush,
        @Nullable List<Map<String, Object>> allowedToMerge,
        @Nullable List<Map<String, Object>> allowedToUnprotect,
        @Nullable Boolean codeOwnerApprovalRequired) {
    public GitLabGroupLevelProtectedBranchesUpdatePayload {
        if (allowedToPush != null) {
            allowedToPush = ListUtils.deepCopy(requireNoNullElements(allowedToPush, "allowedToPush"));
        }
        if (allowedToMerge != null) {
            allowedToMerge = ListUtils.deepCopy(requireNoNullElements(allowedToMerge, "allowedToMerge"));
        }
        if (allowedToUnprotect != null) {
            allowedToUnprotect = ListUtils.deepCopy(requireNoNullElements(allowedToUnprotect, "allowedToUnprotect"));
        }
    }
}
