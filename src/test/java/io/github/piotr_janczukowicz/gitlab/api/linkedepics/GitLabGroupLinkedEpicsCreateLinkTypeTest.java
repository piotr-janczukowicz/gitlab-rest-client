package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupLinkedEpicsCreateLinkTypeTest
        extends AbstractClosedStringEnumTest<GitLabGroupLinkedEpicsCreateLinkType> {

    GitLabGroupLinkedEpicsCreateLinkTypeTest() {
        super(
                GitLabGroupLinkedEpicsCreateLinkType.class,
                GitLabGroupLinkedEpicsCreateLinkType::of,
                GitLabGroupLinkedEpicsCreateLinkType::value,
                "unknown-value");
    }
}
