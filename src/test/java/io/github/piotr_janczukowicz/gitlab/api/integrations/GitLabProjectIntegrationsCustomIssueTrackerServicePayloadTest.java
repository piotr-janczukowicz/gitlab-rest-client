package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectIntegrationsCustomIssueTrackerServicePayloadTest {

    private static GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectUrl", valid().projectUrl(null)),
                Arguments.of("issuesUrl", valid().issuesUrl(null)),
                Arguments.of("newIssueUrl", valid().newIssueUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
