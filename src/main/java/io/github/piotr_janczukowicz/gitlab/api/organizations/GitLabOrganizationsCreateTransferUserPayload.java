package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganizationsCreateTransferUserPayload(List<Long> userIds) {
    public GitLabOrganizationsCreateTransferUserPayload {
        userIds = ListUtils.copyOf(requireSizeAtMost(userIds, 50, "userIds"), "userIds");
    }
}
