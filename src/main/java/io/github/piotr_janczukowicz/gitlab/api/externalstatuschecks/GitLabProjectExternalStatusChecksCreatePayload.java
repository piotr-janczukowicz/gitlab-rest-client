package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectExternalStatusChecksCreatePayload(
        String name,
        @Nullable String sharedSecret,
        String externalUrl,
        @Nullable List<Long> protectedBranchIds) {
    public GitLabProjectExternalStatusChecksCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(externalUrl, "externalUrl");
        protectedBranchIds = ListUtils.copy(protectedBranchIds);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code sharedSecret} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectExternalStatusChecksCreatePayload[name=" + name + ", sharedSecret=<redacted>, externalUrl="
                + externalUrl + ", protectedBranchIds=" + protectedBranchIds + "]";
    }
}
