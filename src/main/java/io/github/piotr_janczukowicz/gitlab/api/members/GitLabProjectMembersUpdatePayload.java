package io.github.piotr_janczukowicz.gitlab.api.members;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMembersUpdatePayload(
        GitLabAccessLevel accessLevel,
        @Nullable OptionalNull<Instant> expiresAt,
        @Nullable OptionalNull<Long> memberRoleId) {
    public GitLabProjectMembersUpdatePayload {
        requireNonNull(accessLevel, "accessLevel");
    }
}
