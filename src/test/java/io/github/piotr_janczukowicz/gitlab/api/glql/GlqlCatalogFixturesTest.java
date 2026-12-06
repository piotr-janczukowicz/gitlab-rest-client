package io.github.piotr_janczukowicz.gitlab.api.glql;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GlqlCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGlqlCreatePayloadIsCopied() {
        final GitLabGlqlCreatePayload fixture = GlqlCatalogFixtures.glqlCreatePayload();

        assertThat(GitLabGlqlCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlqlDataIsCopied() {
        final GitLabGlqlData fixture = GlqlCatalogFixtures.glqlData();

        assertThat(GitLabGlqlDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlqlFieldIsCopied() {
        final GitLabGlqlField fixture = GlqlCatalogFixtures.glqlField();

        assertThat(GitLabGlqlFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlqlPageInfoIsCopied() {
        final GitLabGlqlPageInfo fixture = GlqlCatalogFixtures.glqlPageInfo();

        assertThat(GitLabGlqlPageInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlqlResultIsCopied() {
        final GitLabGlqlResult fixture = GlqlCatalogFixtures.glqlResult();

        assertThat(GitLabGlqlResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
