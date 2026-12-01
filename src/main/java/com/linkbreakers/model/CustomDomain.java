/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.205.2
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
 * A branded hostname, such as qr.example.com, that the workspace&#39;s links and QR codes resolve under. Carries its DNS verification and TLS certificate state.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class CustomDomain {
  public static final String SERIALIZED_NAME_ACTIVATED_AT = "activatedAt";
  @SerializedName(SERIALIZED_NAME_ACTIVATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime activatedAt;

  public static final String SERIALIZED_NAME_CERTIFICATE_EXPIRES_AT = "certificateExpiresAt";
  @SerializedName(SERIALIZED_NAME_CERTIFICATE_EXPIRES_AT)
  @javax.annotation.Nullable
  private OffsetDateTime certificateExpiresAt;

  public static final String SERIALIZED_NAME_CLOUDFLARE_HOSTNAME_STATUS = "cloudflareHostnameStatus";
  @SerializedName(SERIALIZED_NAME_CLOUDFLARE_HOSTNAME_STATUS)
  @javax.annotation.Nullable
  private String cloudflareHostnameStatus;

  public static final String SERIALIZED_NAME_CLOUDFLARE_SSL_STATUS = "cloudflareSslStatus";
  @SerializedName(SERIALIZED_NAME_CLOUDFLARE_SSL_STATUS)
  @javax.annotation.Nullable
  private String cloudflareSslStatus;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_LAST_CHECKED_AT = "lastCheckedAt";
  @SerializedName(SERIALIZED_NAME_LAST_CHECKED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastCheckedAt;

  public static final String SERIALIZED_NAME_LAST_ERROR = "lastError";
  @SerializedName(SERIALIZED_NAME_LAST_ERROR)
  @javax.annotation.Nullable
  private String lastError;

  public static final String SERIALIZED_NAME_LINK_COUNT = "linkCount";
  @SerializedName(SERIALIZED_NAME_LINK_COUNT)
  @javax.annotation.Nullable
  private Long linkCount;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_ROOT_DESTINATION = "rootDestination";
  @SerializedName(SERIALIZED_NAME_ROOT_DESTINATION)
  @javax.annotation.Nullable
  private String rootDestination;

  public static final String SERIALIZED_NAME_SCHEDULED_DELETION_AT = "scheduledDeletionAt";
  @SerializedName(SERIALIZED_NAME_SCHEDULED_DELETION_AT)
  @javax.annotation.Nullable
  private OffsetDateTime scheduledDeletionAt;

  /**
   * Verify the status of the domain.  Whether the domain is verified, certified and fully active   - STATUS_UNSPECIFIED: The status is not specified  - STATUS_INACTIVE: The domain is inactive. It was created but not checked yet.  - STATUS_DOMAIN_PENDING: The domain is pending. Last time it was checked, it was not pointing to the correct Linkbreakers subdomain.  - STATUS_VERIFICATION_PENDING: The domain is pending verification. Please verify through TXT record.  - STATUS_CERTIFICATE_PENDING: The domain is pending certificate. The SSL certificate is not yet ready.  - STATUS_ACTIVE: The domain is fully active  - STATUS_RENEWAL_PENDING: The domain is still serving traffic on a valid certificate, but the renewal of that certificate cannot be validated. It stops working at certificateExpiresAt.  - STATUS_EXPIRED: The certificate expired or was withdrawn. The domain no longer serves HTTPS.
   */
  @JsonAdapter(StatusEnum.Adapter.class)
  public enum StatusEnum {
    STATUS_UNSPECIFIED("STATUS_UNSPECIFIED"),
    
    STATUS_INACTIVE("STATUS_INACTIVE"),
    
    STATUS_DOMAIN_PENDING("STATUS_DOMAIN_PENDING"),
    
    STATUS_VERIFICATION_PENDING("STATUS_VERIFICATION_PENDING"),
    
    STATUS_CERTIFICATE_PENDING("STATUS_CERTIFICATE_PENDING"),
    
    STATUS_ACTIVE("STATUS_ACTIVE"),
    
    STATUS_RENEWAL_PENDING("STATUS_RENEWAL_PENDING"),
    
    STATUS_EXPIRED("STATUS_EXPIRED"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    StatusEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static StatusEnum fromValue(String value) {
      for (StatusEnum b : StatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<StatusEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final StatusEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public StatusEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return StatusEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      StatusEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @javax.annotation.Nullable
  private StatusEnum status;

  public static final String SERIALIZED_NAME_STATUS_CHANGED_AT = "statusChangedAt";
  @SerializedName(SERIALIZED_NAME_STATUS_CHANGED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime statusChangedAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public CustomDomain() {
  }

  public CustomDomain(
     OffsetDateTime activatedAt, 
     OffsetDateTime certificateExpiresAt, 
     String cloudflareHostnameStatus, 
     String cloudflareSslStatus, 
     OffsetDateTime createdAt, 
     OffsetDateTime lastCheckedAt, 
     String lastError, 
     Long linkCount, 
     OffsetDateTime scheduledDeletionAt, 
     OffsetDateTime statusChangedAt, 
     OffsetDateTime updatedAt
  ) {
    this();
    this.activatedAt = activatedAt;
    this.certificateExpiresAt = certificateExpiresAt;
    this.cloudflareHostnameStatus = cloudflareHostnameStatus;
    this.cloudflareSslStatus = cloudflareSslStatus;
    this.createdAt = createdAt;
    this.lastCheckedAt = lastCheckedAt;
    this.lastError = lastError;
    this.linkCount = linkCount;
    this.scheduledDeletionAt = scheduledDeletionAt;
    this.statusChangedAt = statusChangedAt;
    this.updatedAt = updatedAt;
  }

  /**
   * Timestamp when the domain became active after passing verification and certificate checks.
   * @return activatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getActivatedAt() {
    return activatedAt;
  }



  /**
   * When the certificate currently serving this domain expires. While the status is STATUS_RENEWAL_PENDING the domain keeps working until this date, then stops.
   * @return certificateExpiresAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCertificateExpiresAt() {
    return certificateExpiresAt;
  }



  /**
   * Raw hostname status reported by the certificate provider, recorded at the last check.
   * @return cloudflareHostnameStatus
   */
  @javax.annotation.Nullable
  public String getCloudflareHostnameStatus() {
    return cloudflareHostnameStatus;
  }



  /**
   * Raw SSL status reported by the certificate provider, recorded at the last check.
   * @return cloudflareSslStatus
   */
  @javax.annotation.Nullable
  public String getCloudflareSslStatus() {
    return cloudflareSslStatus;
  }



  /**
   * Get createdAt
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }



  public CustomDomain id(@javax.annotation.Nullable String id) {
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


  /**
   * Get lastCheckedAt
   * @return lastCheckedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastCheckedAt() {
    return lastCheckedAt;
  }



  /**
   * Human-readable reason the domain is not fully active, as reported at the last check. Empty when the domain is healthy.
   * @return lastError
   */
  @javax.annotation.Nullable
  public String getLastError() {
    return lastError;
  }



  /**
   * How many links use this domain. Deleting the domain deletes all of them, with their analytics.
   * @return linkCount
   */
  @javax.annotation.Nullable
  public Long getLinkCount() {
    return linkCount;
  }



  public CustomDomain name(@javax.annotation.Nullable String name) {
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


  public CustomDomain rootDestination(@javax.annotation.Nullable String rootDestination) {
    this.rootDestination = rootDestination;
    return this;
  }

  /**
   * URL where visitors are redirected when accessing your custom domain without a path (e.g., qr.yourdomain.com). This redirect is not tracked and serves purely for white-label purposes—preventing visitors from seeing linkbreakers.com branding. If not specified, redirects to linkbreakers.com by default.
   * @return rootDestination
   */
  @javax.annotation.Nullable
  public String getRootDestination() {
    return rootDestination;
  }

  public void setRootDestination(@javax.annotation.Nullable String rootDestination) {
    this.rootDestination = rootDestination;
  }


  /**
   * Set only while the domain no longer points to Linkbreakers and its owner has been emailed: the date the domain and its links (with their analytics) are deleted unless the domain points to Linkbreakers again. Cleared as soon as it does.
   * @return scheduledDeletionAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getScheduledDeletionAt() {
    return scheduledDeletionAt;
  }



  public CustomDomain status(@javax.annotation.Nullable StatusEnum status) {
    this.status = status;
    return this;
  }

  /**
   * Verify the status of the domain.  Whether the domain is verified, certified and fully active   - STATUS_UNSPECIFIED: The status is not specified  - STATUS_INACTIVE: The domain is inactive. It was created but not checked yet.  - STATUS_DOMAIN_PENDING: The domain is pending. Last time it was checked, it was not pointing to the correct Linkbreakers subdomain.  - STATUS_VERIFICATION_PENDING: The domain is pending verification. Please verify through TXT record.  - STATUS_CERTIFICATE_PENDING: The domain is pending certificate. The SSL certificate is not yet ready.  - STATUS_ACTIVE: The domain is fully active  - STATUS_RENEWAL_PENDING: The domain is still serving traffic on a valid certificate, but the renewal of that certificate cannot be validated. It stops working at certificateExpiresAt.  - STATUS_EXPIRED: The certificate expired or was withdrawn. The domain no longer serves HTTPS.
   * @return status
   */
  @javax.annotation.Nullable
  public StatusEnum getStatus() {
    return status;
  }

  public void setStatus(@javax.annotation.Nullable StatusEnum status) {
    this.status = status;
  }


  /**
   * When the domain entered its current status. For STATUS_DOMAIN_PENDING, the date since which the domain no longer points to Linkbreakers.
   * @return statusChangedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getStatusChangedAt() {
    return statusChangedAt;
  }



  /**
   * Get updatedAt
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }



  public CustomDomain workspaceId(@javax.annotation.Nullable String workspaceId) {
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
   * @return the CustomDomain instance itself
   */
  public CustomDomain putAdditionalProperty(String key, Object value) {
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
    CustomDomain customDomain = (CustomDomain) o;
    return Objects.equals(this.activatedAt, customDomain.activatedAt) &&
        Objects.equals(this.certificateExpiresAt, customDomain.certificateExpiresAt) &&
        Objects.equals(this.cloudflareHostnameStatus, customDomain.cloudflareHostnameStatus) &&
        Objects.equals(this.cloudflareSslStatus, customDomain.cloudflareSslStatus) &&
        Objects.equals(this.createdAt, customDomain.createdAt) &&
        Objects.equals(this.id, customDomain.id) &&
        Objects.equals(this.lastCheckedAt, customDomain.lastCheckedAt) &&
        Objects.equals(this.lastError, customDomain.lastError) &&
        Objects.equals(this.linkCount, customDomain.linkCount) &&
        Objects.equals(this.name, customDomain.name) &&
        Objects.equals(this.rootDestination, customDomain.rootDestination) &&
        Objects.equals(this.scheduledDeletionAt, customDomain.scheduledDeletionAt) &&
        Objects.equals(this.status, customDomain.status) &&
        Objects.equals(this.statusChangedAt, customDomain.statusChangedAt) &&
        Objects.equals(this.updatedAt, customDomain.updatedAt) &&
        Objects.equals(this.workspaceId, customDomain.workspaceId)&&
        Objects.equals(this.additionalProperties, customDomain.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(activatedAt, certificateExpiresAt, cloudflareHostnameStatus, cloudflareSslStatus, createdAt, id, lastCheckedAt, lastError, linkCount, name, rootDestination, scheduledDeletionAt, status, statusChangedAt, updatedAt, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CustomDomain {\n");
    sb.append("    activatedAt: ").append(toIndentedString(activatedAt)).append("\n");
    sb.append("    certificateExpiresAt: ").append(toIndentedString(certificateExpiresAt)).append("\n");
    sb.append("    cloudflareHostnameStatus: ").append(toIndentedString(cloudflareHostnameStatus)).append("\n");
    sb.append("    cloudflareSslStatus: ").append(toIndentedString(cloudflareSslStatus)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    lastCheckedAt: ").append(toIndentedString(lastCheckedAt)).append("\n");
    sb.append("    lastError: ").append(toIndentedString(lastError)).append("\n");
    sb.append("    linkCount: ").append(toIndentedString(linkCount)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    rootDestination: ").append(toIndentedString(rootDestination)).append("\n");
    sb.append("    scheduledDeletionAt: ").append(toIndentedString(scheduledDeletionAt)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    statusChangedAt: ").append(toIndentedString(statusChangedAt)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("activatedAt", "certificateExpiresAt", "cloudflareHostnameStatus", "cloudflareSslStatus", "createdAt", "id", "lastCheckedAt", "lastError", "linkCount", "name", "rootDestination", "scheduledDeletionAt", "status", "statusChangedAt", "updatedAt", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CustomDomain
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CustomDomain.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CustomDomain is not found in the empty JSON string", CustomDomain.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("cloudflareHostnameStatus") != null && !jsonObj.get("cloudflareHostnameStatus").isJsonNull()) && !jsonObj.get("cloudflareHostnameStatus").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `cloudflareHostnameStatus` to be a primitive type in the JSON string but got `%s`", jsonObj.get("cloudflareHostnameStatus").toString()));
      }
      if ((jsonObj.get("cloudflareSslStatus") != null && !jsonObj.get("cloudflareSslStatus").isJsonNull()) && !jsonObj.get("cloudflareSslStatus").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `cloudflareSslStatus` to be a primitive type in the JSON string but got `%s`", jsonObj.get("cloudflareSslStatus").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("lastError") != null && !jsonObj.get("lastError").isJsonNull()) && !jsonObj.get("lastError").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastError` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastError").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("rootDestination") != null && !jsonObj.get("rootDestination").isJsonNull()) && !jsonObj.get("rootDestination").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `rootDestination` to be a primitive type in the JSON string but got `%s`", jsonObj.get("rootDestination").toString()));
      }
      if ((jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) && !jsonObj.get("status").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be a primitive type in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        StatusEnum.validateJsonElement(jsonObj.get("status"));
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CustomDomain.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CustomDomain' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CustomDomain> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CustomDomain.class));

       return (TypeAdapter<T>) new TypeAdapter<CustomDomain>() {
           @Override
           public void write(JsonWriter out, CustomDomain value) throws IOException {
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
           public CustomDomain read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             CustomDomain instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of CustomDomain given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CustomDomain
   * @throws IOException if the JSON string is invalid with respect to CustomDomain
   */
  public static CustomDomain fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CustomDomain.class);
  }

  /**
   * Convert an instance of CustomDomain to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

