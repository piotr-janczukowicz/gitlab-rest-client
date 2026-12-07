package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCursorIsTooLong() {
        final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder builder =
                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder(
                                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                                        .fields("fields")
                                        .features("features")
                                        .state(GitLabGroupWorkItemsListWorkItemsLinkedItemsState.OPENED)
                                        .linkType(GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType.RELATES_TO)
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCursorHasTheMaximumLength() {
        final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder builder =
                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder(
                                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                                        .fields("fields")
                                        .features("features")
                                        .state(GitLabGroupWorkItemsListWorkItemsLinkedItemsState.OPENED)
                                        .linkType(GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType.RELATES_TO)
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter filter =
                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                        .fields("fields")
                        .features("features")
                        .state(GitLabGroupWorkItemsListWorkItemsLinkedItemsState.OPENED)
                        .linkType(GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType.RELATES_TO)
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("fields", "fields"),
                        Map.entry("features", "features"),
                        Map.entry("state", "opened"),
                        Map.entry("link_type", "relates_to"),
                        Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter filter =
                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                        .fields("fields")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter filter =
                GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
