package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPullMirroringUpdatePayload(
        @Nullable Boolean enabled,
        @Nullable String url,
        @Nullable String authUser,
        @Nullable String authPassword,
        @Nullable Boolean mirrorTriggerBuilds,
        @Nullable Boolean onlyMirrorProtectedBranches,
        @Nullable Boolean mirrorOverwritesDivergedBranches,
        @Nullable String mirrorBranchRegex) {
    public GitLabProjectPullMirroringUpdatePayload {
        if (enabled == null
                && url == null
                && authUser == null
                && authPassword == null
                && mirrorTriggerBuilds == null
                && onlyMirrorProtectedBranches == null
                && mirrorOverwritesDivergedBranches == null
                && mirrorBranchRegex == null) {
            throw new IllegalArgumentException(
                    "at least one of enabled, url, authUser, authPassword, mirrorTriggerBuilds, onlyMirrorProtectedBranches, mirrorOverwritesDivergedBranches or mirrorBranchRegex is required");
        }
        if (onlyMirrorProtectedBranches != null && mirrorBranchRegex != null) {
            throw new IllegalArgumentException(
                    "onlyMirrorProtectedBranches and mirrorBranchRegex must not both be given");
        }
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code authPassword} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectPullMirroringUpdatePayload[enabled=" + enabled + ", url=" + url + ", authUser=" + authUser
                + ", authPassword=<redacted>, mirrorTriggerBuilds=" + mirrorTriggerBuilds
                + ", onlyMirrorProtectedBranches=" + onlyMirrorProtectedBranches + ", mirrorOverwritesDivergedBranches="
                + mirrorOverwritesDivergedBranches + ", mirrorBranchRegex=" + mirrorBranchRegex + "]";
    }
}
