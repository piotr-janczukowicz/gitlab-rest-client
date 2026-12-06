package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabDoraMetricBuilder {

    private LocalDate date;
    private Double value;

    private GitLabDoraMetricBuilder() {}

    public static GitLabDoraMetricBuilder builder() {
        return new GitLabDoraMetricBuilder();
    }

    public static GitLabDoraMetricBuilder builder(final GitLabDoraMetric from) {
        return new GitLabDoraMetricBuilder()
                .date(from.date())
                .value(from.value());
    }

    public GitLabDoraMetricBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitLabDoraMetricBuilder value(final Double value) {
        this.value = value;
        return this;
    }

    public GitLabDoraMetric build() {
        return new GitLabDoraMetric(date, value);
    }
}
