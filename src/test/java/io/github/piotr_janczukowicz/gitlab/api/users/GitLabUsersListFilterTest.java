package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUsersListFilterTest {

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabUsersListFilter value = GitLabUsersListFilterBuilder.builder(GitLabUsersListFilterBuilder.builder()
                        .username("username")
                        .externUid("extern_uid")
                        .publicEmail("public_email")
                        .provider("provider")
                        .search("search")
                        .active(true)
                        .humans(true)
                        .external(true)
                        .blocked(true)
                        .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                        .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                        .withoutProjects(true)
                        .withoutProjectBots(true)
                        .admins(true)
                        .twoFactor("two_factor")
                        .excludeActive(true)
                        .excludeExternal(true)
                        .excludeHumans(true)
                        .excludeInternal(true)
                        .withCustomAttributes(true)
                        .customAttributes(Map.of("key", "value"))
                        .skipLdap(true)
                        .auditors(true)
                        .build())
                .customAttributes(null)
                .build();

        assertThat(value.customAttributes()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomAttributesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabUsersListFilter value = GitLabUsersListFilterBuilder.builder(GitLabUsersListFilterBuilder.builder()
                        .username("username")
                        .externUid("extern_uid")
                        .publicEmail("public_email")
                        .provider("provider")
                        .search("search")
                        .active(true)
                        .humans(true)
                        .external(true)
                        .blocked(true)
                        .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                        .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                        .withoutProjects(true)
                        .withoutProjectBots(true)
                        .admins(true)
                        .twoFactor("two_factor")
                        .excludeActive(true)
                        .excludeExternal(true)
                        .excludeHumans(true)
                        .excludeInternal(true)
                        .withCustomAttributes(true)
                        .customAttributes(Map.of("key", "value"))
                        .skipLdap(true)
                        .auditors(true)
                        .build())
                .customAttributes(values)
                .build();

        assertThat(value.customAttributes()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomAttributes_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabUsersListFilter value = GitLabUsersListFilterBuilder.builder(GitLabUsersListFilterBuilder.builder()
                        .username("username")
                        .externUid("extern_uid")
                        .publicEmail("public_email")
                        .provider("provider")
                        .search("search")
                        .active(true)
                        .humans(true)
                        .external(true)
                        .blocked(true)
                        .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                        .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                        .withoutProjects(true)
                        .withoutProjectBots(true)
                        .admins(true)
                        .twoFactor("two_factor")
                        .excludeActive(true)
                        .excludeExternal(true)
                        .excludeHumans(true)
                        .excludeInternal(true)
                        .withCustomAttributes(true)
                        .customAttributes(Map.of("key", "value"))
                        .skipLdap(true)
                        .auditors(true)
                        .build())
                .customAttributes(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customAttributes()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabUsersListFilter filter = GitLabUsersListFilterBuilder.builder()
                .username("username")
                .externUid("extern_uid")
                .publicEmail("public_email")
                .provider("provider")
                .search("search")
                .active(true)
                .humans(true)
                .external(true)
                .blocked(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .withoutProjects(true)
                .withoutProjectBots(true)
                .admins(true)
                .twoFactor("two_factor")
                .excludeActive(true)
                .excludeExternal(true)
                .excludeHumans(true)
                .excludeInternal(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .skipLdap(true)
                .auditors(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("username", "username"),
                        Map.entry("extern_uid", "extern_uid"),
                        Map.entry("public_email", "public_email"),
                        Map.entry("provider", "provider"),
                        Map.entry("search", "search"),
                        Map.entry("active", "true"),
                        Map.entry("humans", "true"),
                        Map.entry("external", "true"),
                        Map.entry("blocked", "true"),
                        Map.entry("created_after", "2026-01-01T00:00:00Z"),
                        Map.entry("created_before", "2026-01-01T00:00:00Z"),
                        Map.entry("without_projects", "true"),
                        Map.entry("without_project_bots", "true"),
                        Map.entry("admins", "true"),
                        Map.entry("two_factor", "two_factor"),
                        Map.entry("exclude_active", "true"),
                        Map.entry("exclude_external", "true"),
                        Map.entry("exclude_humans", "true"),
                        Map.entry("exclude_internal", "true"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"),
                        Map.entry("skip_ldap", "true"),
                        Map.entry("auditors", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabUsersListFilter filter =
                GitLabUsersListFilterBuilder.builder().username("username").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("username", "username"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabUsersListFilter filter = GitLabUsersListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
