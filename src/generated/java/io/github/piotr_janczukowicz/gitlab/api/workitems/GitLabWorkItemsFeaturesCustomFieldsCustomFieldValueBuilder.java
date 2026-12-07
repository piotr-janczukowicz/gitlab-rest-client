package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder {

    private GitLabWorkItemsFeaturesCustomFieldsCustomField customField;
    private String value;
    private List<GitLabWorkItemsFeaturesCustomFieldsSelectOption> selectedOptions;

    private GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder() {}

    public static GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder builder() {
        return new GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder builder(final GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue from) {
        return new GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder()
                .customField(from.customField())
                .value(from.value())
                .selectedOptions(from.selectedOptions());
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder customField(final GitLabWorkItemsFeaturesCustomFieldsCustomField customField) {
        this.customField = customField;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder selectedOptions(final List<GitLabWorkItemsFeaturesCustomFieldsSelectOption> selectedOptions) {
        this.selectedOptions = selectedOptions;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue build() {
        return new GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue(customField, value, selectedOptions);
    }
}
