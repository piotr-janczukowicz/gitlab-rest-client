package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction {
    CONVERSATION("conversation"),
    COMPACTION("compaction");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction.class,
                    GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction::value);

    private final String value;

    GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction(final String value) {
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
    public static GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction of(final String value) {
        return VALUE_INDEX.require(value, "duo workflow checkpoint create channel blob step action");
    }
}
