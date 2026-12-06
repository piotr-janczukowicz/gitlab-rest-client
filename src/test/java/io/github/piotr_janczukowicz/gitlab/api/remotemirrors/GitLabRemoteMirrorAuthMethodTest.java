package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRemoteMirrorAuthMethodTest extends AbstractOpenStringEnumTest<GitLabRemoteMirrorAuthMethod> {

    GitLabRemoteMirrorAuthMethodTest() {
        super(
                GitLabRemoteMirrorAuthMethod.class,
                GitLabRemoteMirrorAuthMethod::of,
                GitLabRemoteMirrorAuthMethod::value,
                "unknown-value",
                GitLabRemoteMirrorAuthMethod.UNRECOGNIZED);
    }
}
