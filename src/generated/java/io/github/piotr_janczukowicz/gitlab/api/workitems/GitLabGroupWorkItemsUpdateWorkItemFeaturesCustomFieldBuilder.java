package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder {

    private Long customFieldId;
    private String textValue;
    private Double numberValue;
    private LocalDate dateValue;
    private List<Long> selectedOptionIds;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder()
                .customFieldId(from.customFieldId())
                .textValue(from.textValue())
                .numberValue(from.numberValue())
                .dateValue(from.dateValue())
                .selectedOptionIds(from.selectedOptionIds());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder customFieldId(final Long customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder selectedOptionIds(final List<Long> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField(customFieldId, textValue, numberValue, dateValue, selectedOptionIds);
    }
}
