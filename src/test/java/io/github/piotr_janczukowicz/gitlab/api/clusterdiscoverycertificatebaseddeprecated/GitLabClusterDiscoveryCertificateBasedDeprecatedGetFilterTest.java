package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter filter =
                GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder.builder()
                        .groupId(3_000_000_000L)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("group_id", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter filter =
                GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter.of(3_000_000_000L);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("group_id", "3000000000"));
    }
}
