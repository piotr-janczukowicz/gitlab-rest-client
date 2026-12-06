package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupDetailBranchProtectionMergeAccessLevelTest
        extends AbstractOpenEnumTest<GitLabGroupDetailBranchProtectionMergeAccessLevel, Integer> {

    GitLabGroupDetailBranchProtectionMergeAccessLevelTest() {
        super(
                GitLabGroupDetailBranchProtectionMergeAccessLevel.class,
                GitLabGroupDetailBranchProtectionMergeAccessLevel::of,
                GitLabGroupDetailBranchProtectionMergeAccessLevel::value,
                -12_345,
                GitLabGroupDetailBranchProtectionMergeAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabGroupDetailBranchProtectionMergeAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
