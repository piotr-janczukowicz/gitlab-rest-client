package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                                        .name("name")
                                        .version("version")
                                        .build())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseBlank_whenNameIsBlank() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                                        .name("name")
                                        .version("version")
                                        .build())
                        .name(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenVersionIsNull() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                                        .name("name")
                                        .version("version")
                                        .build())
                        .version(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuseBlank_whenVersionIsBlank() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                                        .name("name")
                                        .version("version")
                                        .build())
                        .version(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                        .name("name")
                        .version("version")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"), Map.entry("version", "version"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter.of("name", "version");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"), Map.entry("version", "version"));
    }
}
