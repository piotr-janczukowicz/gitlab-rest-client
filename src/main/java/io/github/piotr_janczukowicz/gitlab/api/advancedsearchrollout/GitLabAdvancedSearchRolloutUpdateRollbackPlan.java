package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAdvancedSearchRolloutUpdateRollbackPlan {
    BRONZE("bronze"),
    SILVER("silver"),
    PREMIUM("premium"),
    GOLD("gold"),
    ULTIMATE("ultimate"),
    ULTIMATE_TRIAL("ultimate_trial"),
    ULTIMATE_TRIAL_PAID_CUSTOMER("ultimate_trial_paid_customer"),
    PREMIUM_TRIAL("premium_trial"),
    OPENSOURCE("opensource");

    private static final EnumUtils.ValueIndex<GitLabAdvancedSearchRolloutUpdateRollbackPlan> VALUE_INDEX =
            EnumUtils.index(
                    GitLabAdvancedSearchRolloutUpdateRollbackPlan.class,
                    GitLabAdvancedSearchRolloutUpdateRollbackPlan::value);

    private final String value;

    GitLabAdvancedSearchRolloutUpdateRollbackPlan(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabAdvancedSearchRolloutUpdateRollbackPlan of(final String value) {
        return VALUE_INDEX.require(value, "advanced search rollout update rollback plan");
    }
}
