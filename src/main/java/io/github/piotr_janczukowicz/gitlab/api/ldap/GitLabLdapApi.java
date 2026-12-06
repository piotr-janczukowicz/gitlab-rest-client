package io.github.piotr_janczukowicz.gitlab.api.ldap;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitLabLdapApi extends GitLabResourceApi {
    private static final PathTemplate LIST = PathTemplate.of("/ldap/groups");
    private static final PathTemplate LIST_BY_PROVIDER = PathTemplate.of("/ldap/{provider}/groups");
    private static final JsonType<List<GitLabLdapGroup>> LDAP_GROUP_LIST_TYPE = JsonTypes.listOf(GitLabLdapGroup.class);

    public GitLabLdapApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /ldap/groups}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabLdapGroup> list() throws IOException {
        return list(GitLabLdapListFilter.empty());
    }

    /**
     * List ({@code GET /ldap/groups}).
     *
     * @param filter the optional query parameters
     * @return the items
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabLdapGroup> list(final GitLabLdapListFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        return caller.fetch(get(LIST).withQuery(filter.toQueryParameters()), LDAP_GROUP_LIST_TYPE);
    }

    /**
     * List by provider ({@code GET /ldap/{provider}/groups}).
     *
     * @param provider the provider
     * @return the items
     * @throws IllegalArgumentException if {@code provider} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabLdapGroup> listByProvider(final String provider) throws IOException {
        return listByProvider(provider, GitLabLdapListByProviderFilter.empty());
    }

    /**
     * List by provider ({@code GET /ldap/{provider}/groups}).
     *
     * @param provider the provider
     * @param filter the optional query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code provider} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabLdapGroup> listByProvider(final String provider, final GitLabLdapListByProviderFilter filter)
            throws IOException {
        requireNotBlank(provider, "provider");
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(LIST_BY_PROVIDER, provider).withQuery(filter.toQueryParameters()), LDAP_GROUP_LIST_TYPE);
    }
}
