package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitContextEntity(
        @Nullable String token,
        @Nullable String resolvedToken,
        @Nullable String type,
        @Nullable String id,
        @Nullable Boolean found,

        @Nullable Map<String, Object> summary,
        @Nullable Map<String, Object> error,
        @Nullable Map<String, Object> expansion) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token}, {@code resolvedToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabOrbitContextEntity[token=<redacted>, resolvedToken=<redacted>, type=" + type + ", id=" + id
                + ", found=" + found + ", summary=" + summary + ", error=" + error + ", expansion=" + expansion + "]";
    }
}
