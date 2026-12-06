package io.github.piotr_janczukowicz.gitlab.api.grouppushrules;

import java.time.Instant;

public final class GroupPushRulesCatalogFixtures {

    private GroupPushRulesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupPushRule groupPushRule() {
        return GitLabGroupPushRuleBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .commitMessageRegex("[a-zA-Z]")
                .commitMessageNegativeRegex("[x+]")
                .branchNameRegex("[a-z]")
                .authorEmailRegex("^[A-Za-z0-9.]+@gitlab.com$")
                .fileNameRegex("(exe)$")
                .denyDeleteTag(true)
                .memberCheck(true)
                .preventSecrets(true)
                .maxFileSize(3_000_000_000L)
                .commitCommitterCheck(true)
                .commitCommitterNameCheck(true)
                .rejectUnsignedCommits(true)
                .rejectNonDcoCommits(true)
                .build();
    }

    public static GitLabGroupPushRulesCreatePayload groupPushRulesCreatePayload() {
        return GitLabGroupPushRulesCreatePayloadBuilder.builder()
                .denyDeleteTag(true)
                .build();
    }

    public static GitLabGroupPushRulesUpdatePayload groupPushRulesUpdatePayload() {
        return GitLabGroupPushRulesUpdatePayloadBuilder.builder()
                .denyDeleteTag(true)
                .build();
    }
}
