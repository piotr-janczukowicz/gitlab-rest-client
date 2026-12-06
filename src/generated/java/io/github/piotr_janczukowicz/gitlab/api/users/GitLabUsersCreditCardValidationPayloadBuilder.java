package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUsersCreditCardValidationPayloadBuilder {

    private Instant creditCardValidatedAt;
    private int creditCardExpirationMonth;
    private int creditCardExpirationYear;
    private String creditCardHolderName;
    private String creditCardMaskNumber;
    private String creditCardType;
    private String zuoraPaymentMethodXid;
    private String stripeSetupIntentXid;
    private String stripePaymentMethodXid;
    private String stripeCardFingerprint;

    private GitLabUsersCreditCardValidationPayloadBuilder() {}

    public static GitLabUsersCreditCardValidationPayloadBuilder builder() {
        return new GitLabUsersCreditCardValidationPayloadBuilder();
    }

    public static GitLabUsersCreditCardValidationPayloadBuilder builder(final GitLabUsersCreditCardValidationPayload from) {
        return new GitLabUsersCreditCardValidationPayloadBuilder()
                .creditCardValidatedAt(from.creditCardValidatedAt())
                .creditCardExpirationMonth(from.creditCardExpirationMonth())
                .creditCardExpirationYear(from.creditCardExpirationYear())
                .creditCardHolderName(from.creditCardHolderName())
                .creditCardMaskNumber(from.creditCardMaskNumber())
                .creditCardType(from.creditCardType())
                .zuoraPaymentMethodXid(from.zuoraPaymentMethodXid())
                .stripeSetupIntentXid(from.stripeSetupIntentXid())
                .stripePaymentMethodXid(from.stripePaymentMethodXid())
                .stripeCardFingerprint(from.stripeCardFingerprint());
    }

    public GitLabUsersCreditCardValidationPayloadBuilder creditCardValidatedAt(final Instant creditCardValidatedAt) {
        this.creditCardValidatedAt = creditCardValidatedAt;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder creditCardExpirationMonth(final int creditCardExpirationMonth) {
        this.creditCardExpirationMonth = creditCardExpirationMonth;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder creditCardExpirationYear(final int creditCardExpirationYear) {
        this.creditCardExpirationYear = creditCardExpirationYear;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder creditCardHolderName(final String creditCardHolderName) {
        this.creditCardHolderName = creditCardHolderName;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder creditCardMaskNumber(final String creditCardMaskNumber) {
        this.creditCardMaskNumber = creditCardMaskNumber;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder creditCardType(final String creditCardType) {
        this.creditCardType = creditCardType;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder zuoraPaymentMethodXid(final String zuoraPaymentMethodXid) {
        this.zuoraPaymentMethodXid = zuoraPaymentMethodXid;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder stripeSetupIntentXid(final String stripeSetupIntentXid) {
        this.stripeSetupIntentXid = stripeSetupIntentXid;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder stripePaymentMethodXid(final String stripePaymentMethodXid) {
        this.stripePaymentMethodXid = stripePaymentMethodXid;
        return this;
    }

    public GitLabUsersCreditCardValidationPayloadBuilder stripeCardFingerprint(final String stripeCardFingerprint) {
        this.stripeCardFingerprint = stripeCardFingerprint;
        return this;
    }

    public GitLabUsersCreditCardValidationPayload build() {
        return new GitLabUsersCreditCardValidationPayload(creditCardValidatedAt, creditCardExpirationMonth, creditCardExpirationYear, creditCardHolderName, creditCardMaskNumber, creditCardType, zuoraPaymentMethodXid, stripeSetupIntentXid, stripePaymentMethodXid, stripeCardFingerprint);
    }
}
