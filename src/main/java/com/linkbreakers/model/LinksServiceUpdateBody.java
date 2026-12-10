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
import java.util.List;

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
 * LinksServiceUpdateBody
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class LinksServiceUpdateBody {
  public static final String SERIALIZED_NAME_DIRECTORY_ID = "directoryId";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_ID)
  @javax.annotation.Nullable
  private String directoryId;

  public static final String SERIALIZED_NAME_DIRECTORY_ID_DELETE = "directoryIdDelete";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_ID_DELETE)
  @javax.annotation.Nullable
  private Boolean directoryIdDelete;

  public static final String SERIALIZED_NAME_EXPIRED_DESTINATION = "expiredDestination";
  @SerializedName(SERIALIZED_NAME_EXPIRED_DESTINATION)
  @javax.annotation.Nullable
  private String expiredDestination;

  public static final String SERIALIZED_NAME_EXPIRED_DESTINATION_DELETE = "expiredDestinationDelete";
  @SerializedName(SERIALIZED_NAME_EXPIRED_DESTINATION_DELETE)
  @javax.annotation.Nullable
  private Boolean expiredDestinationDelete;

  public static final String SERIALIZED_NAME_EXPIRES_AT = "expiresAt";
  @SerializedName(SERIALIZED_NAME_EXPIRES_AT)
  @javax.annotation.Nullable
  private OffsetDateTime expiresAt;

  public static final String SERIALIZED_NAME_EXPIRES_AT_DELETE = "expiresAtDelete";
  @SerializedName(SERIALIZED_NAME_EXPIRES_AT_DELETE)
  @javax.annotation.Nullable
  private Boolean expiresAtDelete;

  public static final String SERIALIZED_NAME_FALLBACK_DESTINATION = "fallbackDestination";
  @SerializedName(SERIALIZED_NAME_FALLBACK_DESTINATION)
  @javax.annotation.Nullable
  private String fallbackDestination;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_PAGE_THEME_ID = "pageThemeId";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME_ID)
  @javax.annotation.Nullable
  private String pageThemeId;

  public static final String SERIALIZED_NAME_PURPOSE = "purpose";
  @SerializedName(SERIALIZED_NAME_PURPOSE)
  @javax.annotation.Nullable
  private String purpose;

  public static final String SERIALIZED_NAME_QRCODE_ENABLED = "qrcodeEnabled";
  @SerializedName(SERIALIZED_NAME_QRCODE_ENABLED)
  @javax.annotation.Nullable
  private Boolean qrcodeEnabled;

  public static final String SERIALIZED_NAME_QRCODE_TEMPLATE_ID = "qrcodeTemplateId";
  @SerializedName(SERIALIZED_NAME_QRCODE_TEMPLATE_ID)
  @javax.annotation.Nullable
  private String qrcodeTemplateId;

  public static final String SERIALIZED_NAME_QRCODE_TEMPLATE_ID_DELETE = "qrcodeTemplateIdDelete";
  @SerializedName(SERIALIZED_NAME_QRCODE_TEMPLATE_ID_DELETE)
  @javax.annotation.Nullable
  private Boolean qrcodeTemplateIdDelete;

  public static final String SERIALIZED_NAME_TAGS = "tags";
  @SerializedName(SERIALIZED_NAME_TAGS)
  @javax.annotation.Nullable
  private List<String> tags = new ArrayList<>();

  public static final String SERIALIZED_NAME_TAGS_DELETE = "tagsDelete";
  @SerializedName(SERIALIZED_NAME_TAGS_DELETE)
  @javax.annotation.Nullable
  private Boolean tagsDelete;

  public LinksServiceUpdateBody() {
  }

  public LinksServiceUpdateBody directoryId(@javax.annotation.Nullable String directoryId) {
    this.directoryId = directoryId;
    return this;
  }

  /**
   * Get directoryId
   * @return directoryId
   */
  @javax.annotation.Nullable
  public String getDirectoryId() {
    return directoryId;
  }

  public void setDirectoryId(@javax.annotation.Nullable String directoryId) {
    this.directoryId = directoryId;
  }


  public LinksServiceUpdateBody directoryIdDelete(@javax.annotation.Nullable Boolean directoryIdDelete) {
    this.directoryIdDelete = directoryIdDelete;
    return this;
  }

  /**
   * Get directoryIdDelete
   * @return directoryIdDelete
   */
  @javax.annotation.Nullable
  public Boolean getDirectoryIdDelete() {
    return directoryIdDelete;
  }

  public void setDirectoryIdDelete(@javax.annotation.Nullable Boolean directoryIdDelete) {
    this.directoryIdDelete = directoryIdDelete;
  }


  public LinksServiceUpdateBody expiredDestination(@javax.annotation.Nullable String expiredDestination) {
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


  public LinksServiceUpdateBody expiredDestinationDelete(@javax.annotation.Nullable Boolean expiredDestinationDelete) {
    this.expiredDestinationDelete = expiredDestinationDelete;
    return this;
  }

  /**
   * Remove the expired destination from this link. If true, expiredDestination is cleared and expired visitors see the built-in expired page instead.
   * @return expiredDestinationDelete
   */
  @javax.annotation.Nullable
  public Boolean getExpiredDestinationDelete() {
    return expiredDestinationDelete;
  }

  public void setExpiredDestinationDelete(@javax.annotation.Nullable Boolean expiredDestinationDelete) {
    this.expiredDestinationDelete = expiredDestinationDelete;
  }


  public LinksServiceUpdateBody expiresAt(@javax.annotation.Nullable OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
    return this;
  }

  /**
   * When the link stops resolving. Empty leaves the current value untouched. Must be in the future. Once it passes the link is removed from the workspace and only the expired destination is served.
   * @return expiresAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getExpiresAt() {
    return expiresAt;
  }

  public void setExpiresAt(@javax.annotation.Nullable OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
  }


  public LinksServiceUpdateBody expiresAtDelete(@javax.annotation.Nullable Boolean expiresAtDelete) {
    this.expiresAtDelete = expiresAtDelete;
    return this;
  }

  /**
   * Remove the expiration from this link. If true, expiresAt is cleared and the link stops expiring.
   * @return expiresAtDelete
   */
  @javax.annotation.Nullable
  public Boolean getExpiresAtDelete() {
    return expiresAtDelete;
  }

  public void setExpiresAtDelete(@javax.annotation.Nullable Boolean expiresAtDelete) {
    this.expiresAtDelete = expiresAtDelete;
  }


  public LinksServiceUpdateBody fallbackDestination(@javax.annotation.Nullable String fallbackDestination) {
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


  public LinksServiceUpdateBody name(@javax.annotation.Nullable String name) {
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


  public LinksServiceUpdateBody pageThemeId(@javax.annotation.Nullable String pageThemeId) {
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


  public LinksServiceUpdateBody purpose(@javax.annotation.Nullable String purpose) {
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


  public LinksServiceUpdateBody qrcodeEnabled(@javax.annotation.Nullable Boolean qrcodeEnabled) {
    this.qrcodeEnabled = qrcodeEnabled;
    return this;
  }

  /**
   * Turn the QR code on or off. Omit to leave it unchanged. false permanently deletes the link&#39;s QR code image and QR code design (including any customization) and empties qrcodeDesignId and qrcodeSignedUrl; already printed QR codes keep working because the shortlink does not change. true creates a new QR code design from the link&#39;s qrcodeTemplateId (or the default template) and generates the image in the background; earlier customizations are not restored.
   * @return qrcodeEnabled
   */
  @javax.annotation.Nullable
  public Boolean getQrcodeEnabled() {
    return qrcodeEnabled;
  }

  public void setQrcodeEnabled(@javax.annotation.Nullable Boolean qrcodeEnabled) {
    this.qrcodeEnabled = qrcodeEnabled;
  }


  public LinksServiceUpdateBody qrcodeTemplateId(@javax.annotation.Nullable String qrcodeTemplateId) {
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


  public LinksServiceUpdateBody qrcodeTemplateIdDelete(@javax.annotation.Nullable Boolean qrcodeTemplateIdDelete) {
    this.qrcodeTemplateIdDelete = qrcodeTemplateIdDelete;
    return this;
  }

  /**
   * Get qrcodeTemplateIdDelete
   * @return qrcodeTemplateIdDelete
   */
  @javax.annotation.Nullable
  public Boolean getQrcodeTemplateIdDelete() {
    return qrcodeTemplateIdDelete;
  }

  public void setQrcodeTemplateIdDelete(@javax.annotation.Nullable Boolean qrcodeTemplateIdDelete) {
    this.qrcodeTemplateIdDelete = qrcodeTemplateIdDelete;
  }


  public LinksServiceUpdateBody tags(@javax.annotation.Nullable List<String> tags) {
    this.tags = tags;
    return this;
  }

  public LinksServiceUpdateBody addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Set the tags to associate with the link. If a tag with the given name doesn&#39;t exist, it will be created.
   * @return tags
   */
  @javax.annotation.Nullable
  public List<String> getTags() {
    return tags;
  }

  public void setTags(@javax.annotation.Nullable List<String> tags) {
    this.tags = tags;
  }


  public LinksServiceUpdateBody tagsDelete(@javax.annotation.Nullable Boolean tagsDelete) {
    this.tagsDelete = tagsDelete;
    return this;
  }

  /**
   * Delete all tags from the link If true, all tags will be removed from the link.
   * @return tagsDelete
   */
  @javax.annotation.Nullable
  public Boolean getTagsDelete() {
    return tagsDelete;
  }

  public void setTagsDelete(@javax.annotation.Nullable Boolean tagsDelete) {
    this.tagsDelete = tagsDelete;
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
   * @return the LinksServiceUpdateBody instance itself
   */
  public LinksServiceUpdateBody putAdditionalProperty(String key, Object value) {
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
    LinksServiceUpdateBody linksServiceUpdateBody = (LinksServiceUpdateBody) o;
    return Objects.equals(this.directoryId, linksServiceUpdateBody.directoryId) &&
        Objects.equals(this.directoryIdDelete, linksServiceUpdateBody.directoryIdDelete) &&
        Objects.equals(this.expiredDestination, linksServiceUpdateBody.expiredDestination) &&
        Objects.equals(this.expiredDestinationDelete, linksServiceUpdateBody.expiredDestinationDelete) &&
        Objects.equals(this.expiresAt, linksServiceUpdateBody.expiresAt) &&
        Objects.equals(this.expiresAtDelete, linksServiceUpdateBody.expiresAtDelete) &&
        Objects.equals(this.fallbackDestination, linksServiceUpdateBody.fallbackDestination) &&
        Objects.equals(this.name, linksServiceUpdateBody.name) &&
        Objects.equals(this.pageThemeId, linksServiceUpdateBody.pageThemeId) &&
        Objects.equals(this.purpose, linksServiceUpdateBody.purpose) &&
        Objects.equals(this.qrcodeEnabled, linksServiceUpdateBody.qrcodeEnabled) &&
        Objects.equals(this.qrcodeTemplateId, linksServiceUpdateBody.qrcodeTemplateId) &&
        Objects.equals(this.qrcodeTemplateIdDelete, linksServiceUpdateBody.qrcodeTemplateIdDelete) &&
        Objects.equals(this.tags, linksServiceUpdateBody.tags) &&
        Objects.equals(this.tagsDelete, linksServiceUpdateBody.tagsDelete)&&
        Objects.equals(this.additionalProperties, linksServiceUpdateBody.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(directoryId, directoryIdDelete, expiredDestination, expiredDestinationDelete, expiresAt, expiresAtDelete, fallbackDestination, name, pageThemeId, purpose, qrcodeEnabled, qrcodeTemplateId, qrcodeTemplateIdDelete, tags, tagsDelete, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LinksServiceUpdateBody {\n");
    sb.append("    directoryId: ").append(toIndentedString(directoryId)).append("\n");
    sb.append("    directoryIdDelete: ").append(toIndentedString(directoryIdDelete)).append("\n");
    sb.append("    expiredDestination: ").append(toIndentedString(expiredDestination)).append("\n");
    sb.append("    expiredDestinationDelete: ").append(toIndentedString(expiredDestinationDelete)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("    expiresAtDelete: ").append(toIndentedString(expiresAtDelete)).append("\n");
    sb.append("    fallbackDestination: ").append(toIndentedString(fallbackDestination)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    pageThemeId: ").append(toIndentedString(pageThemeId)).append("\n");
    sb.append("    purpose: ").append(toIndentedString(purpose)).append("\n");
    sb.append("    qrcodeEnabled: ").append(toIndentedString(qrcodeEnabled)).append("\n");
    sb.append("    qrcodeTemplateId: ").append(toIndentedString(qrcodeTemplateId)).append("\n");
    sb.append("    qrcodeTemplateIdDelete: ").append(toIndentedString(qrcodeTemplateIdDelete)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    tagsDelete: ").append(toIndentedString(tagsDelete)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("directoryId", "directoryIdDelete", "expiredDestination", "expiredDestinationDelete", "expiresAt", "expiresAtDelete", "fallbackDestination", "name", "pageThemeId", "purpose", "qrcodeEnabled", "qrcodeTemplateId", "qrcodeTemplateIdDelete", "tags", "tagsDelete"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to LinksServiceUpdateBody
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!LinksServiceUpdateBody.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in LinksServiceUpdateBody is not found in the empty JSON string", LinksServiceUpdateBody.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("directoryId") != null && !jsonObj.get("directoryId").isJsonNull()) && !jsonObj.get("directoryId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `directoryId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("directoryId").toString()));
      }
      if ((jsonObj.get("expiredDestination") != null && !jsonObj.get("expiredDestination").isJsonNull()) && !jsonObj.get("expiredDestination").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `expiredDestination` to be a primitive type in the JSON string but got `%s`", jsonObj.get("expiredDestination").toString()));
      }
      if ((jsonObj.get("fallbackDestination") != null && !jsonObj.get("fallbackDestination").isJsonNull()) && !jsonObj.get("fallbackDestination").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fallbackDestination` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fallbackDestination").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("pageThemeId") != null && !jsonObj.get("pageThemeId").isJsonNull()) && !jsonObj.get("pageThemeId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pageThemeId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pageThemeId").toString()));
      }
      if ((jsonObj.get("purpose") != null && !jsonObj.get("purpose").isJsonNull()) && !jsonObj.get("purpose").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `purpose` to be a primitive type in the JSON string but got `%s`", jsonObj.get("purpose").toString()));
      }
      if ((jsonObj.get("qrcodeTemplateId") != null && !jsonObj.get("qrcodeTemplateId").isJsonNull()) && !jsonObj.get("qrcodeTemplateId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeTemplateId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeTemplateId").toString()));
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
       if (!LinksServiceUpdateBody.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'LinksServiceUpdateBody' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<LinksServiceUpdateBody> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(LinksServiceUpdateBody.class));

       return (TypeAdapter<T>) new TypeAdapter<LinksServiceUpdateBody>() {
           @Override
           public void write(JsonWriter out, LinksServiceUpdateBody value) throws IOException {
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
           public LinksServiceUpdateBody read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             LinksServiceUpdateBody instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of LinksServiceUpdateBody given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of LinksServiceUpdateBody
   * @throws IOException if the JSON string is invalid with respect to LinksServiceUpdateBody
   */
  public static LinksServiceUpdateBody fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, LinksServiceUpdateBody.class);
  }

  /**
   * Convert an instance of LinksServiceUpdateBody to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

