package io.github.piotr_janczukowicz.gitlab.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganizationUser(
        @Nullable Long userId,
        @Nullable String username,
        @Nullable Boolean bot,
        @Nullable String accessLevel) {}
