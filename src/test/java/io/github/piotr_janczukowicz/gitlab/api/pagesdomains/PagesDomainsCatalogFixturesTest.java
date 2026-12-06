package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PagesDomainsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenInstancePagesDomainsListFilterIsCopied() {
        final GitLabInstancePagesDomainsListFilter fixture =
                PagesDomainsCatalogFixtures.instancePagesDomainsListFilter();

        assertThat(GitLabInstancePagesDomainsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesDomainIsCopied() {
        final GitLabPagesDomain fixture = PagesDomainsCatalogFixtures.pagesDomain();

        assertThat(GitLabPagesDomainBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesDomainBasicIsCopied() {
        final GitLabPagesDomainBasic fixture = PagesDomainsCatalogFixtures.pagesDomainBasic();

        assertThat(GitLabPagesDomainBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesDomainCertificateIsCopied() {
        final GitLabPagesDomainCertificate fixture = PagesDomainsCatalogFixtures.pagesDomainCertificate();

        assertThat(GitLabPagesDomainCertificateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesDomainCertificateExpirationIsCopied() {
        final GitLabPagesDomainCertificateExpiration fixture =
                PagesDomainsCatalogFixtures.pagesDomainCertificateExpiration();

        assertThat(GitLabPagesDomainCertificateExpirationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPagesDomainsCreatePayloadIsCopied() {
        final GitLabProjectPagesDomainsCreatePayload fixture =
                PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload();

        assertThat(GitLabProjectPagesDomainsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPagesDomainsUpdatePayloadIsCopied() {
        final GitLabProjectPagesDomainsUpdatePayload fixture =
                PagesDomainsCatalogFixtures.projectPagesDomainsUpdatePayload();

        assertThat(GitLabProjectPagesDomainsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
