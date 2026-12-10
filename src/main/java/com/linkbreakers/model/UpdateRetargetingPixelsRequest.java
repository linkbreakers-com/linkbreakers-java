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
import com.linkbreakers.model.RetargetingPixelScope;
import java.io.IOException;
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
 * Send only the pixels to change. An empty string removes that pixel; an omitted field keeps its current value.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class UpdateRetargetingPixelsRequest {
  public static final String SERIALIZED_NAME_GOOGLE_TAG_ID = "googleTagId";
  @SerializedName(SERIALIZED_NAME_GOOGLE_TAG_ID)
  @javax.annotation.Nullable
  private String googleTagId;

  public static final String SERIALIZED_NAME_GTM_CONTAINER_ID = "gtmContainerId";
  @SerializedName(SERIALIZED_NAME_GTM_CONTAINER_ID)
  @javax.annotation.Nullable
  private String gtmContainerId;

  public static final String SERIALIZED_NAME_LINKEDIN_PARTNER_ID = "linkedinPartnerId";
  @SerializedName(SERIALIZED_NAME_LINKEDIN_PARTNER_ID)
  @javax.annotation.Nullable
  private String linkedinPartnerId;

  public static final String SERIALIZED_NAME_META_PIXEL_ID = "metaPixelId";
  @SerializedName(SERIALIZED_NAME_META_PIXEL_ID)
  @javax.annotation.Nullable
  private String metaPixelId;

  public static final String SERIALIZED_NAME_SCOPES = "scopes";
  @SerializedName(SERIALIZED_NAME_SCOPES)
  @javax.annotation.Nullable
  private List<RetargetingPixelScope> scopes = new ArrayList<>();

  public static final String SERIALIZED_NAME_TIKTOK_PIXEL_ID = "tiktokPixelId";
  @SerializedName(SERIALIZED_NAME_TIKTOK_PIXEL_ID)
  @javax.annotation.Nullable
  private String tiktokPixelId;

  public UpdateRetargetingPixelsRequest() {
  }

  public UpdateRetargetingPixelsRequest googleTagId(@javax.annotation.Nullable String googleTagId) {
    this.googleTagId = googleTagId;
    return this;
  }

  /**
   * Google tag ID: \&quot;G-...\&quot; (Google Analytics 4) or \&quot;AW-...\&quot; (Google Ads).
   * @return googleTagId
   */
  @javax.annotation.Nullable
  public String getGoogleTagId() {
    return googleTagId;
  }

  public void setGoogleTagId(@javax.annotation.Nullable String googleTagId) {
    this.googleTagId = googleTagId;
  }


  public UpdateRetargetingPixelsRequest gtmContainerId(@javax.annotation.Nullable String gtmContainerId) {
    this.gtmContainerId = gtmContainerId;
    return this;
  }

  /**
   * Google Tag Manager container ID, \&quot;GTM-...\&quot;.
   * @return gtmContainerId
   */
  @javax.annotation.Nullable
  public String getGtmContainerId() {
    return gtmContainerId;
  }

  public void setGtmContainerId(@javax.annotation.Nullable String gtmContainerId) {
    this.gtmContainerId = gtmContainerId;
  }


  public UpdateRetargetingPixelsRequest linkedinPartnerId(@javax.annotation.Nullable String linkedinPartnerId) {
    this.linkedinPartnerId = linkedinPartnerId;
    return this;
  }

  /**
   * LinkedIn Insight Tag partner ID, digits only.
   * @return linkedinPartnerId
   */
  @javax.annotation.Nullable
  public String getLinkedinPartnerId() {
    return linkedinPartnerId;
  }

  public void setLinkedinPartnerId(@javax.annotation.Nullable String linkedinPartnerId) {
    this.linkedinPartnerId = linkedinPartnerId;
  }


  public UpdateRetargetingPixelsRequest metaPixelId(@javax.annotation.Nullable String metaPixelId) {
    this.metaPixelId = metaPixelId;
    return this;
  }

  /**
   * Meta (Facebook, Instagram) Pixel ID, digits only.
   * @return metaPixelId
   */
  @javax.annotation.Nullable
  public String getMetaPixelId() {
    return metaPixelId;
  }

  public void setMetaPixelId(@javax.annotation.Nullable String metaPixelId) {
    this.metaPixelId = metaPixelId;
  }


  public UpdateRetargetingPixelsRequest scopes(@javax.annotation.Nullable List<RetargetingPixelScope> scopes) {
    this.scopes = scopes;
    return this;
  }

  public UpdateRetargetingPixelsRequest addScopesItem(RetargetingPixelScope scopesItem) {
    if (this.scopes == null) {
      this.scopes = new ArrayList<>();
    }
    this.scopes.add(scopesItem);
    return this;
  }

  /**
   * Which links pixels fire on, only for the pixels listed: a pixel left out keeps its scope. SELECTED_LINKS needs at least one link, directory or tag of the workspace. A pixel must be set to have a scope.
   * @return scopes
   */
  @javax.annotation.Nullable
  public List<RetargetingPixelScope> getScopes() {
    return scopes;
  }

  public void setScopes(@javax.annotation.Nullable List<RetargetingPixelScope> scopes) {
    this.scopes = scopes;
  }


  public UpdateRetargetingPixelsRequest tiktokPixelId(@javax.annotation.Nullable String tiktokPixelId) {
    this.tiktokPixelId = tiktokPixelId;
    return this;
  }

  /**
   * TikTok pixel ID.
   * @return tiktokPixelId
   */
  @javax.annotation.Nullable
  public String getTiktokPixelId() {
    return tiktokPixelId;
  }

  public void setTiktokPixelId(@javax.annotation.Nullable String tiktokPixelId) {
    this.tiktokPixelId = tiktokPixelId;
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
   * @return the UpdateRetargetingPixelsRequest instance itself
   */
  public UpdateRetargetingPixelsRequest putAdditionalProperty(String key, Object value) {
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
    UpdateRetargetingPixelsRequest updateRetargetingPixelsRequest = (UpdateRetargetingPixelsRequest) o;
    return Objects.equals(this.googleTagId, updateRetargetingPixelsRequest.googleTagId) &&
        Objects.equals(this.gtmContainerId, updateRetargetingPixelsRequest.gtmContainerId) &&
        Objects.equals(this.linkedinPartnerId, updateRetargetingPixelsRequest.linkedinPartnerId) &&
        Objects.equals(this.metaPixelId, updateRetargetingPixelsRequest.metaPixelId) &&
        Objects.equals(this.scopes, updateRetargetingPixelsRequest.scopes) &&
        Objects.equals(this.tiktokPixelId, updateRetargetingPixelsRequest.tiktokPixelId)&&
        Objects.equals(this.additionalProperties, updateRetargetingPixelsRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(googleTagId, gtmContainerId, linkedinPartnerId, metaPixelId, scopes, tiktokPixelId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateRetargetingPixelsRequest {\n");
    sb.append("    googleTagId: ").append(toIndentedString(googleTagId)).append("\n");
    sb.append("    gtmContainerId: ").append(toIndentedString(gtmContainerId)).append("\n");
    sb.append("    linkedinPartnerId: ").append(toIndentedString(linkedinPartnerId)).append("\n");
    sb.append("    metaPixelId: ").append(toIndentedString(metaPixelId)).append("\n");
    sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
    sb.append("    tiktokPixelId: ").append(toIndentedString(tiktokPixelId)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("googleTagId", "gtmContainerId", "linkedinPartnerId", "metaPixelId", "scopes", "tiktokPixelId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UpdateRetargetingPixelsRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateRetargetingPixelsRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateRetargetingPixelsRequest is not found in the empty JSON string", UpdateRetargetingPixelsRequest.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("googleTagId") != null && !jsonObj.get("googleTagId").isJsonNull()) && !jsonObj.get("googleTagId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `googleTagId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("googleTagId").toString()));
      }
      if ((jsonObj.get("gtmContainerId") != null && !jsonObj.get("gtmContainerId").isJsonNull()) && !jsonObj.get("gtmContainerId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `gtmContainerId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("gtmContainerId").toString()));
      }
      if ((jsonObj.get("linkedinPartnerId") != null && !jsonObj.get("linkedinPartnerId").isJsonNull()) && !jsonObj.get("linkedinPartnerId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkedinPartnerId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkedinPartnerId").toString()));
      }
      if ((jsonObj.get("metaPixelId") != null && !jsonObj.get("metaPixelId").isJsonNull()) && !jsonObj.get("metaPixelId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `metaPixelId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("metaPixelId").toString()));
      }
      if (jsonObj.get("scopes") != null && !jsonObj.get("scopes").isJsonNull()) {
        JsonArray jsonArrayscopes = jsonObj.getAsJsonArray("scopes");
        if (jsonArrayscopes != null) {
          // ensure the json data is an array
          if (!jsonObj.get("scopes").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `scopes` to be an array in the JSON string but got `%s`", jsonObj.get("scopes").toString()));
          }

          // validate the optional field `scopes` (array)
          for (int i = 0; i < jsonArrayscopes.size(); i++) {
            RetargetingPixelScope.validateJsonElement(jsonArrayscopes.get(i));
          };
        }
      }
      if ((jsonObj.get("tiktokPixelId") != null && !jsonObj.get("tiktokPixelId").isJsonNull()) && !jsonObj.get("tiktokPixelId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tiktokPixelId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("tiktokPixelId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!UpdateRetargetingPixelsRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateRetargetingPixelsRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateRetargetingPixelsRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateRetargetingPixelsRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateRetargetingPixelsRequest>() {
           @Override
           public void write(JsonWriter out, UpdateRetargetingPixelsRequest value) throws IOException {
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
           public UpdateRetargetingPixelsRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             UpdateRetargetingPixelsRequest instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of UpdateRetargetingPixelsRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of UpdateRetargetingPixelsRequest
   * @throws IOException if the JSON string is invalid with respect to UpdateRetargetingPixelsRequest
   */
  public static UpdateRetargetingPixelsRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, UpdateRetargetingPixelsRequest.class);
  }

  /**
   * Convert an instance of UpdateRetargetingPixelsRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

