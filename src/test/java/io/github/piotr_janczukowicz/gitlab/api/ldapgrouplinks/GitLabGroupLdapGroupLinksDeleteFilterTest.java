package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupLdapGroupLinksDeleteFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenProviderIsNull() {
        final GitLabGroupLdapGroupLinksDeleteFilterBuilder builder =
                GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder(
                                GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder()
                                        .cn("cn")
                                        .filter("filter")
                                        .provider("provider")
                                        .build())
                        .provider(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("provider");
    }

    @Test
    void constructor_shouldRefuseBlank_whenProviderIsBlank() {
        final GitLabGroupLdapGroupLinksDeleteFilterBuilder builder =
                GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder(
                                GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder()
                                        .cn("cn")
                                        .filter("filter")
                                        .provider("provider")
                                        .build())
                        .provider(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("provider");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupLdapGroupLinksDeleteFilter filter = GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder()
                .cn("cn")
                .filter("filter")
                .provider("provider")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("cn", "cn"), Map.entry("filter", "filter"), Map.entry("provider", "provider"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabGroupLdapGroupLinksDeleteFilter filter = GitLabGroupLdapGroupLinksDeleteFilter.of("provider");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("provider", "provider"));
    }
}
