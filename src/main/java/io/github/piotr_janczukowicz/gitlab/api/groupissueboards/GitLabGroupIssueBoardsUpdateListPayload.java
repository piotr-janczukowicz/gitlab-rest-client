package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIssueBoardsUpdateListPayload(int position) {}
