package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder {

    private Long id;
    private String name;
    private GitLabWorkItemsFeaturesCustomFieldsCustomFieldType fieldType;
    private Boolean active;
    private Instant createdAt;
    private Instant updatedAt;
    private GitLabUserBasic createdBy;
    private GitLabUserBasic updatedBy;
    private List<GitLabWorkItemsFeaturesCustomFieldsSelectOption> selectOptions;
    private List<GitLabWorkItemsType> workItemTypes;

    private GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder() {}

    public static GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder builder() {
        return new GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder builder(final GitLabWorkItemsFeaturesCustomFieldsCustomField from) {
        return new GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder()
                .id(from.id())
                .name(from.name())
                .fieldType(from.fieldType())
                .active(from.active())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .createdBy(from.createdBy())
                .updatedBy(from.updatedBy())
                .selectOptions(from.selectOptions())
                .workItemTypes(from.workItemTypes());
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder fieldType(final GitLabWorkItemsFeaturesCustomFieldsCustomFieldType fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder createdBy(final GitLabUserBasic createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder updatedBy(final GitLabUserBasic updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder selectOptions(final List<GitLabWorkItemsFeaturesCustomFieldsSelectOption> selectOptions) {
        this.selectOptions = selectOptions;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder workItemTypes(final List<GitLabWorkItemsType> workItemTypes) {
        this.workItemTypes = workItemTypes;
        return this;
    }

    public GitLabWorkItemsFeaturesCustomFieldsCustomField build() {
        return new GitLabWorkItemsFeaturesCustomFieldsCustomField(id, name, fieldType, active, createdAt, updatedAt, createdBy, updatedBy, selectOptions, workItemTypes);
    }
}
