package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSystemHooksUpdatePayloadTest {

    @Test
    void constructor_shouldCopyUrlVariables_whenSourceChanges() {
        final List<GitLabSystemHooksUpdateUrlVariable> source =
                new ArrayList<>(List.of(SystemHooksCatalogFixtures.systemHooksUpdateUrlVariable()));
        final GitLabSystemHooksUpdatePayload value = GitLabSystemHooksUpdatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksUpdatePayload())
                .urlVariables(source)
                .build();

        source.clear();

        assertThat(value.urlVariables()).isEqualTo(List.of(SystemHooksCatalogFixtures.systemHooksUpdateUrlVariable()));
    }

    @Test
    void constructor_shouldCopyCustomHeaders_whenSourceChanges() {
        final List<GitLabSystemHooksUpdateCustomHeader> source =
                new ArrayList<>(List.of(SystemHooksCatalogFixtures.systemHooksUpdateCustomHeader()));
        final GitLabSystemHooksUpdatePayload value = GitLabSystemHooksUpdatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksUpdatePayload())
                .customHeaders(source)
                .build();

        source.clear();

        assertThat(value.customHeaders())
                .isEqualTo(List.of(SystemHooksCatalogFixtures.systemHooksUpdateCustomHeader()));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabSystemHooksUpdatePayload value = GitLabSystemHooksUpdatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksUpdatePayload())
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
    void toString_shouldMaskTheValue_whenSigningTokenIsACredential() {
        final GitLabSystemHooksUpdatePayload value = GitLabSystemHooksUpdatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksUpdatePayload())
                .signingToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("signingToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.signingToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
