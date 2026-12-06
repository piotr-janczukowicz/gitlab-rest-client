package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSuggestedReviewerCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSuggestionsIsNull() {
        final GitLabProjectSuggestedReviewerCreatePayloadBuilder builder =
                GitLabProjectSuggestedReviewerCreatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreatePayload())
                        .suggestions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("suggestions");
    }

    @Test
    void constructor_shouldCopySuggestions_whenSourceChanges() {
        final List<GitLabProjectSuggestedReviewerCreateSuggestion> source =
                new ArrayList<>(List.of(MergeRequestsCatalogFixtures.projectSuggestedReviewerCreateSuggestion()));
        final GitLabProjectSuggestedReviewerCreatePayload value =
                GitLabProjectSuggestedReviewerCreatePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreatePayload())
                        .suggestions(source)
                        .build();

        source.clear();

        assertThat(value.suggestions())
                .isEqualTo(List.of(MergeRequestsCatalogFixtures.projectSuggestedReviewerCreateSuggestion()));
    }
}
