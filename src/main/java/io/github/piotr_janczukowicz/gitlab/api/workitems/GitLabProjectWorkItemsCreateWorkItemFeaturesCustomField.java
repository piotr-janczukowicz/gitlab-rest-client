package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField(
        @Nullable Long customFieldId,
        @Nullable String textValue,
        @Nullable Double numberValue,
        @Nullable LocalDate dateValue,
        @Nullable List<Long> selectedOptionIds) {
    public GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField {
        selectedOptionIds = ListUtils.copy(selectedOptionIds);
    }
}
