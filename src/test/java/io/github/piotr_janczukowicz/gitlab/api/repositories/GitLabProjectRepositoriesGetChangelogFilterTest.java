package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesGetChangelogFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenVersionIsNull() {
        final GitLabProjectRepositoriesGetChangelogFilterBuilder builder =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(
                                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                                        .version("1.2.3")
                                        .from("from")
                                        .to("to")
                                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                                        .trailer("trailer")
                                        .configFile("config_file")
                                        .configFileRef("config_file_ref")
                                        .build())
                        .version(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuseBlank_whenVersionIsBlank() {
        final GitLabProjectRepositoriesGetChangelogFilterBuilder builder =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(
                                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                                        .version("1.2.3")
                                        .from("from")
                                        .to("to")
                                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                                        .trailer("trailer")
                                        .configFile("config_file")
                                        .configFileRef("config_file_ref")
                                        .build())
                        .version(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooShort() {
        final GitLabProjectRepositoriesGetChangelogFilterBuilder builder =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(
                                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                                        .version("1.2.3")
                                        .from("from")
                                        .to("to")
                                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                                        .trailer("trailer")
                                        .configFile("config_file")
                                        .configFileRef("config_file_ref")
                                        .build())
                        .version("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitLabProjectRepositoriesGetChangelogFilterBuilder builder =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(
                                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                                        .version("1.2.3")
                                        .from("from")
                                        .to("to")
                                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                                        .trailer("trailer")
                                        .configFile("config_file")
                                        .configFileRef("config_file_ref")
                                        .build())
                        .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuse_whenTrailerIsTooLong() {
        final GitLabProjectRepositoriesGetChangelogFilterBuilder builder =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(
                                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                                        .version("1.2.3")
                                        .from("from")
                                        .to("to")
                                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                                        .trailer("trailer")
                                        .configFile("config_file")
                                        .configFileRef("config_file_ref")
                                        .build())
                        .trailer("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTrailerHasTheMaximumLength() {
        final GitLabProjectRepositoriesGetChangelogFilterBuilder builder =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(
                                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                                        .version("1.2.3")
                                        .from("from")
                                        .to("to")
                                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                                        .trailer("trailer")
                                        .configFile("config_file")
                                        .configFileRef("config_file_ref")
                                        .build())
                        .trailer("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesGetChangelogFilter filter =
                GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                        .version("1.2.3")
                        .from("from")
                        .to("to")
                        .date(Instant.parse("2026-01-01T00:00:00Z"))
                        .trailer("trailer")
                        .configFile("config_file")
                        .configFileRef("config_file_ref")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("version", "1.2.3"),
                        Map.entry("from", "from"),
                        Map.entry("to", "to"),
                        Map.entry("date", "2026-01-01T00:00:00Z"),
                        Map.entry("trailer", "trailer"),
                        Map.entry("config_file", "config_file"),
                        Map.entry("config_file_ref", "config_file_ref"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoriesGetChangelogFilter filter =
                GitLabProjectRepositoriesGetChangelogFilter.of("1.2.3");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("version", "1.2.3"));
    }
}
