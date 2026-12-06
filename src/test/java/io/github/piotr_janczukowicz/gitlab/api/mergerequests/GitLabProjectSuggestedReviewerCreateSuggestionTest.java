package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSuggestedReviewerCreateSuggestionTest {

    @Test
    void constructor_shouldRefuse_whenReasonIsTooLong() {
        final GitLabProjectSuggestedReviewerCreateSuggestionBuilder builder =
                GitLabProjectSuggestedReviewerCreateSuggestionBuilder.builder(
                                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreateSuggestion())
                        .reason("x".repeat(2049));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReasonHasTheMaximumLength() {
        final GitLabProjectSuggestedReviewerCreateSuggestionBuilder builder =
                GitLabProjectSuggestedReviewerCreateSuggestionBuilder.builder(
                                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreateSuggestion())
                        .reason("x".repeat(2048));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenApprovalRuleTypeIsNull() {
        final GitLabProjectSuggestedReviewerCreateSuggestionBuilder builder =
                GitLabProjectSuggestedReviewerCreateSuggestionBuilder.builder(
                                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreateSuggestion())
                        .approvalRuleType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("approvalRuleType");
    }
}
