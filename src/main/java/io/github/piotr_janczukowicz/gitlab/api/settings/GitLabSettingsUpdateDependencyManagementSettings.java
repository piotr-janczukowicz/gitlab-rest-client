package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateDependencyManagementSettings(
        @Nullable Integer securityUpdateSchedulerMaxConcurrency,
        @Nullable Integer securityUpdateSchedulerProjectPeriodInSeconds) {}
