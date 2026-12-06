package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectPagesDomainsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPagesDomainsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPagesDomainsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPagesDomainsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPagesDomainsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pages/domains?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json") + "]"));

        final List<GitLabPagesDomain> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(PagesDomainsCatalogFixtures.pagesDomain(), PagesDomainsCatalogFixtures.pagesDomain());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json")));

        final GitLabPagesDomain result = call(
                api -> api.create("group/sub/project", PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload()));

        assertThat(result).isEqualTo(PagesDomainsCatalogFixtures.pagesDomain());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains",
                GitLabApiStubSupport.json(PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesDomainsApi, Object> request =
                api -> api.create("group/sub/project", PagesDomainsCatalogFixtures.projectPagesDomainsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json")));

        final Optional<GitLabPagesDomain> result = call(api -> api.get("group/sub/project", "domain"));

        assertThat(result).contains(PagesDomainsCatalogFixtures.pagesDomain());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain", GitLabApiStubSupport.notFound());

        final Optional<GitLabPagesDomain> result = call(api -> api.get("group/sub/project", "domain"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json")));

        final GitLabPagesDomain result = call(api -> api.update(
                "group/sub/project", "domain", PagesDomainsCatalogFixtures.projectPagesDomainsUpdatePayload()));

        assertThat(result).isEqualTo(PagesDomainsCatalogFixtures.pagesDomain());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain",
                GitLabApiStubSupport.json(PagesDomainsCatalogFixtures.projectPagesDomainsUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesDomainsApi, Object> request = api -> api.update(
                "group/sub/project", "domain", PagesDomainsCatalogFixtures.projectPagesDomainsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json")));

        final GitLabPagesDomain result = call(api -> api.update("group/sub/project", "domain"));

        assertThat(result).isEqualTo(PagesDomainsCatalogFixtures.pagesDomain());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesDomainsApi, Object> request =
                api -> api.update("group/sub/project", "domain");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "domain"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPagesDomainsApi> request = api -> api.delete("group/sub/project", "domain");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain");
    }

    @Test
    void verify_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain/verify",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPagesDomain.class, "pages-domain.json")));

        final GitLabPagesDomain result = call(api -> api.verify("group/sub/project", "domain"));

        assertThat(result).isEqualTo(PagesDomainsCatalogFixtures.pagesDomain());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain/verify");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain/verify");
    }

    @Test
    void verify_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain/verify",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesDomainsApi, Object> request =
                api -> api.verify("group/sub/project", "domain");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pages/domains/domain/verify");
    }
}
