package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesGetMergeBaseFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRefsIsNull() {
        final GitLabProjectRepositoriesGetMergeBaseFilterBuilder builder =
                GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder(
                                GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder()
                                        .refs(List.of("ref"))
                                        .build())
                        .refs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refs");
    }

    @Test
    void constructor_shouldCopyRefs_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectRepositoriesGetMergeBaseFilter value =
                GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder(
                                GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder()
                                        .refs(List.of("ref"))
                                        .build())
                        .refs(source)
                        .build();

        source.clear();

        assertThat(value.refs()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesGetMergeBaseFilter filter =
                GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder()
                        .refs(List.of("ref"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("refs", "ref"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoriesGetMergeBaseFilter filter =
                GitLabProjectRepositoriesGetMergeBaseFilter.of(List.of("ref"));

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("refs", "ref"));
    }
}
