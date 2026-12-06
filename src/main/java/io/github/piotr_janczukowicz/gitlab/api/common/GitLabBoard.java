package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBoard(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Boolean hideBacklogList,
        @Nullable Boolean hideClosedList,
        @Nullable GitLabBasicProjectDetails project,
        @Nullable List<GitLabList> lists,
        @Nullable GitLabBasicGroupDetails group,

        @Nullable Map<String, Object> milestone,
        @Nullable GitLabUserBasic assignee,
        @Nullable List<GitLabLabelBasic> labels,
        @Nullable Integer weight) {}
