package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNugetPackagesCallV2PackagesFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenFilterIsNull() {
        final GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                                        .filter("a1")
                                        .build())
                        .filter(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFilterIsBlank() {
        final GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                                        .filter("a1")
                                        .build())
                        .filter(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("filter");
    }

    @Test
    void constructor_shouldRefuse_whenFilterIsTooShort() {
        final GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                                        .filter("a1")
                                        .build())
                        .filter("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilterHasTheMinimumLength() {
        final GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                                        .filter("a1")
                                        .build())
                        .filter("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenFilterDoesNotMatchThePattern() {
        final GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                                        .filter("a1")
                                        .build())
                        .filter("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("filter");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectNugetPackagesCallV2PackagesFilter filter =
                GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                        .filter("a1")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("$filter", "a1"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectNugetPackagesCallV2PackagesFilter filter =
                GitLabProjectNugetPackagesCallV2PackagesFilter.of("a1");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("$filter", "a1"));
    }
}
