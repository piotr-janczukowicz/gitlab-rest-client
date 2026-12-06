package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOfflineTransfersCreateImportsEntitySourceType {
    GROUP_ENTITY("group_entity"),
    PROJECT_ENTITY("project_entity");

    private static final EnumUtils.ValueIndex<GitLabOfflineTransfersCreateImportsEntitySourceType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabOfflineTransfersCreateImportsEntitySourceType.class,
                    GitLabOfflineTransfersCreateImportsEntitySourceType::value);

    private final String value;

    GitLabOfflineTransfersCreateImportsEntitySourceType(final String value) {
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
    public static GitLabOfflineTransfersCreateImportsEntitySourceType of(final String value) {
        return VALUE_INDEX.require(value, "offline transfers create imports entity source type");
    }
}
