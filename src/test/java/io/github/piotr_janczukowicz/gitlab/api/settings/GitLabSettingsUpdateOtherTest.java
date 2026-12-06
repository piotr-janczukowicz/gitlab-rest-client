package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateOtherTest {

    @Test
    void constructor_shouldCopyAssetProxyWhitelist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .assetProxyWhitelist(source)
                .build();

        source.clear();

        assertThat(value.assetProxyWhitelist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAssetProxyAllowlist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .assetProxyAllowlist(source)
                .build();

        source.clear();

        assertThat(value.assetProxyAllowlist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyDisabledOauthSignInSources_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .disabledOauthSignInSources(source)
                .build();

        source.clear();

        assertThat(value.disabledOauthSignInSources()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyDomainDenylist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .domainDenylist(source)
                .build();

        source.clear();

        assertThat(value.domainDenylist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyDomainAllowlist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .domainAllowlist(source)
                .build();

        source.clear();

        assertThat(value.domainAllowlist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyOutboundLocalRequestsWhitelist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .outboundLocalRequestsWhitelist(source)
                .build();

        source.clear();

        assertThat(value.outboundLocalRequestsWhitelist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyIframeRenderingAllowlist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .iframeRenderingAllowlist(source)
                .build();

        source.clear();

        assertThat(value.iframeRenderingAllowlist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyImportSources_whenSourceChanges() {
        final List<GitLabSettingsUpdateImportSource> source =
                new ArrayList<>(List.of(GitLabSettingsUpdateImportSource.GITHUB));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .importSources(source)
                .build();

        source.clear();

        assertThat(value.importSources()).isEqualTo(List.of(GitLabSettingsUpdateImportSource.GITHUB));
    }

    @Test
    void constructor_shouldRefuse_whenO11yProvisionerApiKeyIsTooLong() {
        final GitLabSettingsUpdateOtherBuilder builder = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .o11yProvisionerApiKey("x".repeat(511));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenO11yProvisionerApiKeyHasTheMaximumLength() {
        final GitLabSettingsUpdateOtherBuilder builder = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .o11yProvisionerApiKey("x".repeat(510));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenO11yProvisionerUrlIsTooLong() {
        final GitLabSettingsUpdateOtherBuilder builder = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .o11yProvisionerUrl("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenO11yProvisionerUrlHasTheMaximumLength() {
        final GitLabSettingsUpdateOtherBuilder builder = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .o11yProvisionerUrl("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyRepositoryStoragesWeighted_whenSourceChanges() {
        final Map<String, Integer> source = new HashMap<>(Map.of("key", 1));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .repositoryStoragesWeighted(source)
                .build();

        source.clear();

        assertThat(value.repositoryStoragesWeighted()).isEqualTo(Map.of("key", 1));
    }

    @Test
    void constructor_shouldCopyRestrictedVisibilityLevels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .restrictedVisibilityLevels(source)
                .build();

        source.clear();

        assertThat(value.restrictedVisibilityLevels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyValidRunnerRegistrars_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .validRunnerRegistrars(source)
                .build();

        source.clear();

        assertThat(value.validRunnerRegistrars()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenAkismetApiKeyIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .akismetApiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("akismetApiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.akismetApiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenAssetProxySecretKeyIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .assetProxySecretKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("assetProxySecretKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.assetProxySecretKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenDisablePasswordAuthenticationForUsersWithSsoIdentitiesIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .disablePasswordAuthenticationForUsersWithSsoIdentities("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("disablePasswordAuthenticationForUsersWithSsoIdentities=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.disablePasswordAuthenticationForUsersWithSsoIdentities())
                    .isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenEksSecretAccessKeyIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .eksSecretAccessKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("eksSecretAccessKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.eksSecretAccessKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenO11yProvisionerApiKeyIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .o11yProvisionerApiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("o11yProvisionerApiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.o11yProvisionerApiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordLowercaseRequiredIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .passwordLowercaseRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordLowercaseRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordLowercaseRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordNumberRequiredIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .passwordNumberRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordNumberRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordNumberRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordSymbolRequiredIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .passwordSymbolRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordSymbolRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordSymbolRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordUppercaseRequiredIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .passwordUppercaseRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordUppercaseRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordUppercaseRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPersonalAccessTokenPrefixIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .personalAccessTokenPrefix("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("personalAccessTokenPrefix=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.personalAccessTokenPrefix()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenRecaptchaPrivateKeyIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .recaptchaPrivateKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("recaptchaPrivateKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.recaptchaPrivateKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSpamCheckApiKeyIsACredential() {
        final GitLabSettingsUpdateOther value = GitLabSettingsUpdateOtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOther())
                .spamCheckApiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("spamCheckApiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.spamCheckApiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
