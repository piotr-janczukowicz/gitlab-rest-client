package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSearchMlMlflowApiMlflowRunPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenExperimentIdsIsNull() {
        final GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload())
                        .experimentIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("experimentIds");
    }

    @Test
    void constructor_shouldCopyExperimentIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectSearchMlMlflowApiMlflowRunPayload value =
                GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload())
                        .experimentIds(source)
                        .build();

        source.clear();

        assertThat(value.experimentIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectSearchMlMlflowApiMlflowRunPayload value =
                GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload())
                        .pageToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("pageToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.pageToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
