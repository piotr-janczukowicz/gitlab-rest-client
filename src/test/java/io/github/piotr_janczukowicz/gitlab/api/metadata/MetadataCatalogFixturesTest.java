package io.github.piotr_janczukowicz.gitlab.api.metadata;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MetadataCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMetadataIsCopied() {
        final GitLabMetadata fixture = MetadataCatalogFixtures.metadata();

        assertThat(GitLabMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMetadataKasIsCopied() {
        final GitLabMetadataKas fixture = MetadataCatalogFixtures.metadataKas();

        assertThat(GitLabMetadataKasBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
