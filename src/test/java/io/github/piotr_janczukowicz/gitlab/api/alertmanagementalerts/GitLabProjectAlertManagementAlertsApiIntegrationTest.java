package io.github.piotr_janczukowicz.gitlab.api.alertmanagementalerts;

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
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectAlertManagementAlertsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectAlertManagementAlertsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectAlertManagementAlertsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectAlertManagementAlertsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectAlertManagementAlertsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorize("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/authorize");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/authorize");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAlertManagementAlertsApi> request =
                api -> api.authorize("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/authorize");
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMetricImage.class, "metric-image.json") + "]"));

        final List<GitLabMetricImage> result = call(api -> api.list("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(AlertManagementAlertsCatalogFixtures.metricImage());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMetricImage.class, "metric-image.json")));

        final GitLabMetricImage result = call(api -> api.create(
                "group/sub/project",
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(AlertManagementAlertsCatalogFixtures.metricImage());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAlertManagementAlertsApi, Object> request = api -> api.create(
                "group/sub/project",
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMetricImage.class, "metric-image.json")));

        final GitLabMetricImage result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(AlertManagementAlertsCatalogFixtures.metricImage());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAlertManagementAlertsApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMetricImage.class, "metric-image.json")));

        final GitLabMetricImage result = call(api -> api.update("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(AlertManagementAlertsCatalogFixtures.metricImage());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAlertManagementAlertsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMetricImage.class, "metric-image.json")));

        final Optional<GitLabMetricImage> result =
                call(api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(AlertManagementAlertsCatalogFixtures.metricImage());
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectAlertManagementAlertsApi, Object> request =
                api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabMetricImage> result =
                call(api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/alert_management_alerts/3000000000/metric_images/3000000000");
    }
}
