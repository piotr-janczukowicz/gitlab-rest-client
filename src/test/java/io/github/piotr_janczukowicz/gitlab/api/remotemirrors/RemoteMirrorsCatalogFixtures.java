package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import java.time.Instant;
import java.util.List;

public final class RemoteMirrorsCatalogFixtures {

    private RemoteMirrorsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabMirrorHostKey mirrorHostKey() {
        return GitLabMirrorHostKeyBuilder.builder()
                .fingerprintSha256("SHA256:abcd1234")
                .build();
    }

    public static GitLabProjectRemoteMirrorsCreatePayload projectRemoteMirrorsCreatePayload() {
        return GitLabProjectRemoteMirrorsCreatePayloadBuilder.builder()
                .url("https://*****:*****@example.com/gitlab/example.git")
                .enabled(true)
                .authMethod(GitLabRemoteMirrorAuthMethod.SSH_PUBLIC_KEY)
                .keepDivergentRefs(true)
                .onlyProtectedBranches(true)
                .hostKeys(List.of("host_key"))
                .build();
    }

    public static GitLabProjectRemoteMirrorsUpdatePayload projectRemoteMirrorsUpdatePayload() {
        return GitLabProjectRemoteMirrorsUpdatePayloadBuilder.builder()
                .enabled(true)
                .authMethod(GitLabRemoteMirrorAuthMethod.SSH_PUBLIC_KEY)
                .keepDivergentRefs(true)
                .onlyProtectedBranches(true)
                .hostKeys(List.of("host_key"))
                .build();
    }

    public static GitLabRemoteMirror remoteMirror() {
        return GitLabRemoteMirrorBuilder.builder()
                .id(3_000_000_000L)
                .enabled(true)
                .url("https://*****:*****@example.com/gitlab/example.git")
                .updateStatus(GitLabRemoteMirrorUpdateStatus.STARTED)
                .lastUpdateAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUpdateStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastSuccessfulUpdateAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastError("The remote mirror URL is invalid.")
                .onlyProtectedBranches(true)
                .keepDivergentRefs(true)
                .authMethod(GitLabRemoteMirrorAuthMethod.SSH_PUBLIC_KEY)
                .hostKeys(List.of(mirrorHostKey()))
                .mirrorBranchRegex("feature-.*")
                .build();
    }
}
