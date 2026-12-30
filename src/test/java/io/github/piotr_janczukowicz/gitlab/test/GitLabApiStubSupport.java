package io.github.piotr_janczukowicz.gitlab.test;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.CONTENT_TYPE;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;

import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClientConfiguration;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClients;
import io.github.piotr_janczukowicz.gitlab.json.GitLabJsonCodecs;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import java.nio.charset.StandardCharsets;

public final class GitLabApiStubSupport {

    private GitLabApiStubSupport() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String json(final Object value) {
        return new String(GitLabJsonCodecs.defaults().encode(value), StandardCharsets.UTF_8);
    }

    public static GitLabClient client(final StubHttpServer server) {
        final GitLabClientConfiguration configuration = GitLabClientConfiguration.builder()
                .settings(s -> s.baseUri(server.baseUri()))
                .build();
        return GitLabClients.create(AuthenticationProviders.bearer("token"), "gitlab-test/1.0", configuration);
    }

    public static String baseUrl(final StubHttpServer server) {
        final String base = server.baseUri().toString();
        return base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
    }

    public static StubHttpServer.StubResponse okJson(final String body) {
        return status(200).header(CONTENT_TYPE, "application/json").body(body.getBytes(StandardCharsets.UTF_8));
    }

    public static StubHttpServer.StubResponse noContent() {
        return status(204);
    }

    public static StubHttpServer.StubResponse notFound() {
        return status(404);
    }
}
