package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevelTest
        extends AbstractOpenEnumTest<GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel, Integer> {

    GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevelTest() {
        super(
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.class,
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel::of,
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel::value,
                -12_345,
                GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown =
                catchThrowable(GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
