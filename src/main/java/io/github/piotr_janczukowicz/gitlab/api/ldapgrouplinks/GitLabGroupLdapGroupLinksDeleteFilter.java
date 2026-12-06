package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLdapGroupLinksDeleteFilter(
        @Nullable String cn, @Nullable String filter, String provider) {
    public GitLabGroupLdapGroupLinksDeleteFilter {
        requireNotBlank(provider, "provider");
    }

    public static GitLabGroupLdapGroupLinksDeleteFilter of(final String provider) {
        return GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder()
                .provider(provider)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("cn", cn)
                .text("filter", filter)
                .text("provider", provider)
                .build();
    }
}
