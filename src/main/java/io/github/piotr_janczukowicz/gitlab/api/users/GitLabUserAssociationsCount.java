package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserAssociationsCount(
        @Nullable Integer groupsCount,
        @Nullable Integer projectsCount,
        @Nullable Integer issuesCount,
        @Nullable Integer mergeRequestsCount) {}
