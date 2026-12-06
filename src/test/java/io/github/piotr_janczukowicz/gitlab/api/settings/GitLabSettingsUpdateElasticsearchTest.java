package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateElasticsearchTest {

    @Test
    void constructor_shouldCopyElasticsearchNamespaceIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabSettingsUpdateElasticsearch value = GitLabSettingsUpdateElasticsearchBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateElasticsearch())
                .elasticsearchNamespaceIds(source)
                .build();

        source.clear();

        assertThat(value.elasticsearchNamespaceIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyElasticsearchProjectIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabSettingsUpdateElasticsearch value = GitLabSettingsUpdateElasticsearchBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateElasticsearch())
                .elasticsearchProjectIds(source)
                .build();

        source.clear();

        assertThat(value.elasticsearchProjectIds()).isEqualTo(List.of(1L));
    }

    @Test
    void toString_shouldMaskTheValue_whenElasticsearchAwsSecretAccessKeyIsACredential() {
        final GitLabSettingsUpdateElasticsearch value = GitLabSettingsUpdateElasticsearchBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateElasticsearch())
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
        final GitLabSettingsUpdateElasticsearch value = GitLabSettingsUpdateElasticsearchBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateElasticsearch())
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
