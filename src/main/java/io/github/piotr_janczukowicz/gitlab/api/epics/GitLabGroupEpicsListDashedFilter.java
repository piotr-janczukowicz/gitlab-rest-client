package io.github.piotr_janczukowicz.gitlab.api.epics;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicsListDashedFilter(
        @Nullable GitLabGroupEpicsListDashedOrderBy orderBy,
        @Nullable GitLabGroupEpicsListDashedSort sort,
        @Nullable String search,
        @Nullable GitLabGroupEpicsListDashedState state,
        @Nullable Long authorId,
        @Nullable String authorUsername,
        @Nullable List<String> labels,
        @Nullable Boolean withLabelsDetails,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable Boolean includeAncestorGroups,
        @Nullable Boolean includeDescendantGroups,
        @Nullable String myReactionEmoji,
        @Nullable Boolean confidential,
        @JsonProperty("not[labels]") @Nullable List<String> notLabels,
        @JsonProperty("not[author_id]") @Nullable Long notAuthorId,
        @JsonProperty("not[author_username]") @Nullable String notAuthorUsername) {
    public GitLabGroupEpicsListDashedFilter {
        labels = ListUtils.copy(labels);
        notLabels = ListUtils.copy(notLabels);
    }

    public static GitLabGroupEpicsListDashedFilter empty() {
        return GitLabGroupEpicsListDashedFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabGroupEpicsListDashedOrderBy::value)
                .value("sort", sort, GitLabGroupEpicsListDashedSort::value)
                .text("search", search)
                .value("state", state, GitLabGroupEpicsListDashedState::value)
                .value("author_id", authorId)
                .text("author_username", authorUsername)
                .list("labels", labels)
                .value("with_labels_details", withLabelsDetails)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .value("updated_after", updatedAfter)
                .value("updated_before", updatedBefore)
                .value("include_ancestor_groups", includeAncestorGroups)
                .value("include_descendant_groups", includeDescendantGroups)
                .text("my_reaction_emoji", myReactionEmoji)
                .value("confidential", confidential)
                .repeated("not[labels][]", notLabels)
                .value("not[author_id]", notAuthorId)
                .text("not[author_username]", notAuthorUsername)
                .buildValues();
    }
}
