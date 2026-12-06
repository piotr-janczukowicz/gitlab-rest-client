package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPagesDomainsUpdatePayloadTest {

    @Test
    void toString_shouldMaskTheValue_whenKeyIsACredential() {
        final GitLabProjectPagesDomainsUpdatePayload value = GitLabProjectPagesDomainsUpdatePayloadBuilder.builder(
                        PagesDomainsCatalogFixtures.projectPagesDomainsUpdatePayload())
                .key("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("key=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.key()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
