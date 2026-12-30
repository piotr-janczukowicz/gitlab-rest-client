package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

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
class GitLabGroupApplicationsCreatePayloadTest {

    private static GitLabGroupApplicationsCreatePayloadBuilder valid() {
        return GitLabGroupApplicationsCreatePayloadBuilder.builder(
                GroupApplicationsCatalogFixtures.groupApplicationsCreatePayload());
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
            final String component, final GitLabGroupApplicationsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenScopesIsTooShort() {
        final GitLabGroupApplicationsCreatePayloadBuilder builder = GitLabGroupApplicationsCreatePayloadBuilder.builder(
                        GroupApplicationsCatalogFixtures.groupApplicationsCreatePayload())
                .scopes("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopesHasTheMinimumLength() {
        final GitLabGroupApplicationsCreatePayloadBuilder builder = GitLabGroupApplicationsCreatePayloadBuilder.builder(
                        GroupApplicationsCatalogFixtures.groupApplicationsCreatePayload())
                .scopes("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabGroupApplicationsCreateGranularScope> source =
                new ArrayList<>(List.of(GroupApplicationsCatalogFixtures.groupApplicationsCreateGranularScope()));
        final GitLabGroupApplicationsCreatePayload value = GitLabGroupApplicationsCreatePayloadBuilder.builder(
                        GroupApplicationsCatalogFixtures.groupApplicationsCreatePayload())
                .granularScopes(source)
                .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(GroupApplicationsCatalogFixtures.groupApplicationsCreateGranularScope()));
    }
}
