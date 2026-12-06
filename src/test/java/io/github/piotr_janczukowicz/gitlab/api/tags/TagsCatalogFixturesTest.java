package io.github.piotr_janczukowicz.gitlab.api.tags;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TagsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectTagsCreatePayloadIsCopied() {
        final GitLabProjectTagsCreatePayload fixture = TagsCatalogFixtures.projectTagsCreatePayload();

        assertThat(GitLabProjectTagsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTagsListFilterIsCopied() {
        final GitLabProjectTagsListFilter fixture = TagsCatalogFixtures.projectTagsListFilter();

        assertThat(GitLabProjectTagsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagIsCopied() {
        final GitLabTag fixture = TagsCatalogFixtures.tag();

        assertThat(GitLabTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagReleaseIsCopied() {
        final GitLabTagRelease fixture = TagsCatalogFixtures.tagRelease();

        assertThat(GitLabTagReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagSignatureIsCopied() {
        final GitLabTagSignature fixture = TagsCatalogFixtures.tagSignature();

        assertThat(GitLabTagSignatureBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
