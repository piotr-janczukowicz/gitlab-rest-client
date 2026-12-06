package io.github.piotr_janczukowicz.gitlab.api.runners;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceRunnersDeleteManagerFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabInstanceRunnersDeleteManagerFilterBuilder builder =
                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder(
                                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                                        .token("token")
                                        .systemId("system_id")
                                        .build())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseBlank_whenTokenIsBlank() {
        final GitLabInstanceRunnersDeleteManagerFilterBuilder builder =
                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder(
                                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                                        .token("token")
                                        .systemId("system_id")
                                        .build())
                        .token(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseNull_whenSystemIdIsNull() {
        final GitLabInstanceRunnersDeleteManagerFilterBuilder builder =
                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder(
                                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                                        .token("token")
                                        .systemId("system_id")
                                        .build())
                        .systemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("systemId");
    }

    @Test
    void constructor_shouldRefuseBlank_whenSystemIdIsBlank() {
        final GitLabInstanceRunnersDeleteManagerFilterBuilder builder =
                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder(
                                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                                        .token("token")
                                        .systemId("system_id")
                                        .build())
                        .systemId(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("systemId");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabInstanceRunnersDeleteManagerFilter value = GitLabInstanceRunnersDeleteManagerFilterBuilder.builder(
                        GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                                .token("token")
                                .systemId("system_id")
                                .build())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceRunnersDeleteManagerFilter filter =
                GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                        .token("token")
                        .systemId("system_id")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token", "token"), Map.entry("system_id", "system_id"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabInstanceRunnersDeleteManagerFilter filter =
                GitLabInstanceRunnersDeleteManagerFilter.of("token", "system_id");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token", "token"), Map.entry("system_id", "system_id"));
    }
}
