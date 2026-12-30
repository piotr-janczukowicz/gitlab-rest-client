package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRelatedEpicLinks(
        @Nullable String self,
        @Nullable String epicIssues,
        @Nullable String group,
        @Nullable String parent) {}
