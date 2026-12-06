package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSidekiqConcurrencyLimit(
        @Nullable String workerClass,
        @Nullable Integer classLimit,
        @Nullable Integer effectiveLimit,
        @Nullable Integer adaptiveLimit,
        @Nullable Boolean defaultLimitRequiresShardContext,
        @Nullable Boolean middlewareEnabled,
        @Nullable Boolean disabledForWorker,
        @Nullable Integer overrideLimit,
        @Nullable Integer overrideTtl,
        @Nullable Integer runningJobs,
        @Nullable Integer deferredJobs) {}
