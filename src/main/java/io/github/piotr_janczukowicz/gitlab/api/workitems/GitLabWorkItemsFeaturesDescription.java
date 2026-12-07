package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTaskCompletionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesDescription(
        @Nullable String description,
        @Nullable String descriptionHtml,
        @Nullable Boolean edited,
        @Nullable Instant lastEditedAt,
        @Nullable GitLabUserBasic lastEditedBy,
        @Nullable GitLabTaskCompletionStatus taskCompletionStatus) {}
