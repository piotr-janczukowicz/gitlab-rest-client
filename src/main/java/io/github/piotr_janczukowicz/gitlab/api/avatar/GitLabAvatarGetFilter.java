package io.github.piotr_janczukowicz.gitlab.api.avatar;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAvatarGetFilter(String email, @Nullable Long size) {
    public GitLabAvatarGetFilter {
        requireNotBlank(email, "email");
    }

    public static GitLabAvatarGetFilter of(final String email) {
        return GitLabAvatarGetFilterBuilder.builder().email(email).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("email", email)
                .value("size", size)
                .build();
    }
}
