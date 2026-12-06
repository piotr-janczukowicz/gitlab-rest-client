package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSuggestionsBatchApplyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIdsIsNull() {
        final GitLabSuggestionsBatchApplyPayloadBuilder builder = GitLabSuggestionsBatchApplyPayloadBuilder.builder(
                        SuggestionsCatalogFixtures.suggestionsBatchApplyPayload())
                .ids(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ids");
    }

    @Test
    void constructor_shouldCopyIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabSuggestionsBatchApplyPayload value = GitLabSuggestionsBatchApplyPayloadBuilder.builder(
                        SuggestionsCatalogFixtures.suggestionsBatchApplyPayload())
                .ids(source)
                .build();

        source.clear();

        assertThat(value.ids()).isEqualTo(List.of(1L));
    }
}
