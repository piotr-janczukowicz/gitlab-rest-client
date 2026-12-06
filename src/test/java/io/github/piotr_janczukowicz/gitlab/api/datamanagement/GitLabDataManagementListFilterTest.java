package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDataManagementListFilterTest {

    @Test
    void constructor_shouldCopyIdentifiers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabDataManagementListFilter value = GitLabDataManagementListFilterBuilder.builder(
                        GitLabDataManagementListFilterBuilder.builder()
                                .identifiers(List.of("text"))
                                .checksumState(GitLabDataManagementListChecksumState.PENDING)
                                .cursor("cursor")
                                .sort(GitLabDataManagementListSort.ASC)
                                .build())
                .identifiers(source)
                .build();

        source.clear();

        assertThat(value.identifiers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDataManagementListFilter filter = GitLabDataManagementListFilterBuilder.builder()
                .identifiers(List.of("text"))
                .checksumState(GitLabDataManagementListChecksumState.PENDING)
                .cursor("cursor")
                .sort(GitLabDataManagementListSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("identifiers", "text"),
                        Map.entry("checksum_state", "pending"),
                        Map.entry("cursor", "cursor"),
                        Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabDataManagementListFilter filter = GitLabDataManagementListFilterBuilder.builder()
                .identifiers(List.of("text"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("identifiers", "text"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDataManagementListFilter filter = GitLabDataManagementListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenIdentifiersHasTwo() {
        final GitLabDataManagementListFilter filter = GitLabDataManagementListFilterBuilder.builder(
                        GitLabDataManagementListFilter.empty())
                .identifiers(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("identifiers", "a,b");
    }
}
