package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupWikisCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikisCreateFrontMatterIsCopied() {
        final GitLabGroupWikisCreateFrontMatter fixture = GroupWikisCatalogFixtures.groupWikisCreateFrontMatter();

        assertThat(GitLabGroupWikisCreateFrontMatterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikisCreatePayloadIsCopied() {
        final GitLabGroupWikisCreatePayload fixture = GroupWikisCatalogFixtures.groupWikisCreatePayload();

        assertThat(GitLabGroupWikisCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikisGetFilterIsCopied() {
        final GitLabGroupWikisGetFilter fixture = GroupWikisCatalogFixtures.groupWikisGetFilter();

        assertThat(GitLabGroupWikisGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikisListFilterIsCopied() {
        final GitLabGroupWikisListFilter fixture = GroupWikisCatalogFixtures.groupWikisListFilter();

        assertThat(GitLabGroupWikisListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikisUpdateFrontMatterIsCopied() {
        final GitLabGroupWikisUpdateFrontMatter fixture = GroupWikisCatalogFixtures.groupWikisUpdateFrontMatter();

        assertThat(GitLabGroupWikisUpdateFrontMatterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikisUpdatePayloadIsCopied() {
        final GitLabGroupWikisUpdatePayload fixture = GroupWikisCatalogFixtures.groupWikisUpdatePayload();

        assertThat(GitLabGroupWikisUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
