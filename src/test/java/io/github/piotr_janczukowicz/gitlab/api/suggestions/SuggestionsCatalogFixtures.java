package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import java.util.List;

public final class SuggestionsCatalogFixtures {

    private SuggestionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabSuggestionsApplyPayload suggestionsApplyPayload() {
        return GitLabSuggestionsApplyPayloadBuilder.builder()
                .commitMessage("commit_message")
                .build();
    }

    public static GitLabSuggestionsBatchApplyPayload suggestionsBatchApplyPayload() {
        return GitLabSuggestionsBatchApplyPayloadBuilder.builder()
                .ids(List.of(3_000_000_000L))
                .commitMessage("commit_message")
                .build();
    }
}
