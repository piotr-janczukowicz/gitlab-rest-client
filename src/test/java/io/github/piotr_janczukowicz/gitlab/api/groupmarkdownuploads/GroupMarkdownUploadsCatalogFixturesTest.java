package io.github.piotr_janczukowicz.gitlab.api.groupmarkdownuploads;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupMarkdownUploadsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupUploadIsCopied() {
        final GitLabGroupUpload fixture = GroupMarkdownUploadsCatalogFixtures.groupUpload();

        assertThat(GitLabGroupUploadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
