package io.github.piotr_janczukowicz.gitlab.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClientConfiguration;
import io.github.piotr_janczukowicz.gitlab.client.GitLabFlavor;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.internal.ClientStacks;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.jspecify.annotations.Nullable;
import org.mockito.ArgumentCaptor;

public final class GitLabApiTestClients {

    public static final URI BASE = URI.create("https://gitlab.example.test");

    private GitLabApiTestClients() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCaller caller(final HttpTransport transport) {
        return caller(transport, null);
    }

    public static GitLabCaller caller(final HttpTransport transport, final @Nullable GitLabTier tier) {
        final GitLabClientConfiguration configuration = GitLabClientConfiguration.builder()
                .settings(s -> s.baseUri(BASE))
                .flavor(GitLabFlavor.SELF_MANAGED)
                .tier(tier)
                .build();
        final GitLabClient client = ClientStacks.assemble(
                        transport,
                        AuthenticationProviders.bearer("token"),
                        "gitlab-test/1.0",
                        configuration,
                        (stack, retry, detector) -> stack)
                .build();
        return GitLabCaller.of(client);
    }

    public static HttpRequest singleRequest(final HttpTransport transport) throws IOException {
        final ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).execute(captor.capture());
        return captor.getValue();
    }

    public static String line(final HttpRequest request) {
        return request.method() + " " + request.uri().getRawPath();
    }

    public static String bodyText(final HttpRequest request) {
        return request.mapBody(bytes -> new String(bytes, StandardCharsets.UTF_8), () -> "");
    }

    public static void verifyNoRequest(final HttpTransport transport) throws IOException {
        verify(transport, never()).execute(any());
    }
}
