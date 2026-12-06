package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWithAccessAndCatalogTest {

    @Test
    void toString_shouldMaskTheValue_whenRunnersTokenIsACredential() {
        final GitLabProjectWithAccessAndCatalog value = GitLabProjectWithAccessAndCatalogBuilder.builder(
                        ProjectsCatalogFixtures.projectWithAccessAndCatalog())
                .runnersToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("runnersToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.runnersToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
