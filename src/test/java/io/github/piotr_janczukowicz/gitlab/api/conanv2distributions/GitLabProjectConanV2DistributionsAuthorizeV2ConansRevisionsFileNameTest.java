package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileName> {

    GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileNameTest() {
        super(
                GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileName.class,
                GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileName::of,
                GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileName::value,
                "unknown-value");
    }
}
