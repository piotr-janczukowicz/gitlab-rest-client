package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRubyGemsGetFileNameTest extends AbstractClosedStringEnumTest<GitLabProjectRubyGemsGetFileName> {

    GitLabProjectRubyGemsGetFileNameTest() {
        super(
                GitLabProjectRubyGemsGetFileName.class,
                GitLabProjectRubyGemsGetFileName::of,
                GitLabProjectRubyGemsGetFileName::value,
                "unknown-value");
    }
}
