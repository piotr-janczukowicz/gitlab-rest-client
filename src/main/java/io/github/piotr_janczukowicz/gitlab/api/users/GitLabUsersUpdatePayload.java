package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersUpdatePayload(
        @Nullable String email,
        @Nullable String password,
        @Nullable Boolean skipReconfirmation,
        @Nullable String name,
        @Nullable String username,
        @Nullable String linkedin,
        @Nullable String twitter,
        @Nullable String discord,
        @Nullable String websiteUrl,
        @Nullable String github,
        @Nullable String organization,
        @Nullable Integer projectsLimit,
        @Nullable String externUid,
        @Nullable String provider,
        @Nullable String bio,
        @Nullable String location,
        @Nullable String jobTitle,
        @Nullable String pronouns,
        @Nullable String publicEmail,
        @Nullable String commitEmail,
        @Nullable Boolean admin,
        @Nullable Boolean canCreateGroup,
        @Nullable Boolean external,
        @Nullable Long themeId,
        @Nullable Long colorSchemeId,
        @Nullable Boolean privateProfile,
        @Nullable String note,
        @Nullable Boolean viewDiffsFileByFile,
        @Nullable Boolean policyAdvancedEditor,
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable Integer groupIdForSaml,
        @Nullable Boolean auditor) {
    public GitLabUsersUpdatePayload {
        requireMaxLength(jobTitle, 200, "jobTitle");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabUsersUpdatePayload[email=" + email + ", password=<redacted>, skipReconfirmation="
                + skipReconfirmation + ", name=" + name + ", username=" + username + ", linkedin=" + linkedin
                + ", twitter=" + twitter + ", discord=" + discord + ", websiteUrl=" + websiteUrl + ", github=" + github
                + ", organization=" + organization + ", projectsLimit=" + projectsLimit + ", externUid=" + externUid
                + ", provider=" + provider + ", bio=" + bio + ", location=" + location + ", jobTitle=" + jobTitle
                + ", pronouns=" + pronouns + ", publicEmail=" + publicEmail + ", commitEmail=" + commitEmail
                + ", admin=" + admin + ", canCreateGroup=" + canCreateGroup + ", external=" + external + ", themeId="
                + themeId + ", colorSchemeId=" + colorSchemeId + ", privateProfile=" + privateProfile + ", note=" + note
                + ", viewDiffsFileByFile=" + viewDiffsFileByFile + ", policyAdvancedEditor=" + policyAdvancedEditor
                + ", sharedRunnersMinutesLimit=" + sharedRunnersMinutesLimit + ", extraSharedRunnersMinutesLimit="
                + extraSharedRunnersMinutesLimit + ", groupIdForSaml=" + groupIdForSaml + ", auditor=" + auditor + "]";
    }
}
