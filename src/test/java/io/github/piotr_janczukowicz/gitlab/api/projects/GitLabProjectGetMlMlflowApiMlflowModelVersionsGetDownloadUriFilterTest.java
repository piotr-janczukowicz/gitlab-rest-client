package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder()
                                        .name("name")
                                        .version(1)
                                        .build())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseBlank_whenNameIsBlank() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder()
                                        .name("name")
                                        .version(1)
                                        .build())
                        .name(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter filter =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder()
                        .name("name")
                        .version(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"), Map.entry("version", "1"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter filter =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter.of("name", 1);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"), Map.entry("version", "1"));
    }
}
