package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOfflineTransfersListImportsStatus {
    CREATED("created"),
    STARTED("started"),
    FINISHED("finished"),
    TIMEOUT("timeout"),
    FAILED("failed"),
    CANCELED("canceled");

    private static final EnumUtils.ValueIndex<GitLabOfflineTransfersListImportsStatus> VALUE_INDEX = EnumUtils.index(
            GitLabOfflineTransfersListImportsStatus.class, GitLabOfflineTransfersListImportsStatus::value);

    private final String value;

    GitLabOfflineTransfersListImportsStatus(final String value) {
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
    public static GitLabOfflineTransfersListImportsStatus of(final String value) {
        return VALUE_INDEX.require(value, "offline transfers list imports status");
    }
}
