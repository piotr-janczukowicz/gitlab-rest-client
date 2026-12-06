package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaTest {

    private static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder valid() {
        return GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("level", valid().level(null)),
                Arguments.of("reason", valid().reason(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .name("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReasonIsTooShort() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .reason("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReasonHasTheMinimumLength() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .reason("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReasonIsTooLong() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .reason("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReasonHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea())
                        .reason("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
