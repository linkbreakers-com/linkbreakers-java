/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.206.0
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
 * Device browser condition option for EVENT_ACTION_DEVICE_BROWSER_CONDITION.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class DeviceBrowserConditionOption {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_MIN_APP_VERSION = "minAppVersion";
  @SerializedName(SERIALIZED_NAME_MIN_APP_VERSION)
  @javax.annotation.Nullable
  private String minAppVersion;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_NEXT_STEP_ID = "nextStepId";
  @SerializedName(SERIALIZED_NAME_NEXT_STEP_ID)
  @javax.annotation.Nullable
  private String nextStepId;

  /**
   * Browser family or in-app browser to match.   - DEVICE_BROWSER_CONDITION_VALUE_CHROME: Chrome, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_SAFARI: Safari, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_FIREFOX: Firefox, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_EDGE: Edge, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_OPERA: Opera, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_SAMSUNG_BROWSER: Samsung Internet, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_ANY_IN_APP_BROWSER: Any app&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_INSTAGRAM: Instagram&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_FACEBOOK: Facebook&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_MESSENGER: Messenger&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_THREADS: Threads&#39; in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_TIKTOK: TikTok&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_SNAPCHAT: Snapchat&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_LINKEDIN: LinkedIn&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_PINTEREST: Pinterest&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_X: X&#39;s (Twitter&#39;s) in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_WECHAT: WeChat&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_LINE: LINE&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_GOOGLE_APP: The Google app&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_OTHER_IN_APP_BROWSER: Another app&#39;s in-app browser that does not name the app (Android webview)
   */
  @JsonAdapter(ValueEnum.Adapter.class)
  public enum ValueEnum {
    DEVICE_BROWSER_CONDITION_VALUE_UNSPECIFIED("DEVICE_BROWSER_CONDITION_VALUE_UNSPECIFIED"),
    
    DEVICE_BROWSER_CONDITION_VALUE_CHROME("DEVICE_BROWSER_CONDITION_VALUE_CHROME"),
    
    DEVICE_BROWSER_CONDITION_VALUE_SAFARI("DEVICE_BROWSER_CONDITION_VALUE_SAFARI"),
    
    DEVICE_BROWSER_CONDITION_VALUE_FIREFOX("DEVICE_BROWSER_CONDITION_VALUE_FIREFOX"),
    
    DEVICE_BROWSER_CONDITION_VALUE_EDGE("DEVICE_BROWSER_CONDITION_VALUE_EDGE"),
    
    DEVICE_BROWSER_CONDITION_VALUE_OPERA("DEVICE_BROWSER_CONDITION_VALUE_OPERA"),
    
    DEVICE_BROWSER_CONDITION_VALUE_SAMSUNG_BROWSER("DEVICE_BROWSER_CONDITION_VALUE_SAMSUNG_BROWSER"),
    
    DEVICE_BROWSER_CONDITION_VALUE_ANY_IN_APP_BROWSER("DEVICE_BROWSER_CONDITION_VALUE_ANY_IN_APP_BROWSER"),
    
    DEVICE_BROWSER_CONDITION_VALUE_INSTAGRAM("DEVICE_BROWSER_CONDITION_VALUE_INSTAGRAM"),
    
    DEVICE_BROWSER_CONDITION_VALUE_FACEBOOK("DEVICE_BROWSER_CONDITION_VALUE_FACEBOOK"),
    
    DEVICE_BROWSER_CONDITION_VALUE_MESSENGER("DEVICE_BROWSER_CONDITION_VALUE_MESSENGER"),
    
    DEVICE_BROWSER_CONDITION_VALUE_THREADS("DEVICE_BROWSER_CONDITION_VALUE_THREADS"),
    
    DEVICE_BROWSER_CONDITION_VALUE_TIKTOK("DEVICE_BROWSER_CONDITION_VALUE_TIKTOK"),
    
    DEVICE_BROWSER_CONDITION_VALUE_SNAPCHAT("DEVICE_BROWSER_CONDITION_VALUE_SNAPCHAT"),
    
    DEVICE_BROWSER_CONDITION_VALUE_LINKEDIN("DEVICE_BROWSER_CONDITION_VALUE_LINKEDIN"),
    
    DEVICE_BROWSER_CONDITION_VALUE_PINTEREST("DEVICE_BROWSER_CONDITION_VALUE_PINTEREST"),
    
    DEVICE_BROWSER_CONDITION_VALUE_X("DEVICE_BROWSER_CONDITION_VALUE_X"),
    
    DEVICE_BROWSER_CONDITION_VALUE_WECHAT("DEVICE_BROWSER_CONDITION_VALUE_WECHAT"),
    
    DEVICE_BROWSER_CONDITION_VALUE_LINE("DEVICE_BROWSER_CONDITION_VALUE_LINE"),
    
    DEVICE_BROWSER_CONDITION_VALUE_GOOGLE_APP("DEVICE_BROWSER_CONDITION_VALUE_GOOGLE_APP"),
    
    DEVICE_BROWSER_CONDITION_VALUE_OTHER_IN_APP_BROWSER("DEVICE_BROWSER_CONDITION_VALUE_OTHER_IN_APP_BROWSER"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    ValueEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static ValueEnum fromValue(String value) {
      for (ValueEnum b : ValueEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<ValueEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final ValueEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public ValueEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return ValueEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      ValueEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_VALUE = "value";
  @SerializedName(SERIALIZED_NAME_VALUE)
  @javax.annotation.Nullable
  private ValueEnum value;

  public DeviceBrowserConditionOption() {
  }

  public DeviceBrowserConditionOption id(@javax.annotation.Nullable String id) {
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


  public DeviceBrowserConditionOption minAppVersion(@javax.annotation.Nullable String minAppVersion) {
    this.minAppVersion = minAppVersion;
    return this;
  }

  /**
   * Lowest app version this option matches, as dotted numbers (\&quot;400\&quot; or \&quot;447.0.1\&quot;). Only with a single app&#39;s value (Instagram, TikTok...), not with a browser family, ANY_IN_APP_BROWSER, OTHER_IN_APP_BROWSER, or Pinterest, which writes no version. A visit whose app version is unknown does not match.
   * @return minAppVersion
   */
  @javax.annotation.Nullable
  public String getMinAppVersion() {
    return minAppVersion;
  }

  public void setMinAppVersion(@javax.annotation.Nullable String minAppVersion) {
    this.minAppVersion = minAppVersion;
  }


  public DeviceBrowserConditionOption name(@javax.annotation.Nullable String name) {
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


  public DeviceBrowserConditionOption nextStepId(@javax.annotation.Nullable String nextStepId) {
    this.nextStepId = nextStepId;
    return this;
  }

  /**
   * Get nextStepId
   * @return nextStepId
   */
  @javax.annotation.Nullable
  public String getNextStepId() {
    return nextStepId;
  }

  public void setNextStepId(@javax.annotation.Nullable String nextStepId) {
    this.nextStepId = nextStepId;
  }


  public DeviceBrowserConditionOption value(@javax.annotation.Nullable ValueEnum value) {
    this.value = value;
    return this;
  }

  /**
   * Browser family or in-app browser to match.   - DEVICE_BROWSER_CONDITION_VALUE_CHROME: Chrome, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_SAFARI: Safari, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_FIREFOX: Firefox, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_EDGE: Edge, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_OPERA: Opera, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_SAMSUNG_BROWSER: Samsung Internet, in a regular browser  - DEVICE_BROWSER_CONDITION_VALUE_ANY_IN_APP_BROWSER: Any app&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_INSTAGRAM: Instagram&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_FACEBOOK: Facebook&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_MESSENGER: Messenger&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_THREADS: Threads&#39; in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_TIKTOK: TikTok&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_SNAPCHAT: Snapchat&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_LINKEDIN: LinkedIn&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_PINTEREST: Pinterest&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_X: X&#39;s (Twitter&#39;s) in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_WECHAT: WeChat&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_LINE: LINE&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_GOOGLE_APP: The Google app&#39;s in-app browser  - DEVICE_BROWSER_CONDITION_VALUE_OTHER_IN_APP_BROWSER: Another app&#39;s in-app browser that does not name the app (Android webview)
   * @return value
   */
  @javax.annotation.Nullable
  public ValueEnum getValue() {
    return value;
  }

  public void setValue(@javax.annotation.Nullable ValueEnum value) {
    this.value = value;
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
   * @return the DeviceBrowserConditionOption instance itself
   */
  public DeviceBrowserConditionOption putAdditionalProperty(String key, Object value) {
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
    DeviceBrowserConditionOption deviceBrowserConditionOption = (DeviceBrowserConditionOption) o;
    return Objects.equals(this.id, deviceBrowserConditionOption.id) &&
        Objects.equals(this.minAppVersion, deviceBrowserConditionOption.minAppVersion) &&
        Objects.equals(this.name, deviceBrowserConditionOption.name) &&
        Objects.equals(this.nextStepId, deviceBrowserConditionOption.nextStepId) &&
        Objects.equals(this.value, deviceBrowserConditionOption.value)&&
        Objects.equals(this.additionalProperties, deviceBrowserConditionOption.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, minAppVersion, name, nextStepId, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeviceBrowserConditionOption {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    minAppVersion: ").append(toIndentedString(minAppVersion)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    nextStepId: ").append(toIndentedString(nextStepId)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "minAppVersion", "name", "nextStepId", "value"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DeviceBrowserConditionOption
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DeviceBrowserConditionOption.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DeviceBrowserConditionOption is not found in the empty JSON string", DeviceBrowserConditionOption.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("minAppVersion") != null && !jsonObj.get("minAppVersion").isJsonNull()) && !jsonObj.get("minAppVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `minAppVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("minAppVersion").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("nextStepId") != null && !jsonObj.get("nextStepId").isJsonNull()) && !jsonObj.get("nextStepId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `nextStepId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("nextStepId").toString()));
      }
      if ((jsonObj.get("value") != null && !jsonObj.get("value").isJsonNull()) && !jsonObj.get("value").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `value` to be a primitive type in the JSON string but got `%s`", jsonObj.get("value").toString()));
      }
      // validate the optional field `value`
      if (jsonObj.get("value") != null && !jsonObj.get("value").isJsonNull()) {
        ValueEnum.validateJsonElement(jsonObj.get("value"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DeviceBrowserConditionOption.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DeviceBrowserConditionOption' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DeviceBrowserConditionOption> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DeviceBrowserConditionOption.class));

       return (TypeAdapter<T>) new TypeAdapter<DeviceBrowserConditionOption>() {
           @Override
           public void write(JsonWriter out, DeviceBrowserConditionOption value) throws IOException {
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
           public DeviceBrowserConditionOption read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             DeviceBrowserConditionOption instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of DeviceBrowserConditionOption given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DeviceBrowserConditionOption
   * @throws IOException if the JSON string is invalid with respect to DeviceBrowserConditionOption
   */
  public static DeviceBrowserConditionOption fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DeviceBrowserConditionOption.class);
  }

  /**
   * Convert an instance of DeviceBrowserConditionOption to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

