package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIssueLinksCreatePayload(
        GitLabProjectIssueLinksCreateTargetProjectId targetProjectId,
        GitLabProjectIssueLinksCreateTargetIssueIid targetIssueIid,
        @Nullable GitLabIssueLinkType linkType) {
    public GitLabProjectIssueLinksCreatePayload {
        requireNonNull(targetProjectId, "targetProjectId");
        requireNonNull(targetIssueIid, "targetIssueIid");
    }
}
