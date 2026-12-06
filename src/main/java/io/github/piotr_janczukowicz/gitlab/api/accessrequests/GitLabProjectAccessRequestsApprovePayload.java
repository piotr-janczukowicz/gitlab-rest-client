package io.github.piotr_janczukowicz.gitlab.api.accessrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAccessRequestsApprovePayload(
        @Nullable GitLabAccessLevel accessLevel) {}
