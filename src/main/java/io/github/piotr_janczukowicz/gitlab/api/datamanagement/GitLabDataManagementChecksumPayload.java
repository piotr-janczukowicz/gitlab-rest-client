package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDataManagementChecksumPayload(
        @Nullable List<String> identifiers, @Nullable GitLabDataManagementChecksumState checksumState) {

    public GitLabDataManagementChecksumPayload {
        identifiers = ListUtils.copy(identifiers);
    }
}
