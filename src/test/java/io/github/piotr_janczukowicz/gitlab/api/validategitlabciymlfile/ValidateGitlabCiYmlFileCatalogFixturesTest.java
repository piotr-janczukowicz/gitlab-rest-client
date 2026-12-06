package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ValidateGitlabCiYmlFileCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiLintResultIsCopied() {
        final GitLabCiLintResult fixture = ValidateGitlabCiYmlFileCatalogFixtures.ciLintResult();

        assertThat(GitLabCiLintResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiLintResultIncludeIsCopied() {
        final GitLabCiLintResultInclude fixture = ValidateGitlabCiYmlFileCatalogFixtures.ciLintResultInclude();

        assertThat(GitLabCiLintResultIncludeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValidateGitlabCiYmlFileCreatePayloadIsCopied() {
        final GitLabProjectValidateGitlabCiYmlFileCreatePayload fixture =
                ValidateGitlabCiYmlFileCatalogFixtures.projectValidateGitlabCiYmlFileCreatePayload();

        assertThat(GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValidateGitlabCiYmlFileGetFilterIsCopied() {
        final GitLabProjectValidateGitlabCiYmlFileGetFilter fixture =
                ValidateGitlabCiYmlFileCatalogFixtures.projectValidateGitlabCiYmlFileGetFilter();

        assertThat(GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
