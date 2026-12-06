package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectFeatureFlagsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectFeatureFlagsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectFeatureFlagsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/feature_flags?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json") + "]"));

        final List<GitLabFeatureFlag> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(FeatureFlagsCatalogFixtures.featureFlag(), FeatureFlagsCatalogFixtures.featureFlag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json")));

        final GitLabFeatureFlag result = call(
                api -> api.create("group/sub/project", FeatureFlagsCatalogFixtures.projectFeatureFlagsCreatePayload()));

        assertThat(result).isEqualTo(FeatureFlagsCatalogFixtures.featureFlag());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags",
                GitLabApiStubSupport.json(FeatureFlagsCatalogFixtures.projectFeatureFlagsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagsApi, Object> request =
                api -> api.create("group/sub/project", FeatureFlagsCatalogFixtures.projectFeatureFlagsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags");
    }

    @Test
    void getFeatureFlagsSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabFeatureFlagSettings.class, "feature-flag-settings.json")));

        final GitLabFeatureFlagSettings result = call(api -> api.getFeatureFlagsSettings("group/sub/project"));

        assertThat(result).isEqualTo(FeatureFlagsCatalogFixtures.featureFlagSettings());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings");
    }

    @Test
    void getFeatureFlagsSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagsApi, Object> request =
                api -> api.getFeatureFlagsSettings("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings");
    }

    @Test
    void updateFeatureFlagsSetting_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabFeatureFlagSettings.class, "feature-flag-settings.json")));

        final GitLabFeatureFlagSettings result = call(api -> api.updateFeatureFlagsSetting(
                "group/sub/project",
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateFeatureFlagsSettingPayload()));

        assertThat(result).isEqualTo(FeatureFlagsCatalogFixtures.featureFlagSettings());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings",
                GitLabApiStubSupport.json(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateFeatureFlagsSettingPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateFeatureFlagsSetting_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagsApi, Object> request = api -> api.updateFeatureFlagsSetting(
                "group/sub/project", FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateFeatureFlagsSettingPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_settings");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json")));

        final Optional<GitLabFeatureFlag> result = call(api -> api.get("group/sub/project", "feature_flag_name"));

        assertThat(result).contains(FeatureFlagsCatalogFixtures.featureFlag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabFeatureFlag> result = call(api -> api.get("group/sub/project", "feature_flag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json")));

        final GitLabFeatureFlag result = call(api -> api.update(
                "group/sub/project",
                "feature_flag_name",
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdatePayload()));

        assertThat(result).isEqualTo(FeatureFlagsCatalogFixtures.featureFlag());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.json(FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagsApi, Object> request = api -> api.update(
                "group/sub/project",
                "feature_flag_name",
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json")));

        final GitLabFeatureFlag result = call(api -> api.update("group/sub/project", "feature_flag_name"));

        assertThat(result).isEqualTo(FeatureFlagsCatalogFixtures.featureFlag());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagsApi, Object> request =
                api -> api.update("group/sub/project", "feature_flag_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFeatureFlag.class, "feature-flag.json")));

        final Optional<GitLabFeatureFlag> result = call(api -> api.delete("group/sub/project", "feature_flag_name"));

        assertThat(result).contains(FeatureFlagsCatalogFixtures.featureFlag());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagsApi, Object> request =
                api -> api.delete("group/sub/project", "feature_flag_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabFeatureFlag> result = call(api -> api.delete("group/sub/project", "feature_flag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags/feature_flag_name");
    }
}
