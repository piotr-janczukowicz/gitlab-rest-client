package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateDefaultBranchProtectionDefaultsTest {

    @Test
    void constructor_shouldCopyAllowedToPush_whenSourceChanges() {
        final List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush> source = new ArrayList<>(
                List.of(GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaultsAllowedToPush()));
        final GitLabGroupUpdateDefaultBranchProtectionDefaults value =
                GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaults())
                        .allowedToPush(source)
                        .build();

        source.clear();

        assertThat(value.allowedToPush())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaultsAllowedToPush()));
    }

    @Test
    void constructor_shouldCopyAllowedToMerge_whenSourceChanges() {
        final List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge> source = new ArrayList<>(
                List.of(GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaultsAllowedToMerge()));
        final GitLabGroupUpdateDefaultBranchProtectionDefaults value =
                GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaults())
                        .allowedToMerge(source)
                        .build();

        source.clear();

        assertThat(value.allowedToMerge())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaultsAllowedToMerge()));
    }
}
