package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                                        .id("id")
                                        .build())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseBlank_whenIdIsBlank() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                                        .id("id")
                                        .build())
                        .id(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuse_whenIdIsTooShort() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                                        .id("id")
                                        .build())
                        .id("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdHasTheMinimumLength() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                                        .id("id")
                                        .build())
                        .id("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenIdDoesNotMatchThePattern() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder(
                                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                                        .id("id")
                                        .build())
                        .id("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter filter =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                        .id("id")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("id", "id"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter filter =
                GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter.of("id");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("id", "id"));
    }
}
