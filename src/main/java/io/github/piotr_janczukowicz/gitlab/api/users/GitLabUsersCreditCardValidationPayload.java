package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabUsersCreditCardValidationPayload(
        Instant creditCardValidatedAt,
        int creditCardExpirationMonth,
        int creditCardExpirationYear,
        String creditCardHolderName,
        String creditCardMaskNumber,
        String creditCardType,
        @Nullable String zuoraPaymentMethodXid,
        @Nullable String stripeSetupIntentXid,
        @Nullable String stripePaymentMethodXid,
        @Nullable String stripeCardFingerprint) {
    public GitLabUsersCreditCardValidationPayload {
        requireNonNull(creditCardValidatedAt, "creditCardValidatedAt");
        requireNonNull(creditCardHolderName, "creditCardHolderName");
        requireNonNull(creditCardMaskNumber, "creditCardMaskNumber");
        requireNonNull(creditCardType, "creditCardType");
    }
}
