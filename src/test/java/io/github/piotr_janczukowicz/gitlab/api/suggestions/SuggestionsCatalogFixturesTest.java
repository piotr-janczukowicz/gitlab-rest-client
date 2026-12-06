package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SuggestionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSuggestionsApplyPayloadIsCopied() {
        final GitLabSuggestionsApplyPayload fixture = SuggestionsCatalogFixtures.suggestionsApplyPayload();

        assertThat(GitLabSuggestionsApplyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSuggestionsBatchApplyPayloadIsCopied() {
        final GitLabSuggestionsBatchApplyPayload fixture = SuggestionsCatalogFixtures.suggestionsBatchApplyPayload();

        assertThat(GitLabSuggestionsBatchApplyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
