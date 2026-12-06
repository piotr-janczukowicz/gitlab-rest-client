package io.github.piotr_janczukowicz.gitlab.api.jiraforgeinstallation;

public final class JiraForgeInstallationCatalogFixtures {

    private JiraForgeInstallationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabJiraForgeInstallationUpdateInstallationPayload
            jiraForgeInstallationUpdateInstallationPayload() {
        return GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder.builder()
                .instanceUrl("instance_url")
                .build();
    }
}
