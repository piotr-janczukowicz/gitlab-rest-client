package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupEnterpriseUsersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupEnterpriseUsersDeleteFilterIsCopied() {
        final GitLabGroupEnterpriseUsersDeleteFilter fixture =
                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersDeleteFilter();

        assertThat(GitLabGroupEnterpriseUsersDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEnterpriseUsersListFilterIsCopied() {
        final GitLabGroupEnterpriseUsersListFilter fixture =
                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersListFilter();

        assertThat(GitLabGroupEnterpriseUsersListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEnterpriseUsersUpdatePayloadIsCopied() {
        final GitLabGroupEnterpriseUsersUpdatePayload fixture =
                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersUpdatePayload();

        assertThat(GitLabGroupEnterpriseUsersUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
