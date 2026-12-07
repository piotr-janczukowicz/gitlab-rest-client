package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesColorBuilder {

    private String color;
    private GitLabWorkItemsFeaturesColorTextColor textColor;

    private GitLabWorkItemsFeaturesColorBuilder() {}

    public static GitLabWorkItemsFeaturesColorBuilder builder() {
        return new GitLabWorkItemsFeaturesColorBuilder();
    }

    public static GitLabWorkItemsFeaturesColorBuilder builder(final GitLabWorkItemsFeaturesColor from) {
        return new GitLabWorkItemsFeaturesColorBuilder()
                .color(from.color())
                .textColor(from.textColor());
    }

    public GitLabWorkItemsFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemsFeaturesColorBuilder textColor(final GitLabWorkItemsFeaturesColorTextColor textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabWorkItemsFeaturesColor build() {
        return new GitLabWorkItemsFeaturesColor(color, textColor);
    }
}
