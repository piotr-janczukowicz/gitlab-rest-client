package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBillableMembershipAccessLevel(
        @Nullable String stringValue,
        @Nullable Integer integerValue,

        @Nullable Map<String, Object> customRole) {}
