package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesCustomFieldsCustomField(
        @Nullable Long id,
        @Nullable String name,
        @Nullable GitLabWorkItemsFeaturesCustomFieldsCustomFieldType fieldType,
        @Nullable Boolean active,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabUserBasic createdBy,
        @Nullable GitLabUserBasic updatedBy,
        @Nullable List<GitLabWorkItemsFeaturesCustomFieldsSelectOption> selectOptions,
        @Nullable List<GitLabWorkItemsType> workItemTypes) {}
