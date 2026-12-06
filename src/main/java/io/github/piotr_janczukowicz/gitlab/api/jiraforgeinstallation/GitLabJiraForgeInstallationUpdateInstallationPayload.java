package io.github.piotr_janczukowicz.gitlab.api.jiraforgeinstallation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraForgeInstallationUpdateInstallationPayload(
        @Nullable String instanceUrl) {
    public GitLabJiraForgeInstallationUpdateInstallationPayload {
        requireMaxLength(instanceUrl, 1024, "instanceUrl");
    }
}
