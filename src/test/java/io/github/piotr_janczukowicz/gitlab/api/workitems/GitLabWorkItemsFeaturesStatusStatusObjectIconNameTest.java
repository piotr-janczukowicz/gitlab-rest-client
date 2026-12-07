package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesStatusStatusObjectIconNameTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesStatusStatusObjectIconName> {

    GitLabWorkItemsFeaturesStatusStatusObjectIconNameTest() {
        super(
                GitLabWorkItemsFeaturesStatusStatusObjectIconName.class,
                GitLabWorkItemsFeaturesStatusStatusObjectIconName::of,
                GitLabWorkItemsFeaturesStatusStatusObjectIconName::value,
                "unknown-value",
                GitLabWorkItemsFeaturesStatusStatusObjectIconName.UNRECOGNIZED);
    }
}
