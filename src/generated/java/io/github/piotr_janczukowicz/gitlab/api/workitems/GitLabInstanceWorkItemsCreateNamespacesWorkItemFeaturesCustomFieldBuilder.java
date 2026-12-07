package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder {

    private Long customFieldId;
    private String textValue;
    private Double numberValue;
    private LocalDate dateValue;
    private List<Long> selectedOptionIds;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder()
                .customFieldId(from.customFieldId())
                .textValue(from.textValue())
                .numberValue(from.numberValue())
                .dateValue(from.dateValue())
                .selectedOptionIds(from.selectedOptionIds());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder customFieldId(final Long customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder selectedOptionIds(final List<Long> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField(customFieldId, textValue, numberValue, dateValue, selectedOptionIds);
    }
}
