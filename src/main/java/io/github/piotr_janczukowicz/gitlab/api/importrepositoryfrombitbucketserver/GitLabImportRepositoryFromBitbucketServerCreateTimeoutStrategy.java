package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy {
    OPTIMISTIC("optimistic"),
    PESSIMISTIC("pessimistic");

    private static final EnumUtils.ValueIndex<GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy>
            VALUE_INDEX = EnumUtils.index(
                    GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy.class,
                    GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy::value);

    private final String value;

    GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy(final String value) {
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
    public static GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy of(final String value) {
        return VALUE_INDEX.require(value, "import repository from bitbucket server create timeout strategy");
    }
}
