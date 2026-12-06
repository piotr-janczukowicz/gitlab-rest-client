package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayload(long targetGroupId) {}
