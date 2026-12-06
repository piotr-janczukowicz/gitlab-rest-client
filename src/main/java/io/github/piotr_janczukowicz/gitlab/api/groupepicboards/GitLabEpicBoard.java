package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicGroupDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLabelBasic;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEpicBoard(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Boolean hideBacklogList,
        @Nullable Boolean hideClosedList,
        @Nullable GitLabBasicGroupDetails group,
        @Nullable List<GitLabLabelBasic> labels,
        @Nullable List<GitLabEpicBoardsList> lists) {}
