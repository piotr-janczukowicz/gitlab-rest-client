package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSoftwareCompositionAnalysisAuthorizePayload(
        @Nullable Integer filesize) {}
