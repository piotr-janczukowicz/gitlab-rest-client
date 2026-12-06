package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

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
class GitLabProjectFreezePeriodsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectFreezePeriodsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectFreezePeriodsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json") + "]"));

        final List<GitLabFreezePeriod> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        FreezePeriodsCatalogFixtures.freezePeriod(), FreezePeriodsCatalogFixtures.freezePeriod());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json")));

        final GitLabFreezePeriod result = call(api ->
                api.create("group/sub/project", FreezePeriodsCatalogFixtures.projectFreezePeriodsCreatePayload()));

        assertThat(result).isEqualTo(FreezePeriodsCatalogFixtures.freezePeriod());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods",
                GitLabApiStubSupport.json(FreezePeriodsCatalogFixtures.projectFreezePeriodsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFreezePeriodsApi, Object> request = api ->
                api.create("group/sub/project", FreezePeriodsCatalogFixtures.projectFreezePeriodsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json")));

        final Optional<GitLabFreezePeriod> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(FreezePeriodsCatalogFixtures.freezePeriod());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabFreezePeriod> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json")));

        final GitLabFreezePeriod result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, FreezePeriodsCatalogFixtures.projectFreezePeriodsUpdatePayload()));

        assertThat(result).isEqualTo(FreezePeriodsCatalogFixtures.freezePeriod());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.json(FreezePeriodsCatalogFixtures.projectFreezePeriodsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFreezePeriodsApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, FreezePeriodsCatalogFixtures.projectFreezePeriodsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json")));

        final GitLabFreezePeriod result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(FreezePeriodsCatalogFixtures.freezePeriod());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFreezePeriodsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabFreezePeriod.class, "freeze-period.json")));

        final Optional<GitLabFreezePeriod> result = call(api -> api.delete("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(FreezePeriodsCatalogFixtures.freezePeriod());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFreezePeriodsApi, Object> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabFreezePeriod> result = call(api -> api.delete("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/freeze_periods/3000000000");
    }
}
