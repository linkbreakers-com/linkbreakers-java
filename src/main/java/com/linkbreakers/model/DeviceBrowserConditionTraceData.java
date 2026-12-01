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
import com.linkbreakers.model.DeviceBrowserConditionTraceOption;
import com.linkbreakers.model.InAppBrowser;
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
 * Stores device browser routing metadata.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class DeviceBrowserConditionTraceData {
  public static final String SERIALIZED_NAME_BROWSER_NAME = "browserName";
  @SerializedName(SERIALIZED_NAME_BROWSER_NAME)
  @javax.annotation.Nullable
  private String browserName;

  public static final String SERIALIZED_NAME_HAS_ELSE = "hasElse";
  @SerializedName(SERIALIZED_NAME_HAS_ELSE)
  @javax.annotation.Nullable
  private Boolean hasElse;

  public static final String SERIALIZED_NAME_IN_APP_BROWSER = "inAppBrowser";
  @SerializedName(SERIALIZED_NAME_IN_APP_BROWSER)
  @javax.annotation.Nullable
  private InAppBrowser inAppBrowser;

  public static final String SERIALIZED_NAME_IN_APP_BROWSER_VERSION = "inAppBrowserVersion";
  @SerializedName(SERIALIZED_NAME_IN_APP_BROWSER_VERSION)
  @javax.annotation.Nullable
  private String inAppBrowserVersion;

  public static final String SERIALIZED_NAME_OPTIONS = "options";
  @SerializedName(SERIALIZED_NAME_OPTIONS)
  @javax.annotation.Nullable
  private List<DeviceBrowserConditionTraceOption> options = new ArrayList<>();

  public DeviceBrowserConditionTraceData() {
  }

  public DeviceBrowserConditionTraceData browserName(@javax.annotation.Nullable String browserName) {
    this.browserName = browserName;
    return this;
  }

  /**
   * Get browserName
   * @return browserName
   */
  @javax.annotation.Nullable
  public String getBrowserName() {
    return browserName;
  }

  public void setBrowserName(@javax.annotation.Nullable String browserName) {
    this.browserName = browserName;
  }


  public DeviceBrowserConditionTraceData hasElse(@javax.annotation.Nullable Boolean hasElse) {
    this.hasElse = hasElse;
    return this;
  }

  /**
   * Get hasElse
   * @return hasElse
   */
  @javax.annotation.Nullable
  public Boolean getHasElse() {
    return hasElse;
  }

  public void setHasElse(@javax.annotation.Nullable Boolean hasElse) {
    this.hasElse = hasElse;
  }


  public DeviceBrowserConditionTraceData inAppBrowser(@javax.annotation.Nullable InAppBrowser inAppBrowser) {
    this.inAppBrowser = inAppBrowser;
    return this;
  }

  /**
   * Get inAppBrowser
   * @return inAppBrowser
   */
  @javax.annotation.Nullable
  public InAppBrowser getInAppBrowser() {
    return inAppBrowser;
  }

  public void setInAppBrowser(@javax.annotation.Nullable InAppBrowser inAppBrowser) {
    this.inAppBrowser = inAppBrowser;
  }


  public DeviceBrowserConditionTraceData inAppBrowserVersion(@javax.annotation.Nullable String inAppBrowserVersion) {
    this.inAppBrowserVersion = inAppBrowserVersion;
    return this;
  }

  /**
   * Get inAppBrowserVersion
   * @return inAppBrowserVersion
   */
  @javax.annotation.Nullable
  public String getInAppBrowserVersion() {
    return inAppBrowserVersion;
  }

  public void setInAppBrowserVersion(@javax.annotation.Nullable String inAppBrowserVersion) {
    this.inAppBrowserVersion = inAppBrowserVersion;
  }


  public DeviceBrowserConditionTraceData options(@javax.annotation.Nullable List<DeviceBrowserConditionTraceOption> options) {
    this.options = options;
    return this;
  }

  public DeviceBrowserConditionTraceData addOptionsItem(DeviceBrowserConditionTraceOption optionsItem) {
    if (this.options == null) {
      this.options = new ArrayList<>();
    }
    this.options.add(optionsItem);
    return this;
  }

  /**
   * Get options
   * @return options
   */
  @javax.annotation.Nullable
  public List<DeviceBrowserConditionTraceOption> getOptions() {
    return options;
  }

  public void setOptions(@javax.annotation.Nullable List<DeviceBrowserConditionTraceOption> options) {
    this.options = options;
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
   * @return the DeviceBrowserConditionTraceData instance itself
   */
  public DeviceBrowserConditionTraceData putAdditionalProperty(String key, Object value) {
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
    DeviceBrowserConditionTraceData deviceBrowserConditionTraceData = (DeviceBrowserConditionTraceData) o;
    return Objects.equals(this.browserName, deviceBrowserConditionTraceData.browserName) &&
        Objects.equals(this.hasElse, deviceBrowserConditionTraceData.hasElse) &&
        Objects.equals(this.inAppBrowser, deviceBrowserConditionTraceData.inAppBrowser) &&
        Objects.equals(this.inAppBrowserVersion, deviceBrowserConditionTraceData.inAppBrowserVersion) &&
        Objects.equals(this.options, deviceBrowserConditionTraceData.options)&&
        Objects.equals(this.additionalProperties, deviceBrowserConditionTraceData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(browserName, hasElse, inAppBrowser, inAppBrowserVersion, options, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeviceBrowserConditionTraceData {\n");
    sb.append("    browserName: ").append(toIndentedString(browserName)).append("\n");
    sb.append("    hasElse: ").append(toIndentedString(hasElse)).append("\n");
    sb.append("    inAppBrowser: ").append(toIndentedString(inAppBrowser)).append("\n");
    sb.append("    inAppBrowserVersion: ").append(toIndentedString(inAppBrowserVersion)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("browserName", "hasElse", "inAppBrowser", "inAppBrowserVersion", "options"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DeviceBrowserConditionTraceData
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DeviceBrowserConditionTraceData.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DeviceBrowserConditionTraceData is not found in the empty JSON string", DeviceBrowserConditionTraceData.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("browserName") != null && !jsonObj.get("browserName").isJsonNull()) && !jsonObj.get("browserName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `browserName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("browserName").toString()));
      }
      // validate the optional field `inAppBrowser`
      if (jsonObj.get("inAppBrowser") != null && !jsonObj.get("inAppBrowser").isJsonNull()) {
        InAppBrowser.validateJsonElement(jsonObj.get("inAppBrowser"));
      }
      if ((jsonObj.get("inAppBrowserVersion") != null && !jsonObj.get("inAppBrowserVersion").isJsonNull()) && !jsonObj.get("inAppBrowserVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `inAppBrowserVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("inAppBrowserVersion").toString()));
      }
      if (jsonObj.get("options") != null && !jsonObj.get("options").isJsonNull()) {
        JsonArray jsonArrayoptions = jsonObj.getAsJsonArray("options");
        if (jsonArrayoptions != null) {
          // ensure the json data is an array
          if (!jsonObj.get("options").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `options` to be an array in the JSON string but got `%s`", jsonObj.get("options").toString()));
          }

          // validate the optional field `options` (array)
          for (int i = 0; i < jsonArrayoptions.size(); i++) {
            DeviceBrowserConditionTraceOption.validateJsonElement(jsonArrayoptions.get(i));
          };
        }
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DeviceBrowserConditionTraceData.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DeviceBrowserConditionTraceData' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DeviceBrowserConditionTraceData> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DeviceBrowserConditionTraceData.class));

       return (TypeAdapter<T>) new TypeAdapter<DeviceBrowserConditionTraceData>() {
           @Override
           public void write(JsonWriter out, DeviceBrowserConditionTraceData value) throws IOException {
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
           public DeviceBrowserConditionTraceData read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             DeviceBrowserConditionTraceData instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of DeviceBrowserConditionTraceData given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DeviceBrowserConditionTraceData
   * @throws IOException if the JSON string is invalid with respect to DeviceBrowserConditionTraceData
   */
  public static DeviceBrowserConditionTraceData fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DeviceBrowserConditionTraceData.class);
  }

  /**
   * Convert an instance of DeviceBrowserConditionTraceData to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

