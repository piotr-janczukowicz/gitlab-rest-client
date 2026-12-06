package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import java.util.Map;

@Generated
public final class GitLabClusterAgentsAuthorizationsCiAccessBuilder {

    private Long id;
    private GitLabProjectIdentity configProject;
    private Map<String, Object> configuration;

    private GitLabClusterAgentsAuthorizationsCiAccessBuilder() {}

    public static GitLabClusterAgentsAuthorizationsCiAccessBuilder builder() {
        return new GitLabClusterAgentsAuthorizationsCiAccessBuilder();
    }

    public static GitLabClusterAgentsAuthorizationsCiAccessBuilder builder(final GitLabClusterAgentsAuthorizationsCiAccess from) {
        return new GitLabClusterAgentsAuthorizationsCiAccessBuilder()
                .id(from.id())
                .configProject(from.configProject())
                .configuration(from.configuration());
    }

    public GitLabClusterAgentsAuthorizationsCiAccessBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentsAuthorizationsCiAccessBuilder configProject(final GitLabProjectIdentity configProject) {
        this.configProject = configProject;
        return this;
    }

    public GitLabClusterAgentsAuthorizationsCiAccessBuilder configuration(final Map<String, Object> configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitLabClusterAgentsAuthorizationsCiAccess build() {
        return new GitLabClusterAgentsAuthorizationsCiAccess(id, configProject, configuration);
    }
}
