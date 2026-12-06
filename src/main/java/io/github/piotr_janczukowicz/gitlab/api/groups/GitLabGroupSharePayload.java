package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupSharePayload(
        long groupId,
        GitLabAccessLevel groupAccess,
        @Nullable LocalDate expiresAt,
        @Nullable Long memberRoleId) {
    public GitLabGroupSharePayload {
        requireNonNull(groupAccess, "groupAccess");
    }
}
