package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterTest {

    @Test
    void constructor_shouldRefuse_whenCursorIsTooLong() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder builder =
                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder(
                                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder()
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCursorHasTheMaximumLength() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder builder =
                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder(
                                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder()
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter filter =
                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder()
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter filter =
                GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
