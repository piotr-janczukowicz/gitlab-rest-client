package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesColorTextColorTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesColorTextColor> {

    GitLabWorkItemsFeaturesColorTextColorTest() {
        super(
                GitLabWorkItemsFeaturesColorTextColor.class,
                GitLabWorkItemsFeaturesColorTextColor::of,
                GitLabWorkItemsFeaturesColorTextColor::value,
                "unknown-value",
                GitLabWorkItemsFeaturesColorTextColor.UNRECOGNIZED);
    }
}
