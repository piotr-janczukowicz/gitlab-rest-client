package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNoNullElements;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLevelProtectedBranchesCreatePayload(
        String name,
        @Nullable GitLabProtectedRefAccessLevel pushAccessLevel,
        @Nullable GitLabProtectedRefAccessLevel mergeAccessLevel,
        @Nullable Boolean allowForcePush,
        @Nullable GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel unprotectAccessLevel,

        @Nullable List<Map<String, Object>> allowedToPush,
        @Nullable List<Map<String, Object>> allowedToMerge,
        @Nullable List<Map<String, Object>> allowedToUnprotect,
        @Nullable Boolean codeOwnerApprovalRequired) {
    public GitLabGroupLevelProtectedBranchesCreatePayload {
        requireNonNull(name, "name");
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
