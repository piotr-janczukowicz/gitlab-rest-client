package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingBuilder {

    private GitLabApplicationSettingAllow allow;
    private GitLabApplicationSettingCi ci;
    private GitLabApplicationSettingContainer container;
    private GitLabApplicationSettingDefault defaultValue;
    private GitLabApplicationSettingExternal external;
    private GitLabApplicationSettingLock lock;
    private GitLabApplicationSettingMax max;
    private GitLabApplicationSettingProject project;
    private GitLabApplicationSettingThrottle throttle;
    private GitLabApplicationSettingUser user;
    private GitLabApplicationSettingGroup group;
    private GitLabApplicationSettingMerge merge;
    private GitLabApplicationSettingUsers users;
    private GitLabApplicationSettingRunner runner;
    private GitLabApplicationSettingPipeline pipeline;
    private GitLabApplicationSettingGlobal global;
    private GitLabApplicationSettingDuo duo;
    private GitLabApplicationSettingElasticsearch elasticsearch;
    private GitLabApplicationSettingZoekt zoekt;
    private GitLabApplicationSettingOther other;
    private GitLabApplicationSettingOtherMore otherMore;
    private GitLabApplicationSettingOtherFurther otherFurther;
    private GitLabApplicationSettingOtherAdditional otherAdditional;

    private GitLabApplicationSettingBuilder() {}

    public static GitLabApplicationSettingBuilder builder() {
        return new GitLabApplicationSettingBuilder();
    }

    public static GitLabApplicationSettingBuilder builder(final GitLabApplicationSetting from) {
        return new GitLabApplicationSettingBuilder()
                .allow(from.allow())
                .ci(from.ci())
                .container(from.container())
                .defaultValue(from.defaultValue())
                .external(from.external())
                .lock(from.lock())
                .max(from.max())
                .project(from.project())
                .throttle(from.throttle())
                .user(from.user())
                .group(from.group())
                .merge(from.merge())
                .users(from.users())
                .runner(from.runner())
                .pipeline(from.pipeline())
                .global(from.global())
                .duo(from.duo())
                .elasticsearch(from.elasticsearch())
                .zoekt(from.zoekt())
                .other(from.other())
                .otherMore(from.otherMore())
                .otherFurther(from.otherFurther())
                .otherAdditional(from.otherAdditional());
    }

    public GitLabApplicationSettingBuilder allow(final GitLabApplicationSettingAllow allow) {
        this.allow = allow;
        return this;
    }

    public GitLabApplicationSettingBuilder ci(final GitLabApplicationSettingCi ci) {
        this.ci = ci;
        return this;
    }

    public GitLabApplicationSettingBuilder container(final GitLabApplicationSettingContainer container) {
        this.container = container;
        return this;
    }

    public GitLabApplicationSettingBuilder defaultValue(final GitLabApplicationSettingDefault defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitLabApplicationSettingBuilder external(final GitLabApplicationSettingExternal external) {
        this.external = external;
        return this;
    }

    public GitLabApplicationSettingBuilder lock(final GitLabApplicationSettingLock lock) {
        this.lock = lock;
        return this;
    }

    public GitLabApplicationSettingBuilder max(final GitLabApplicationSettingMax max) {
        this.max = max;
        return this;
    }

    public GitLabApplicationSettingBuilder project(final GitLabApplicationSettingProject project) {
        this.project = project;
        return this;
    }

    public GitLabApplicationSettingBuilder throttle(final GitLabApplicationSettingThrottle throttle) {
        this.throttle = throttle;
        return this;
    }

    public GitLabApplicationSettingBuilder user(final GitLabApplicationSettingUser user) {
        this.user = user;
        return this;
    }

    public GitLabApplicationSettingBuilder group(final GitLabApplicationSettingGroup group) {
        this.group = group;
        return this;
    }

    public GitLabApplicationSettingBuilder merge(final GitLabApplicationSettingMerge merge) {
        this.merge = merge;
        return this;
    }

    public GitLabApplicationSettingBuilder users(final GitLabApplicationSettingUsers users) {
        this.users = users;
        return this;
    }

    public GitLabApplicationSettingBuilder runner(final GitLabApplicationSettingRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitLabApplicationSettingBuilder pipeline(final GitLabApplicationSettingPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabApplicationSettingBuilder global(final GitLabApplicationSettingGlobal global) {
        this.global = global;
        return this;
    }

    public GitLabApplicationSettingBuilder duo(final GitLabApplicationSettingDuo duo) {
        this.duo = duo;
        return this;
    }

    public GitLabApplicationSettingBuilder elasticsearch(final GitLabApplicationSettingElasticsearch elasticsearch) {
        this.elasticsearch = elasticsearch;
        return this;
    }

    public GitLabApplicationSettingBuilder zoekt(final GitLabApplicationSettingZoekt zoekt) {
        this.zoekt = zoekt;
        return this;
    }

    public GitLabApplicationSettingBuilder other(final GitLabApplicationSettingOther other) {
        this.other = other;
        return this;
    }

    public GitLabApplicationSettingBuilder otherMore(final GitLabApplicationSettingOtherMore otherMore) {
        this.otherMore = otherMore;
        return this;
    }

    public GitLabApplicationSettingBuilder otherFurther(final GitLabApplicationSettingOtherFurther otherFurther) {
        this.otherFurther = otherFurther;
        return this;
    }

    public GitLabApplicationSettingBuilder otherAdditional(final GitLabApplicationSettingOtherAdditional otherAdditional) {
        this.otherAdditional = otherAdditional;
        return this;
    }

    public GitLabApplicationSetting build() {
        return new GitLabApplicationSetting(allow, ci, container, defaultValue, external, lock, max, project, throttle, user, group, merge, users, runner, pipeline, global, duo, elasticsearch, zoekt, other, otherMore, otherFurther, otherAdditional);
    }
}
