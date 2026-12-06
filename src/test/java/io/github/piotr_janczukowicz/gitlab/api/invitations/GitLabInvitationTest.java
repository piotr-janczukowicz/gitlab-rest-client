package io.github.piotr_janczukowicz.gitlab.api.invitations;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInvitationTest {

    @Test
    void toString_shouldMaskTheValue_whenInviteTokenIsACredential() {
        final GitLabInvitation value = GitLabInvitationBuilder.builder(InvitationsCatalogFixtures.invitation())
                .inviteToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("inviteToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.inviteToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
