package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingGlobal(
        @Nullable String globalSearchSnippetTitlesEnabled,
        @Nullable String globalSearchUsersEnabled,
        @Nullable String globalSearchGroupsEnabled,
        @Nullable String globalSearchWorkItemsEnabled,
        @Nullable String globalSearchMergeRequestsEnabled,
        @Nullable String globalSearchBlockAnonymousSearchesEnabled,
        @Nullable String globalSearchCodeEnabled,
        @Nullable String globalSearchCommitsEnabled,
        @Nullable String globalSearchWikiEnabled,
        @Nullable String globalSearchLimitedIndexingEnabled) {}
