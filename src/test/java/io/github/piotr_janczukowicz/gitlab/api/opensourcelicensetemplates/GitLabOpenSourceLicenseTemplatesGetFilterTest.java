package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOpenSourceLicenseTemplatesGetFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabOpenSourceLicenseTemplatesGetFilter filter =
                GitLabOpenSourceLicenseTemplatesGetFilterBuilder.builder()
                        .project("project")
                        .fullname("fullname")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("project", "project"), Map.entry("fullname", "fullname"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabOpenSourceLicenseTemplatesGetFilter filter =
                GitLabOpenSourceLicenseTemplatesGetFilterBuilder.builder()
                        .project("project")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("project", "project"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabOpenSourceLicenseTemplatesGetFilter filter = GitLabOpenSourceLicenseTemplatesGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
