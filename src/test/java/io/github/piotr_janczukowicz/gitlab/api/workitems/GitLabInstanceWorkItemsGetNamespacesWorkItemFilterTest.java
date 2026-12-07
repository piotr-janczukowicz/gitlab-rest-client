package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsGetNamespacesWorkItemFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceWorkItemsGetNamespacesWorkItemFilter filter =
                GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder.builder()
                        .fields("fields")
                        .features("features")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"), Map.entry("features", "features"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceWorkItemsGetNamespacesWorkItemFilter filter =
                GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder.builder()
                        .fields("fields")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fields", "fields"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceWorkItemsGetNamespacesWorkItemFilter filter =
                GitLabInstanceWorkItemsGetNamespacesWorkItemFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
