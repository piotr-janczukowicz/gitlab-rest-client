package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGroupLink(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable Long groupId,
        @Nullable GitLabAccessLevel groupAccess,
        @Nullable LocalDate expiresAt,
        @Nullable Long memberRoleId) {}
