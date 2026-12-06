package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdatePayloadBuilder {

    private GitLabSettingsUpdateDefault defaultValue;
    private GitLabSettingsUpdateMax max;
    private GitLabSettingsUpdateMerge merge;
    private GitLabSettingsUpdateProject project;
    private GitLabSettingsUpdateAllow allow;
    private GitLabSettingsUpdateUser user;
    private GitLabSettingsUpdateUsers users;
    private GitLabSettingsUpdateRunner runner;
    private GitLabSettingsUpdateGroup group;
    private GitLabSettingsUpdatePipeline pipeline;
    private GitLabSettingsUpdateCi ci;
    private GitLabSettingsUpdateExternal external;
    private GitLabSettingsUpdateLock lock;
    private GitLabSettingsUpdateThrottle throttle;
    private GitLabSettingsUpdateElasticsearch elasticsearch;
    private GitLabSettingsUpdateDuo duo;
    private GitLabSettingsUpdateGlobal global;
    private GitLabSettingsUpdateZoekt zoekt;
    private GitLabSettingsUpdateOther other;
    private GitLabSettingsUpdateOtherMore otherMore;
    private GitLabSettingsUpdateOtherFurther otherFurther;
    private GitLabSettingsUpdateOtherAdditional otherAdditional;

    private GitLabSettingsUpdatePayloadBuilder() {}

    public static GitLabSettingsUpdatePayloadBuilder builder() {
        return new GitLabSettingsUpdatePayloadBuilder();
    }

    public static GitLabSettingsUpdatePayloadBuilder builder(final GitLabSettingsUpdatePayload from) {
        return new GitLabSettingsUpdatePayloadBuilder()
                .defaultValue(from.defaultValue())
                .max(from.max())
                .merge(from.merge())
                .project(from.project())
                .allow(from.allow())
                .user(from.user())
                .users(from.users())
                .runner(from.runner())
                .group(from.group())
                .pipeline(from.pipeline())
                .ci(from.ci())
                .external(from.external())
                .lock(from.lock())
                .throttle(from.throttle())
                .elasticsearch(from.elasticsearch())
                .duo(from.duo())
                .global(from.global())
                .zoekt(from.zoekt())
                .other(from.other())
                .otherMore(from.otherMore())
                .otherFurther(from.otherFurther())
                .otherAdditional(from.otherAdditional());
    }

    public GitLabSettingsUpdatePayloadBuilder defaultValue(final GitLabSettingsUpdateDefault defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder max(final GitLabSettingsUpdateMax max) {
        this.max = max;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder merge(final GitLabSettingsUpdateMerge merge) {
        this.merge = merge;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder project(final GitLabSettingsUpdateProject project) {
        this.project = project;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder allow(final GitLabSettingsUpdateAllow allow) {
        this.allow = allow;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder user(final GitLabSettingsUpdateUser user) {
        this.user = user;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder users(final GitLabSettingsUpdateUsers users) {
        this.users = users;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder runner(final GitLabSettingsUpdateRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder group(final GitLabSettingsUpdateGroup group) {
        this.group = group;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder pipeline(final GitLabSettingsUpdatePipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder ci(final GitLabSettingsUpdateCi ci) {
        this.ci = ci;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder external(final GitLabSettingsUpdateExternal external) {
        this.external = external;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder lock(final GitLabSettingsUpdateLock lock) {
        this.lock = lock;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder throttle(final GitLabSettingsUpdateThrottle throttle) {
        this.throttle = throttle;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder elasticsearch(final GitLabSettingsUpdateElasticsearch elasticsearch) {
        this.elasticsearch = elasticsearch;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder duo(final GitLabSettingsUpdateDuo duo) {
        this.duo = duo;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder global(final GitLabSettingsUpdateGlobal global) {
        this.global = global;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder zoekt(final GitLabSettingsUpdateZoekt zoekt) {
        this.zoekt = zoekt;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder other(final GitLabSettingsUpdateOther other) {
        this.other = other;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder otherMore(final GitLabSettingsUpdateOtherMore otherMore) {
        this.otherMore = otherMore;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder otherFurther(final GitLabSettingsUpdateOtherFurther otherFurther) {
        this.otherFurther = otherFurther;
        return this;
    }

    public GitLabSettingsUpdatePayloadBuilder otherAdditional(final GitLabSettingsUpdateOtherAdditional otherAdditional) {
        this.otherAdditional = otherAdditional;
        return this;
    }

    public GitLabSettingsUpdatePayload build() {
        return new GitLabSettingsUpdatePayload(defaultValue, max, merge, project, allow, user, users, runner, group, pipeline, ci, external, lock, throttle, elasticsearch, duo, global, zoekt, other, otherMore, otherFurther, otherAdditional);
    }
}
