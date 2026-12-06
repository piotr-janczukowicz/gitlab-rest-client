package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSystemHooksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabSystemHooksCreatePayloadBuilder builder = GitLabSystemHooksCreatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksCreatePayload())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldCopyUrlVariables_whenSourceChanges() {
        final List<GitLabSystemHooksCreateUrlVariable> source =
                new ArrayList<>(List.of(SystemHooksCatalogFixtures.systemHooksCreateUrlVariable()));
        final GitLabSystemHooksCreatePayload value = GitLabSystemHooksCreatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksCreatePayload())
                .urlVariables(source)
                .build();

        source.clear();

        assertThat(value.urlVariables()).isEqualTo(List.of(SystemHooksCatalogFixtures.systemHooksCreateUrlVariable()));
    }

    @Test
    void constructor_shouldCopyCustomHeaders_whenSourceChanges() {
        final List<GitLabSystemHooksCreateCustomHeader> source =
                new ArrayList<>(List.of(SystemHooksCatalogFixtures.systemHooksCreateCustomHeader()));
        final GitLabSystemHooksCreatePayload value = GitLabSystemHooksCreatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksCreatePayload())
                .customHeaders(source)
                .build();

        source.clear();

        assertThat(value.customHeaders())
                .isEqualTo(List.of(SystemHooksCatalogFixtures.systemHooksCreateCustomHeader()));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabSystemHooksCreatePayload value = GitLabSystemHooksCreatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksCreatePayload())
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
        final GitLabSystemHooksCreatePayload value = GitLabSystemHooksCreatePayloadBuilder.builder(
                        SystemHooksCatalogFixtures.systemHooksCreatePayload())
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
