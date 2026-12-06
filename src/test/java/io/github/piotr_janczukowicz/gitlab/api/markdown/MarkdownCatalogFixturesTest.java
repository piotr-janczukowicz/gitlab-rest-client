package io.github.piotr_janczukowicz.gitlab.api.markdown;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MarkdownCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMarkdownIsCopied() {
        final GitLabMarkdown fixture = MarkdownCatalogFixtures.markdown();

        assertThat(GitLabMarkdownBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkdownCreatePayloadIsCopied() {
        final GitLabMarkdownCreatePayload fixture = MarkdownCatalogFixtures.markdownCreatePayload();

        assertThat(GitLabMarkdownCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
