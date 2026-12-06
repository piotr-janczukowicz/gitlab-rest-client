package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectCiCdJobTokenScopeCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupScopeLinkIsCopied() {
        final GitLabGroupScopeLink fixture = ProjectCiCdJobTokenScopeCatalogFixtures.groupScopeLink();

        assertThat(GitLabGroupScopeLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiCdJobTokenScopeCreateAllowlistPayloadIsCopied() {
        final GitLabProjectCiCdJobTokenScopeCreateAllowlistPayload fixture =
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateAllowlistPayload();

        assertThat(GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadIsCopied() {
        final GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayload fixture =
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateGroupsAllowlistPayload();

        assertThat(GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiCdJobTokenScopeUpdatePayloadIsCopied() {
        final GitLabProjectCiCdJobTokenScopeUpdatePayload fixture =
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeUpdatePayload();

        assertThat(GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobTokenScopeIsCopied() {
        final GitLabProjectJobTokenScope fixture = ProjectCiCdJobTokenScopeCatalogFixtures.projectJobTokenScope();

        assertThat(GitLabProjectJobTokenScopeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectScopeLinkIsCopied() {
        final GitLabProjectScopeLink fixture = ProjectCiCdJobTokenScopeCatalogFixtures.projectScopeLink();

        assertThat(GitLabProjectScopeLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
