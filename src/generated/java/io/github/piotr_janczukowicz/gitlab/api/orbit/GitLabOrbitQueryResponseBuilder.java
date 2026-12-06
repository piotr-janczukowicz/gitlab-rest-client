package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrbitQueryResponseBuilder {

    private GitLabOrbitQueryResponseResult result;
    private String queryType;
    private List<String> rawQueryStrings;
    private int rowCount;

    private GitLabOrbitQueryResponseBuilder() {}

    public static GitLabOrbitQueryResponseBuilder builder() {
        return new GitLabOrbitQueryResponseBuilder();
    }

    public static GitLabOrbitQueryResponseBuilder builder(final GitLabOrbitQueryResponse from) {
        return new GitLabOrbitQueryResponseBuilder()
                .result(from.result())
                .queryType(from.queryType())
                .rawQueryStrings(from.rawQueryStrings())
                .rowCount(from.rowCount());
    }

    public GitLabOrbitQueryResponseBuilder result(final GitLabOrbitQueryResponseResult result) {
        this.result = result;
        return this;
    }

    public GitLabOrbitQueryResponseBuilder queryType(final String queryType) {
        this.queryType = queryType;
        return this;
    }

    public GitLabOrbitQueryResponseBuilder rawQueryStrings(final List<String> rawQueryStrings) {
        this.rawQueryStrings = rawQueryStrings;
        return this;
    }

    public GitLabOrbitQueryResponseBuilder rowCount(final int rowCount) {
        this.rowCount = rowCount;
        return this;
    }

    public GitLabOrbitQueryResponse build() {
        return new GitLabOrbitQueryResponse(result, queryType, rawQueryStrings, rowCount);
    }
}
