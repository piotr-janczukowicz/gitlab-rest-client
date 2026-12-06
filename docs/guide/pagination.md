# Pagination

Next: [Immutability](immutability.md) · [Guide index](README.md)

A list operation returns a `GitLabPage<T>`: one HTTP page of results, and the means to reach the rest. GitLab pages in two
ways, and the operation decides which one you get.

| Kind | Request | Notes |
|---|---|---|
| Offset | `GitLabPageRequest.byPage()` | The default. The next page is the `Link` header's `rel="next"`; `X-Next-Page` is a fallback only when there is no `Link` header |
| Keyset | `GitLabKeysetRequest.of(orderBy, sort)` | Only for the few operations GitLab offers it on; `order_by` and `sort` are required. Faster on large collections, and the way past the depth limit of offset pages |

```java
GitLabPage<GitLabIssue> page = gitLab.issues().project().list("my-group/my-project");

List<GitLabIssue> first = page.items();       // this HTTP page
List<GitLabIssue> every = page.all();         // follows the Link header to the end
Stream<GitLabIssue> lazy = page.stream();     // fetches the next page when it is needed
```

`forEachPage(...)` hands each `GitLabPage` to a consumer, and `pages()` streams the pages; `next()` steps one page at a time.
A walk only goes forward: once `all()`, `stream()` or `forEachPage(...)` has read past a page, that page throws
`IllegalStateException` if you advance it again. `all()` is all or nothing: if a later page fails, the items already read
are discarded, so use `forEachPage(...)` to keep them. A stream reports a failed request as an `UncheckedIOException`.

- **Page size.** `perPage` of the client's `PaginationConfiguration` sets `per_page`, 100 by default; GitLab caps it at
  100. A request can set its own size, such as `GitLabPageNumberRequest.of(1, 50)`, and `GitLabPageRequest.none()` sends no
  paging parameter at all.
- **Page cap.** There is none by default, so `all()` and an unbounded `stream()` read every page, one request each, and
  hold what they collect in memory. `maxPages` stops a walk that would never end, and `unlimitedPages()` removes the cap.
  Reaching it throws `PaginationLimitExceededException`.
- **Offset depth.** GitLab limits how deep offset pages go on endpoints that also offer keyset; a walk past the limit fails
  with GitLab's own error. Keyset is the way past it.
- **Safety.** A `Link` that leaves the API origin, or a page that repeats, fails the walk with a `PaginationException`.
  Asking for a kind of request that the operation does not offer, such as keyset on an offset-only list, throws
  `IllegalArgumentException` before anything is sent.
- **A page is not thread-safe.** Do not share one between threads.
