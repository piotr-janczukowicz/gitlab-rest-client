package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRelatedEpicLink(
        @Nullable Long id,
        @Nullable GitLabEpic sourceEpic,
        @Nullable GitLabEpic targetEpic,
        @Nullable String linkType,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
