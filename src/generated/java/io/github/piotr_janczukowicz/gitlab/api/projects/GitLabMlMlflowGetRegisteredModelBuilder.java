package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowGetRegisteredModelBuilder {

    private GitLabMlMlflowRegisteredModel registeredModel;

    private GitLabMlMlflowGetRegisteredModelBuilder() {}

    public static GitLabMlMlflowGetRegisteredModelBuilder builder() {
        return new GitLabMlMlflowGetRegisteredModelBuilder();
    }

    public static GitLabMlMlflowGetRegisteredModelBuilder builder(final GitLabMlMlflowGetRegisteredModel from) {
        return new GitLabMlMlflowGetRegisteredModelBuilder()
                .registeredModel(from.registeredModel());
    }

    public GitLabMlMlflowGetRegisteredModelBuilder registeredModel(final GitLabMlMlflowRegisteredModel registeredModel) {
        this.registeredModel = registeredModel;
        return this;
    }

    public GitLabMlMlflowGetRegisteredModel build() {
        return new GitLabMlMlflowGetRegisteredModel(registeredModel);
    }
}
