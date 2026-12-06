package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

import java.time.Instant;

public final class GroupSshCertificatesCatalogFixtures {

    private GroupSshCertificatesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupSshCertificatesCreatePayload groupSshCertificatesCreatePayload() {
        return GitLabGroupSshCertificatesCreatePayloadBuilder.builder()
                .title("title")
                .key("key")
                .build();
    }

    public static GitLabSshCertificate sshCertificate() {
        return GitLabSshCertificateBuilder.builder()
                .id(3_000_000_000L)
                .title("new ssh cert")
                .key("key")
                .fingerprint("SHA256:1CrrRznEotAVn+wfXVzYlDCaVcGoTvHIup4eNWBPK2k")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
