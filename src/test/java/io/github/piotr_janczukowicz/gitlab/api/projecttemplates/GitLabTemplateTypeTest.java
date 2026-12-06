package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTemplateTypeTest extends AbstractClosedStringEnumTest<GitLabTemplateType> {

    GitLabTemplateTypeTest() {
        super(GitLabTemplateType.class, GitLabTemplateType::of, GitLabTemplateType::value, "unknown-value");
    }
}
