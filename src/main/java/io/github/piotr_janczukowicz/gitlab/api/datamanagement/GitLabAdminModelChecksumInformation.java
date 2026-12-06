package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAdminModelChecksumInformation(
        @Nullable String checksum,
        @Nullable Instant lastChecksum,
        @Nullable String checksumState,
        @Nullable Integer checksumRetryCount,
        @Nullable Instant checksumRetryAt,
        @Nullable String checksumFailure) {}
