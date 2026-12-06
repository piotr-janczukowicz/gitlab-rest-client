package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabMobilePushSubscriptionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabMobilePushSubscriptionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabMobilePushSubscriptionsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabMobilePushSubscriptionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabMobilePushSubscriptionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/user/push_subscriptions",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMobilePushSubscription.class, "mobile-push-subscription.json")));

        final GitLabMobilePushSubscription result =
                call(api -> api.create(MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsCreatePayload()));

        assertThat(result).isEqualTo(MobilePushSubscriptionsCatalogFixtures.mobilePushSubscription());
        HTTP.verifyRequested(POST, "/api/v4/user/push_subscriptions");
        HTTP.verifyBody(
                POST,
                "/api/v4/user/push_subscriptions",
                GitLabApiStubSupport.json(
                        MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/user/push_subscriptions", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/user/push_subscriptions", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabMobilePushSubscriptionsApi, Object> request =
                api -> api.create(MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/user/push_subscriptions");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/user/push_subscriptions", GitLabApiStubSupport.noContent());

        run(api -> api.delete(GitLabMobilePushSubscriptionsDeleteFilter.of("device_token")));

        HTTP.verifyRequested(DELETE, "/api/v4/user/push_subscriptions");
        HTTP.verifyQueryParam(DELETE, "/api/v4/user/push_subscriptions", "device_token", "device_token");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/user/push_subscriptions");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/user/push_subscriptions", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabMobilePushSubscriptionsApi> request =
                api -> api.delete(GitLabMobilePushSubscriptionsDeleteFilter.of("device_token"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/user/push_subscriptions");
    }
}
