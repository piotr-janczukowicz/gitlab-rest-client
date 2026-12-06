package io.github.piotr_janczukowicz.gitlab.api.alertmanagementalerts;

import java.time.Instant;

public final class AlertManagementAlertsCatalogFixtures {

    private AlertManagementAlertsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabMetricImage metricImage() {
        return GitLabMetricImageBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .filename("file.png")
                .filePath("/uploads/-/system/alert_metric_image/file/23/file.png")
                .url("https://example.com/metric")
                .urlText("An example metric")
                .build();
    }
}
