package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectAccessTokensCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectAccessTokensCreatePayloadBuilder builder =
                GitLabProjectAccessTokensCreatePayloadBuilder.builder(
                                AccessTokensCatalogFixtures.projectAccessTokensCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenScopesIsNull() {
        final GitLabProjectAccessTokensCreatePayloadBuilder builder =
                GitLabProjectAccessTokensCreatePayloadBuilder.builder(
                                AccessTokensCatalogFixtures.projectAccessTokensCreatePayload())
                        .scopes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scopes");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabAccessTokenScope> source = new ArrayList<>(List.of(GitLabAccessTokenScope.API));
        final GitLabProjectAccessTokensCreatePayload value = GitLabProjectAccessTokensCreatePayloadBuilder.builder(
                        AccessTokensCatalogFixtures.projectAccessTokensCreatePayload())
                .scopes(source)
                .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of(GitLabAccessTokenScope.API));
    }
}
