package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesCustomFieldsCustomFieldTypeTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesCustomFieldsCustomFieldType> {

    GitLabWorkItemsFeaturesCustomFieldsCustomFieldTypeTest() {
        super(
                GitLabWorkItemsFeaturesCustomFieldsCustomFieldType.class,
                GitLabWorkItemsFeaturesCustomFieldsCustomFieldType::of,
                GitLabWorkItemsFeaturesCustomFieldsCustomFieldType::value,
                "unknown-value",
                GitLabWorkItemsFeaturesCustomFieldsCustomFieldType.UNRECOGNIZED);
    }
}
