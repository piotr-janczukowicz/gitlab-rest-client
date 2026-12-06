package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitContextEntityTest {

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabOrbitContextEntity value = GitLabOrbitContextEntityBuilder.builder(
                        OrbitCatalogFixtures.orbitContextEntity())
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
    void toString_shouldMaskTheValue_whenResolvedTokenIsACredential() {
        final GitLabOrbitContextEntity value = GitLabOrbitContextEntityBuilder.builder(
                        OrbitCatalogFixtures.orbitContextEntity())
                .resolvedToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("resolvedToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.resolvedToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
