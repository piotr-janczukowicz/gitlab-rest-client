package io.github.piotr_janczukowicz.gitlab.api.attestations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSupplyChainAttestation(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant expireAt,
        @Nullable Long projectId,
        @Nullable Long buildId,
        @Nullable String status,
        @Nullable String predicateKind,
        @Nullable String predicateType,
        @Nullable String subjectDigest,
        @Nullable GitLabSupplyChainAttestationSigningMethod signingMethod,
        @Nullable String downloadUrl) {}
