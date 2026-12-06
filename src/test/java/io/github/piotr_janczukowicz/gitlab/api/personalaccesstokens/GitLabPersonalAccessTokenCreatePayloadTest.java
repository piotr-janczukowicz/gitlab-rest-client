package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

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
class GitLabPersonalAccessTokenCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabPersonalAccessTokenCreatePayloadBuilder builder =
                GitLabPersonalAccessTokenCreatePayloadBuilder.builder(
                                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabPersonalAccessTokenCreateGranularScope> source =
                new ArrayList<>(List.of(PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope()));
        final GitLabPersonalAccessTokenCreatePayload value = GitLabPersonalAccessTokenCreatePayloadBuilder.builder(
                        PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload())
                .scopes(null)
                .granularScopes(source)
                .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope()));
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabPersonalAccessTokenCreateScope> source =
                new ArrayList<>(List.of(GitLabPersonalAccessTokenCreateScope.K8S_PROXY));
        final GitLabPersonalAccessTokenCreatePayload value = GitLabPersonalAccessTokenCreatePayloadBuilder.builder(
                        PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload())
                .granularScopes(null)
                .scopes(source)
                .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of(GitLabPersonalAccessTokenCreateScope.K8S_PROXY));
    }

    private static GitLabPersonalAccessTokenCreatePayloadBuilder valid() {
        return GitLabPersonalAccessTokenCreatePayloadBuilder.builder(
                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().granularScopes(null).scopes(null),
                        "exactly one of granularScopes or scopes is required"),
                Arguments.of(
                        "granular scopes and scopes are given",
                        valid().granularScopes(List.of(
                                        PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope()))
                                .scopes(List.of(GitLabPersonalAccessTokenCreateScope.K8S_PROXY)),
                        "exactly one of granularScopes or scopes is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabPersonalAccessTokenCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only granular scopes is given",
                        valid().granularScopes(List.of(
                                        PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope()))
                                .scopes(null)),
                Arguments.of(
                        "only scopes is given",
                        valid().granularScopes(null).scopes(List.of(GitLabPersonalAccessTokenCreateScope.K8S_PROXY))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabPersonalAccessTokenCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
