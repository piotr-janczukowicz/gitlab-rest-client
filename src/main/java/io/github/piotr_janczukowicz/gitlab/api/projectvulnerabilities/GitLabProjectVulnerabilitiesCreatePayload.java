package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectVulnerabilitiesCreatePayload(long findingId) {}
