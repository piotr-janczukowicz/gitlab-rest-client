package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabVulnerabilitiesCreateIssueLinkPayload(
        long targetIssueIid,
        @Nullable String targetProjectId,
        @Nullable String linkType) {}
