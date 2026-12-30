package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace(
        long id, @Nullable String name, @Nullable String fullPath) {}
