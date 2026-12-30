package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceGroupCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiJobBasicIsCopied() {
        final GitLabCiJobBasic fixture = ResourceGroupCatalogFixtures.ciJobBasic();

        assertThat(GitLabCiJobBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobBasicProjectIsCopied() {
        final GitLabCiJobBasicProject fixture = ResourceGroupCatalogFixtures.ciJobBasicProject();

        assertThat(GitLabCiJobBasicProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiResourceGroupIsCopied() {
        final GitLabCiResourceGroup fixture = ResourceGroupCatalogFixtures.ciResourceGroup();

        assertThat(GitLabCiResourceGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectResourceGroupUpdatePayloadIsCopied() {
        final GitLabProjectResourceGroupUpdatePayload fixture =
                ResourceGroupCatalogFixtures.projectResourceGroupUpdatePayload();

        assertThat(GitLabProjectResourceGroupUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
