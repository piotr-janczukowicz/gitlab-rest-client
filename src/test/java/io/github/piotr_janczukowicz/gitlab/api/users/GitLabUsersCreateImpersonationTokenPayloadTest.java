package io.github.piotr_janczukowicz.gitlab.api.users;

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
class GitLabUsersCreateImpersonationTokenPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabUsersCreateImpersonationTokenPayloadBuilder builder =
                GitLabUsersCreateImpersonationTokenPayloadBuilder.builder(
                                UsersCatalogFixtures.usersCreateImpersonationTokenPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabUsersCreateImpersonationTokenPayload value =
                GitLabUsersCreateImpersonationTokenPayloadBuilder.builder(
                                UsersCatalogFixtures.usersCreateImpersonationTokenPayload())
                        .granularScopes(null)
                        .scopes(source)
                        .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabUsersCreateImpersonationTokenGranularScope> source =
                new ArrayList<>(List.of(UsersCatalogFixtures.usersCreateImpersonationTokenGranularScope()));
        final GitLabUsersCreateImpersonationTokenPayload value =
                GitLabUsersCreateImpersonationTokenPayloadBuilder.builder(
                                UsersCatalogFixtures.usersCreateImpersonationTokenPayload())
                        .scopes(null)
                        .granularScopes(source)
                        .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(UsersCatalogFixtures.usersCreateImpersonationTokenGranularScope()));
    }

    private static GitLabUsersCreateImpersonationTokenPayloadBuilder valid() {
        return GitLabUsersCreateImpersonationTokenPayloadBuilder.builder(
                UsersCatalogFixtures.usersCreateImpersonationTokenPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().scopes(null).granularScopes(null),
                        "exactly one of scopes or granularScopes is required"),
                Arguments.of(
                        "scopes and granular scopes are given",
                        valid().scopes(List.of("item-0"))
                                .granularScopes(
                                        List.of(UsersCatalogFixtures.usersCreateImpersonationTokenGranularScope())),
                        "exactly one of scopes or granularScopes is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabUsersCreateImpersonationTokenPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only scopes is given",
                        valid().scopes(List.of("item-0")).granularScopes(null)),
                Arguments.of(
                        "only granular scopes is given",
                        valid().scopes(null)
                                .granularScopes(
                                        List.of(UsersCatalogFixtures.usersCreateImpersonationTokenGranularScope()))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabUsersCreateImpersonationTokenPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
