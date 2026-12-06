package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPersonalAccessTokensGetSelfAssociationsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabPersonalAccessTokensGetSelfAssociationsFilter filter =
                GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder.builder()
                        .minAccessLevel(GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel.GUEST)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("min_access_level", "10"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabPersonalAccessTokensGetSelfAssociationsFilter filter =
                GitLabPersonalAccessTokensGetSelfAssociationsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
