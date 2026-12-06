package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingElasticsearchTest {

    @Test
    void toString_shouldMaskTheValue_whenElasticsearchAwsSecretAccessKeyIsACredential() {
        final GitLabApplicationSettingElasticsearch value = GitLabApplicationSettingElasticsearchBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingElasticsearch())
                .elasticsearchAwsSecretAccessKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("elasticsearchAwsSecretAccessKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.elasticsearchAwsSecretAccessKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenElasticsearchPasswordIsACredential() {
        final GitLabApplicationSettingElasticsearch value = GitLabApplicationSettingElasticsearchBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingElasticsearch())
                .elasticsearchPassword("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("elasticsearchPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.elasticsearchPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
