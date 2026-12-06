package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRemoteMirrorUpdateStatusTest extends AbstractOpenStringEnumTest<GitLabRemoteMirrorUpdateStatus> {

    GitLabRemoteMirrorUpdateStatusTest() {
        super(
                GitLabRemoteMirrorUpdateStatus.class,
                GitLabRemoteMirrorUpdateStatus::of,
                GitLabRemoteMirrorUpdateStatus::value,
                "unknown-value",
                GitLabRemoteMirrorUpdateStatus.UNRECOGNIZED);
    }
}
