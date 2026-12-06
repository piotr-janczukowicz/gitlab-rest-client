package io.github.piotr_janczukowicz.gitlab.api.jiraconnectsubscriptions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraConnectSubscriptionsCreateSubscriptionPayload(String jwt, String namespacePath) {
    public GitLabJiraConnectSubscriptionsCreateSubscriptionPayload {
        requireNonNull(jwt, "jwt");
        requireNonNull(namespacePath, "namespacePath");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code jwt} redacted
     */
    @Override
    public String toString() {
        return "GitLabJiraConnectSubscriptionsCreateSubscriptionPayload[jwt=<redacted>, namespacePath=" + namespacePath
                + "]";
    }
}
