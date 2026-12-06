package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDiscussionsCreateRequestsDiscussionsPositionTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType> {

    GitLabProjectDiscussionsCreateRequestsDiscussionsPositionTypeTest() {
        super(
                GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType.class,
                GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType::of,
                GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType::value,
                "unknown-value");
    }
}
