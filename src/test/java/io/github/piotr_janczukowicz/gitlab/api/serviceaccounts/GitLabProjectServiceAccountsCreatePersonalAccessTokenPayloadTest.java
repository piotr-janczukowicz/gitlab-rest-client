package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder =
                GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(
                                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenScopesIsNull() {
        final GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder =
                GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(
                                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload())
                        .scopes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scopes");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabProjectServiceAccountsCreatePersonalAccessTokenScope> source =
                new ArrayList<>(List.of(GitLabProjectServiceAccountsCreatePersonalAccessTokenScope.API));
        final GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload value =
                GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(
                                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload())
                        .scopes(source)
                        .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of(GitLabProjectServiceAccountsCreatePersonalAccessTokenScope.API));
    }
}
