package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder {

    private Long customFieldId;
    private String textValue;
    private Double numberValue;
    private LocalDate dateValue;
    private List<Long> selectedOptionIds;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder()
                .customFieldId(from.customFieldId())
                .textValue(from.textValue())
                .numberValue(from.numberValue())
                .dateValue(from.dateValue())
                .selectedOptionIds(from.selectedOptionIds());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder customFieldId(final Long customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder selectedOptionIds(final List<Long> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField(customFieldId, textValue, numberValue, dateValue, selectedOptionIds);
    }
}
