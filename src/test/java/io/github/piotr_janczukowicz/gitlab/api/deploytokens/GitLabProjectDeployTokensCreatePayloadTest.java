package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDeployTokensCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectDeployTokensCreatePayloadBuilder builder =
                GitLabProjectDeployTokensCreatePayloadBuilder.builder(
                                DeployTokensCatalogFixtures.projectDeployTokensCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenScopesIsNull() {
        final GitLabProjectDeployTokensCreatePayloadBuilder builder =
                GitLabProjectDeployTokensCreatePayloadBuilder.builder(
                                DeployTokensCatalogFixtures.projectDeployTokensCreatePayload())
                        .scopes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scopes");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabDeployTokenScope> source = new ArrayList<>(List.of(GitLabDeployTokenScope.READ_REPOSITORY));
        final GitLabProjectDeployTokensCreatePayload value = GitLabProjectDeployTokensCreatePayloadBuilder.builder(
                        DeployTokensCatalogFixtures.projectDeployTokensCreatePayload())
                .scopes(source)
                .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of(GitLabDeployTokenScope.READ_REPOSITORY));
    }
}
