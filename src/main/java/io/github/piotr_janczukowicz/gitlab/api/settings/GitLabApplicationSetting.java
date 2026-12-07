package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSetting(
        @JsonUnwrapped GitLabApplicationSettingAllow allow,
        @JsonUnwrapped GitLabApplicationSettingCi ci,
        @JsonUnwrapped GitLabApplicationSettingContainer container,
        @JsonUnwrapped GitLabApplicationSettingDefault defaultValue,
        @JsonUnwrapped GitLabApplicationSettingExternal external,
        @JsonUnwrapped GitLabApplicationSettingLock lock,
        @JsonUnwrapped GitLabApplicationSettingMax max,
        @JsonUnwrapped GitLabApplicationSettingProject project,
        @JsonUnwrapped GitLabApplicationSettingThrottle throttle,
        @JsonUnwrapped GitLabApplicationSettingUser user,
        @JsonUnwrapped GitLabApplicationSettingGroup group,
        @JsonUnwrapped GitLabApplicationSettingMerge merge,
        @JsonUnwrapped GitLabApplicationSettingUsers users,
        @JsonUnwrapped GitLabApplicationSettingRunner runner,
        @JsonUnwrapped GitLabApplicationSettingPipeline pipeline,
        @JsonUnwrapped GitLabApplicationSettingGlobal global,
        @JsonUnwrapped GitLabApplicationSettingDuo duo,
        @JsonUnwrapped GitLabApplicationSettingElasticsearch elasticsearch,
        @JsonUnwrapped GitLabApplicationSettingZoekt zoekt,
        @JsonUnwrapped GitLabApplicationSettingOther other,
        @JsonUnwrapped GitLabApplicationSettingOtherMore otherMore,
        @JsonUnwrapped GitLabApplicationSettingOtherFurther otherFurther,
        @JsonUnwrapped GitLabApplicationSettingOtherAdditional otherAdditional) {
    public GitLabApplicationSetting {
        requireNonNull(allow, "allow");
        requireNonNull(ci, "ci");
        requireNonNull(container, "container");
        requireNonNull(defaultValue, "defaultValue");
        requireNonNull(external, "external");
        requireNonNull(lock, "lock");
        requireNonNull(max, "max");
        requireNonNull(project, "project");
        requireNonNull(throttle, "throttle");
        requireNonNull(user, "user");
        requireNonNull(group, "group");
        requireNonNull(merge, "merge");
        requireNonNull(users, "users");
        requireNonNull(runner, "runner");
        requireNonNull(pipeline, "pipeline");
        requireNonNull(global, "global");
        requireNonNull(duo, "duo");
        requireNonNull(elasticsearch, "elasticsearch");
        requireNonNull(zoekt, "zoekt");
        requireNonNull(other, "other");
        requireNonNull(otherMore, "otherMore");
        requireNonNull(otherFurther, "otherFurther");
        requireNonNull(otherAdditional, "otherAdditional");
    }
}
