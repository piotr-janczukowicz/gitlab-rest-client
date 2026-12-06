package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSidekiqConcurrencyLimitBuilder {

    private String workerClass;
    private Integer classLimit;
    private Integer effectiveLimit;
    private Integer adaptiveLimit;
    private Boolean defaultLimitRequiresShardContext;
    private Boolean middlewareEnabled;
    private Boolean disabledForWorker;
    private Integer overrideLimit;
    private Integer overrideTtl;
    private Integer runningJobs;
    private Integer deferredJobs;

    private GitLabSidekiqConcurrencyLimitBuilder() {}

    public static GitLabSidekiqConcurrencyLimitBuilder builder() {
        return new GitLabSidekiqConcurrencyLimitBuilder();
    }

    public static GitLabSidekiqConcurrencyLimitBuilder builder(final GitLabSidekiqConcurrencyLimit from) {
        return new GitLabSidekiqConcurrencyLimitBuilder()
                .workerClass(from.workerClass())
                .classLimit(from.classLimit())
                .effectiveLimit(from.effectiveLimit())
                .adaptiveLimit(from.adaptiveLimit())
                .defaultLimitRequiresShardContext(from.defaultLimitRequiresShardContext())
                .middlewareEnabled(from.middlewareEnabled())
                .disabledForWorker(from.disabledForWorker())
                .overrideLimit(from.overrideLimit())
                .overrideTtl(from.overrideTtl())
                .runningJobs(from.runningJobs())
                .deferredJobs(from.deferredJobs());
    }

    public GitLabSidekiqConcurrencyLimitBuilder workerClass(final String workerClass) {
        this.workerClass = workerClass;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder classLimit(final Integer classLimit) {
        this.classLimit = classLimit;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder effectiveLimit(final Integer effectiveLimit) {
        this.effectiveLimit = effectiveLimit;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder adaptiveLimit(final Integer adaptiveLimit) {
        this.adaptiveLimit = adaptiveLimit;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder defaultLimitRequiresShardContext(final Boolean defaultLimitRequiresShardContext) {
        this.defaultLimitRequiresShardContext = defaultLimitRequiresShardContext;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder middlewareEnabled(final Boolean middlewareEnabled) {
        this.middlewareEnabled = middlewareEnabled;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder disabledForWorker(final Boolean disabledForWorker) {
        this.disabledForWorker = disabledForWorker;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder overrideLimit(final Integer overrideLimit) {
        this.overrideLimit = overrideLimit;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder overrideTtl(final Integer overrideTtl) {
        this.overrideTtl = overrideTtl;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder runningJobs(final Integer runningJobs) {
        this.runningJobs = runningJobs;
        return this;
    }

    public GitLabSidekiqConcurrencyLimitBuilder deferredJobs(final Integer deferredJobs) {
        this.deferredJobs = deferredJobs;
        return this;
    }

    public GitLabSidekiqConcurrencyLimit build() {
        return new GitLabSidekiqConcurrencyLimit(workerClass, classLimit, effectiveLimit, adaptiveLimit, defaultLimitRequiresShardContext, middlewareEnabled, disabledForWorker, overrideLimit, overrideTtl, runningJobs, deferredJobs);
    }
}
