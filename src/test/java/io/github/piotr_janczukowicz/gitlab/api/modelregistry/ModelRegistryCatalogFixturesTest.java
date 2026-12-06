package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ModelRegistryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectModelRegistryAuthorizeFileByPathPayloadIsCopied() {
        final GitLabProjectModelRegistryAuthorizeFileByPathPayload fixture =
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload();

        assertThat(GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectModelRegistryAuthorizeFilePayloadIsCopied() {
        final GitLabProjectModelRegistryAuthorizeFilePayload fixture =
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload();

        assertThat(GitLabProjectModelRegistryAuthorizeFilePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectModelRegistryCallFileByPathFilterIsCopied() {
        final GitLabProjectModelRegistryCallFileByPathFilter fixture =
                ModelRegistryCatalogFixtures.projectModelRegistryCallFileByPathFilter();

        assertThat(GitLabProjectModelRegistryCallFileByPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectModelRegistryCallFileFilterIsCopied() {
        final GitLabProjectModelRegistryCallFileFilter fixture =
                ModelRegistryCatalogFixtures.projectModelRegistryCallFileFilter();

        assertThat(GitLabProjectModelRegistryCallFileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
