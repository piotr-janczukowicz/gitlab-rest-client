package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabVulnerabilitiesConfirmPayload(@Nullable String comment) {}
