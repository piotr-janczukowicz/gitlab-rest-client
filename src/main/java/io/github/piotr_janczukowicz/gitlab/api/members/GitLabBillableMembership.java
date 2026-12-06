package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBillableMembership(
        @Nullable Long id,
        @Nullable Long sourceId,
        @Nullable String sourceFullName,
        @Nullable String sourceMembersUrl,
        @Nullable Instant createdAt,
        @Nullable LocalDate expiresAt,
        @Nullable GitLabBillableMembershipAccessLevel accessLevel) {}
