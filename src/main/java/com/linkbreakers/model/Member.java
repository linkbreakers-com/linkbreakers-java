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
 * A teammate in a workspace. Carries their role, sign-in details and last activity, used to enforce access and audit collaboration.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class Member {
  public static final String SERIALIZED_NAME_ACCESS_REVOKED_AT = "accessRevokedAt";
  @SerializedName(SERIALIZED_NAME_ACCESS_REVOKED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime accessRevokedAt;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_DISPLAY_LANGUAGE = "displayLanguage";
  @SerializedName(SERIALIZED_NAME_DISPLAY_LANGUAGE)
  @javax.annotation.Nullable
  private String displayLanguage;

  public static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  @javax.annotation.Nullable
  private String email;

  public static final String SERIALIZED_NAME_EMAIL_VERIFIED_AT = "emailVerifiedAt";
  @SerializedName(SERIALIZED_NAME_EMAIL_VERIFIED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime emailVerifiedAt;

  public static final String SERIALIZED_NAME_FIRST_NAME = "firstName";
  @SerializedName(SERIALIZED_NAME_FIRST_NAME)
  @javax.annotation.Nullable
  private String firstName;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_LAST_KNOWN_COUNTRY = "lastKnownCountry";
  @SerializedName(SERIALIZED_NAME_LAST_KNOWN_COUNTRY)
  @javax.annotation.Nullable
  private String lastKnownCountry;

  public static final String SERIALIZED_NAME_LAST_KNOWN_IP = "lastKnownIp";
  @SerializedName(SERIALIZED_NAME_LAST_KNOWN_IP)
  @javax.annotation.Nullable
  private String lastKnownIp;

  public static final String SERIALIZED_NAME_LAST_KNOWN_LANGUAGE = "lastKnownLanguage";
  @SerializedName(SERIALIZED_NAME_LAST_KNOWN_LANGUAGE)
  @javax.annotation.Nullable
  private String lastKnownLanguage;

  public static final String SERIALIZED_NAME_LAST_KNOWN_TIMEZONE = "lastKnownTimezone";
  @SerializedName(SERIALIZED_NAME_LAST_KNOWN_TIMEZONE)
  @javax.annotation.Nullable
  private String lastKnownTimezone;

  public static final String SERIALIZED_NAME_LAST_NAME = "lastName";
  @SerializedName(SERIALIZED_NAME_LAST_NAME)
  @javax.annotation.Nullable
  private String lastName;

  public static final String SERIALIZED_NAME_LAST_SIGNIN_AT = "lastSigninAt";
  @SerializedName(SERIALIZED_NAME_LAST_SIGNIN_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastSigninAt;

  /**
   * What a teammate can do in a workspace.   - ROLE_UNSPECIFIED: Not set.  - ROLE_VIEWER: Reads links, analytics and settings, and changes nothing.  - ROLE_ADMIN: Manages links, members, settings and billing.  - ROLE_TECH: Reserved for Linkbreakers staff. It cannot be given through the API.
   */
  @JsonAdapter(RoleEnum.Adapter.class)
  public enum RoleEnum {
    ROLE_UNSPECIFIED("ROLE_UNSPECIFIED"),
    
    ROLE_VIEWER("ROLE_VIEWER"),
    
    ROLE_ADMIN("ROLE_ADMIN"),
    
    ROLE_TECH("ROLE_TECH"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    RoleEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static RoleEnum fromValue(String value) {
      for (RoleEnum b : RoleEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<RoleEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final RoleEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public RoleEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return RoleEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      RoleEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_ROLE = "role";
  @SerializedName(SERIALIZED_NAME_ROLE)
  @javax.annotation.Nullable
  private RoleEnum role;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public Member() {
  }

  public Member accessRevokedAt(@javax.annotation.Nullable OffsetDateTime accessRevokedAt) {
    this.accessRevokedAt = accessRevokedAt;
    return this;
  }

  /**
   * Get accessRevokedAt
   * @return accessRevokedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getAccessRevokedAt() {
    return accessRevokedAt;
  }

  public void setAccessRevokedAt(@javax.annotation.Nullable OffsetDateTime accessRevokedAt) {
    this.accessRevokedAt = accessRevokedAt;
  }


  public Member createdAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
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


  public Member displayLanguage(@javax.annotation.Nullable String displayLanguage) {
    this.displayLanguage = displayLanguage;
    return this;
  }

  /**
   * Get displayLanguage
   * @return displayLanguage
   */
  @javax.annotation.Nullable
  public String getDisplayLanguage() {
    return displayLanguage;
  }

  public void setDisplayLanguage(@javax.annotation.Nullable String displayLanguage) {
    this.displayLanguage = displayLanguage;
  }


  public Member email(@javax.annotation.Nullable String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  @javax.annotation.Nullable
  public String getEmail() {
    return email;
  }

  public void setEmail(@javax.annotation.Nullable String email) {
    this.email = email;
  }


  public Member emailVerifiedAt(@javax.annotation.Nullable OffsetDateTime emailVerifiedAt) {
    this.emailVerifiedAt = emailVerifiedAt;
    return this;
  }

  /**
   * Get emailVerifiedAt
   * @return emailVerifiedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getEmailVerifiedAt() {
    return emailVerifiedAt;
  }

  public void setEmailVerifiedAt(@javax.annotation.Nullable OffsetDateTime emailVerifiedAt) {
    this.emailVerifiedAt = emailVerifiedAt;
  }


  public Member firstName(@javax.annotation.Nullable String firstName) {
    this.firstName = firstName;
    return this;
  }

  /**
   * Get firstName
   * @return firstName
   */
  @javax.annotation.Nullable
  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(@javax.annotation.Nullable String firstName) {
    this.firstName = firstName;
  }


  public Member id(@javax.annotation.Nullable String id) {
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


  public Member lastKnownCountry(@javax.annotation.Nullable String lastKnownCountry) {
    this.lastKnownCountry = lastKnownCountry;
    return this;
  }

  /**
   * Get lastKnownCountry
   * @return lastKnownCountry
   */
  @javax.annotation.Nullable
  public String getLastKnownCountry() {
    return lastKnownCountry;
  }

  public void setLastKnownCountry(@javax.annotation.Nullable String lastKnownCountry) {
    this.lastKnownCountry = lastKnownCountry;
  }


  public Member lastKnownIp(@javax.annotation.Nullable String lastKnownIp) {
    this.lastKnownIp = lastKnownIp;
    return this;
  }

  /**
   * Get lastKnownIp
   * @return lastKnownIp
   */
  @javax.annotation.Nullable
  public String getLastKnownIp() {
    return lastKnownIp;
  }

  public void setLastKnownIp(@javax.annotation.Nullable String lastKnownIp) {
    this.lastKnownIp = lastKnownIp;
  }


  public Member lastKnownLanguage(@javax.annotation.Nullable String lastKnownLanguage) {
    this.lastKnownLanguage = lastKnownLanguage;
    return this;
  }

  /**
   * Get lastKnownLanguage
   * @return lastKnownLanguage
   */
  @javax.annotation.Nullable
  public String getLastKnownLanguage() {
    return lastKnownLanguage;
  }

  public void setLastKnownLanguage(@javax.annotation.Nullable String lastKnownLanguage) {
    this.lastKnownLanguage = lastKnownLanguage;
  }


  public Member lastKnownTimezone(@javax.annotation.Nullable String lastKnownTimezone) {
    this.lastKnownTimezone = lastKnownTimezone;
    return this;
  }

  /**
   * Get lastKnownTimezone
   * @return lastKnownTimezone
   */
  @javax.annotation.Nullable
  public String getLastKnownTimezone() {
    return lastKnownTimezone;
  }

  public void setLastKnownTimezone(@javax.annotation.Nullable String lastKnownTimezone) {
    this.lastKnownTimezone = lastKnownTimezone;
  }


  public Member lastName(@javax.annotation.Nullable String lastName) {
    this.lastName = lastName;
    return this;
  }

  /**
   * Get lastName
   * @return lastName
   */
  @javax.annotation.Nullable
  public String getLastName() {
    return lastName;
  }

  public void setLastName(@javax.annotation.Nullable String lastName) {
    this.lastName = lastName;
  }


  public Member lastSigninAt(@javax.annotation.Nullable OffsetDateTime lastSigninAt) {
    this.lastSigninAt = lastSigninAt;
    return this;
  }

  /**
   * Get lastSigninAt
   * @return lastSigninAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastSigninAt() {
    return lastSigninAt;
  }

  public void setLastSigninAt(@javax.annotation.Nullable OffsetDateTime lastSigninAt) {
    this.lastSigninAt = lastSigninAt;
  }


  public Member role(@javax.annotation.Nullable RoleEnum role) {
    this.role = role;
    return this;
  }

  /**
   * What a teammate can do in a workspace.   - ROLE_UNSPECIFIED: Not set.  - ROLE_VIEWER: Reads links, analytics and settings, and changes nothing.  - ROLE_ADMIN: Manages links, members, settings and billing.  - ROLE_TECH: Reserved for Linkbreakers staff. It cannot be given through the API.
   * @return role
   */
  @javax.annotation.Nullable
  public RoleEnum getRole() {
    return role;
  }

  public void setRole(@javax.annotation.Nullable RoleEnum role) {
    this.role = role;
  }


  public Member updatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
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


  public Member workspaceId(@javax.annotation.Nullable String workspaceId) {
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
   * @return the Member instance itself
   */
  public Member putAdditionalProperty(String key, Object value) {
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
    Member member = (Member) o;
    return Objects.equals(this.accessRevokedAt, member.accessRevokedAt) &&
        Objects.equals(this.createdAt, member.createdAt) &&
        Objects.equals(this.displayLanguage, member.displayLanguage) &&
        Objects.equals(this.email, member.email) &&
        Objects.equals(this.emailVerifiedAt, member.emailVerifiedAt) &&
        Objects.equals(this.firstName, member.firstName) &&
        Objects.equals(this.id, member.id) &&
        Objects.equals(this.lastKnownCountry, member.lastKnownCountry) &&
        Objects.equals(this.lastKnownIp, member.lastKnownIp) &&
        Objects.equals(this.lastKnownLanguage, member.lastKnownLanguage) &&
        Objects.equals(this.lastKnownTimezone, member.lastKnownTimezone) &&
        Objects.equals(this.lastName, member.lastName) &&
        Objects.equals(this.lastSigninAt, member.lastSigninAt) &&
        Objects.equals(this.role, member.role) &&
        Objects.equals(this.updatedAt, member.updatedAt) &&
        Objects.equals(this.workspaceId, member.workspaceId)&&
        Objects.equals(this.additionalProperties, member.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accessRevokedAt, createdAt, displayLanguage, email, emailVerifiedAt, firstName, id, lastKnownCountry, lastKnownIp, lastKnownLanguage, lastKnownTimezone, lastName, lastSigninAt, role, updatedAt, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Member {\n");
    sb.append("    accessRevokedAt: ").append(toIndentedString(accessRevokedAt)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    displayLanguage: ").append(toIndentedString(displayLanguage)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    emailVerifiedAt: ").append(toIndentedString(emailVerifiedAt)).append("\n");
    sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    lastKnownCountry: ").append(toIndentedString(lastKnownCountry)).append("\n");
    sb.append("    lastKnownIp: ").append(toIndentedString(lastKnownIp)).append("\n");
    sb.append("    lastKnownLanguage: ").append(toIndentedString(lastKnownLanguage)).append("\n");
    sb.append("    lastKnownTimezone: ").append(toIndentedString(lastKnownTimezone)).append("\n");
    sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
    sb.append("    lastSigninAt: ").append(toIndentedString(lastSigninAt)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("accessRevokedAt", "createdAt", "displayLanguage", "email", "emailVerifiedAt", "firstName", "id", "lastKnownCountry", "lastKnownIp", "lastKnownLanguage", "lastKnownTimezone", "lastName", "lastSigninAt", "role", "updatedAt", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Member
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Member.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Member is not found in the empty JSON string", Member.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("displayLanguage") != null && !jsonObj.get("displayLanguage").isJsonNull()) && !jsonObj.get("displayLanguage").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `displayLanguage` to be a primitive type in the JSON string but got `%s`", jsonObj.get("displayLanguage").toString()));
      }
      if ((jsonObj.get("email") != null && !jsonObj.get("email").isJsonNull()) && !jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      if ((jsonObj.get("firstName") != null && !jsonObj.get("firstName").isJsonNull()) && !jsonObj.get("firstName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `firstName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("firstName").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("lastKnownCountry") != null && !jsonObj.get("lastKnownCountry").isJsonNull()) && !jsonObj.get("lastKnownCountry").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastKnownCountry` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastKnownCountry").toString()));
      }
      if ((jsonObj.get("lastKnownIp") != null && !jsonObj.get("lastKnownIp").isJsonNull()) && !jsonObj.get("lastKnownIp").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastKnownIp` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastKnownIp").toString()));
      }
      if ((jsonObj.get("lastKnownLanguage") != null && !jsonObj.get("lastKnownLanguage").isJsonNull()) && !jsonObj.get("lastKnownLanguage").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastKnownLanguage` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastKnownLanguage").toString()));
      }
      if ((jsonObj.get("lastKnownTimezone") != null && !jsonObj.get("lastKnownTimezone").isJsonNull()) && !jsonObj.get("lastKnownTimezone").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastKnownTimezone` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastKnownTimezone").toString()));
      }
      if ((jsonObj.get("lastName") != null && !jsonObj.get("lastName").isJsonNull()) && !jsonObj.get("lastName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastName").toString()));
      }
      if ((jsonObj.get("role") != null && !jsonObj.get("role").isJsonNull()) && !jsonObj.get("role").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `role` to be a primitive type in the JSON string but got `%s`", jsonObj.get("role").toString()));
      }
      // validate the optional field `role`
      if (jsonObj.get("role") != null && !jsonObj.get("role").isJsonNull()) {
        RoleEnum.validateJsonElement(jsonObj.get("role"));
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Member.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Member' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Member> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Member.class));

       return (TypeAdapter<T>) new TypeAdapter<Member>() {
           @Override
           public void write(JsonWriter out, Member value) throws IOException {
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
           public Member read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             Member instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of Member given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Member
   * @throws IOException if the JSON string is invalid with respect to Member
   */
  public static Member fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Member.class);
  }

  /**
   * Convert an instance of Member to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

