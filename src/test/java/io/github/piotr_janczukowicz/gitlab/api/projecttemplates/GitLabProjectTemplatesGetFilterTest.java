package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTemplatesGetFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectTemplatesGetFilter filter = GitLabProjectTemplatesGetFilterBuilder.builder()
                .sourceTemplateProjectId(3_000_000_000L)
                .project("project")
                .fullname("fullname")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("source_template_project_id", "3000000000"),
                        Map.entry("project", "project"),
                        Map.entry("fullname", "fullname"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectTemplatesGetFilter filter = GitLabProjectTemplatesGetFilterBuilder.builder()
                .sourceTemplateProjectId(3_000_000_000L)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("source_template_project_id", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectTemplatesGetFilter filter = GitLabProjectTemplatesGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
