package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder =
                GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(
                                ServiceAccountsCatalogFixtures.groupServiceAccountsCreatePersonalAccessTokenPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenScopesIsNull() {
        final GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder =
                GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(
                                ServiceAccountsCatalogFixtures.groupServiceAccountsCreatePersonalAccessTokenPayload())
                        .scopes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scopes");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabGroupServiceAccountsCreatePersonalAccessTokenScope> source =
                new ArrayList<>(List.of(GitLabGroupServiceAccountsCreatePersonalAccessTokenScope.API));
        final GitLabGroupServiceAccountsCreatePersonalAccessTokenPayload value =
                GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(
                                ServiceAccountsCatalogFixtures.groupServiceAccountsCreatePersonalAccessTokenPayload())
                        .scopes(source)
                        .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of(GitLabGroupServiceAccountsCreatePersonalAccessTokenScope.API));
    }
}
