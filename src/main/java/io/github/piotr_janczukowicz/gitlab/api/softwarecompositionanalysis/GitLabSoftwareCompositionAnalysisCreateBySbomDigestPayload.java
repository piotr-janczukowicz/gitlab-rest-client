package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayload() {}
