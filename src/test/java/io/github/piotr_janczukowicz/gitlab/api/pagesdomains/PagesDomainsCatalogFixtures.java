package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import java.time.Instant;

public final class PagesDomainsCatalogFixtures {

    private PagesDomainsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabInstancePagesDomainsListFilter instancePagesDomainsListFilter() {
        return GitLabInstancePagesDomainsListFilterBuilder.builder()
                .domain("domain")
                .build();
    }

    public static GitLabPagesDomain pagesDomain() {
        return GitLabPagesDomainBuilder.builder()
                .domain("domain")
                .url("url")
                .verified(true)
                .verificationCode("verification_code")
                .enabledUntil(Instant.parse("2026-01-01T00:00:00Z"))
                .autoSslEnabled(true)
                .certificate(pagesDomainCertificate())
                .build();
    }

    public static GitLabPagesDomainBasic pagesDomainBasic() {
        return GitLabPagesDomainBasicBuilder.builder()
                .domain("domain")
                .url("url")
                .projectId(3_000_000_000L)
                .verified(true)
                .verificationCode("verification_code")
                .enabledUntil(Instant.parse("2026-01-01T00:00:00Z"))
                .autoSslEnabled(true)
                .certificateExpiration(pagesDomainCertificateExpiration())
                .build();
    }

    public static GitLabPagesDomainCertificate pagesDomainCertificate() {
        return GitLabPagesDomainCertificateBuilder.builder()
                .subject("subject")
                .expired(true)
                .certificate("certificate")
                .certificateText("certificate_text")
                .build();
    }

    public static GitLabPagesDomainCertificateExpiration pagesDomainCertificateExpiration() {
        return GitLabPagesDomainCertificateExpirationBuilder.builder()
                .expired(true)
                .expiration(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectPagesDomainsCreatePayload projectPagesDomainsCreatePayload() {
        return GitLabProjectPagesDomainsCreatePayloadBuilder.builder()
                .domain("domain")
                .certificate("text")
                .key("text")
                .autoSslEnabled(true)
                .userProvidedCertificate("user_provided_certificate")
                .userProvidedKey("user_provided_key")
                .build();
    }

    public static GitLabProjectPagesDomainsUpdatePayload projectPagesDomainsUpdatePayload() {
        return GitLabProjectPagesDomainsUpdatePayloadBuilder.builder()
                .certificate("text")
                .key("text")
                .autoSslEnabled(true)
                .build();
    }
}
