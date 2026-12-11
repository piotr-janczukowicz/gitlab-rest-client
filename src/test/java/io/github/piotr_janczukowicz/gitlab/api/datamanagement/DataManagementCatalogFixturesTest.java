package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DataManagementCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAdminModelIsCopied() {
        final GitLabAdminModel fixture = DataManagementCatalogFixtures.adminModel();

        assertThat(GitLabAdminModelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdminModelChecksumInformationIsCopied() {
        final GitLabAdminModelChecksumInformation fixture =
                DataManagementCatalogFixtures.adminModelChecksumInformation();

        assertThat(GitLabAdminModelChecksumInformationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdminModelLinkIsCopied() {
        final GitLabAdminModelLink fixture = DataManagementCatalogFixtures.adminModelLink();

        assertThat(GitLabAdminModelLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDataManagementChecksumPayloadIsCopied() {
        final GitLabDataManagementChecksumPayload fixture =
                DataManagementCatalogFixtures.dataManagementChecksumPayload();

        assertThat(GitLabDataManagementChecksumPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDataManagementListFilterIsCopied() {
        final GitLabDataManagementListFilter fixture = DataManagementCatalogFixtures.dataManagementListFilter();

        assertThat(GitLabDataManagementListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
