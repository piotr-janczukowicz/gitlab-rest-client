package io.github.piotr_janczukowicz.gitlab.api.applications;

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
class GitLabApplicationsCreatePayloadTest {

    private static GitLabApplicationsCreatePayloadBuilder valid() {
        return GitLabApplicationsCreatePayloadBuilder.builder(ApplicationsCatalogFixtures.applicationsCreatePayload());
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
            final String component, final GitLabApplicationsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenScopesIsTooShort() {
        final GitLabApplicationsCreatePayloadBuilder builder = GitLabApplicationsCreatePayloadBuilder.builder(
                        ApplicationsCatalogFixtures.applicationsCreatePayload())
                .scopes("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopesHasTheMinimumLength() {
        final GitLabApplicationsCreatePayloadBuilder builder = GitLabApplicationsCreatePayloadBuilder.builder(
                        ApplicationsCatalogFixtures.applicationsCreatePayload())
                .scopes("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabApplicationsCreateGranularScope> source =
                new ArrayList<>(List.of(ApplicationsCatalogFixtures.applicationsCreateGranularScope()));
        final GitLabApplicationsCreatePayload value = GitLabApplicationsCreatePayloadBuilder.builder(
                        ApplicationsCatalogFixtures.applicationsCreatePayload())
                .granularScopes(source)
                .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(ApplicationsCatalogFixtures.applicationsCreateGranularScope()));
    }
}
