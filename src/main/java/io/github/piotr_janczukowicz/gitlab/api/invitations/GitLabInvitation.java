package io.github.piotr_janczukowicz.gitlab.api.invitations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInvitation(
        @Nullable String accessLevel,

        @Nullable Instant createdAt,
        @Nullable LocalDate expiresAt,
        @Nullable String inviteEmail,
        @Nullable String inviteToken,
        @Nullable String userName,
        @Nullable String createdByName) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code inviteToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabInvitation[accessLevel=" + accessLevel + ", createdAt=" + createdAt + ", expiresAt=" + expiresAt
                + ", inviteEmail=" + inviteEmail + ", inviteToken=<redacted>, userName=" + userName + ", createdByName="
                + createdByName + "]";
    }
}
