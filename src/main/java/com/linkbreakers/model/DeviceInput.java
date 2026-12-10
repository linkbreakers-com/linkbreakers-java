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
 * DeviceInput
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class DeviceInput {
  public static final String SERIALIZED_NAME_AUTOMATED = "automated";
  @SerializedName(SERIALIZED_NAME_AUTOMATED)
  @javax.annotation.Nullable
  private Boolean automated;

  public static final String SERIALIZED_NAME_BROWSER_LANGUAGE = "browserLanguage";
  @SerializedName(SERIALIZED_NAME_BROWSER_LANGUAGE)
  @javax.annotation.Nullable
  private String browserLanguage;

  public static final String SERIALIZED_NAME_BROWSER_NAME = "browserName";
  @SerializedName(SERIALIZED_NAME_BROWSER_NAME)
  @javax.annotation.Nullable
  private String browserName;

  public static final String SERIALIZED_NAME_BROWSER_VERSION = "browserVersion";
  @SerializedName(SERIALIZED_NAME_BROWSER_VERSION)
  @javax.annotation.Nullable
  private String browserVersion;

  public static final String SERIALIZED_NAME_DEVICE_BRAND = "deviceBrand";
  @SerializedName(SERIALIZED_NAME_DEVICE_BRAND)
  @javax.annotation.Nullable
  private String deviceBrand;

  public static final String SERIALIZED_NAME_DEVICE_CONCURRENCY = "deviceConcurrency";
  @SerializedName(SERIALIZED_NAME_DEVICE_CONCURRENCY)
  @javax.annotation.Nullable
  private Integer deviceConcurrency;

  public static final String SERIALIZED_NAME_DEVICE_MEMORY = "deviceMemory";
  @SerializedName(SERIALIZED_NAME_DEVICE_MEMORY)
  @javax.annotation.Nullable
  private Double deviceMemory;

  public static final String SERIALIZED_NAME_DEVICE_NAME = "deviceName";
  @SerializedName(SERIALIZED_NAME_DEVICE_NAME)
  @javax.annotation.Nullable
  private String deviceName;

  public static final String SERIALIZED_NAME_GPU = "gpu";
  @SerializedName(SERIALIZED_NAME_GPU)
  @javax.annotation.Nullable
  private String gpu;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_NETWORK_BANDWIDTH = "networkBandwidth";
  @SerializedName(SERIALIZED_NAME_NETWORK_BANDWIDTH)
  @javax.annotation.Nullable
  private Double networkBandwidth;

  public static final String SERIALIZED_NAME_NETWORK_CONNECTION = "networkConnection";
  @SerializedName(SERIALIZED_NAME_NETWORK_CONNECTION)
  @javax.annotation.Nullable
  private String networkConnection;

  public static final String SERIALIZED_NAME_NETWORK_RTT = "networkRtt";
  @SerializedName(SERIALIZED_NAME_NETWORK_RTT)
  @javax.annotation.Nullable
  private Double networkRtt;

  public static final String SERIALIZED_NAME_PLATFORM_NAME = "platformName";
  @SerializedName(SERIALIZED_NAME_PLATFORM_NAME)
  @javax.annotation.Nullable
  private String platformName;

  public static final String SERIALIZED_NAME_PLATFORM_VERSION = "platformVersion";
  @SerializedName(SERIALIZED_NAME_PLATFORM_VERSION)
  @javax.annotation.Nullable
  private String platformVersion;

  public static final String SERIALIZED_NAME_SCREEN_HEIGHT = "screenHeight";
  @SerializedName(SERIALIZED_NAME_SCREEN_HEIGHT)
  @javax.annotation.Nullable
  private Double screenHeight;

  public static final String SERIALIZED_NAME_SCREEN_RATIO = "screenRatio";
  @SerializedName(SERIALIZED_NAME_SCREEN_RATIO)
  @javax.annotation.Nullable
  private Double screenRatio;

  public static final String SERIALIZED_NAME_SCREEN_WIDTH = "screenWidth";
  @SerializedName(SERIALIZED_NAME_SCREEN_WIDTH)
  @javax.annotation.Nullable
  private Double screenWidth;

  public static final String SERIALIZED_NAME_TOUCH_SCREEN = "touchScreen";
  @SerializedName(SERIALIZED_NAME_TOUCH_SCREEN)
  @javax.annotation.Nullable
  private Boolean touchScreen;

  public DeviceInput() {
  }

  public DeviceInput automated(@javax.annotation.Nullable Boolean automated) {
    this.automated = automated;
    return this;
  }

  /**
   * True when the browser reports it is driven by automation (navigator.webdriver), as a remote-controlled Chrome does even though its requests look like a person&#39;s. Sent by the Advanced data collection page; the device is then recorded as AUTOMATED, \&quot;Automated browser\&quot;, and later visits from it take the automated branch of an actor condition.
   * @return automated
   */
  @javax.annotation.Nullable
  public Boolean getAutomated() {
    return automated;
  }

  public void setAutomated(@javax.annotation.Nullable Boolean automated) {
    this.automated = automated;
  }


  public DeviceInput browserLanguage(@javax.annotation.Nullable String browserLanguage) {
    this.browserLanguage = browserLanguage;
    return this;
  }

  /**
   * Get browserLanguage
   * @return browserLanguage
   */
  @javax.annotation.Nullable
  public String getBrowserLanguage() {
    return browserLanguage;
  }

  public void setBrowserLanguage(@javax.annotation.Nullable String browserLanguage) {
    this.browserLanguage = browserLanguage;
  }


  public DeviceInput browserName(@javax.annotation.Nullable String browserName) {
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


  public DeviceInput browserVersion(@javax.annotation.Nullable String browserVersion) {
    this.browserVersion = browserVersion;
    return this;
  }

  /**
   * Get browserVersion
   * @return browserVersion
   */
  @javax.annotation.Nullable
  public String getBrowserVersion() {
    return browserVersion;
  }

  public void setBrowserVersion(@javax.annotation.Nullable String browserVersion) {
    this.browserVersion = browserVersion;
  }


  public DeviceInput deviceBrand(@javax.annotation.Nullable String deviceBrand) {
    this.deviceBrand = deviceBrand;
    return this;
  }

  /**
   * Get deviceBrand
   * @return deviceBrand
   */
  @javax.annotation.Nullable
  public String getDeviceBrand() {
    return deviceBrand;
  }

  public void setDeviceBrand(@javax.annotation.Nullable String deviceBrand) {
    this.deviceBrand = deviceBrand;
  }


  public DeviceInput deviceConcurrency(@javax.annotation.Nullable Integer deviceConcurrency) {
    this.deviceConcurrency = deviceConcurrency;
    return this;
  }

  /**
   * Get deviceConcurrency
   * @return deviceConcurrency
   */
  @javax.annotation.Nullable
  public Integer getDeviceConcurrency() {
    return deviceConcurrency;
  }

  public void setDeviceConcurrency(@javax.annotation.Nullable Integer deviceConcurrency) {
    this.deviceConcurrency = deviceConcurrency;
  }


  public DeviceInput deviceMemory(@javax.annotation.Nullable Double deviceMemory) {
    this.deviceMemory = deviceMemory;
    return this;
  }

  /**
   * Get deviceMemory
   * @return deviceMemory
   */
  @javax.annotation.Nullable
  public Double getDeviceMemory() {
    return deviceMemory;
  }

  public void setDeviceMemory(@javax.annotation.Nullable Double deviceMemory) {
    this.deviceMemory = deviceMemory;
  }


  public DeviceInput deviceName(@javax.annotation.Nullable String deviceName) {
    this.deviceName = deviceName;
    return this;
  }

  /**
   * Get deviceName
   * @return deviceName
   */
  @javax.annotation.Nullable
  public String getDeviceName() {
    return deviceName;
  }

  public void setDeviceName(@javax.annotation.Nullable String deviceName) {
    this.deviceName = deviceName;
  }


  public DeviceInput gpu(@javax.annotation.Nullable String gpu) {
    this.gpu = gpu;
    return this;
  }

  /**
   * Get gpu
   * @return gpu
   */
  @javax.annotation.Nullable
  public String getGpu() {
    return gpu;
  }

  public void setGpu(@javax.annotation.Nullable String gpu) {
    this.gpu = gpu;
  }


  public DeviceInput id(@javax.annotation.Nullable String id) {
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


  public DeviceInput networkBandwidth(@javax.annotation.Nullable Double networkBandwidth) {
    this.networkBandwidth = networkBandwidth;
    return this;
  }

  /**
   * Get networkBandwidth
   * @return networkBandwidth
   */
  @javax.annotation.Nullable
  public Double getNetworkBandwidth() {
    return networkBandwidth;
  }

  public void setNetworkBandwidth(@javax.annotation.Nullable Double networkBandwidth) {
    this.networkBandwidth = networkBandwidth;
  }


  public DeviceInput networkConnection(@javax.annotation.Nullable String networkConnection) {
    this.networkConnection = networkConnection;
    return this;
  }

  /**
   * Get networkConnection
   * @return networkConnection
   */
  @javax.annotation.Nullable
  public String getNetworkConnection() {
    return networkConnection;
  }

  public void setNetworkConnection(@javax.annotation.Nullable String networkConnection) {
    this.networkConnection = networkConnection;
  }


  public DeviceInput networkRtt(@javax.annotation.Nullable Double networkRtt) {
    this.networkRtt = networkRtt;
    return this;
  }

  /**
   * Get networkRtt
   * @return networkRtt
   */
  @javax.annotation.Nullable
  public Double getNetworkRtt() {
    return networkRtt;
  }

  public void setNetworkRtt(@javax.annotation.Nullable Double networkRtt) {
    this.networkRtt = networkRtt;
  }


  public DeviceInput platformName(@javax.annotation.Nullable String platformName) {
    this.platformName = platformName;
    return this;
  }

  /**
   * Get platformName
   * @return platformName
   */
  @javax.annotation.Nullable
  public String getPlatformName() {
    return platformName;
  }

  public void setPlatformName(@javax.annotation.Nullable String platformName) {
    this.platformName = platformName;
  }


  public DeviceInput platformVersion(@javax.annotation.Nullable String platformVersion) {
    this.platformVersion = platformVersion;
    return this;
  }

  /**
   * Get platformVersion
   * @return platformVersion
   */
  @javax.annotation.Nullable
  public String getPlatformVersion() {
    return platformVersion;
  }

  public void setPlatformVersion(@javax.annotation.Nullable String platformVersion) {
    this.platformVersion = platformVersion;
  }


  public DeviceInput screenHeight(@javax.annotation.Nullable Double screenHeight) {
    this.screenHeight = screenHeight;
    return this;
  }

  /**
   * Get screenHeight
   * @return screenHeight
   */
  @javax.annotation.Nullable
  public Double getScreenHeight() {
    return screenHeight;
  }

  public void setScreenHeight(@javax.annotation.Nullable Double screenHeight) {
    this.screenHeight = screenHeight;
  }


  public DeviceInput screenRatio(@javax.annotation.Nullable Double screenRatio) {
    this.screenRatio = screenRatio;
    return this;
  }

  /**
   * Get screenRatio
   * @return screenRatio
   */
  @javax.annotation.Nullable
  public Double getScreenRatio() {
    return screenRatio;
  }

  public void setScreenRatio(@javax.annotation.Nullable Double screenRatio) {
    this.screenRatio = screenRatio;
  }


  public DeviceInput screenWidth(@javax.annotation.Nullable Double screenWidth) {
    this.screenWidth = screenWidth;
    return this;
  }

  /**
   * Get screenWidth
   * @return screenWidth
   */
  @javax.annotation.Nullable
  public Double getScreenWidth() {
    return screenWidth;
  }

  public void setScreenWidth(@javax.annotation.Nullable Double screenWidth) {
    this.screenWidth = screenWidth;
  }


  public DeviceInput touchScreen(@javax.annotation.Nullable Boolean touchScreen) {
    this.touchScreen = touchScreen;
    return this;
  }

  /**
   * Get touchScreen
   * @return touchScreen
   */
  @javax.annotation.Nullable
  public Boolean getTouchScreen() {
    return touchScreen;
  }

  public void setTouchScreen(@javax.annotation.Nullable Boolean touchScreen) {
    this.touchScreen = touchScreen;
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
   * @return the DeviceInput instance itself
   */
  public DeviceInput putAdditionalProperty(String key, Object value) {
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
    DeviceInput deviceInput = (DeviceInput) o;
    return Objects.equals(this.automated, deviceInput.automated) &&
        Objects.equals(this.browserLanguage, deviceInput.browserLanguage) &&
        Objects.equals(this.browserName, deviceInput.browserName) &&
        Objects.equals(this.browserVersion, deviceInput.browserVersion) &&
        Objects.equals(this.deviceBrand, deviceInput.deviceBrand) &&
        Objects.equals(this.deviceConcurrency, deviceInput.deviceConcurrency) &&
        Objects.equals(this.deviceMemory, deviceInput.deviceMemory) &&
        Objects.equals(this.deviceName, deviceInput.deviceName) &&
        Objects.equals(this.gpu, deviceInput.gpu) &&
        Objects.equals(this.id, deviceInput.id) &&
        Objects.equals(this.networkBandwidth, deviceInput.networkBandwidth) &&
        Objects.equals(this.networkConnection, deviceInput.networkConnection) &&
        Objects.equals(this.networkRtt, deviceInput.networkRtt) &&
        Objects.equals(this.platformName, deviceInput.platformName) &&
        Objects.equals(this.platformVersion, deviceInput.platformVersion) &&
        Objects.equals(this.screenHeight, deviceInput.screenHeight) &&
        Objects.equals(this.screenRatio, deviceInput.screenRatio) &&
        Objects.equals(this.screenWidth, deviceInput.screenWidth) &&
        Objects.equals(this.touchScreen, deviceInput.touchScreen)&&
        Objects.equals(this.additionalProperties, deviceInput.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(automated, browserLanguage, browserName, browserVersion, deviceBrand, deviceConcurrency, deviceMemory, deviceName, gpu, id, networkBandwidth, networkConnection, networkRtt, platformName, platformVersion, screenHeight, screenRatio, screenWidth, touchScreen, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeviceInput {\n");
    sb.append("    automated: ").append(toIndentedString(automated)).append("\n");
    sb.append("    browserLanguage: ").append(toIndentedString(browserLanguage)).append("\n");
    sb.append("    browserName: ").append(toIndentedString(browserName)).append("\n");
    sb.append("    browserVersion: ").append(toIndentedString(browserVersion)).append("\n");
    sb.append("    deviceBrand: ").append(toIndentedString(deviceBrand)).append("\n");
    sb.append("    deviceConcurrency: ").append(toIndentedString(deviceConcurrency)).append("\n");
    sb.append("    deviceMemory: ").append(toIndentedString(deviceMemory)).append("\n");
    sb.append("    deviceName: ").append(toIndentedString(deviceName)).append("\n");
    sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    networkBandwidth: ").append(toIndentedString(networkBandwidth)).append("\n");
    sb.append("    networkConnection: ").append(toIndentedString(networkConnection)).append("\n");
    sb.append("    networkRtt: ").append(toIndentedString(networkRtt)).append("\n");
    sb.append("    platformName: ").append(toIndentedString(platformName)).append("\n");
    sb.append("    platformVersion: ").append(toIndentedString(platformVersion)).append("\n");
    sb.append("    screenHeight: ").append(toIndentedString(screenHeight)).append("\n");
    sb.append("    screenRatio: ").append(toIndentedString(screenRatio)).append("\n");
    sb.append("    screenWidth: ").append(toIndentedString(screenWidth)).append("\n");
    sb.append("    touchScreen: ").append(toIndentedString(touchScreen)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("automated", "browserLanguage", "browserName", "browserVersion", "deviceBrand", "deviceConcurrency", "deviceMemory", "deviceName", "gpu", "id", "networkBandwidth", "networkConnection", "networkRtt", "platformName", "platformVersion", "screenHeight", "screenRatio", "screenWidth", "touchScreen"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DeviceInput
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DeviceInput.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DeviceInput is not found in the empty JSON string", DeviceInput.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("browserLanguage") != null && !jsonObj.get("browserLanguage").isJsonNull()) && !jsonObj.get("browserLanguage").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `browserLanguage` to be a primitive type in the JSON string but got `%s`", jsonObj.get("browserLanguage").toString()));
      }
      if ((jsonObj.get("browserName") != null && !jsonObj.get("browserName").isJsonNull()) && !jsonObj.get("browserName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `browserName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("browserName").toString()));
      }
      if ((jsonObj.get("browserVersion") != null && !jsonObj.get("browserVersion").isJsonNull()) && !jsonObj.get("browserVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `browserVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("browserVersion").toString()));
      }
      if ((jsonObj.get("deviceBrand") != null && !jsonObj.get("deviceBrand").isJsonNull()) && !jsonObj.get("deviceBrand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceBrand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceBrand").toString()));
      }
      if ((jsonObj.get("deviceName") != null && !jsonObj.get("deviceName").isJsonNull()) && !jsonObj.get("deviceName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceName").toString()));
      }
      if ((jsonObj.get("gpu") != null && !jsonObj.get("gpu").isJsonNull()) && !jsonObj.get("gpu").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `gpu` to be a primitive type in the JSON string but got `%s`", jsonObj.get("gpu").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("networkConnection") != null && !jsonObj.get("networkConnection").isJsonNull()) && !jsonObj.get("networkConnection").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `networkConnection` to be a primitive type in the JSON string but got `%s`", jsonObj.get("networkConnection").toString()));
      }
      if ((jsonObj.get("platformName") != null && !jsonObj.get("platformName").isJsonNull()) && !jsonObj.get("platformName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `platformName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("platformName").toString()));
      }
      if ((jsonObj.get("platformVersion") != null && !jsonObj.get("platformVersion").isJsonNull()) && !jsonObj.get("platformVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `platformVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("platformVersion").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DeviceInput.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DeviceInput' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DeviceInput> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DeviceInput.class));

       return (TypeAdapter<T>) new TypeAdapter<DeviceInput>() {
           @Override
           public void write(JsonWriter out, DeviceInput value) throws IOException {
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
           public DeviceInput read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             DeviceInput instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of DeviceInput given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DeviceInput
   * @throws IOException if the JSON string is invalid with respect to DeviceInput
   */
  public static DeviceInput fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DeviceInput.class);
  }

  /**
   * Convert an instance of DeviceInput to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

