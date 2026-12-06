package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import java.time.Instant;

public final class ProjectPushRulesCatalogFixtures {

    private ProjectPushRulesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectPushRule projectPushRule() {
        return GitLabProjectPushRuleBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .commitMessageRegex("Fixed \\d+\\..*")
                .commitMessageNegativeRegex("ssh\\:\\/\\/")
                .branchNameRegex("(feature|hotfix)\\/.*")
                .denyDeleteTag(true)
                .memberCheck(true)
                .preventSecrets(true)
                .authorEmailRegex("@my-company.com$")
                .fileNameRegex("(jar|exe)$")
                .maxFileSize(3_000_000_000L)
                .commitCommitterCheck(true)
                .commitCommitterNameCheck(true)
                .rejectUnsignedCommits(true)
                .rejectNonDcoCommits(true)
                .build();
    }

    public static GitLabProjectPushRulesCreatePayload projectPushRulesCreatePayload() {
        return GitLabProjectPushRulesCreatePayloadBuilder.builder()
                .denyDeleteTag(true)
                .build();
    }

    public static GitLabProjectPushRulesUpdatePayload projectPushRulesUpdatePayload() {
        return GitLabProjectPushRulesUpdatePayloadBuilder.builder()
                .denyDeleteTag(true)
                .build();
    }
}
