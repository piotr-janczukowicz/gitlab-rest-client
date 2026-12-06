package io.github.piotr_janczukowicz.gitlab.api.vscode;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApiVsCodeSettingsEntitiesVsCodeManifest(
        @Nullable Map<String, String> latest, @Nullable String session) {}
