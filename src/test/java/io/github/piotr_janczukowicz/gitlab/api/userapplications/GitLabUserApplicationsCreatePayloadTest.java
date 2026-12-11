package io.github.piotr_janczukowicz.gitlab.api.userapplications;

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
class GitLabUserApplicationsCreatePayloadTest {

    private static GitLabUserApplicationsCreatePayloadBuilder valid() {
        return GitLabUserApplicationsCreatePayloadBuilder.builder(
                UserApplicationsCatalogFixtures.userApplicationsCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("redirectUri", valid().redirectUri(null)),
                Arguments.of("scopes", valid().scopes(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabUserApplicationsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenScopesIsTooShort() {
        final GitLabUserApplicationsCreatePayloadBuilder builder = GitLabUserApplicationsCreatePayloadBuilder.builder(
                        UserApplicationsCatalogFixtures.userApplicationsCreatePayload())
                .scopes("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopesHasTheMinimumLength() {
        final GitLabUserApplicationsCreatePayloadBuilder builder = GitLabUserApplicationsCreatePayloadBuilder.builder(
                        UserApplicationsCatalogFixtures.userApplicationsCreatePayload())
                .scopes("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabUserApplicationsCreateGranularScope> source =
                new ArrayList<>(List.of(UserApplicationsCatalogFixtures.userApplicationsCreateGranularScope()));
        final GitLabUserApplicationsCreatePayload value = GitLabUserApplicationsCreatePayloadBuilder.builder(
                        UserApplicationsCatalogFixtures.userApplicationsCreatePayload())
                .granularScopes(source)
                .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(UserApplicationsCatalogFixtures.userApplicationsCreateGranularScope()));
    }
}
