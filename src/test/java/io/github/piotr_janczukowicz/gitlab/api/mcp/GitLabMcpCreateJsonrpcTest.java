package io.github.piotr_janczukowicz.gitlab.api.mcp;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMcpCreateJsonrpcTest extends AbstractClosedStringEnumTest<GitLabMcpCreateJsonrpc> {

    GitLabMcpCreateJsonrpcTest() {
        super(GitLabMcpCreateJsonrpc.class, GitLabMcpCreateJsonrpc::of, GitLabMcpCreateJsonrpc::value, "unknown-value");
    }
}
