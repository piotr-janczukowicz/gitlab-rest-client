package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupDetailBranchProtectionPushAccessLevelTest
        extends AbstractOpenEnumTest<GitLabGroupDetailBranchProtectionPushAccessLevel, Integer> {

    GitLabGroupDetailBranchProtectionPushAccessLevelTest() {
        super(
                GitLabGroupDetailBranchProtectionPushAccessLevel.class,
                GitLabGroupDetailBranchProtectionPushAccessLevel::of,
                GitLabGroupDetailBranchProtectionPushAccessLevel::value,
                -12_345,
                GitLabGroupDetailBranchProtectionPushAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabGroupDetailBranchProtectionPushAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
