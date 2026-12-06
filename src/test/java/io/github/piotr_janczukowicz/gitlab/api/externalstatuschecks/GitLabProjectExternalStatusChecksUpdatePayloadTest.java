package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectExternalStatusChecksUpdatePayloadTest {

    @Test
    void constructor_shouldCopyProtectedBranchIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectExternalStatusChecksUpdatePayload value =
                GitLabProjectExternalStatusChecksUpdatePayloadBuilder.builder(
                                ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksUpdatePayload())
                        .protectedBranchIds(source)
                        .build();

        source.clear();

        assertThat(value.protectedBranchIds()).isEqualTo(List.of(1L));
    }

    @Test
    void toString_shouldMaskTheValue_whenSharedSecretIsACredential() {
        final GitLabProjectExternalStatusChecksUpdatePayload value =
                GitLabProjectExternalStatusChecksUpdatePayloadBuilder.builder(
                                ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksUpdatePayload())
                        .sharedSecret("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("sharedSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.sharedSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
