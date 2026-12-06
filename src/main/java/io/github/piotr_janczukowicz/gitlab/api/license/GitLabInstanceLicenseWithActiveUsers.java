package io.github.piotr_janczukowicz.gitlab.api.license;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceLicenseWithActiveUsers(
        @Nullable Long id,
        @Nullable String plan,
        @Nullable Instant createdAt,
        @Nullable LocalDate startsAt,
        @Nullable LocalDate expiresAt,
        @Nullable Integer historicalMax,
        @Nullable Integer maximumUserCount,

        @Nullable Map<String, Object> licensee,
        @Nullable Map<String, Object> addOns,
        @Nullable Boolean expired,
        @Nullable Integer overage,
        @Nullable Integer userLimit,
        @Nullable Integer activeUsers) {}
