package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserStatus(
        @Nullable String emoji,
        @Nullable String message,
        @Nullable String availability,
        @Nullable String messageHtml,
        @Nullable Instant clearStatusAt) {}
