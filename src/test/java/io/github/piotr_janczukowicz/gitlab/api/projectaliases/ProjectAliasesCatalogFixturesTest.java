package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectAliasesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectAliasIsCopied() {
        final GitLabProjectAlias fixture = ProjectAliasesCatalogFixtures.projectAlias();

        assertThat(GitLabProjectAliasBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAliasesCreatePayloadIsCopied() {
        final GitLabProjectAliasesCreatePayload fixture = ProjectAliasesCatalogFixtures.projectAliasesCreatePayload();

        assertThat(GitLabProjectAliasesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
