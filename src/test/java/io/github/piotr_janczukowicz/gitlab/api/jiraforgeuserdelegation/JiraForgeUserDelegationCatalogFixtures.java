package io.github.piotr_janczukowicz.gitlab.api.jiraforgeuserdelegation;

public final class JiraForgeUserDelegationCatalogFixtures {

    private JiraForgeUserDelegationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabJiraForgeUserDelegationUserDelegationPayload jiraForgeUserDelegationUserDelegationPayload() {
        return GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder()
                .accountId("account_id")
                .cloudId("cloud_id")
                .appId("app_id")
                .build();
    }
}
