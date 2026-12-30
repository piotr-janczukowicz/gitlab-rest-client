package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLabelBasic;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEpicBoardsListDetails(
        @Nullable Long id,
        @Nullable GitLabLabelBasic label,
        @Nullable Integer position,
        @Nullable String listType,
        @Nullable Boolean collapsed) {}
