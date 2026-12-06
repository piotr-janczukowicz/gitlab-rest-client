package io.github.piotr_janczukowicz.gitlab.api.jiraconnectsubscriptions;

public final class JiraConnectSubscriptionsCatalogFixtures {

    private JiraConnectSubscriptionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabJiraConnectSubscriptionsCreateSubscriptionPayload
            jiraConnectSubscriptionsCreateSubscriptionPayload() {
        return GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder.builder()
                .jwt("jwt")
                .namespacePath("namespace_path")
                .build();
    }
}
