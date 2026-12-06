package io.github.piotr_janczukowicz.gitlab.api.markdownuploads;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MarkdownUploadsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectUploadIsCopied() {
        final GitLabProjectUpload fixture = MarkdownUploadsCatalogFixtures.projectUpload();

        assertThat(GitLabProjectUploadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
