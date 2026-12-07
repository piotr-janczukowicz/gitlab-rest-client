package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsGetWorkItemFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectWorkItemsGetWorkItemFilter filter = GitLabProjectWorkItemsGetWorkItemFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"), Map.entry("features", "features"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectWorkItemsGetWorkItemFilter filter = GitLabProjectWorkItemsGetWorkItemFilterBuilder.builder()
                .fields("fields")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectWorkItemsGetWorkItemFilter filter = GitLabProjectWorkItemsGetWorkItemFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
