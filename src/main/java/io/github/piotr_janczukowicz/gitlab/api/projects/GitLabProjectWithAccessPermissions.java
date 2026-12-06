package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWithAccessPermissions(
        @Nullable GitLabProjectAccess projectAccess,
        @Nullable GitLabGroupAccess groupAccess) {}
