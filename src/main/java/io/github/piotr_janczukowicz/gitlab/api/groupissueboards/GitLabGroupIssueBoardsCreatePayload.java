package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIssueBoardsCreatePayload(String name) {
    public GitLabGroupIssueBoardsCreatePayload {
        requireNonNull(name, "name");
        requireMaxLength(name, 255, "name");
    }
}
