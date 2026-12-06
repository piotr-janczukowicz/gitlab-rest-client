package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectExternalStatusChecksUpdatePayload(
        @Nullable String name,
        @Nullable String sharedSecret,
        @Nullable String externalUrl,
        @Nullable List<Long> protectedBranchIds) {
    public GitLabProjectExternalStatusChecksUpdatePayload {
        protectedBranchIds = ListUtils.copy(protectedBranchIds);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code sharedSecret} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectExternalStatusChecksUpdatePayload[name=" + name + ", sharedSecret=<redacted>, externalUrl="
                + externalUrl + ", protectedBranchIds=" + protectedBranchIds + "]";
    }
}
