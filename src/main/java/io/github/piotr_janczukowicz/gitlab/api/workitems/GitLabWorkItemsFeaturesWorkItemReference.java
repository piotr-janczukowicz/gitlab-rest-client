package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesWorkItemReference(
        @Nullable Long id,
        @Nullable String globalId,
        @Nullable Long iid,
        @Nullable String title,
        @Nullable String titleHtml,
        @Nullable String state,
        @Nullable Boolean confidential,
        @Nullable GitLabWorkItemsType workItemType,
        @Nullable String reference,
        @Nullable String webUrl,
        @Nullable String webPath) {}
