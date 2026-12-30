package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupCreateDefaultBranchProtectionDefaultsTest {

    @Test
    void constructor_shouldCopyAllowedToPush_whenSourceChanges() {
        final List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush> source = new ArrayList<>(
                List.of(GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaultsAllowedToPush()));
        final GitLabGroupCreateDefaultBranchProtectionDefaults value =
                GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaults())
                        .allowedToPush(source)
                        .build();

        source.clear();

        assertThat(value.allowedToPush())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaultsAllowedToPush()));
    }

    @Test
    void constructor_shouldCopyAllowedToMerge_whenSourceChanges() {
        final List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge> source = new ArrayList<>(
                List.of(GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaultsAllowedToMerge()));
        final GitLabGroupCreateDefaultBranchProtectionDefaults value =
                GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaults())
                        .allowedToMerge(source)
                        .build();

        source.clear();

        assertThat(value.allowedToMerge())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaultsAllowedToMerge()));
    }
}
