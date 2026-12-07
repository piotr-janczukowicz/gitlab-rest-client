package io.github.piotr_janczukowicz.gitlab.api.vscode;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference(
        @Nullable String url, @Nullable Integer created) {}
