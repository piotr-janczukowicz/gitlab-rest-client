package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder {

    private Long customFieldId;
    private String textValue;
    private Double numberValue;
    private LocalDate dateValue;
    private List<Long> selectedOptionIds;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder()
                .customFieldId(from.customFieldId())
                .textValue(from.textValue())
                .numberValue(from.numberValue())
                .dateValue(from.dateValue())
                .selectedOptionIds(from.selectedOptionIds());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder customFieldId(final Long customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder selectedOptionIds(final List<Long> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField(customFieldId, textValue, numberValue, dateValue, selectedOptionIds);
    }
}
