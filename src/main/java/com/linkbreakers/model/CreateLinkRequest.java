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
 * Request to create a new link.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class CreateLinkRequest {
  public static final String SERIALIZED_NAME_CONVERSION_TRACKING = "conversionTracking";
  @SerializedName(SERIALIZED_NAME_CONVERSION_TRACKING)
  @javax.annotation.Nullable
  private Boolean conversionTracking;

  public static final String SERIALIZED_NAME_CUSTOM_DOMAIN_ID = "customDomainId";
  @SerializedName(SERIALIZED_NAME_CUSTOM_DOMAIN_ID)
  @javax.annotation.Nullable
  private String customDomainId;

  public static final String SERIALIZED_NAME_DESTINATION = "destination";
  @SerializedName(SERIALIZED_NAME_DESTINATION)
  @javax.annotation.Nonnull
  private String destination;

  public static final String SERIALIZED_NAME_DIRECTORY_ID = "directoryId";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_ID)
  @javax.annotation.Nullable
  private String directoryId;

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

  public static final String SERIALIZED_NAME_PURPOSE = "purpose";
  @SerializedName(SERIALIZED_NAME_PURPOSE)
  @javax.annotation.Nullable
  private String purpose;

  public static final String SERIALIZED_NAME_QRCODE_DESIGN_ID = "qrcodeDesignId";
  @SerializedName(SERIALIZED_NAME_QRCODE_DESIGN_ID)
  @javax.annotation.Nullable
  private String qrcodeDesignId;

  public static final String SERIALIZED_NAME_QRCODE_ENABLED = "qrcodeEnabled";
  @SerializedName(SERIALIZED_NAME_QRCODE_ENABLED)
  @javax.annotation.Nullable
  private Boolean qrcodeEnabled;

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
  private List<String> tags = new ArrayList<>();

  public static final String SERIALIZED_NAME_WAIT_FOR_QRCODE = "waitForQrcode";
  @SerializedName(SERIALIZED_NAME_WAIT_FOR_QRCODE)
  @javax.annotation.Nullable
  private Boolean waitForQrcode;

  public CreateLinkRequest() {
  }

  public CreateLinkRequest conversionTracking(@javax.annotation.Nullable Boolean conversionTracking) {
    this.conversionTracking = conversionTracking;
    return this;
  }

  /**
   * Enable conversion tracking by preserving lbid in redirect URL. Forced on for a Typeform, Tally, Jotform, Paperform or Google Forms destination, whose integration matches each answer to its visitor by the lbid: false is refused there.
   * @return conversionTracking
   */
  @javax.annotation.Nullable
  public Boolean getConversionTracking() {
    return conversionTracking;
  }

  public void setConversionTracking(@javax.annotation.Nullable Boolean conversionTracking) {
    this.conversionTracking = conversionTracking;
  }


  public CreateLinkRequest customDomainId(@javax.annotation.Nullable String customDomainId) {
    this.customDomainId = customDomainId;
    return this;
  }

  /**
   * Optional custom domain ID (UUID). Leave empty to use the default domain.
   * @return customDomainId
   */
  @javax.annotation.Nullable
  public String getCustomDomainId() {
    return customDomainId;
  }

  public void setCustomDomainId(@javax.annotation.Nullable String customDomainId) {
    this.customDomainId = customDomainId;
  }


  public CreateLinkRequest destination(@javax.annotation.Nonnull String destination) {
    this.destination = destination;
    return this;
  }

  /**
   * The destination URL to shorten. This field is required.
   * @return destination
   */
  @javax.annotation.Nonnull
  public String getDestination() {
    return destination;
  }

  public void setDestination(@javax.annotation.Nonnull String destination) {
    this.destination = destination;
  }


  public CreateLinkRequest directoryId(@javax.annotation.Nullable String directoryId) {
    this.directoryId = directoryId;
    return this;
  }

  /**
   * Directory to organize this link into. If empty, link is created at root level.
   * @return directoryId
   */
  @javax.annotation.Nullable
  public String getDirectoryId() {
    return directoryId;
  }

  public void setDirectoryId(@javax.annotation.Nullable String directoryId) {
    this.directoryId = directoryId;
  }


  public CreateLinkRequest expiredDestination(@javax.annotation.Nullable String expiredDestination) {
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


  public CreateLinkRequest expiresAt(@javax.annotation.Nullable OffsetDateTime expiresAt) {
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


  public CreateLinkRequest fallbackDestination(@javax.annotation.Nullable String fallbackDestination) {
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


  public CreateLinkRequest id(@javax.annotation.Nullable String id) {
    this.id = id;
    return this;
  }

  /**
   * The id to give the link (UUID), to know it before the link exists. Left out, one is generated.
   * @return id
   */
  @javax.annotation.Nullable
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nullable String id) {
    this.id = id;
  }


  public CreateLinkRequest metadata(@javax.annotation.Nullable Map<String, String> metadata) {
    this.metadata = metadata;
    return this;
  }

  public CreateLinkRequest putMetadataItem(String key, String metadataItem) {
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


  public CreateLinkRequest name(@javax.annotation.Nullable String name) {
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


  public CreateLinkRequest purpose(@javax.annotation.Nullable String purpose) {
    this.purpose = purpose;
    return this;
  }

  /**
   * What the user is trying to achieve with this link, in one or two sentences. The link&#39;s assistant conversations read it as context, so it is restated whenever the workflow changes shape.
   * @return purpose
   */
  @javax.annotation.Nullable
  public String getPurpose() {
    return purpose;
  }

  public void setPurpose(@javax.annotation.Nullable String purpose) {
    this.purpose = purpose;
  }


  public CreateLinkRequest qrcodeDesignId(@javax.annotation.Nullable String qrcodeDesignId) {
    this.qrcodeDesignId = qrcodeDesignId;
    return this;
  }

  /**
   * The QR Code design ID (UUID).
   * @return qrcodeDesignId
   */
  @javax.annotation.Nullable
  public String getQrcodeDesignId() {
    return qrcodeDesignId;
  }

  public void setQrcodeDesignId(@javax.annotation.Nullable String qrcodeDesignId) {
    this.qrcodeDesignId = qrcodeDesignId;
  }


  public CreateLinkRequest qrcodeEnabled(@javax.annotation.Nullable Boolean qrcodeEnabled) {
    this.qrcodeEnabled = qrcodeEnabled;
    return this;
  }

  /**
   * Whether the link has a QR code. Defaults to true. When false, the link is created without any QR code: no QR code design is created, no image is generated, qrcodeDesignId stays empty and qrcodeSignedUrl is never set. The shortlink and workflow are unaffected. qrcodeTemplateId is still stored and used if the QR code is turned on later. Cannot be combined with qrcodeDesignId or waitForQrcode&#x3D;true.
   * @return qrcodeEnabled
   */
  @javax.annotation.Nullable
  public Boolean getQrcodeEnabled() {
    return qrcodeEnabled;
  }

  public void setQrcodeEnabled(@javax.annotation.Nullable Boolean qrcodeEnabled) {
    this.qrcodeEnabled = qrcodeEnabled;
  }


  public CreateLinkRequest qrcodeTemplateId(@javax.annotation.Nullable String qrcodeTemplateId) {
    this.qrcodeTemplateId = qrcodeTemplateId;
    return this;
  }

  /**
   * Get qrcodeTemplateId
   * @return qrcodeTemplateId
   */
  @javax.annotation.Nullable
  public String getQrcodeTemplateId() {
    return qrcodeTemplateId;
  }

  public void setQrcodeTemplateId(@javax.annotation.Nullable String qrcodeTemplateId) {
    this.qrcodeTemplateId = qrcodeTemplateId;
  }


  public CreateLinkRequest shortlink(@javax.annotation.Nullable String shortlink) {
    this.shortlink = shortlink;
    return this;
  }

  /**
   * The shortlink (URL slug) for the link. If not given, a unique one is generated by the system. It can span several path segments (\&quot;menu/lunch\&quot;); the segment \&quot;steps\&quot; is reserved.  Dynamic slugs: on a custom domain (customDomainId set), a segment written {name} matches any value in that place, so one link answers every address of that shape and each visit saves the value on the visitor as the attribute \&quot;name\&quot;, usable in workflow conditions and visitor data from the first step. A variable fills a whole segment and its name starts with a lowercase letter, then lowercase letters, digits or underscores, up to 40 characters. \&quot;p/{serial}\&quot; answers /p/A1B2C3 and saves serial&#x3D;A1B2C3; \&quot;01/09506000134352/10/{batch}\&quot; answers every batch of a GS1 Digital Link. A link with a fixed slug always wins over a dynamic one for the same address. Errors: DYNAMIC_SLUG_NEEDS_CUSTOM_DOMAIN without a custom domain, DYNAMIC_SLUG_DUPLICATE_VARIABLE when a name appears twice, and DYNAMIC_SLUG_OVERLAPS when another dynamic slug of the domain already matches the same addresses. The link&#39;s own QR code encodes the variables literally; render the codes to print, one per value, with POST /v1/links/{id}/qrcode-images:render.
   * @return shortlink
   */
  @javax.annotation.Nullable
  public String getShortlink() {
    return shortlink;
  }

  public void setShortlink(@javax.annotation.Nullable String shortlink) {
    this.shortlink = shortlink;
  }


  public CreateLinkRequest tags(@javax.annotation.Nullable List<String> tags) {
    this.tags = tags;
    return this;
  }

  public CreateLinkRequest addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * List of tags to associate with the link. If a tag doesn&#39;t exist, it will be created.
   * @return tags
   */
  @javax.annotation.Nullable
  public List<String> getTags() {
    return tags;
  }

  public void setTags(@javax.annotation.Nullable List<String> tags) {
    this.tags = tags;
  }


  public CreateLinkRequest waitForQrcode(@javax.annotation.Nullable Boolean waitForQrcode) {
    this.waitForQrcode = waitForQrcode;
    return this;
  }

  /**
   * Wait for the QR code image before answering, and return its URL in qrcodeSignedUrl. The wait is bounded by the request&#39;s time limit of a few seconds, and a single link&#39;s image is normally ready well within it. When the wait runs out, mostly past the first few links of a bulk request, the link is still created and its image is generated in the background: qrcodeSignedUrl is then empty and qrcodePendingUpdateSince is set. Poll GET /v1/links/{id}?include&#x3D;qrcodeSignedUrl until qrcodeSignedUrl is filled, usually within seconds. Cannot be combined with qrcodeEnabled&#x3D;false.
   * @return waitForQrcode
   */
  @javax.annotation.Nullable
  public Boolean getWaitForQrcode() {
    return waitForQrcode;
  }

  public void setWaitForQrcode(@javax.annotation.Nullable Boolean waitForQrcode) {
    this.waitForQrcode = waitForQrcode;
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
   * @return the CreateLinkRequest instance itself
   */
  public CreateLinkRequest putAdditionalProperty(String key, Object value) {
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
    CreateLinkRequest createLinkRequest = (CreateLinkRequest) o;
    return Objects.equals(this.conversionTracking, createLinkRequest.conversionTracking) &&
        Objects.equals(this.customDomainId, createLinkRequest.customDomainId) &&
        Objects.equals(this.destination, createLinkRequest.destination) &&
        Objects.equals(this.directoryId, createLinkRequest.directoryId) &&
        Objects.equals(this.expiredDestination, createLinkRequest.expiredDestination) &&
        Objects.equals(this.expiresAt, createLinkRequest.expiresAt) &&
        Objects.equals(this.fallbackDestination, createLinkRequest.fallbackDestination) &&
        Objects.equals(this.id, createLinkRequest.id) &&
        Objects.equals(this.metadata, createLinkRequest.metadata) &&
        Objects.equals(this.name, createLinkRequest.name) &&
        Objects.equals(this.purpose, createLinkRequest.purpose) &&
        Objects.equals(this.qrcodeDesignId, createLinkRequest.qrcodeDesignId) &&
        Objects.equals(this.qrcodeEnabled, createLinkRequest.qrcodeEnabled) &&
        Objects.equals(this.qrcodeTemplateId, createLinkRequest.qrcodeTemplateId) &&
        Objects.equals(this.shortlink, createLinkRequest.shortlink) &&
        Objects.equals(this.tags, createLinkRequest.tags) &&
        Objects.equals(this.waitForQrcode, createLinkRequest.waitForQrcode)&&
        Objects.equals(this.additionalProperties, createLinkRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(conversionTracking, customDomainId, destination, directoryId, expiredDestination, expiresAt, fallbackDestination, id, metadata, name, purpose, qrcodeDesignId, qrcodeEnabled, qrcodeTemplateId, shortlink, tags, waitForQrcode, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateLinkRequest {\n");
    sb.append("    conversionTracking: ").append(toIndentedString(conversionTracking)).append("\n");
    sb.append("    customDomainId: ").append(toIndentedString(customDomainId)).append("\n");
    sb.append("    destination: ").append(toIndentedString(destination)).append("\n");
    sb.append("    directoryId: ").append(toIndentedString(directoryId)).append("\n");
    sb.append("    expiredDestination: ").append(toIndentedString(expiredDestination)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("    fallbackDestination: ").append(toIndentedString(fallbackDestination)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    purpose: ").append(toIndentedString(purpose)).append("\n");
    sb.append("    qrcodeDesignId: ").append(toIndentedString(qrcodeDesignId)).append("\n");
    sb.append("    qrcodeEnabled: ").append(toIndentedString(qrcodeEnabled)).append("\n");
    sb.append("    qrcodeTemplateId: ").append(toIndentedString(qrcodeTemplateId)).append("\n");
    sb.append("    shortlink: ").append(toIndentedString(shortlink)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    waitForQrcode: ").append(toIndentedString(waitForQrcode)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("conversionTracking", "customDomainId", "destination", "directoryId", "expiredDestination", "expiresAt", "fallbackDestination", "id", "metadata", "name", "purpose", "qrcodeDesignId", "qrcodeEnabled", "qrcodeTemplateId", "shortlink", "tags", "waitForQrcode"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("destination"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateLinkRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateLinkRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreateLinkRequest is not found in the empty JSON string", CreateLinkRequest.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateLinkRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customDomainId") != null && !jsonObj.get("customDomainId").isJsonNull()) && !jsonObj.get("customDomainId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customDomainId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customDomainId").toString()));
      }
      if (!jsonObj.get("destination").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `destination` to be a primitive type in the JSON string but got `%s`", jsonObj.get("destination").toString()));
      }
      if ((jsonObj.get("directoryId") != null && !jsonObj.get("directoryId").isJsonNull()) && !jsonObj.get("directoryId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `directoryId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("directoryId").toString()));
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
      if ((jsonObj.get("purpose") != null && !jsonObj.get("purpose").isJsonNull()) && !jsonObj.get("purpose").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `purpose` to be a primitive type in the JSON string but got `%s`", jsonObj.get("purpose").toString()));
      }
      if ((jsonObj.get("qrcodeDesignId") != null && !jsonObj.get("qrcodeDesignId").isJsonNull()) && !jsonObj.get("qrcodeDesignId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeDesignId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeDesignId").toString()));
      }
      if ((jsonObj.get("qrcodeTemplateId") != null && !jsonObj.get("qrcodeTemplateId").isJsonNull()) && !jsonObj.get("qrcodeTemplateId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeTemplateId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeTemplateId").toString()));
      }
      if ((jsonObj.get("shortlink") != null && !jsonObj.get("shortlink").isJsonNull()) && !jsonObj.get("shortlink").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `shortlink` to be a primitive type in the JSON string but got `%s`", jsonObj.get("shortlink").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("tags") != null && !jsonObj.get("tags").isJsonNull() && !jsonObj.get("tags").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tags` to be an array in the JSON string but got `%s`", jsonObj.get("tags").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateLinkRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateLinkRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateLinkRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateLinkRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateLinkRequest>() {
           @Override
           public void write(JsonWriter out, CreateLinkRequest value) throws IOException {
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
           public CreateLinkRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             CreateLinkRequest instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of CreateLinkRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CreateLinkRequest
   * @throws IOException if the JSON string is invalid with respect to CreateLinkRequest
   */
  public static CreateLinkRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CreateLinkRequest.class);
  }

  /**
   * Convert an instance of CreateLinkRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

