package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAdminSecurityPolicySetting(@Nullable Long cspNamespaceId) {}
