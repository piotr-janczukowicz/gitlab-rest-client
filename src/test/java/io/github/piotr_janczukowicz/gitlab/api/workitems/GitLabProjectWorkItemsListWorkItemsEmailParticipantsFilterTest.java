package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCursorIsTooLong() {
        final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder builder =
                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder(
                                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                                        .fields("fields")
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCursorHasTheMaximumLength() {
        final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder builder =
                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder(
                                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                                        .fields("fields")
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter filter =
                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                        .fields("fields")
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"), Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter filter =
                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                        .fields("fields")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter filter =
                GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
