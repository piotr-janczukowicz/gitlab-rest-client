package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOfflineTransfersListStatus {
    CREATED("created"),
    STARTED("started"),
    FINISHED("finished"),
    FAILED("failed");

    private static final EnumUtils.ValueIndex<GitLabOfflineTransfersListStatus> VALUE_INDEX =
            EnumUtils.index(GitLabOfflineTransfersListStatus.class, GitLabOfflineTransfersListStatus::value);

    private final String value;

    GitLabOfflineTransfersListStatus(final String value) {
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
    public static GitLabOfflineTransfersListStatus of(final String value) {
        return VALUE_INDEX.require(value, "offline transfers list status");
    }
}
