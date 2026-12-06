package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabImportRepositoryFromGitHubCreateTimeoutStrategy {
    OPTIMISTIC("optimistic"),
    PESSIMISTIC("pessimistic");

    private static final EnumUtils.ValueIndex<GitLabImportRepositoryFromGitHubCreateTimeoutStrategy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabImportRepositoryFromGitHubCreateTimeoutStrategy.class,
                    GitLabImportRepositoryFromGitHubCreateTimeoutStrategy::value);

    private final String value;

    GitLabImportRepositoryFromGitHubCreateTimeoutStrategy(final String value) {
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
    public static GitLabImportRepositoryFromGitHubCreateTimeoutStrategy of(final String value) {
        return VALUE_INDEX.require(value, "import repository from git hub create timeout strategy");
    }
}
