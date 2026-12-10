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
import com.linkbreakers.model.ApiTag;
import com.linkbreakers.model.CustomDomain;
import com.linkbreakers.model.PageTheme;
import com.linkbreakers.model.QrcodeDesign;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
 * A shortlink and its QR code, with the workflow that runs when someone scans or clicks it. Holds its destination, settings and analytics metadata.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class Link {
  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_CUSTOM_DOMAIN = "customDomain";
  @SerializedName(SERIALIZED_NAME_CUSTOM_DOMAIN)
  @javax.annotation.Nullable
  private CustomDomain customDomain;

  public static final String SERIALIZED_NAME_CUSTOM_DOMAIN_ID = "customDomainId";
  @SerializedName(SERIALIZED_NAME_CUSTOM_DOMAIN_ID)
  @javax.annotation.Nullable
  private String customDomainId;

  public static final String SERIALIZED_NAME_DIRECTORY_ID = "directoryId";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_ID)
  @javax.annotation.Nullable
  private String directoryId;

  public static final String SERIALIZED_NAME_ENTRYPOINT = "entrypoint";
  @SerializedName(SERIALIZED_NAME_ENTRYPOINT)
  @javax.annotation.Nullable
  private String entrypoint;

  public static final String SERIALIZED_NAME_EVENT_COUNT = "eventCount";
  @SerializedName(SERIALIZED_NAME_EVENT_COUNT)
  @javax.annotation.Nullable
  private Long eventCount;

  public static final String SERIALIZED_NAME_EXPIRED_DESTINATION = "expiredDestination";
  @SerializedName(SERIALIZED_NAME_EXPIRED_DESTINATION)
  @javax.annotation.Nullable
  private String expiredDestination;

  public static final String SERIALIZED_NAME_EXPIRES_AT = "expiresAt";
  @SerializedName(SERIALIZED_NAME_EXPIRES_AT)
  @javax.annotation.Nullable
  private OffsetDateTime expiresAt;

  public static final String SERIALIZED_NAME_FALLBACK_DESTINATION = "fallbackDestination";
  @SerializedName(SERIALIZED_NAME_FALLBACK_DESTINATION)
  @javax.annotation.Nullable
  private String fallbackDestination;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_METADATA = "metadata";
  @SerializedName(SERIALIZED_NAME_METADATA)
  @javax.annotation.Nullable
  private Map<String, String> metadata = new HashMap<>();

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_PAGE_THEME = "pageTheme";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME)
  @javax.annotation.Nullable
  private PageTheme pageTheme;

  public static final String SERIALIZED_NAME_PAGE_THEME_ID = "pageThemeId";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME_ID)
  @javax.annotation.Nullable
  private String pageThemeId;

  public static final String SERIALIZED_NAME_PAGE_THEME_TEMPLATE_ID = "pageThemeTemplateId";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME_TEMPLATE_ID)
  @javax.annotation.Nullable
  private String pageThemeTemplateId;

  public static final String SERIALIZED_NAME_PURPOSE = "purpose";
  @SerializedName(SERIALIZED_NAME_PURPOSE)
  @javax.annotation.Nullable
  private String purpose;

  public static final String SERIALIZED_NAME_QRCODE_DESIGN = "qrcodeDesign";
  @SerializedName(SERIALIZED_NAME_QRCODE_DESIGN)
  @javax.annotation.Nullable
  private QrcodeDesign qrcodeDesign;

  public static final String SERIALIZED_NAME_QRCODE_DESIGN_ID = "qrcodeDesignId";
  @SerializedName(SERIALIZED_NAME_QRCODE_DESIGN_ID)
  @javax.annotation.Nullable
  private String qrcodeDesignId;

  public static final String SERIALIZED_NAME_QRCODE_ENABLED = "qrcodeEnabled";
  @SerializedName(SERIALIZED_NAME_QRCODE_ENABLED)
  @javax.annotation.Nullable
  private Boolean qrcodeEnabled;

  public static final String SERIALIZED_NAME_QRCODE_PENDING_UPDATE_SINCE = "qrcodePendingUpdateSince";
  @SerializedName(SERIALIZED_NAME_QRCODE_PENDING_UPDATE_SINCE)
  @javax.annotation.Nullable
  private OffsetDateTime qrcodePendingUpdateSince;

  public static final String SERIALIZED_NAME_QRCODE_SIGNED_URL = "qrcodeSignedUrl";
  @SerializedName(SERIALIZED_NAME_QRCODE_SIGNED_URL)
  @javax.annotation.Nullable
  private String qrcodeSignedUrl;

  public static final String SERIALIZED_NAME_QRCODE_TEMPLATE_ID = "qrcodeTemplateId";
  @SerializedName(SERIALIZED_NAME_QRCODE_TEMPLATE_ID)
  @javax.annotation.Nullable
  private String qrcodeTemplateId;

  public static final String SERIALIZED_NAME_SHORTLINK = "shortlink";
  @SerializedName(SERIALIZED_NAME_SHORTLINK)
  @javax.annotation.Nullable
  private String shortlink;

  public static final String SERIALIZED_NAME_TAGS = "tags";
  @SerializedName(SERIALIZED_NAME_TAGS)
  @javax.annotation.Nullable
  private List<ApiTag> tags = new ArrayList<>();

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public Link() {
  }

  public Link(
     OffsetDateTime createdAt, 
     String entrypoint, 
     Long eventCount, 
     OffsetDateTime qrcodePendingUpdateSince, 
     String qrcodeSignedUrl, 
     OffsetDateTime updatedAt
  ) {
    this();
    this.createdAt = createdAt;
    this.entrypoint = entrypoint;
    this.eventCount = eventCount;
    this.qrcodePendingUpdateSince = qrcodePendingUpdateSince;
    this.qrcodeSignedUrl = qrcodeSignedUrl;
    this.updatedAt = updatedAt;
  }

  /**
   * When the link was created.
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }



  public Link customDomain(@javax.annotation.Nullable CustomDomain customDomain) {
    this.customDomain = customDomain;
    return this;
  }

  /**
   * The custom domain that is used to access the link. Use the include parameter when available to include the custom domain in the response.
   * @return customDomain
   */
  @javax.annotation.Nullable
  public CustomDomain getCustomDomain() {
    return customDomain;
  }

  public void setCustomDomain(@javax.annotation.Nullable CustomDomain customDomain) {
    this.customDomain = customDomain;
  }


  public Link customDomainId(@javax.annotation.Nullable String customDomainId) {
    this.customDomainId = customDomainId;
    return this;
  }

  /**
   * The ID of the custom domain (UUID). This is the custom domain that is used to access the link. If not defined, the link will be accessed using the default domain.
   * @return customDomainId
   */
  @javax.annotation.Nullable
  public String getCustomDomainId() {
    return customDomainId;
  }

  public void setCustomDomainId(@javax.annotation.Nullable String customDomainId) {
    this.customDomainId = customDomainId;
  }


  public Link directoryId(@javax.annotation.Nullable String directoryId) {
    this.directoryId = directoryId;
    return this;
  }

  /**
   * The ID of the directory this link belongs to (UUID). If not set, the link is at the root level (not in any directory).
   * @return directoryId
   */
  @javax.annotation.Nullable
  public String getDirectoryId() {
    return directoryId;
  }

  public void setDirectoryId(@javax.annotation.Nullable String directoryId) {
    this.directoryId = directoryId;
  }


  /**
   * The short URL that opens the link: what its QR code holds and what you share.
   * @return entrypoint
   */
  @javax.annotation.Nullable
  public String getEntrypoint() {
    return entrypoint;
  }



  /**
   * How many times the link has been opened, by a scan or a click. This number is counted in the background: a new scan can take up to about two minutes to show here.
   * @return eventCount
   */
  @javax.annotation.Nullable
  public Long getEventCount() {
    return eventCount;
  }



  public Link expiredDestination(@javax.annotation.Nullable String expiredDestination) {
    this.expiredDestination = expiredDestination;
    return this;
  }

  /**
   * Where visitors are sent once the link has expired. Empty serves the built-in expired page instead.
   * @return expiredDestination
   */
  @javax.annotation.Nullable
  public String getExpiredDestination() {
    return expiredDestination;
  }

  public void setExpiredDestination(@javax.annotation.Nullable String expiredDestination) {
    this.expiredDestination = expiredDestination;
  }


  public Link expiresAt(@javax.annotation.Nullable OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
    return this;
  }

  /**
   * When the link stops resolving. Empty means it never expires. Must be in the future. Once it passes the link is removed from the workspace and only the expired destination is served.
   * @return expiresAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getExpiresAt() {
    return expiresAt;
  }

  public void setExpiresAt(@javax.annotation.Nullable OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
  }


  public Link fallbackDestination(@javax.annotation.Nullable String fallbackDestination) {
    this.fallbackDestination = fallbackDestination;
    return this;
  }

  /**
   * Get fallbackDestination
   * @return fallbackDestination
   */
  @javax.annotation.Nullable
  public String getFallbackDestination() {
    return fallbackDestination;
  }

  public void setFallbackDestination(@javax.annotation.Nullable String fallbackDestination) {
    this.fallbackDestination = fallbackDestination;
  }


  public Link id(@javax.annotation.Nullable String id) {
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


  public Link metadata(@javax.annotation.Nullable Map<String, String> metadata) {
    this.metadata = metadata;
    return this;
  }

  public Link putMetadataItem(String key, String metadataItem) {
    if (this.metadata == null) {
      this.metadata = new HashMap<>();
    }
    this.metadata.put(key, metadataItem);
    return this;
  }

  /**
   * A map of string key-value pairs. All values must be strings. Nested objects or arrays are not supported. Maximum of 50 keys.
   * @return metadata
   */
  @javax.annotation.Nullable
  public Map<String, String> getMetadata() {
    return metadata;
  }

  public void setMetadata(@javax.annotation.Nullable Map<String, String> metadata) {
    this.metadata = metadata;
  }


  public Link name(@javax.annotation.Nullable String name) {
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


  public Link pageTheme(@javax.annotation.Nullable PageTheme pageTheme) {
    this.pageTheme = pageTheme;
    return this;
  }

  /**
   * The page theme configuration for this link. Use the include parameter with \&quot;pageTheme\&quot; to include page theme data in the response.
   * @return pageTheme
   */
  @javax.annotation.Nullable
  public PageTheme getPageTheme() {
    return pageTheme;
  }

  public void setPageTheme(@javax.annotation.Nullable PageTheme pageTheme) {
    this.pageTheme = pageTheme;
  }


  public Link pageThemeId(@javax.annotation.Nullable String pageThemeId) {
    this.pageThemeId = pageThemeId;
    return this;
  }

  /**
   * The ID of the page theme for this link (UUID).
   * @return pageThemeId
   */
  @javax.annotation.Nullable
  public String getPageThemeId() {
    return pageThemeId;
  }

  public void setPageThemeId(@javax.annotation.Nullable String pageThemeId) {
    this.pageThemeId = pageThemeId;
  }


  public Link pageThemeTemplateId(@javax.annotation.Nullable String pageThemeTemplateId) {
    this.pageThemeTemplateId = pageThemeTemplateId;
    return this;
  }

  /**
   * The page theme template this link&#39;s styling was applied from (UUID).  Empty when the theme was styled by hand rather than taken from a template. Set when a template is applied, and unchanged by later edits, so it records where the look came from rather than what it is now.
   * @return pageThemeTemplateId
   */
  @javax.annotation.Nullable
  public String getPageThemeTemplateId() {
    return pageThemeTemplateId;
  }

  public void setPageThemeTemplateId(@javax.annotation.Nullable String pageThemeTemplateId) {
    this.pageThemeTemplateId = pageThemeTemplateId;
  }


  public Link purpose(@javax.annotation.Nullable String purpose) {
    this.purpose = purpose;
    return this;
  }

  /**
   * What the user is trying to achieve with this link, in one or two sentences.
   * @return purpose
   */
  @javax.annotation.Nullable
  public String getPurpose() {
    return purpose;
  }

  public void setPurpose(@javax.annotation.Nullable String purpose) {
    this.purpose = purpose;
  }


  public Link qrcodeDesign(@javax.annotation.Nullable QrcodeDesign qrcodeDesign) {
    this.qrcodeDesign = qrcodeDesign;
    return this;
  }

  /**
   * The custom domain that is used to access the link. Use the include parameter when available to include the custom domain in the response.
   * @return qrcodeDesign
   */
  @javax.annotation.Nullable
  public QrcodeDesign getQrcodeDesign() {
    return qrcodeDesign;
  }

  public void setQrcodeDesign(@javax.annotation.Nullable QrcodeDesign qrcodeDesign) {
    this.qrcodeDesign = qrcodeDesign;
  }


  public Link qrcodeDesignId(@javax.annotation.Nullable String qrcodeDesignId) {
    this.qrcodeDesignId = qrcodeDesignId;
    return this;
  }

  /**
   * The ID of the link design (UUID). This is the ID of the design that is used to generate the QR Code. If not defined, the design from the QR Code template will be used.
   * @return qrcodeDesignId
   */
  @javax.annotation.Nullable
  public String getQrcodeDesignId() {
    return qrcodeDesignId;
  }

  public void setQrcodeDesignId(@javax.annotation.Nullable String qrcodeDesignId) {
    this.qrcodeDesignId = qrcodeDesignId;
  }


  public Link qrcodeEnabled(@javax.annotation.Nullable Boolean qrcodeEnabled) {
    this.qrcodeEnabled = qrcodeEnabled;
    return this;
  }

  /**
   * Whether the link has a QR code. When false the link has no QR code at all: qrcodeDesignId, qrcodeDesign and qrcodeSignedUrl are empty, and the QR code design endpoints refuse the link until it is turned back on with UpdateLink.
   * @return qrcodeEnabled
   */
  @javax.annotation.Nullable
  public Boolean getQrcodeEnabled() {
    return qrcodeEnabled;
  }

  public void setQrcodeEnabled(@javax.annotation.Nullable Boolean qrcodeEnabled) {
    this.qrcodeEnabled = qrcodeEnabled;
  }


  /**
   * Since when the QR code image has been generating; empty once it is ready. Set after a design change, or after a create that did not wait for it.
   * @return qrcodePendingUpdateSince
   */
  @javax.annotation.Nullable
  public OffsetDateTime getQrcodePendingUpdateSince() {
    return qrcodePendingUpdateSince;
  }



  /**
   * The signed URL for the QR Code image. This URL eventually expires.
   * @return qrcodeSignedUrl
   */
  @javax.annotation.Nullable
  public String getQrcodeSignedUrl() {
    return qrcodeSignedUrl;
  }



  public Link qrcodeTemplateId(@javax.annotation.Nullable String qrcodeTemplateId) {
    this.qrcodeTemplateId = qrcodeTemplateId;
    return this;
  }

  /**
   * The ID of the design template (UUID). This is the template that is used to generate the first QR Code Design assigned to the link. If not defined, a default QR Code Design will be generated.
   * @return qrcodeTemplateId
   */
  @javax.annotation.Nullable
  public String getQrcodeTemplateId() {
    return qrcodeTemplateId;
  }

  public void setQrcodeTemplateId(@javax.annotation.Nullable String qrcodeTemplateId) {
    this.qrcodeTemplateId = qrcodeTemplateId;
  }


  public Link shortlink(@javax.annotation.Nullable String shortlink) {
    this.shortlink = shortlink;
    return this;
  }

  /**
   * The short link for the link. This is the path attached to the URL, one segment or several (\&quot;menu/lunch\&quot;). It can be defined by the client or generated by the system but is never null. It is unique within a custom domain or Linkbreakers default domain. On a custom domain it can be dynamic, with {name} segments that match any value and save it on the visitor (\&quot;01/09506000134352/10/{batch}\&quot;); see CreateLinkRequest.shortlink for the rules.
   * @return shortlink
   */
  @javax.annotation.Nullable
  public String getShortlink() {
    return shortlink;
  }

  public void setShortlink(@javax.annotation.Nullable String shortlink) {
    this.shortlink = shortlink;
  }


  public Link tags(@javax.annotation.Nullable List<ApiTag> tags) {
    this.tags = tags;
    return this;
  }

  public Link addTagsItem(ApiTag tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * The tags associated with the link.
   * @return tags
   */
  @javax.annotation.Nullable
  public List<ApiTag> getTags() {
    return tags;
  }

  public void setTags(@javax.annotation.Nullable List<ApiTag> tags) {
    this.tags = tags;
  }


  /**
   * When the link was last updated.
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }



  public Link workspaceId(@javax.annotation.Nullable String workspaceId) {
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
   * @return the Link instance itself
   */
  public Link putAdditionalProperty(String key, Object value) {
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
    Link link = (Link) o;
    return Objects.equals(this.createdAt, link.createdAt) &&
        Objects.equals(this.customDomain, link.customDomain) &&
        Objects.equals(this.customDomainId, link.customDomainId) &&
        Objects.equals(this.directoryId, link.directoryId) &&
        Objects.equals(this.entrypoint, link.entrypoint) &&
        Objects.equals(this.eventCount, link.eventCount) &&
        Objects.equals(this.expiredDestination, link.expiredDestination) &&
        Objects.equals(this.expiresAt, link.expiresAt) &&
        Objects.equals(this.fallbackDestination, link.fallbackDestination) &&
        Objects.equals(this.id, link.id) &&
        Objects.equals(this.metadata, link.metadata) &&
        Objects.equals(this.name, link.name) &&
        Objects.equals(this.pageTheme, link.pageTheme) &&
        Objects.equals(this.pageThemeId, link.pageThemeId) &&
        Objects.equals(this.pageThemeTemplateId, link.pageThemeTemplateId) &&
        Objects.equals(this.purpose, link.purpose) &&
        Objects.equals(this.qrcodeDesign, link.qrcodeDesign) &&
        Objects.equals(this.qrcodeDesignId, link.qrcodeDesignId) &&
        Objects.equals(this.qrcodeEnabled, link.qrcodeEnabled) &&
        Objects.equals(this.qrcodePendingUpdateSince, link.qrcodePendingUpdateSince) &&
        Objects.equals(this.qrcodeSignedUrl, link.qrcodeSignedUrl) &&
        Objects.equals(this.qrcodeTemplateId, link.qrcodeTemplateId) &&
        Objects.equals(this.shortlink, link.shortlink) &&
        Objects.equals(this.tags, link.tags) &&
        Objects.equals(this.updatedAt, link.updatedAt) &&
        Objects.equals(this.workspaceId, link.workspaceId)&&
        Objects.equals(this.additionalProperties, link.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdAt, customDomain, customDomainId, directoryId, entrypoint, eventCount, expiredDestination, expiresAt, fallbackDestination, id, metadata, name, pageTheme, pageThemeId, pageThemeTemplateId, purpose, qrcodeDesign, qrcodeDesignId, qrcodeEnabled, qrcodePendingUpdateSince, qrcodeSignedUrl, qrcodeTemplateId, shortlink, tags, updatedAt, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Link {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    customDomain: ").append(toIndentedString(customDomain)).append("\n");
    sb.append("    customDomainId: ").append(toIndentedString(customDomainId)).append("\n");
    sb.append("    directoryId: ").append(toIndentedString(directoryId)).append("\n");
    sb.append("    entrypoint: ").append(toIndentedString(entrypoint)).append("\n");
    sb.append("    eventCount: ").append(toIndentedString(eventCount)).append("\n");
    sb.append("    expiredDestination: ").append(toIndentedString(expiredDestination)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("    fallbackDestination: ").append(toIndentedString(fallbackDestination)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    pageTheme: ").append(toIndentedString(pageTheme)).append("\n");
    sb.append("    pageThemeId: ").append(toIndentedString(pageThemeId)).append("\n");
    sb.append("    pageThemeTemplateId: ").append(toIndentedString(pageThemeTemplateId)).append("\n");
    sb.append("    purpose: ").append(toIndentedString(purpose)).append("\n");
    sb.append("    qrcodeDesign: ").append(toIndentedString(qrcodeDesign)).append("\n");
    sb.append("    qrcodeDesignId: ").append(toIndentedString(qrcodeDesignId)).append("\n");
    sb.append("    qrcodeEnabled: ").append(toIndentedString(qrcodeEnabled)).append("\n");
    sb.append("    qrcodePendingUpdateSince: ").append(toIndentedString(qrcodePendingUpdateSince)).append("\n");
    sb.append("    qrcodeSignedUrl: ").append(toIndentedString(qrcodeSignedUrl)).append("\n");
    sb.append("    qrcodeTemplateId: ").append(toIndentedString(qrcodeTemplateId)).append("\n");
    sb.append("    shortlink: ").append(toIndentedString(shortlink)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("createdAt", "customDomain", "customDomainId", "directoryId", "entrypoint", "eventCount", "expiredDestination", "expiresAt", "fallbackDestination", "id", "metadata", "name", "pageTheme", "pageThemeId", "pageThemeTemplateId", "purpose", "qrcodeDesign", "qrcodeDesignId", "qrcodeEnabled", "qrcodePendingUpdateSince", "qrcodeSignedUrl", "qrcodeTemplateId", "shortlink", "tags", "updatedAt", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Link
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Link.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Link is not found in the empty JSON string", Link.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `customDomain`
      if (jsonObj.get("customDomain") != null && !jsonObj.get("customDomain").isJsonNull()) {
        CustomDomain.validateJsonElement(jsonObj.get("customDomain"));
      }
      if ((jsonObj.get("customDomainId") != null && !jsonObj.get("customDomainId").isJsonNull()) && !jsonObj.get("customDomainId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customDomainId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customDomainId").toString()));
      }
      if ((jsonObj.get("directoryId") != null && !jsonObj.get("directoryId").isJsonNull()) && !jsonObj.get("directoryId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `directoryId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("directoryId").toString()));
      }
      if ((jsonObj.get("entrypoint") != null && !jsonObj.get("entrypoint").isJsonNull()) && !jsonObj.get("entrypoint").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `entrypoint` to be a primitive type in the JSON string but got `%s`", jsonObj.get("entrypoint").toString()));
      }
      if ((jsonObj.get("expiredDestination") != null && !jsonObj.get("expiredDestination").isJsonNull()) && !jsonObj.get("expiredDestination").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `expiredDestination` to be a primitive type in the JSON string but got `%s`", jsonObj.get("expiredDestination").toString()));
      }
      if ((jsonObj.get("fallbackDestination") != null && !jsonObj.get("fallbackDestination").isJsonNull()) && !jsonObj.get("fallbackDestination").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fallbackDestination` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fallbackDestination").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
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
      if ((jsonObj.get("pageThemeTemplateId") != null && !jsonObj.get("pageThemeTemplateId").isJsonNull()) && !jsonObj.get("pageThemeTemplateId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pageThemeTemplateId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pageThemeTemplateId").toString()));
      }
      if ((jsonObj.get("purpose") != null && !jsonObj.get("purpose").isJsonNull()) && !jsonObj.get("purpose").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `purpose` to be a primitive type in the JSON string but got `%s`", jsonObj.get("purpose").toString()));
      }
      // validate the optional field `qrcodeDesign`
      if (jsonObj.get("qrcodeDesign") != null && !jsonObj.get("qrcodeDesign").isJsonNull()) {
        QrcodeDesign.validateJsonElement(jsonObj.get("qrcodeDesign"));
      }
      if ((jsonObj.get("qrcodeDesignId") != null && !jsonObj.get("qrcodeDesignId").isJsonNull()) && !jsonObj.get("qrcodeDesignId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeDesignId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeDesignId").toString()));
      }
      if ((jsonObj.get("qrcodeSignedUrl") != null && !jsonObj.get("qrcodeSignedUrl").isJsonNull()) && !jsonObj.get("qrcodeSignedUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeSignedUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeSignedUrl").toString()));
      }
      if ((jsonObj.get("qrcodeTemplateId") != null && !jsonObj.get("qrcodeTemplateId").isJsonNull()) && !jsonObj.get("qrcodeTemplateId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeTemplateId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeTemplateId").toString()));
      }
      if ((jsonObj.get("shortlink") != null && !jsonObj.get("shortlink").isJsonNull()) && !jsonObj.get("shortlink").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `shortlink` to be a primitive type in the JSON string but got `%s`", jsonObj.get("shortlink").toString()));
      }
      if (jsonObj.get("tags") != null && !jsonObj.get("tags").isJsonNull()) {
        JsonArray jsonArraytags = jsonObj.getAsJsonArray("tags");
        if (jsonArraytags != null) {
          // ensure the json data is an array
          if (!jsonObj.get("tags").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tags` to be an array in the JSON string but got `%s`", jsonObj.get("tags").toString()));
          }

          // validate the optional field `tags` (array)
          for (int i = 0; i < jsonArraytags.size(); i++) {
            ApiTag.validateJsonElement(jsonArraytags.get(i));
          };
        }
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Link.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Link' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Link> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Link.class));

       return (TypeAdapter<T>) new TypeAdapter<Link>() {
           @Override
           public void write(JsonWriter out, Link value) throws IOException {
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
           public Link read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             Link instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of Link given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Link
   * @throws IOException if the JSON string is invalid with respect to Link
   */
  public static Link fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Link.class);
  }

  /**
   * Convert an instance of Link to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

