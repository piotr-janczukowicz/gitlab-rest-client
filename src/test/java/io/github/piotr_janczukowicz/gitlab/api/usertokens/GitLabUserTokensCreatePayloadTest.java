package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabUserTokensCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabUserTokensCreatePayloadBuilder builder = GitLabUserTokensCreatePayloadBuilder.builder(
                        UserTokensCatalogFixtures.userTokensCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabUserTokensCreateScope> source = new ArrayList<>(List.of(GitLabUserTokensCreateScope.API));
        final GitLabUserTokensCreatePayload value = GitLabUserTokensCreatePayloadBuilder.builder(
                        UserTokensCatalogFixtures.userTokensCreatePayload())
                .granularScopes(null)
                .scopes(source)
                .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of(GitLabUserTokensCreateScope.API));
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabUserTokensCreateGranularScope> source =
                new ArrayList<>(List.of(UserTokensCatalogFixtures.userTokensCreateGranularScope()));
        final GitLabUserTokensCreatePayload value = GitLabUserTokensCreatePayloadBuilder.builder(
                        UserTokensCatalogFixtures.userTokensCreatePayload())
                .scopes(null)
                .granularScopes(source)
                .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(UserTokensCatalogFixtures.userTokensCreateGranularScope()));
    }

    private static GitLabUserTokensCreatePayloadBuilder valid() {
        return GitLabUserTokensCreatePayloadBuilder.builder(UserTokensCatalogFixtures.userTokensCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().scopes(null).granularScopes(null),
                        "exactly one of scopes or granularScopes is required"),
                Arguments.of(
                        "scopes and granular scopes are given",
                        valid().scopes(List.of(GitLabUserTokensCreateScope.API))
                                .granularScopes(List.of(UserTokensCatalogFixtures.userTokensCreateGranularScope())),
                        "exactly one of scopes or granularScopes is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabUserTokensCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only scopes is given",
                        valid().scopes(List.of(GitLabUserTokensCreateScope.API)).granularScopes(null)),
                Arguments.of(
                        "only granular scopes is given",
                        valid().scopes(null)
                                .granularScopes(List.of(UserTokensCatalogFixtures.userTokensCreateGranularScope()))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabUserTokensCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
