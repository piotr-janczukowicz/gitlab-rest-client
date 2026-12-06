package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabComplianceAndPolicySettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabComplianceAndPolicySettingsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabComplianceAndPolicySettingsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/security/compliance_policy_settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAdminSecurityPolicySetting.class, "admin-security-policy-setting.json")));

        final GitLabAdminSecurityPolicySetting result = call(GitLabComplianceAndPolicySettingsApi::get);

        assertThat(result).isEqualTo(ComplianceAndPolicySettingsCatalogFixtures.adminSecurityPolicySetting());
        HTTP.verifyRequested(GET, "/api/v4/admin/security/compliance_policy_settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/security/compliance_policy_settings");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/admin/security/compliance_policy_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabComplianceAndPolicySettingsApi, Object> request =
                GitLabComplianceAndPolicySettingsApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/admin/security/compliance_policy_settings");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/security/compliance_policy_settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAdminSecurityPolicySetting.class, "admin-security-policy-setting.json")));

        final GitLabAdminSecurityPolicySetting result = call(api ->
                api.update(ComplianceAndPolicySettingsCatalogFixtures.complianceAndPolicySettingsUpdatePayload()));

        assertThat(result).isEqualTo(ComplianceAndPolicySettingsCatalogFixtures.adminSecurityPolicySetting());
        HTTP.verifyRequested(PUT, "/api/v4/admin/security/compliance_policy_settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/security/compliance_policy_settings",
                GitLabApiStubSupport.json(
                        ComplianceAndPolicySettingsCatalogFixtures.complianceAndPolicySettingsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/admin/security/compliance_policy_settings", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/security/compliance_policy_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabComplianceAndPolicySettingsApi, Object> request = api ->
                api.update(ComplianceAndPolicySettingsCatalogFixtures.complianceAndPolicySettingsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/security/compliance_policy_settings");
    }
}
