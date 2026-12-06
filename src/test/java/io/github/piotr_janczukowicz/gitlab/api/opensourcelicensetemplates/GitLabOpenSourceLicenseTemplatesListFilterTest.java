package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOpenSourceLicenseTemplatesListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabOpenSourceLicenseTemplatesListFilter filter =
                GitLabOpenSourceLicenseTemplatesListFilterBuilder.builder()
                        .popular(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("popular", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabOpenSourceLicenseTemplatesListFilter filter = GitLabOpenSourceLicenseTemplatesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
