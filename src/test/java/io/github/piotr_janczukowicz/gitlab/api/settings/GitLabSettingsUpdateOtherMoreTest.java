package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateOtherMoreTest {

    @Test
    void constructor_shouldCopyJiraConnectDomainAllowlist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .jiraConnectDomainAllowlist(source)
                .build();

        source.clear();

        assertThat(value.jiraConnectDomainAllowlist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenGitRateLimitUsersAllowlistHasTooManyItems() {
        final GitLabSettingsUpdateOtherMoreBuilder builder = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .gitRateLimitUsersAllowlist(
                        IntStream.rangeClosed(0, 100).mapToObj(i -> "item-" + i).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveGitRateLimitUsersAllowlistNull_whenGitRateLimitUsersAllowlistIsNull() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .gitRateLimitUsersAllowlist(null)
                .build();

        assertThat(value.gitRateLimitUsersAllowlist()).isNull();
    }

    @Test
    void constructor_shouldCopyGitRateLimitUsersAllowlist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .gitRateLimitUsersAllowlist(source)
                .build();

        source.clear();

        assertThat(value.gitRateLimitUsersAllowlist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenGitRateLimitUsersAlertlistHasTooManyItems() {
        final GitLabSettingsUpdateOtherMoreBuilder builder = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .gitRateLimitUsersAlertlist(
                        IntStream.rangeClosed(0, 100).mapToObj(i -> i + 1L).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveGitRateLimitUsersAlertlistNull_whenGitRateLimitUsersAlertlistIsNull() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .gitRateLimitUsersAlertlist(null)
                .build();

        assertThat(value.gitRateLimitUsersAlertlist()).isNull();
    }

    @Test
    void constructor_shouldCopyGitRateLimitUsersAlertlist_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .gitRateLimitUsersAlertlist(source)
                .build();

        source.clear();

        assertThat(value.gitRateLimitUsersAlertlist()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenAiActionApiRateLimitIsBelowTheMinimum() {
        final GitLabSettingsUpdateOtherMoreBuilder builder = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .aiActionApiRateLimit(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAiActionApiRateLimitIsTheMinimum() {
        final GitLabSettingsUpdateOtherMoreBuilder builder = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .aiActionApiRateLimit(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyCodeDropdownCustomClients_whenSourceChanges() {
        final List<GitLabSettingsUpdateCodeDropdownCustomClient> source =
                new ArrayList<>(List.of(SettingsCatalogFixtures.settingsUpdateCodeDropdownCustomClient()));
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .codeDropdownCustomClients(source)
                .build();

        source.clear();

        assertThat(value.codeDropdownCustomClients())
                .isEqualTo(List.of(SettingsCatalogFixtures.settingsUpdateCodeDropdownCustomClient()));
    }

    @Test
    void constructor_shouldLeaveResourceUsageLimitsNull_whenResourceUsageLimitsIsNull() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .resourceUsageLimits(null)
                .build();

        assertThat(value.resourceUsageLimits()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenResourceUsageLimitsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .resourceUsageLimits(values)
                .build();

        assertThat(value.resourceUsageLimits()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyResourceUsageLimits_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .resourceUsageLimits(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.resourceUsageLimits()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toString_shouldMaskTheValue_whenMailgunSigningKeyIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .mailgunSigningKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("mailgunSigningKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.mailgunSigningKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSlackAppSecretIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .slackAppSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("slackAppSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.slackAppSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSlackAppSigningSecretIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .slackAppSigningSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("slackAppSigningSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.slackAppSigningSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSlackAppVerificationTokenIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .slackAppVerificationToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("slackAppVerificationToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.slackAppVerificationToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenResourceAccessTokenNotifyInheritedIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .resourceAccessTokenNotifyInherited("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("resourceAccessTokenNotifyInherited=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.resourceAccessTokenNotifyInherited()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenMinimumPasswordLengthIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .minimumPasswordLength("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("minimumPasswordLength=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.minimumPasswordLength()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenEnforceGranularTokensIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .enforceGranularTokens("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("enforceGranularTokens=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.enforceGranularTokens()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenInactiveResourceAccessTokensDeleteAfterDaysIsACredential() {
        final GitLabSettingsUpdateOtherMore value = GitLabSettingsUpdateOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherMore())
                .inactiveResourceAccessTokensDeleteAfterDays("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("inactiveResourceAccessTokensDeleteAfterDays=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.inactiveResourceAccessTokensDeleteAfterDays())
                    .isEqualTo("s3cr3t-pr0be");
        });
    }
}
