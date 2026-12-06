package io.github.piotr_janczukowicz.gitlab.api.saml;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SamlCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupSamlCreatePayloadIsCopied() {
        final GitLabGroupSamlCreatePayload fixture = SamlCatalogFixtures.groupSamlCreatePayload();

        assertThat(GitLabGroupSamlCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSamlDeleteFilterIsCopied() {
        final GitLabGroupSamlDeleteFilter fixture = SamlCatalogFixtures.groupSamlDeleteFilter();

        assertThat(GitLabGroupSamlDeleteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSamlGetFilterIsCopied() {
        final GitLabGroupSamlGetFilter fixture = SamlCatalogFixtures.groupSamlGetFilter();

        assertThat(GitLabGroupSamlGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
