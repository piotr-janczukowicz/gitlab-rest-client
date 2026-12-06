package io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules;

public final class RepositorySubmodulesCatalogFixtures {

    private RepositorySubmodulesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectRepositorySubmodulesUpdatePayload projectRepositorySubmodulesUpdatePayload() {
        return GitLabProjectRepositorySubmodulesUpdatePayloadBuilder.builder()
                .commitSha("ed899a2f4b50b4370feeea94676502b42383c746")
                .branch("main")
                .commitMessage("Commit message")
                .build();
    }
}
