package io.github.piotr_janczukowicz.gitlab.api.vscode;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApiVsCodeSettingsEntitiesVsCodeSetting(
        @Nullable String content,
        @Nullable String machines,
        @Nullable Integer version,
        @JsonProperty("machineId") @Nullable String machineId) {}
