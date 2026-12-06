package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdatePayload(
        @JsonUnwrapped @Nullable GitLabSettingsUpdateDefault defaultValue,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateMax max,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateMerge merge,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateProject project,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateAllow allow,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateUser user,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateUsers users,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateRunner runner,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateGroup group,
        @JsonUnwrapped @Nullable GitLabSettingsUpdatePipeline pipeline,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateCi ci,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateExternal external,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateLock lock,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateThrottle throttle,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateElasticsearch elasticsearch,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateDuo duo,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateGlobal global,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateZoekt zoekt,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateOther other,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateOtherMore otherMore,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateOtherFurther otherFurther,
        @JsonUnwrapped @Nullable GitLabSettingsUpdateOtherAdditional otherAdditional) {}
