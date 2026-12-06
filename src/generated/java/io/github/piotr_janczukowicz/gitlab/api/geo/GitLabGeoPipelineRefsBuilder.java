package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoPipelineRefsBuilder {

    private List<String> pipelineRefs;

    private GitLabGeoPipelineRefsBuilder() {}

    public static GitLabGeoPipelineRefsBuilder builder() {
        return new GitLabGeoPipelineRefsBuilder();
    }

    public static GitLabGeoPipelineRefsBuilder builder(final GitLabGeoPipelineRefs from) {
        return new GitLabGeoPipelineRefsBuilder()
                .pipelineRefs(from.pipelineRefs());
    }

    public GitLabGeoPipelineRefsBuilder pipelineRefs(final List<String> pipelineRefs) {
        this.pipelineRefs = pipelineRefs;
        return this;
    }

    public GitLabGeoPipelineRefs build() {
        return new GitLabGeoPipelineRefs(pipelineRefs);
    }
}
