package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabUserCreditCardValidations(
        @Nullable Long userId, @Nullable Instant creditCardValidatedAt) {}
