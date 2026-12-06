package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSshCertificate(
        @Nullable Long id,
        @Nullable String title,
        @Nullable String key,
        @Nullable String fingerprint,
        @Nullable Instant createdAt) {}
