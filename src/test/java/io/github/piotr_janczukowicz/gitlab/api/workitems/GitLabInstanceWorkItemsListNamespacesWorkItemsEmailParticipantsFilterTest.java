package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCursorIsTooLong() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder builder =
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder(
                                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder()
                                        .fields("fields")
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCursorHasTheMaximumLength() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder builder =
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder(
                                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder()
                                        .fields("fields")
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter filter =
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder()
                        .fields("fields")
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"), Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter filter =
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder()
                        .fields("fields")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter filter =
                GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
