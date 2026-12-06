package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPagesDomainsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDomainIsNull() {
        final GitLabProjectPagesDomainsCreatePayloadBuilder builder =
                GitLabProjectPagesDomainsCreatePayloadBuilder.builder(
                                PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload())
                        .domain(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("domain");
    }

    @Test
    void toString_shouldMaskTheValue_whenKeyIsACredential() {
        final GitLabProjectPagesDomainsCreatePayload value = GitLabProjectPagesDomainsCreatePayloadBuilder.builder(
                        PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload())
                .key("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("key=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.key()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenUserProvidedKeyIsACredential() {
        final GitLabProjectPagesDomainsCreatePayload value = GitLabProjectPagesDomainsCreatePayloadBuilder.builder(
                        PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload())
                .userProvidedKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("userProvidedKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.userProvidedKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
