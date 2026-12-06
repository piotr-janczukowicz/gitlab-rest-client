package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiAllowedAgentsUser(
        @Nullable Long id,
        @Nullable String username,
        @Nullable List<String> rolesInProject) {}
