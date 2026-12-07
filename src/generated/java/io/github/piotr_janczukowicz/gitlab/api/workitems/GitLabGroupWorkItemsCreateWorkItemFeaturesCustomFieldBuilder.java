package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder {

    private Long customFieldId;
    private String textValue;
    private Double numberValue;
    private LocalDate dateValue;
    private List<Long> selectedOptionIds;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder()
                .customFieldId(from.customFieldId())
                .textValue(from.textValue())
                .numberValue(from.numberValue())
                .dateValue(from.dateValue())
                .selectedOptionIds(from.selectedOptionIds());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder customFieldId(final Long customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder selectedOptionIds(final List<Long> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField(customFieldId, textValue, numberValue, dateValue, selectedOptionIds);
    }
}
