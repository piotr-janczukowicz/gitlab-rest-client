package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIntegrationsGetSlugTest extends AbstractClosedStringEnumTest<GitLabGroupIntegrationsGetSlug> {

    GitLabGroupIntegrationsGetSlugTest() {
        super(
                GitLabGroupIntegrationsGetSlug.class,
                GitLabGroupIntegrationsGetSlug::of,
                GitLabGroupIntegrationsGetSlug::value,
                "unknown-value");
    }
}
