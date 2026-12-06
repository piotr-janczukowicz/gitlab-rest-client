package io.github.piotr_janczukowicz.gitlab.api.mcp;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMcpCreatePayloadBuilder {

    private GitLabMcpCreateJsonrpc jsonrpc;
    private String method;
    private GitLabMcpCreateId id;
    private GitLabMcpCreateParams params;

    private GitLabMcpCreatePayloadBuilder() {}

    public static GitLabMcpCreatePayloadBuilder builder() {
        return new GitLabMcpCreatePayloadBuilder();
    }

    public static GitLabMcpCreatePayloadBuilder builder(final GitLabMcpCreatePayload from) {
        return new GitLabMcpCreatePayloadBuilder()
                .jsonrpc(from.jsonrpc())
                .method(from.method())
                .id(from.id())
                .params(from.params());
    }

    public GitLabMcpCreatePayloadBuilder jsonrpc(final GitLabMcpCreateJsonrpc jsonrpc) {
        this.jsonrpc = jsonrpc;
        return this;
    }

    public GitLabMcpCreatePayloadBuilder method(final String method) {
        this.method = method;
        return this;
    }

    public GitLabMcpCreatePayloadBuilder id(final GitLabMcpCreateId id) {
        this.id = id;
        return this;
    }

    public GitLabMcpCreatePayloadBuilder params(final GitLabMcpCreateParams params) {
        this.params = params;
        return this;
    }

    public GitLabMcpCreatePayload build() {
        return new GitLabMcpCreatePayload(jsonrpc, method, id, params);
    }
}
