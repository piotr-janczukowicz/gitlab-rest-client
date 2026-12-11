package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabActiveContextReplayDeadQueueSourceQueue {
    DEAD_QUEUE("dead_queue"),
    RETRY_QUEUE("retry_queue"),
    CODE_RETRY("code_retry");

    private static final EnumUtils.ValueIndex<GitLabActiveContextReplayDeadQueueSourceQueue> VALUE_INDEX =
            EnumUtils.index(
                    GitLabActiveContextReplayDeadQueueSourceQueue.class,
                    GitLabActiveContextReplayDeadQueueSourceQueue::value);

    private final String value;

    GitLabActiveContextReplayDeadQueueSourceQueue(final String value) {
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
    public static GitLabActiveContextReplayDeadQueueSourceQueue of(final String value) {
        return VALUE_INDEX.require(value, "active context replay dead queue source queue");
    }
}
