package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter value =
                GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder.builder(
                                GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder.builder()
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
        final GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter filter =
                GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder.builder()
                        .token("token")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token", "token"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter filter =
                GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
