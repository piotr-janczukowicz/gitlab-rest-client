package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder {

    private Long id;
    private String value;

    private GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder() {}

    public static GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder builder() {
        return new GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder builder(final GitLabWorkItemsFeaturesCustomFieldsSelectOption from) {
        return new GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder()
                .id(from.id())
                .value(from.value());
    }

    public GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsSelectOption build() {
        return new GitLabWorkItemsFeaturesCustomFieldsSelectOption(id, value);
    }
}
