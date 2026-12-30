package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitLabCiJob.class), @JsonSubTypes.Type(GitLabCiBridge.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitLabProjectJobsPlayVariantsUnknown.class)
public sealed interface GitLabProjectJobsPlayVariants
        permits GitLabCiJob, GitLabCiBridge, GitLabProjectJobsPlayVariantsUnknown {}
