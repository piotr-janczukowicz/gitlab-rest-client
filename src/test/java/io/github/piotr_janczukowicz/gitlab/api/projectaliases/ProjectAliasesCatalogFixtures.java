package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

public final class ProjectAliasesCatalogFixtures {

    private ProjectAliasesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectAlias projectAlias() {
        return GitLabProjectAliasBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .name("gitlab")
                .build();
    }

    public static GitLabProjectAliasesCreatePayload projectAliasesCreatePayload() {
        return GitLabProjectAliasesCreatePayloadBuilder.builder()
                .projectId("gitlab-org/gitlab")
                .name("gitlab")
                .build();
    }
}
