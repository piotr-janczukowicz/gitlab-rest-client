package io.github.piotr_janczukowicz.gitlab.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.pipelines.GitLabTestReportEntity;
import io.github.piotr_janczukowicz.gitlab.api.pipelines.GitLabTestSuiteEntity;
import io.github.piotr_janczukowicz.gitlab.api.pipelines.GitLabTestSuiteSummaryEntity;
import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitLabTestReportEntityMappingTest extends BaseMappingTest {

    private static final String JSON =
            "{\"total_time\":747.59,\"test_suites\":[{\"name\":\"rspec\",\"total_time\":352.81,"
                    + "\"test_cases\":[{\"name\":\"works\",\"execution_time\":14.18}]}]}";

    @Test
    void decode_shouldKeepFractionalSeconds_whenTheTimesAreDecimals() {
        final GitLabTestReportEntity decoded = decodeText(JSON, GitLabTestReportEntity.class);

        assertThat(decoded.totalTime()).isEqualTo(747.59);
        final GitLabTestSuiteEntity suite = decoded.testSuites().getFirst();
        assertThat(suite.totalTime()).isEqualTo(352.81);
        assertThat(suite.testCases().getFirst().executionTime()).isEqualTo(14.18);
    }

    @Test
    void decode_shouldKeepFractionalSeconds_whenTheSuiteIsASummary() {
        final String json = "{\"total_time\":352.81,\"name\":\"rspec\"}";

        final GitLabTestSuiteSummaryEntity decoded = decodeText(json, GitLabTestSuiteSummaryEntity.class);

        assertThat(decoded.totalTime()).isEqualTo(352.81);
    }
}
