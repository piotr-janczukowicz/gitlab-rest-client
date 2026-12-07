package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsEmailParticipant(
        @Nullable Long id,
        @Nullable String email,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
