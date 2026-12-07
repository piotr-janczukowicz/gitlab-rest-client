package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder {

    private Long customFieldId;
    private String textValue;
    private Double numberValue;
    private LocalDate dateValue;
    private List<Long> selectedOptionIds;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder()
                .customFieldId(from.customFieldId())
                .textValue(from.textValue())
                .numberValue(from.numberValue())
                .dateValue(from.dateValue())
                .selectedOptionIds(from.selectedOptionIds());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder customFieldId(final Long customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder selectedOptionIds(final List<Long> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField(customFieldId, textValue, numberValue, dateValue, selectedOptionIds);
    }
}
