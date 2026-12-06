package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserActivity(
        @Nullable String username,
        @Nullable LocalDate lastActivityOn,
        @Deprecated @Nullable LocalDate lastActivityAt) {}
