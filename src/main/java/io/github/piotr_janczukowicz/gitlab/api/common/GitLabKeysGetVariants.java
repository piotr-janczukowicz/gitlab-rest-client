package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitLabSshKeyWithUser.class), @JsonSubTypes.Type(GitLabDeployKeyWithUser.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitLabSshKeyWithUser.class)
public sealed interface GitLabKeysGetVariants permits GitLabSshKeyWithUser, GitLabDeployKeyWithUser {}
