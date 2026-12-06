package io.github.piotr_janczukowicz.gitlab.api.attestations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSupplyChainSigningCertificate(
        @Nullable Long id,
        @Nullable String certificate,
        @Nullable Boolean active,
        @Nullable Instant expiresAt,
        @Nullable Instant createdAt) {}
