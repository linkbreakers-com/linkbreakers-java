/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.207.0
 * 
 *
 * NOTE: This class is auto generated by OpenAPI Generator (https://openapi-generator.tech).
 * https://openapi-generator.tech
 * Do not edit the class manually.
 */


package com.linkbreakers.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.linkbreakers.model.PageTheme;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.linkbreakers.JSON;

/**
 * Reusable page styling presets that help teams give every link page a consistent look.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class PageThemeTemplate {
  public static final String SERIALIZED_NAME_BADGE_SIGNED_URL = "badgeSignedUrl";
  @SerializedName(SERIALIZED_NAME_BADGE_SIGNED_URL)
  @javax.annotation.Nullable
  private String badgeSignedUrl;

  public static final String SERIALIZED_NAME_BUILT_IN = "builtIn";
  @SerializedName(SERIALIZED_NAME_BUILT_IN)
  @javax.annotation.Nullable
  private Boolean builtIn;

  public static final String SERIALIZED_NAME_COVER_SIGNED_URL = "coverSignedUrl";
  @SerializedName(SERIALIZED_NAME_COVER_SIGNED_URL)
  @javax.annotation.Nullable
  private String coverSignedUrl;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  public static final String SERIALIZED_NAME_DUPLICATED_FROM = "duplicatedFrom";
  @SerializedName(SERIALIZED_NAME_DUPLICATED_FROM)
  @javax.annotation.Nullable
  private String duplicatedFrom;

  public static final String SERIALIZED_NAME_FAQ = "faq";
  @SerializedName(SERIALIZED_NAME_FAQ)
  @javax.annotation.Nullable
  private String faq;

  public static final String SERIALIZED_NAME_FEATURED_RANK = "featuredRank";
  @SerializedName(SERIALIZED_NAME_FEATURED_RANK)
  @javax.annotation.Nullable
  private Integer featuredRank;

  public static final String SERIALIZED_NAME_FOOTER_LOGO_SIGNED_URL = "footerLogoSignedUrl";
  @SerializedName(SERIALIZED_NAME_FOOTER_LOGO_SIGNED_URL)
  @javax.annotation.Nullable
  private String footerLogoSignedUrl;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_LEARN_MORE = "learnMore";
  @SerializedName(SERIALIZED_NAME_LEARN_MORE)
  @javax.annotation.Nullable
  private String learnMore;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_OWNED = "owned";
  @SerializedName(SERIALIZED_NAME_OWNED)
  @javax.annotation.Nullable
  private Boolean owned;

  public static final String SERIALIZED_NAME_PAGE_THEME = "pageTheme";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME)
  @javax.annotation.Nullable
  private PageTheme pageTheme;

  public static final String SERIALIZED_NAME_PAGE_THEME_ID = "pageThemeId";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME_ID)
  @javax.annotation.Nullable
  private String pageThemeId;

  public static final String SERIALIZED_NAME_PUBLISHED_AT = "publishedAt";
  @SerializedName(SERIALIZED_NAME_PUBLISHED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime publishedAt;

  public static final String SERIALIZED_NAME_SLUG = "slug";
  @SerializedName(SERIALIZED_NAME_SLUG)
  @javax.annotation.Nullable
  private String slug;

  public static final String SERIALIZED_NAME_TAGS = "tags";
  @SerializedName(SERIALIZED_NAME_TAGS)
  @javax.annotation.Nullable
  private String tags;

  public static final String SERIALIZED_NAME_THUMBNAIL_PENDING_UPDATE_SINCE = "thumbnailPendingUpdateSince";
  @SerializedName(SERIALIZED_NAME_THUMBNAIL_PENDING_UPDATE_SINCE)
  @javax.annotation.Nullable
  private OffsetDateTime thumbnailPendingUpdateSince;

  public static final String SERIALIZED_NAME_THUMBNAIL_SIGNED_URL = "thumbnailSignedUrl";
  @SerializedName(SERIALIZED_NAME_THUMBNAIL_SIGNED_URL)
  @javax.annotation.Nullable
  private String thumbnailSignedUrl;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_USAGE_COUNT = "usageCount";
  @SerializedName(SERIALIZED_NAME_USAGE_COUNT)
  @javax.annotation.Nullable
  private Long usageCount;

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public PageThemeTemplate() {
  }

  public PageThemeTemplate badgeSignedUrl(@javax.annotation.Nullable String badgeSignedUrl) {
    this.badgeSignedUrl = badgeSignedUrl;
    return this;
  }

  /**
   * Signed URL for the template&#39;s badge image. Empty when the template has no badge.
   * @return badgeSignedUrl
   */
  @javax.annotation.Nullable
  public String getBadgeSignedUrl() {
    return badgeSignedUrl;
  }

  public void setBadgeSignedUrl(@javax.annotation.Nullable String badgeSignedUrl) {
    this.badgeSignedUrl = badgeSignedUrl;
  }


  public PageThemeTemplate builtIn(@javax.annotation.Nullable Boolean builtIn) {
    this.builtIn = builtIn;
    return this;
  }

  /**
   * Get builtIn
   * @return builtIn
   */
  @javax.annotation.Nullable
  public Boolean getBuiltIn() {
    return builtIn;
  }

  public void setBuiltIn(@javax.annotation.Nullable Boolean builtIn) {
    this.builtIn = builtIn;
  }


  public PageThemeTemplate coverSignedUrl(@javax.annotation.Nullable String coverSignedUrl) {
    this.coverSignedUrl = coverSignedUrl;
    return this;
  }

  /**
   * Signed URL for the template&#39;s cover image. Empty when the template has no cover.
   * @return coverSignedUrl
   */
  @javax.annotation.Nullable
  public String getCoverSignedUrl() {
    return coverSignedUrl;
  }

  public void setCoverSignedUrl(@javax.annotation.Nullable String coverSignedUrl) {
    this.coverSignedUrl = coverSignedUrl;
  }


  public PageThemeTemplate createdAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }


  public PageThemeTemplate description(@javax.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  @javax.annotation.Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }


  public PageThemeTemplate duplicatedFrom(@javax.annotation.Nullable String duplicatedFrom) {
    this.duplicatedFrom = duplicatedFrom;
    return this;
  }

  /**
   * Reference to the original public template when this template was created via import. Null for original templates.
   * @return duplicatedFrom
   */
  @javax.annotation.Nullable
  public String getDuplicatedFrom() {
    return duplicatedFrom;
  }

  public void setDuplicatedFrom(@javax.annotation.Nullable String duplicatedFrom) {
    this.duplicatedFrom = duplicatedFrom;
  }


  public PageThemeTemplate faq(@javax.annotation.Nullable String faq) {
    this.faq = faq;
    return this;
  }

  /**
   * Frequently Asked Questions about this template stored as JSON
   * @return faq
   */
  @javax.annotation.Nullable
  public String getFaq() {
    return faq;
  }

  public void setFaq(@javax.annotation.Nullable String faq) {
    this.faq = faq;
  }


  public PageThemeTemplate featuredRank(@javax.annotation.Nullable Integer featuredRank) {
    this.featuredRank = featuredRank;
    return this;
  }

  /**
   * Position among the featured templates that open the public gallery, lowest first. Absent when the template is not featured. Only Linkbreakers features templates.
   * @return featuredRank
   */
  @javax.annotation.Nullable
  public Integer getFeaturedRank() {
    return featuredRank;
  }

  public void setFeaturedRank(@javax.annotation.Nullable Integer featuredRank) {
    this.featuredRank = featuredRank;
  }


  public PageThemeTemplate footerLogoSignedUrl(@javax.annotation.Nullable String footerLogoSignedUrl) {
    this.footerLogoSignedUrl = footerLogoSignedUrl;
    return this;
  }

  /**
   * Signed URL for the template&#39;s footer logo image. Empty when the template has no footer logo.
   * @return footerLogoSignedUrl
   */
  @javax.annotation.Nullable
  public String getFooterLogoSignedUrl() {
    return footerLogoSignedUrl;
  }

  public void setFooterLogoSignedUrl(@javax.annotation.Nullable String footerLogoSignedUrl) {
    this.footerLogoSignedUrl = footerLogoSignedUrl;
  }


  public PageThemeTemplate id(@javax.annotation.Nullable String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @javax.annotation.Nullable
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nullable String id) {
    this.id = id;
  }


  public PageThemeTemplate learnMore(@javax.annotation.Nullable String learnMore) {
    this.learnMore = learnMore;
    return this;
  }

  /**
   * Extended markdown-supported content providing detailed information about the template
   * @return learnMore
   */
  @javax.annotation.Nullable
  public String getLearnMore() {
    return learnMore;
  }

  public void setLearnMore(@javax.annotation.Nullable String learnMore) {
    this.learnMore = learnMore;
  }


  public PageThemeTemplate name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  public PageThemeTemplate owned(@javax.annotation.Nullable Boolean owned) {
    this.owned = owned;
    return this;
  }

  /**
   * True when the template belongs to the caller&#39;s workspace. False for built-in templates and for community templates published by other workspaces.
   * @return owned
   */
  @javax.annotation.Nullable
  public Boolean getOwned() {
    return owned;
  }

  public void setOwned(@javax.annotation.Nullable Boolean owned) {
    this.owned = owned;
  }


  public PageThemeTemplate pageTheme(@javax.annotation.Nullable PageTheme pageTheme) {
    this.pageTheme = pageTheme;
    return this;
  }

  /**
   * Get pageTheme
   * @return pageTheme
   */
  @javax.annotation.Nullable
  public PageTheme getPageTheme() {
    return pageTheme;
  }

  public void setPageTheme(@javax.annotation.Nullable PageTheme pageTheme) {
    this.pageTheme = pageTheme;
  }


  public PageThemeTemplate pageThemeId(@javax.annotation.Nullable String pageThemeId) {
    this.pageThemeId = pageThemeId;
    return this;
  }

  /**
   * Get pageThemeId
   * @return pageThemeId
   */
  @javax.annotation.Nullable
  public String getPageThemeId() {
    return pageThemeId;
  }

  public void setPageThemeId(@javax.annotation.Nullable String pageThemeId) {
    this.pageThemeId = pageThemeId;
  }


  public PageThemeTemplate publishedAt(@javax.annotation.Nullable OffsetDateTime publishedAt) {
    this.publishedAt = publishedAt;
    return this;
  }

  /**
   * When the template was published. Null means private template, only visible to creating workspace.
   * @return publishedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getPublishedAt() {
    return publishedAt;
  }

  public void setPublishedAt(@javax.annotation.Nullable OffsetDateTime publishedAt) {
    this.publishedAt = publishedAt;
  }


  public PageThemeTemplate slug(@javax.annotation.Nullable String slug) {
    this.slug = slug;
    return this;
  }

  /**
   * Get slug
   * @return slug
   */
  @javax.annotation.Nullable
  public String getSlug() {
    return slug;
  }

  public void setSlug(@javax.annotation.Nullable String slug) {
    this.slug = slug;
  }


  public PageThemeTemplate tags(@javax.annotation.Nullable String tags) {
    this.tags = tags;
    return this;
  }

  /**
   * Get tags
   * @return tags
   */
  @javax.annotation.Nullable
  public String getTags() {
    return tags;
  }

  public void setTags(@javax.annotation.Nullable String tags) {
    this.tags = tags;
  }


  public PageThemeTemplate thumbnailPendingUpdateSince(@javax.annotation.Nullable OffsetDateTime thumbnailPendingUpdateSince) {
    this.thumbnailPendingUpdateSince = thumbnailPendingUpdateSince;
    return this;
  }

  /**
   * Get thumbnailPendingUpdateSince
   * @return thumbnailPendingUpdateSince
   */
  @javax.annotation.Nullable
  public OffsetDateTime getThumbnailPendingUpdateSince() {
    return thumbnailPendingUpdateSince;
  }

  public void setThumbnailPendingUpdateSince(@javax.annotation.Nullable OffsetDateTime thumbnailPendingUpdateSince) {
    this.thumbnailPendingUpdateSince = thumbnailPendingUpdateSince;
  }


  public PageThemeTemplate thumbnailSignedUrl(@javax.annotation.Nullable String thumbnailSignedUrl) {
    this.thumbnailSignedUrl = thumbnailSignedUrl;
    return this;
  }

  /**
   * Get thumbnailSignedUrl
   * @return thumbnailSignedUrl
   */
  @javax.annotation.Nullable
  public String getThumbnailSignedUrl() {
    return thumbnailSignedUrl;
  }

  public void setThumbnailSignedUrl(@javax.annotation.Nullable String thumbnailSignedUrl) {
    this.thumbnailSignedUrl = thumbnailSignedUrl;
  }


  public PageThemeTemplate updatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }


  public PageThemeTemplate usageCount(@javax.annotation.Nullable Long usageCount) {
    this.usageCount = usageCount;
    return this;
  }

  /**
   * Number of links in the caller&#39;s workspace whose theme was applied from this template. Drives the &#39;most used&#39; ordering in the template picker.
   * @return usageCount
   */
  @javax.annotation.Nullable
  public Long getUsageCount() {
    return usageCount;
  }

  public void setUsageCount(@javax.annotation.Nullable Long usageCount) {
    this.usageCount = usageCount;
  }


  public PageThemeTemplate workspaceId(@javax.annotation.Nullable String workspaceId) {
    this.workspaceId = workspaceId;
    return this;
  }

  /**
   * Get workspaceId
   * @return workspaceId
   */
  @javax.annotation.Nullable
  public String getWorkspaceId() {
    return workspaceId;
  }

  public void setWorkspaceId(@javax.annotation.Nullable String workspaceId) {
    this.workspaceId = workspaceId;
  }

  /**
   * A container for additional, undeclared properties.
   * This is a holder for any undeclared properties as specified with
   * the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * If the property does not already exist, create it otherwise replace it.
   *
   * @param key name of the property
   * @param value value of the property
   * @return the PageThemeTemplate instance itself
   */
  public PageThemeTemplate putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return a map of objects
   */
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key name of the property
   * @return an object
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PageThemeTemplate pageThemeTemplate = (PageThemeTemplate) o;
    return Objects.equals(this.badgeSignedUrl, pageThemeTemplate.badgeSignedUrl) &&
        Objects.equals(this.builtIn, pageThemeTemplate.builtIn) &&
        Objects.equals(this.coverSignedUrl, pageThemeTemplate.coverSignedUrl) &&
        Objects.equals(this.createdAt, pageThemeTemplate.createdAt) &&
        Objects.equals(this.description, pageThemeTemplate.description) &&
        Objects.equals(this.duplicatedFrom, pageThemeTemplate.duplicatedFrom) &&
        Objects.equals(this.faq, pageThemeTemplate.faq) &&
        Objects.equals(this.featuredRank, pageThemeTemplate.featuredRank) &&
        Objects.equals(this.footerLogoSignedUrl, pageThemeTemplate.footerLogoSignedUrl) &&
        Objects.equals(this.id, pageThemeTemplate.id) &&
        Objects.equals(this.learnMore, pageThemeTemplate.learnMore) &&
        Objects.equals(this.name, pageThemeTemplate.name) &&
        Objects.equals(this.owned, pageThemeTemplate.owned) &&
        Objects.equals(this.pageTheme, pageThemeTemplate.pageTheme) &&
        Objects.equals(this.pageThemeId, pageThemeTemplate.pageThemeId) &&
        Objects.equals(this.publishedAt, pageThemeTemplate.publishedAt) &&
        Objects.equals(this.slug, pageThemeTemplate.slug) &&
        Objects.equals(this.tags, pageThemeTemplate.tags) &&
        Objects.equals(this.thumbnailPendingUpdateSince, pageThemeTemplate.thumbnailPendingUpdateSince) &&
        Objects.equals(this.thumbnailSignedUrl, pageThemeTemplate.thumbnailSignedUrl) &&
        Objects.equals(this.updatedAt, pageThemeTemplate.updatedAt) &&
        Objects.equals(this.usageCount, pageThemeTemplate.usageCount) &&
        Objects.equals(this.workspaceId, pageThemeTemplate.workspaceId)&&
        Objects.equals(this.additionalProperties, pageThemeTemplate.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(badgeSignedUrl, builtIn, coverSignedUrl, createdAt, description, duplicatedFrom, faq, featuredRank, footerLogoSignedUrl, id, learnMore, name, owned, pageTheme, pageThemeId, publishedAt, slug, tags, thumbnailPendingUpdateSince, thumbnailSignedUrl, updatedAt, usageCount, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PageThemeTemplate {\n");
    sb.append("    badgeSignedUrl: ").append(toIndentedString(badgeSignedUrl)).append("\n");
    sb.append("    builtIn: ").append(toIndentedString(builtIn)).append("\n");
    sb.append("    coverSignedUrl: ").append(toIndentedString(coverSignedUrl)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    duplicatedFrom: ").append(toIndentedString(duplicatedFrom)).append("\n");
    sb.append("    faq: ").append(toIndentedString(faq)).append("\n");
    sb.append("    featuredRank: ").append(toIndentedString(featuredRank)).append("\n");
    sb.append("    footerLogoSignedUrl: ").append(toIndentedString(footerLogoSignedUrl)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    learnMore: ").append(toIndentedString(learnMore)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    owned: ").append(toIndentedString(owned)).append("\n");
    sb.append("    pageTheme: ").append(toIndentedString(pageTheme)).append("\n");
    sb.append("    pageThemeId: ").append(toIndentedString(pageThemeId)).append("\n");
    sb.append("    publishedAt: ").append(toIndentedString(publishedAt)).append("\n");
    sb.append("    slug: ").append(toIndentedString(slug)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    thumbnailPendingUpdateSince: ").append(toIndentedString(thumbnailPendingUpdateSince)).append("\n");
    sb.append("    thumbnailSignedUrl: ").append(toIndentedString(thumbnailSignedUrl)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    usageCount: ").append(toIndentedString(usageCount)).append("\n");
    sb.append("    workspaceId: ").append(toIndentedString(workspaceId)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("badgeSignedUrl", "builtIn", "coverSignedUrl", "createdAt", "description", "duplicatedFrom", "faq", "featuredRank", "footerLogoSignedUrl", "id", "learnMore", "name", "owned", "pageTheme", "pageThemeId", "publishedAt", "slug", "tags", "thumbnailPendingUpdateSince", "thumbnailSignedUrl", "updatedAt", "usageCount", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to PageThemeTemplate
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!PageThemeTemplate.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in PageThemeTemplate is not found in the empty JSON string", PageThemeTemplate.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("badgeSignedUrl") != null && !jsonObj.get("badgeSignedUrl").isJsonNull()) && !jsonObj.get("badgeSignedUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `badgeSignedUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("badgeSignedUrl").toString()));
      }
      if ((jsonObj.get("coverSignedUrl") != null && !jsonObj.get("coverSignedUrl").isJsonNull()) && !jsonObj.get("coverSignedUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `coverSignedUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("coverSignedUrl").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if ((jsonObj.get("duplicatedFrom") != null && !jsonObj.get("duplicatedFrom").isJsonNull()) && !jsonObj.get("duplicatedFrom").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `duplicatedFrom` to be a primitive type in the JSON string but got `%s`", jsonObj.get("duplicatedFrom").toString()));
      }
      if ((jsonObj.get("faq") != null && !jsonObj.get("faq").isJsonNull()) && !jsonObj.get("faq").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `faq` to be a primitive type in the JSON string but got `%s`", jsonObj.get("faq").toString()));
      }
      if ((jsonObj.get("footerLogoSignedUrl") != null && !jsonObj.get("footerLogoSignedUrl").isJsonNull()) && !jsonObj.get("footerLogoSignedUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `footerLogoSignedUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("footerLogoSignedUrl").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("learnMore") != null && !jsonObj.get("learnMore").isJsonNull()) && !jsonObj.get("learnMore").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `learnMore` to be a primitive type in the JSON string but got `%s`", jsonObj.get("learnMore").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the optional field `pageTheme`
      if (jsonObj.get("pageTheme") != null && !jsonObj.get("pageTheme").isJsonNull()) {
        PageTheme.validateJsonElement(jsonObj.get("pageTheme"));
      }
      if ((jsonObj.get("pageThemeId") != null && !jsonObj.get("pageThemeId").isJsonNull()) && !jsonObj.get("pageThemeId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pageThemeId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pageThemeId").toString()));
      }
      if ((jsonObj.get("slug") != null && !jsonObj.get("slug").isJsonNull()) && !jsonObj.get("slug").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `slug` to be a primitive type in the JSON string but got `%s`", jsonObj.get("slug").toString()));
      }
      if ((jsonObj.get("tags") != null && !jsonObj.get("tags").isJsonNull()) && !jsonObj.get("tags").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tags` to be a primitive type in the JSON string but got `%s`", jsonObj.get("tags").toString()));
      }
      if ((jsonObj.get("thumbnailSignedUrl") != null && !jsonObj.get("thumbnailSignedUrl").isJsonNull()) && !jsonObj.get("thumbnailSignedUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `thumbnailSignedUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("thumbnailSignedUrl").toString()));
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!PageThemeTemplate.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'PageThemeTemplate' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<PageThemeTemplate> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(PageThemeTemplate.class));

       return (TypeAdapter<T>) new TypeAdapter<PageThemeTemplate>() {
           @Override
           public void write(JsonWriter out, PageThemeTemplate value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public PageThemeTemplate read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             PageThemeTemplate instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of PageThemeTemplate given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of PageThemeTemplate
   * @throws IOException if the JSON string is invalid with respect to PageThemeTemplate
   */
  public static PageThemeTemplate fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, PageThemeTemplate.class);
  }

  /**
   * Convert an instance of PageThemeTemplate to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

