package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevelTest
        extends AbstractOpenEnumTest<GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel, Integer> {

    GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevelTest() {
        super(
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.class,
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel::of,
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel::value,
                -12_345,
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown =
                catchThrowable(GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
