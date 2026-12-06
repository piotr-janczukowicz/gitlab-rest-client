package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUserCreditCardValidationsBuilder {

    private Long userId;
    private Instant creditCardValidatedAt;

    private GitLabUserCreditCardValidationsBuilder() {}

    public static GitLabUserCreditCardValidationsBuilder builder() {
        return new GitLabUserCreditCardValidationsBuilder();
    }

    public static GitLabUserCreditCardValidationsBuilder builder(final GitLabUserCreditCardValidations from) {
        return new GitLabUserCreditCardValidationsBuilder()
                .userId(from.userId())
                .creditCardValidatedAt(from.creditCardValidatedAt());
    }

    public GitLabUserCreditCardValidationsBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabUserCreditCardValidationsBuilder creditCardValidatedAt(final Instant creditCardValidatedAt) {
        this.creditCardValidatedAt = creditCardValidatedAt;
        return this;
    }

    public GitLabUserCreditCardValidations build() {
        return new GitLabUserCreditCardValidations(userId, creditCardValidatedAt);
    }
}
