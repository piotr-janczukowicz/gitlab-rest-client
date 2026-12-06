package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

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
class GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadTest {

    private static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder valid() {
        return GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder.builder(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("diffSha", valid().diffSha(null)),
                Arguments.of("areas", valid().areas(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenDiffShaIsTooShort() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload())
                        .diffSha("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenDiffShaDoesNotMatchThePattern() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload())
                        .diffSha("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("diffSha");
    }

    @Test
    void constructor_shouldCopyAreas_whenSourceChanges() {
        final List<GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea> source = new ArrayList<>(List.of(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea()));
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload value =
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload())
                        .areas(source)
                        .build();

        source.clear();

        assertThat(value.areas())
                .isEqualTo(List.of(
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea()));
    }
}
