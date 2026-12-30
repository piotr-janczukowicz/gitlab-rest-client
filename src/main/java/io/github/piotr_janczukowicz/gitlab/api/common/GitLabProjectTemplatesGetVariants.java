package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitLabLicense.class), @JsonSubTypes.Type(GitLabTemplate.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitLabTemplate.class)
public sealed interface GitLabProjectTemplatesGetVariants permits GitLabLicense, GitLabTemplate {}
