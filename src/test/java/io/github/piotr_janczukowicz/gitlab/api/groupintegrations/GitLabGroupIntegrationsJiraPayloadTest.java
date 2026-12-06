package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsJiraPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabGroupIntegrationsJiraPayloadBuilder builder = GitLabGroupIntegrationsJiraPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenPasswordIsNull() {
        final GitLabGroupIntegrationsJiraPayloadBuilder builder = GitLabGroupIntegrationsJiraPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload())
                .password(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("password");
    }

    @Test
    void constructor_shouldCopyProjectKeys_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupIntegrationsJiraPayload value = GitLabGroupIntegrationsJiraPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload())
                .projectKeys(source)
                .build();

        source.clear();

        assertThat(value.projectKeys()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabGroupIntegrationsJiraPayload value = GitLabGroupIntegrationsJiraPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload())
                .password("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
