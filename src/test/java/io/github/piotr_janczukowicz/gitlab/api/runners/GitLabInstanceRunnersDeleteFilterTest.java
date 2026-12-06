package io.github.piotr_janczukowicz.gitlab.api.runners;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceRunnersDeleteFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabInstanceRunnersDeleteFilterBuilder builder = GitLabInstanceRunnersDeleteFilterBuilder.builder(
                        GitLabInstanceRunnersDeleteFilterBuilder.builder()
                                .token("token")
                                .build())
                .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseBlank_whenTokenIsBlank() {
        final GitLabInstanceRunnersDeleteFilterBuilder builder = GitLabInstanceRunnersDeleteFilterBuilder.builder(
                        GitLabInstanceRunnersDeleteFilterBuilder.builder()
                                .token("token")
                                .build())
                .token(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("token");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabInstanceRunnersDeleteFilter value = GitLabInstanceRunnersDeleteFilterBuilder.builder(
                        GitLabInstanceRunnersDeleteFilterBuilder.builder()
                                .token("token")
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
        final GitLabInstanceRunnersDeleteFilter filter = GitLabInstanceRunnersDeleteFilterBuilder.builder()
                .token("token")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token", "token"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabInstanceRunnersDeleteFilter filter = GitLabInstanceRunnersDeleteFilter.of("token");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token", "token"));
    }
}
