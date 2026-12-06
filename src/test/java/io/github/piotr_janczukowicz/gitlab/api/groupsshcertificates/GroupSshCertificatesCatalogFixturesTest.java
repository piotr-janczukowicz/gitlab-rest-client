package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupSshCertificatesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupSshCertificatesCreatePayloadIsCopied() {
        final GitLabGroupSshCertificatesCreatePayload fixture =
                GroupSshCertificatesCatalogFixtures.groupSshCertificatesCreatePayload();

        assertThat(GitLabGroupSshCertificatesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshCertificateIsCopied() {
        final GitLabSshCertificate fixture = GroupSshCertificatesCatalogFixtures.sshCertificate();

        assertThat(GitLabSshCertificateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
