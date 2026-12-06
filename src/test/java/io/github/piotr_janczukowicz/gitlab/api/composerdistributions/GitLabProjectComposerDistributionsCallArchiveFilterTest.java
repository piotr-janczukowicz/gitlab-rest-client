package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectComposerDistributionsCallArchiveFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitLabProjectComposerDistributionsCallArchiveFilterBuilder builder =
                GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder(
                                GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder()
                                        .sha("sha")
                                        .build())
                        .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseBlank_whenShaIsBlank() {
        final GitLabProjectComposerDistributionsCallArchiveFilterBuilder builder =
                GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder(
                                GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder()
                                        .sha("sha")
                                        .build())
                        .sha(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("sha");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectComposerDistributionsCallArchiveFilter filter =
                GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder()
                        .sha("sha")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sha", "sha"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectComposerDistributionsCallArchiveFilter filter =
                GitLabProjectComposerDistributionsCallArchiveFilter.of("sha");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sha", "sha"));
    }
}
