package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabCiCatalogGetBundledComponentsComponentFilterTest {

    private static GitLabCiCatalogGetBundledComponentsComponentFilterBuilder valid() {
        return GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder(
                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                        .serverFqdn("server_fqdn")
                        .fullPath("full_path")
                        .semver("semver")
                        .name("name")
                        .build());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("serverFqdn", valid().serverFqdn(null)),
                Arguments.of("fullPath", valid().fullPath(null)),
                Arguments.of("semver", valid().semver(null)),
                Arguments.of("name", valid().name(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuseBlank_whenServerFqdnIsBlank() {
        final GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder =
                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder(
                                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                                        .serverFqdn("server_fqdn")
                                        .fullPath("full_path")
                                        .semver("semver")
                                        .name("name")
                                        .build())
                        .serverFqdn(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("serverFqdn");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFullPathIsBlank() {
        final GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder =
                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder(
                                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                                        .serverFqdn("server_fqdn")
                                        .fullPath("full_path")
                                        .semver("semver")
                                        .name("name")
                                        .build())
                        .fullPath(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("fullPath");
    }

    @Test
    void constructor_shouldRefuseBlank_whenSemverIsBlank() {
        final GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder =
                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder(
                                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                                        .serverFqdn("server_fqdn")
                                        .fullPath("full_path")
                                        .semver("semver")
                                        .name("name")
                                        .build())
                        .semver(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("semver");
    }

    @Test
    void constructor_shouldRefuseBlank_whenNameIsBlank() {
        final GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder =
                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder(
                                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                                        .serverFqdn("server_fqdn")
                                        .fullPath("full_path")
                                        .semver("semver")
                                        .name("name")
                                        .build())
                        .name(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabCiCatalogGetBundledComponentsComponentFilter filter =
                GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                        .serverFqdn("server_fqdn")
                        .fullPath("full_path")
                        .semver("semver")
                        .name("name")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("server_fqdn", "server_fqdn"),
                        Map.entry("full_path", "full_path"),
                        Map.entry("semver", "semver"),
                        Map.entry("name", "name"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabCiCatalogGetBundledComponentsComponentFilter filter =
                GitLabCiCatalogGetBundledComponentsComponentFilter.of("server_fqdn", "full_path", "semver", "name");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("server_fqdn", "server_fqdn"),
                        Map.entry("full_path", "full_path"),
                        Map.entry("semver", "semver"),
                        Map.entry("name", "name"));
    }
}
