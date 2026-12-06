package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectWikisCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikisCreateFrontMatterIsCopied() {
        final GitLabProjectWikisCreateFrontMatter fixture = ProjectWikisCatalogFixtures.projectWikisCreateFrontMatter();

        assertThat(GitLabProjectWikisCreateFrontMatterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikisCreatePayloadIsCopied() {
        final GitLabProjectWikisCreatePayload fixture = ProjectWikisCatalogFixtures.projectWikisCreatePayload();

        assertThat(GitLabProjectWikisCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikisGetFilterIsCopied() {
        final GitLabProjectWikisGetFilter fixture = ProjectWikisCatalogFixtures.projectWikisGetFilter();

        assertThat(GitLabProjectWikisGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikisListFilterIsCopied() {
        final GitLabProjectWikisListFilter fixture = ProjectWikisCatalogFixtures.projectWikisListFilter();

        assertThat(GitLabProjectWikisListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikisUpdateFrontMatterIsCopied() {
        final GitLabProjectWikisUpdateFrontMatter fixture = ProjectWikisCatalogFixtures.projectWikisUpdateFrontMatter();

        assertThat(GitLabProjectWikisUpdateFrontMatterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikisUpdatePayloadIsCopied() {
        final GitLabProjectWikisUpdatePayload fixture = ProjectWikisCatalogFixtures.projectWikisUpdatePayload();

        assertThat(GitLabProjectWikisUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
