package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAuditEventsListEntityTypeTest extends AbstractClosedStringEnumTest<GitLabAuditEventsListEntityType> {

    GitLabAuditEventsListEntityTypeTest() {
        super(
                GitLabAuditEventsListEntityType.class,
                GitLabAuditEventsListEntityType::of,
                GitLabAuditEventsListEntityType::value,
                "unknown-value");
    }
}
