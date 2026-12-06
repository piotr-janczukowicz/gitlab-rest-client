package io.github.piotr_janczukowicz.gitlab.api.alertmanagementalerts;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AlertManagementAlertsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMetricImageIsCopied() {
        final GitLabMetricImage fixture = AlertManagementAlertsCatalogFixtures.metricImage();

        assertThat(GitLabMetricImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
