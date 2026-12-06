package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestsApprovePayloadTest {

    @Test
    void toString_shouldMaskTheValue_whenApprovalPasswordIsACredential() {
        final GitLabProjectMergeRequestsApprovePayload value = GitLabProjectMergeRequestsApprovePayloadBuilder.builder(
                        MergeRequestsCatalogFixtures.projectMergeRequestsApprovePayload())
                .approvalPassword("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("approvalPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.approvalPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
