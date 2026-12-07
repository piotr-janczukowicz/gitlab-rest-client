package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemsFeaturesCustomFieldsBuilder {

    private List<GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue> customFieldValues;

    private GitLabWorkItemsFeaturesCustomFieldsBuilder() {}

    public static GitLabWorkItemsFeaturesCustomFieldsBuilder builder() {
        return new GitLabWorkItemsFeaturesCustomFieldsBuilder();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsBuilder builder(final GitLabWorkItemsFeaturesCustomFields from) {
        return new GitLabWorkItemsFeaturesCustomFieldsBuilder()
                .customFieldValues(from.customFieldValues());
    }

    public GitLabWorkItemsFeaturesCustomFieldsBuilder customFieldValues(final List<GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue> customFieldValues) {
        this.customFieldValues = customFieldValues;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFields build() {
        return new GitLabWorkItemsFeaturesCustomFields(customFieldValues);
    }
}
