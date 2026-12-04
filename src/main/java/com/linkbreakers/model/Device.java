/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.205.5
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
import com.linkbreakers.model.InAppBrowserDetails;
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
 * The browser and hardware fingerprint of a visitor&#39;s device. Used to de-duplicate scans, enrich analytics and detect suspicious traffic.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class Device {
  public static final String SERIALIZED_NAME_ASN = "asn";
  @SerializedName(SERIALIZED_NAME_ASN)
  @javax.annotation.Nullable
  private Long asn;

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

  public static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  @javax.annotation.Nullable
  private String city;

  public static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @javax.annotation.Nullable
  private String country;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  /**
   * Who or what is operating this device: HUMAN (real visitor), BOT (crawler like Googlebot), AGENT (AI/LLM like GPTBot, ClaudeBot), or UNKNOWN.   - DEVICE_ACTOR_UNSPECIFIED: Actor not specified or not yet detected  - DEVICE_ACTOR_HUMAN: Human visitor using a browser (covers MOBILE, TABLET, DESKTOP device types)  - DEVICE_ACTOR_BOT: Automated crawler or scraper bot (e.g. Googlebot, BingBot, Applebot)  - DEVICE_ACTOR_AGENT: AI/LLM agent that names itself in its user agent (e.g. GPTBot, Claude-User, Perplexity-User, Gemini, Grok)  - DEVICE_ACTOR_UNKNOWN: Unable to classify the actor: the request sent no user agent  - DEVICE_ACTOR_AUTOMATED: A browser driven by software, whoever is behind it: an AI agent operating a browser, a test, a scraper or a monitor. Headless Chrome is recognized from its request (\&quot;Headless Chrome\&quot;); a visible browser under automation reports it (navigator.webdriver) on a link collecting data at the Advanced level, and is recognized from its next visit on (\&quot;Automated browser\&quot;)
   */
  @JsonAdapter(DeviceActorEnum.Adapter.class)
  public enum DeviceActorEnum {
    DEVICE_ACTOR_UNSPECIFIED("DEVICE_ACTOR_UNSPECIFIED"),
    
    DEVICE_ACTOR_HUMAN("DEVICE_ACTOR_HUMAN"),
    
    DEVICE_ACTOR_BOT("DEVICE_ACTOR_BOT"),
    
    DEVICE_ACTOR_AGENT("DEVICE_ACTOR_AGENT"),
    
    DEVICE_ACTOR_UNKNOWN("DEVICE_ACTOR_UNKNOWN"),
    
    DEVICE_ACTOR_AUTOMATED("DEVICE_ACTOR_AUTOMATED"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    DeviceActorEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static DeviceActorEnum fromValue(String value) {
      for (DeviceActorEnum b : DeviceActorEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<DeviceActorEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final DeviceActorEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public DeviceActorEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return DeviceActorEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      DeviceActorEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_DEVICE_ACTOR = "deviceActor";
  @SerializedName(SERIALIZED_NAME_DEVICE_ACTOR)
  @javax.annotation.Nullable
  private DeviceActorEnum deviceActor;

  public static final String SERIALIZED_NAME_DEVICE_ACTOR_NAME = "deviceActorName";
  @SerializedName(SERIALIZED_NAME_DEVICE_ACTOR_NAME)
  @javax.annotation.Nullable
  private String deviceActorName;

  public static final String SERIALIZED_NAME_DEVICE_ACTOR_ORIGIN = "deviceActorOrigin";
  @SerializedName(SERIALIZED_NAME_DEVICE_ACTOR_ORIGIN)
  @javax.annotation.Nullable
  private String deviceActorOrigin;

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

  /**
   * Physical form factor of the device (MOBILE, TABLET, DESKTOP, NATIVE, UNKNOWN). Does NOT indicate whether the visitor is human or a bot — see deviceActor for that.   - DEVICE_TYPE_UNSPECIFIED: Device type not specified or not yet detected  - DEVICE_TYPE_NATIVE: Native QR scanner (no browser capabilities reported)  - DEVICE_TYPE_MOBILE: Mobile handset browser  - DEVICE_TYPE_TABLET: Tablet browser  - DEVICE_TYPE_DESKTOP: Desktop or laptop browser  - DEVICE_TYPE_UNKNOWN: Unable to classify the device
   */
  @JsonAdapter(DeviceTypeEnum.Adapter.class)
  public enum DeviceTypeEnum {
    DEVICE_TYPE_UNSPECIFIED("DEVICE_TYPE_UNSPECIFIED"),
    
    DEVICE_TYPE_NATIVE("DEVICE_TYPE_NATIVE"),
    
    DEVICE_TYPE_MOBILE("DEVICE_TYPE_MOBILE"),
    
    DEVICE_TYPE_TABLET("DEVICE_TYPE_TABLET"),
    
    DEVICE_TYPE_DESKTOP("DEVICE_TYPE_DESKTOP"),
    
    DEVICE_TYPE_UNKNOWN("DEVICE_TYPE_UNKNOWN"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    DeviceTypeEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static DeviceTypeEnum fromValue(String value) {
      for (DeviceTypeEnum b : DeviceTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<DeviceTypeEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final DeviceTypeEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public DeviceTypeEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return DeviceTypeEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      DeviceTypeEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_DEVICE_TYPE = "deviceType";
  @SerializedName(SERIALIZED_NAME_DEVICE_TYPE)
  @javax.annotation.Nullable
  private DeviceTypeEnum deviceType;

  public static final String SERIALIZED_NAME_GPU = "gpu";
  @SerializedName(SERIALIZED_NAME_GPU)
  @javax.annotation.Nullable
  private String gpu;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  /**
   * The app whose in-app browser (webview) opened the link, read from the user agent. Apps open links in their own browser, often without a referrer, so the user agent is the only sign of where a click came from.   - IN_APP_BROWSER_UNSPECIFIED: Not read: the device is a bot or an agent, or no device details were collected (data collection level None)  - IN_APP_BROWSER_NONE: A regular browser (Safari, Chrome...), not an app&#39;s in-app browser  - IN_APP_BROWSER_INSTAGRAM: Instagram  - IN_APP_BROWSER_FACEBOOK: Facebook  - IN_APP_BROWSER_MESSENGER: Messenger  - IN_APP_BROWSER_THREADS: Threads  - IN_APP_BROWSER_TIKTOK: TikTok  - IN_APP_BROWSER_SNAPCHAT: Snapchat  - IN_APP_BROWSER_LINKEDIN: LinkedIn  - IN_APP_BROWSER_PINTEREST: Pinterest  - IN_APP_BROWSER_X: X (Twitter)  - IN_APP_BROWSER_WECHAT: WeChat  - IN_APP_BROWSER_LINE: LINE  - IN_APP_BROWSER_GOOGLE_APP: The Google app (Google Search app, GSA)  - IN_APP_BROWSER_OTHER: Another app&#39;s in-app browser that does not name the app (an Android webview, marked \&quot;; wv)\&quot;)
   */
  @JsonAdapter(InAppBrowserEnum.Adapter.class)
  public enum InAppBrowserEnum {
    IN_APP_BROWSER_UNSPECIFIED("IN_APP_BROWSER_UNSPECIFIED"),
    
    IN_APP_BROWSER_NONE("IN_APP_BROWSER_NONE"),
    
    IN_APP_BROWSER_INSTAGRAM("IN_APP_BROWSER_INSTAGRAM"),
    
    IN_APP_BROWSER_FACEBOOK("IN_APP_BROWSER_FACEBOOK"),
    
    IN_APP_BROWSER_MESSENGER("IN_APP_BROWSER_MESSENGER"),
    
    IN_APP_BROWSER_THREADS("IN_APP_BROWSER_THREADS"),
    
    IN_APP_BROWSER_TIKTOK("IN_APP_BROWSER_TIKTOK"),
    
    IN_APP_BROWSER_SNAPCHAT("IN_APP_BROWSER_SNAPCHAT"),
    
    IN_APP_BROWSER_LINKEDIN("IN_APP_BROWSER_LINKEDIN"),
    
    IN_APP_BROWSER_PINTEREST("IN_APP_BROWSER_PINTEREST"),
    
    IN_APP_BROWSER_X("IN_APP_BROWSER_X"),
    
    IN_APP_BROWSER_WECHAT("IN_APP_BROWSER_WECHAT"),
    
    IN_APP_BROWSER_LINE("IN_APP_BROWSER_LINE"),
    
    IN_APP_BROWSER_GOOGLE_APP("IN_APP_BROWSER_GOOGLE_APP"),
    
    IN_APP_BROWSER_OTHER("IN_APP_BROWSER_OTHER"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    InAppBrowserEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static InAppBrowserEnum fromValue(String value) {
      for (InAppBrowserEnum b : InAppBrowserEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<InAppBrowserEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final InAppBrowserEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public InAppBrowserEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return InAppBrowserEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      InAppBrowserEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_IN_APP_BROWSER = "inAppBrowser";
  @SerializedName(SERIALIZED_NAME_IN_APP_BROWSER)
  @javax.annotation.Nullable
  private InAppBrowserEnum inAppBrowser;

  public static final String SERIALIZED_NAME_IN_APP_BROWSER_DETAILS = "inAppBrowserDetails";
  @SerializedName(SERIALIZED_NAME_IN_APP_BROWSER_DETAILS)
  @javax.annotation.Nullable
  private InAppBrowserDetails inAppBrowserDetails;

  public static final String SERIALIZED_NAME_IN_APP_BROWSER_VERSION = "inAppBrowserVersion";
  @SerializedName(SERIALIZED_NAME_IN_APP_BROWSER_VERSION)
  @javax.annotation.Nullable
  private String inAppBrowserVersion;

  public static final String SERIALIZED_NAME_IP_ADDRESS = "ipAddress";
  @SerializedName(SERIALIZED_NAME_IP_ADDRESS)
  @javax.annotation.Nullable
  private String ipAddress;

  public static final String SERIALIZED_NAME_ISP = "isp";
  @SerializedName(SERIALIZED_NAME_ISP)
  @javax.annotation.Nullable
  private String isp;

  public static final String SERIALIZED_NAME_LAST_USED_AT = "lastUsedAt";
  @SerializedName(SERIALIZED_NAME_LAST_USED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastUsedAt;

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

  public static final String SERIALIZED_NAME_REGION = "region";
  @SerializedName(SERIALIZED_NAME_REGION)
  @javax.annotation.Nullable
  private String region;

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

  public static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @javax.annotation.Nullable
  private String state;

  public static final String SERIALIZED_NAME_TIMEZONE = "timezone";
  @SerializedName(SERIALIZED_NAME_TIMEZONE)
  @javax.annotation.Nullable
  private String timezone;

  public static final String SERIALIZED_NAME_TOUCH_SCREEN = "touchScreen";
  @SerializedName(SERIALIZED_NAME_TOUCH_SCREEN)
  @javax.annotation.Nullable
  private Boolean touchScreen;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_USER_AGENT = "userAgent";
  @SerializedName(SERIALIZED_NAME_USER_AGENT)
  @javax.annotation.Nullable
  private String userAgent;

  public Device() {
  }

  public Device asn(@javax.annotation.Nullable Long asn) {
    this.asn = asn;
    return this;
  }

  /**
   * Get asn
   * @return asn
   */
  @javax.annotation.Nullable
  public Long getAsn() {
    return asn;
  }

  public void setAsn(@javax.annotation.Nullable Long asn) {
    this.asn = asn;
  }


  public Device browserLanguage(@javax.annotation.Nullable String browserLanguage) {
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


  public Device browserName(@javax.annotation.Nullable String browserName) {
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


  public Device browserVersion(@javax.annotation.Nullable String browserVersion) {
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


  public Device city(@javax.annotation.Nullable String city) {
    this.city = city;
    return this;
  }

  /**
   * Get city
   * @return city
   */
  @javax.annotation.Nullable
  public String getCity() {
    return city;
  }

  public void setCity(@javax.annotation.Nullable String city) {
    this.city = city;
  }


  public Device country(@javax.annotation.Nullable String country) {
    this.country = country;
    return this;
  }

  /**
   * Get country
   * @return country
   */
  @javax.annotation.Nullable
  public String getCountry() {
    return country;
  }

  public void setCountry(@javax.annotation.Nullable String country) {
    this.country = country;
  }


  public Device createdAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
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


  public Device deviceActor(@javax.annotation.Nullable DeviceActorEnum deviceActor) {
    this.deviceActor = deviceActor;
    return this;
  }

  /**
   * Who or what is operating this device: HUMAN (real visitor), BOT (crawler like Googlebot), AGENT (AI/LLM like GPTBot, ClaudeBot), or UNKNOWN.   - DEVICE_ACTOR_UNSPECIFIED: Actor not specified or not yet detected  - DEVICE_ACTOR_HUMAN: Human visitor using a browser (covers MOBILE, TABLET, DESKTOP device types)  - DEVICE_ACTOR_BOT: Automated crawler or scraper bot (e.g. Googlebot, BingBot, Applebot)  - DEVICE_ACTOR_AGENT: AI/LLM agent that names itself in its user agent (e.g. GPTBot, Claude-User, Perplexity-User, Gemini, Grok)  - DEVICE_ACTOR_UNKNOWN: Unable to classify the actor: the request sent no user agent  - DEVICE_ACTOR_AUTOMATED: A browser driven by software, whoever is behind it: an AI agent operating a browser, a test, a scraper or a monitor. Headless Chrome is recognized from its request (\&quot;Headless Chrome\&quot;); a visible browser under automation reports it (navigator.webdriver) on a link collecting data at the Advanced level, and is recognized from its next visit on (\&quot;Automated browser\&quot;)
   * @return deviceActor
   */
  @javax.annotation.Nullable
  public DeviceActorEnum getDeviceActor() {
    return deviceActor;
  }

  public void setDeviceActor(@javax.annotation.Nullable DeviceActorEnum deviceActor) {
    this.deviceActor = deviceActor;
  }


  public Device deviceActorName(@javax.annotation.Nullable String deviceActorName) {
    this.deviceActorName = deviceActorName;
    return this;
  }

  /**
   * Specific actor or crawler name for non-human traffic (e.g. \&quot;Googlebot\&quot;, \&quot;GPTBot\&quot;, \&quot;ClaudeBot\&quot;). Only populated when deviceActor is BOT or AGENT. Null/empty for HUMAN visitors.
   * @return deviceActorName
   */
  @javax.annotation.Nullable
  public String getDeviceActorName() {
    return deviceActorName;
  }

  public void setDeviceActorName(@javax.annotation.Nullable String deviceActorName) {
    this.deviceActorName = deviceActorName;
  }


  public Device deviceActorOrigin(@javax.annotation.Nullable String deviceActorOrigin) {
    this.deviceActorOrigin = deviceActorOrigin;
    return this;
  }

  /**
   * Company or organization behind the actor (e.g. \&quot;Google\&quot;, \&quot;OpenAI\&quot;, \&quot;Anthropic\&quot;). Only populated when deviceActor is BOT or AGENT. Null/empty for HUMAN visitors.
   * @return deviceActorOrigin
   */
  @javax.annotation.Nullable
  public String getDeviceActorOrigin() {
    return deviceActorOrigin;
  }

  public void setDeviceActorOrigin(@javax.annotation.Nullable String deviceActorOrigin) {
    this.deviceActorOrigin = deviceActorOrigin;
  }


  public Device deviceBrand(@javax.annotation.Nullable String deviceBrand) {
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


  public Device deviceConcurrency(@javax.annotation.Nullable Integer deviceConcurrency) {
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


  public Device deviceMemory(@javax.annotation.Nullable Double deviceMemory) {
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


  public Device deviceName(@javax.annotation.Nullable String deviceName) {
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


  public Device deviceType(@javax.annotation.Nullable DeviceTypeEnum deviceType) {
    this.deviceType = deviceType;
    return this;
  }

  /**
   * Physical form factor of the device (MOBILE, TABLET, DESKTOP, NATIVE, UNKNOWN). Does NOT indicate whether the visitor is human or a bot — see deviceActor for that.   - DEVICE_TYPE_UNSPECIFIED: Device type not specified or not yet detected  - DEVICE_TYPE_NATIVE: Native QR scanner (no browser capabilities reported)  - DEVICE_TYPE_MOBILE: Mobile handset browser  - DEVICE_TYPE_TABLET: Tablet browser  - DEVICE_TYPE_DESKTOP: Desktop or laptop browser  - DEVICE_TYPE_UNKNOWN: Unable to classify the device
   * @return deviceType
   */
  @javax.annotation.Nullable
  public DeviceTypeEnum getDeviceType() {
    return deviceType;
  }

  public void setDeviceType(@javax.annotation.Nullable DeviceTypeEnum deviceType) {
    this.deviceType = deviceType;
  }


  public Device gpu(@javax.annotation.Nullable String gpu) {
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


  public Device id(@javax.annotation.Nullable String id) {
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


  public Device inAppBrowser(@javax.annotation.Nullable InAppBrowserEnum inAppBrowser) {
    this.inAppBrowser = inAppBrowser;
    return this;
  }

  /**
   * The app whose in-app browser (webview) opened the link, read from the user agent. Apps open links in their own browser, often without a referrer, so the user agent is the only sign of where a click came from.   - IN_APP_BROWSER_UNSPECIFIED: Not read: the device is a bot or an agent, or no device details were collected (data collection level None)  - IN_APP_BROWSER_NONE: A regular browser (Safari, Chrome...), not an app&#39;s in-app browser  - IN_APP_BROWSER_INSTAGRAM: Instagram  - IN_APP_BROWSER_FACEBOOK: Facebook  - IN_APP_BROWSER_MESSENGER: Messenger  - IN_APP_BROWSER_THREADS: Threads  - IN_APP_BROWSER_TIKTOK: TikTok  - IN_APP_BROWSER_SNAPCHAT: Snapchat  - IN_APP_BROWSER_LINKEDIN: LinkedIn  - IN_APP_BROWSER_PINTEREST: Pinterest  - IN_APP_BROWSER_X: X (Twitter)  - IN_APP_BROWSER_WECHAT: WeChat  - IN_APP_BROWSER_LINE: LINE  - IN_APP_BROWSER_GOOGLE_APP: The Google app (Google Search app, GSA)  - IN_APP_BROWSER_OTHER: Another app&#39;s in-app browser that does not name the app (an Android webview, marked \&quot;; wv)\&quot;)
   * @return inAppBrowser
   */
  @javax.annotation.Nullable
  public InAppBrowserEnum getInAppBrowser() {
    return inAppBrowser;
  }

  public void setInAppBrowser(@javax.annotation.Nullable InAppBrowserEnum inAppBrowser) {
    this.inAppBrowser = inAppBrowser;
  }


  public Device inAppBrowserDetails(@javax.annotation.Nullable InAppBrowserDetails inAppBrowserDetails) {
    this.inAppBrowserDetails = inAppBrowserDetails;
    return this;
  }

  /**
   * Get inAppBrowserDetails
   * @return inAppBrowserDetails
   */
  @javax.annotation.Nullable
  public InAppBrowserDetails getInAppBrowserDetails() {
    return inAppBrowserDetails;
  }

  public void setInAppBrowserDetails(@javax.annotation.Nullable InAppBrowserDetails inAppBrowserDetails) {
    this.inAppBrowserDetails = inAppBrowserDetails;
  }


  public Device inAppBrowserVersion(@javax.annotation.Nullable String inAppBrowserVersion) {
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


  public Device ipAddress(@javax.annotation.Nullable String ipAddress) {
    this.ipAddress = ipAddress;
    return this;
  }

  /**
   * Get ipAddress
   * @return ipAddress
   */
  @javax.annotation.Nullable
  public String getIpAddress() {
    return ipAddress;
  }

  public void setIpAddress(@javax.annotation.Nullable String ipAddress) {
    this.ipAddress = ipAddress;
  }


  public Device isp(@javax.annotation.Nullable String isp) {
    this.isp = isp;
    return this;
  }

  /**
   * Get isp
   * @return isp
   */
  @javax.annotation.Nullable
  public String getIsp() {
    return isp;
  }

  public void setIsp(@javax.annotation.Nullable String isp) {
    this.isp = isp;
  }


  public Device lastUsedAt(@javax.annotation.Nullable OffsetDateTime lastUsedAt) {
    this.lastUsedAt = lastUsedAt;
    return this;
  }

  /**
   * Get lastUsedAt
   * @return lastUsedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastUsedAt() {
    return lastUsedAt;
  }

  public void setLastUsedAt(@javax.annotation.Nullable OffsetDateTime lastUsedAt) {
    this.lastUsedAt = lastUsedAt;
  }


  public Device networkBandwidth(@javax.annotation.Nullable Double networkBandwidth) {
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


  public Device networkConnection(@javax.annotation.Nullable String networkConnection) {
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


  public Device networkRtt(@javax.annotation.Nullable Double networkRtt) {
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


  public Device platformName(@javax.annotation.Nullable String platformName) {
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


  public Device platformVersion(@javax.annotation.Nullable String platformVersion) {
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


  public Device region(@javax.annotation.Nullable String region) {
    this.region = region;
    return this;
  }

  /**
   * Get region
   * @return region
   */
  @javax.annotation.Nullable
  public String getRegion() {
    return region;
  }

  public void setRegion(@javax.annotation.Nullable String region) {
    this.region = region;
  }


  public Device screenHeight(@javax.annotation.Nullable Double screenHeight) {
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


  public Device screenRatio(@javax.annotation.Nullable Double screenRatio) {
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


  public Device screenWidth(@javax.annotation.Nullable Double screenWidth) {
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


  public Device state(@javax.annotation.Nullable String state) {
    this.state = state;
    return this;
  }

  /**
   * Get state
   * @return state
   */
  @javax.annotation.Nullable
  public String getState() {
    return state;
  }

  public void setState(@javax.annotation.Nullable String state) {
    this.state = state;
  }


  public Device timezone(@javax.annotation.Nullable String timezone) {
    this.timezone = timezone;
    return this;
  }

  /**
   * Get timezone
   * @return timezone
   */
  @javax.annotation.Nullable
  public String getTimezone() {
    return timezone;
  }

  public void setTimezone(@javax.annotation.Nullable String timezone) {
    this.timezone = timezone;
  }


  public Device touchScreen(@javax.annotation.Nullable Boolean touchScreen) {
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


  public Device updatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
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


  public Device userAgent(@javax.annotation.Nullable String userAgent) {
    this.userAgent = userAgent;
    return this;
  }

  /**
   * Get userAgent
   * @return userAgent
   */
  @javax.annotation.Nullable
  public String getUserAgent() {
    return userAgent;
  }

  public void setUserAgent(@javax.annotation.Nullable String userAgent) {
    this.userAgent = userAgent;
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
   * @return the Device instance itself
   */
  public Device putAdditionalProperty(String key, Object value) {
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
    Device device = (Device) o;
    return Objects.equals(this.asn, device.asn) &&
        Objects.equals(this.browserLanguage, device.browserLanguage) &&
        Objects.equals(this.browserName, device.browserName) &&
        Objects.equals(this.browserVersion, device.browserVersion) &&
        Objects.equals(this.city, device.city) &&
        Objects.equals(this.country, device.country) &&
        Objects.equals(this.createdAt, device.createdAt) &&
        Objects.equals(this.deviceActor, device.deviceActor) &&
        Objects.equals(this.deviceActorName, device.deviceActorName) &&
        Objects.equals(this.deviceActorOrigin, device.deviceActorOrigin) &&
        Objects.equals(this.deviceBrand, device.deviceBrand) &&
        Objects.equals(this.deviceConcurrency, device.deviceConcurrency) &&
        Objects.equals(this.deviceMemory, device.deviceMemory) &&
        Objects.equals(this.deviceName, device.deviceName) &&
        Objects.equals(this.deviceType, device.deviceType) &&
        Objects.equals(this.gpu, device.gpu) &&
        Objects.equals(this.id, device.id) &&
        Objects.equals(this.inAppBrowser, device.inAppBrowser) &&
        Objects.equals(this.inAppBrowserDetails, device.inAppBrowserDetails) &&
        Objects.equals(this.inAppBrowserVersion, device.inAppBrowserVersion) &&
        Objects.equals(this.ipAddress, device.ipAddress) &&
        Objects.equals(this.isp, device.isp) &&
        Objects.equals(this.lastUsedAt, device.lastUsedAt) &&
        Objects.equals(this.networkBandwidth, device.networkBandwidth) &&
        Objects.equals(this.networkConnection, device.networkConnection) &&
        Objects.equals(this.networkRtt, device.networkRtt) &&
        Objects.equals(this.platformName, device.platformName) &&
        Objects.equals(this.platformVersion, device.platformVersion) &&
        Objects.equals(this.region, device.region) &&
        Objects.equals(this.screenHeight, device.screenHeight) &&
        Objects.equals(this.screenRatio, device.screenRatio) &&
        Objects.equals(this.screenWidth, device.screenWidth) &&
        Objects.equals(this.state, device.state) &&
        Objects.equals(this.timezone, device.timezone) &&
        Objects.equals(this.touchScreen, device.touchScreen) &&
        Objects.equals(this.updatedAt, device.updatedAt) &&
        Objects.equals(this.userAgent, device.userAgent)&&
        Objects.equals(this.additionalProperties, device.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(asn, browserLanguage, browserName, browserVersion, city, country, createdAt, deviceActor, deviceActorName, deviceActorOrigin, deviceBrand, deviceConcurrency, deviceMemory, deviceName, deviceType, gpu, id, inAppBrowser, inAppBrowserDetails, inAppBrowserVersion, ipAddress, isp, lastUsedAt, networkBandwidth, networkConnection, networkRtt, platformName, platformVersion, region, screenHeight, screenRatio, screenWidth, state, timezone, touchScreen, updatedAt, userAgent, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Device {\n");
    sb.append("    asn: ").append(toIndentedString(asn)).append("\n");
    sb.append("    browserLanguage: ").append(toIndentedString(browserLanguage)).append("\n");
    sb.append("    browserName: ").append(toIndentedString(browserName)).append("\n");
    sb.append("    browserVersion: ").append(toIndentedString(browserVersion)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    deviceActor: ").append(toIndentedString(deviceActor)).append("\n");
    sb.append("    deviceActorName: ").append(toIndentedString(deviceActorName)).append("\n");
    sb.append("    deviceActorOrigin: ").append(toIndentedString(deviceActorOrigin)).append("\n");
    sb.append("    deviceBrand: ").append(toIndentedString(deviceBrand)).append("\n");
    sb.append("    deviceConcurrency: ").append(toIndentedString(deviceConcurrency)).append("\n");
    sb.append("    deviceMemory: ").append(toIndentedString(deviceMemory)).append("\n");
    sb.append("    deviceName: ").append(toIndentedString(deviceName)).append("\n");
    sb.append("    deviceType: ").append(toIndentedString(deviceType)).append("\n");
    sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    inAppBrowser: ").append(toIndentedString(inAppBrowser)).append("\n");
    sb.append("    inAppBrowserDetails: ").append(toIndentedString(inAppBrowserDetails)).append("\n");
    sb.append("    inAppBrowserVersion: ").append(toIndentedString(inAppBrowserVersion)).append("\n");
    sb.append("    ipAddress: ").append(toIndentedString(ipAddress)).append("\n");
    sb.append("    isp: ").append(toIndentedString(isp)).append("\n");
    sb.append("    lastUsedAt: ").append(toIndentedString(lastUsedAt)).append("\n");
    sb.append("    networkBandwidth: ").append(toIndentedString(networkBandwidth)).append("\n");
    sb.append("    networkConnection: ").append(toIndentedString(networkConnection)).append("\n");
    sb.append("    networkRtt: ").append(toIndentedString(networkRtt)).append("\n");
    sb.append("    platformName: ").append(toIndentedString(platformName)).append("\n");
    sb.append("    platformVersion: ").append(toIndentedString(platformVersion)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    screenHeight: ").append(toIndentedString(screenHeight)).append("\n");
    sb.append("    screenRatio: ").append(toIndentedString(screenRatio)).append("\n");
    sb.append("    screenWidth: ").append(toIndentedString(screenWidth)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    timezone: ").append(toIndentedString(timezone)).append("\n");
    sb.append("    touchScreen: ").append(toIndentedString(touchScreen)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    userAgent: ").append(toIndentedString(userAgent)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("asn", "browserLanguage", "browserName", "browserVersion", "city", "country", "createdAt", "deviceActor", "deviceActorName", "deviceActorOrigin", "deviceBrand", "deviceConcurrency", "deviceMemory", "deviceName", "deviceType", "gpu", "id", "inAppBrowser", "inAppBrowserDetails", "inAppBrowserVersion", "ipAddress", "isp", "lastUsedAt", "networkBandwidth", "networkConnection", "networkRtt", "platformName", "platformVersion", "region", "screenHeight", "screenRatio", "screenWidth", "state", "timezone", "touchScreen", "updatedAt", "userAgent"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Device
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Device.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Device is not found in the empty JSON string", Device.openapiRequiredFields.toString()));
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
      if ((jsonObj.get("city") != null && !jsonObj.get("city").isJsonNull()) && !jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("deviceActor") != null && !jsonObj.get("deviceActor").isJsonNull()) && !jsonObj.get("deviceActor").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceActor` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceActor").toString()));
      }
      // validate the optional field `deviceActor`
      if (jsonObj.get("deviceActor") != null && !jsonObj.get("deviceActor").isJsonNull()) {
        DeviceActorEnum.validateJsonElement(jsonObj.get("deviceActor"));
      }
      if ((jsonObj.get("deviceActorName") != null && !jsonObj.get("deviceActorName").isJsonNull()) && !jsonObj.get("deviceActorName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceActorName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceActorName").toString()));
      }
      if ((jsonObj.get("deviceActorOrigin") != null && !jsonObj.get("deviceActorOrigin").isJsonNull()) && !jsonObj.get("deviceActorOrigin").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceActorOrigin` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceActorOrigin").toString()));
      }
      if ((jsonObj.get("deviceBrand") != null && !jsonObj.get("deviceBrand").isJsonNull()) && !jsonObj.get("deviceBrand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceBrand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceBrand").toString()));
      }
      if ((jsonObj.get("deviceName") != null && !jsonObj.get("deviceName").isJsonNull()) && !jsonObj.get("deviceName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceName").toString()));
      }
      if ((jsonObj.get("deviceType") != null && !jsonObj.get("deviceType").isJsonNull()) && !jsonObj.get("deviceType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `deviceType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("deviceType").toString()));
      }
      // validate the optional field `deviceType`
      if (jsonObj.get("deviceType") != null && !jsonObj.get("deviceType").isJsonNull()) {
        DeviceTypeEnum.validateJsonElement(jsonObj.get("deviceType"));
      }
      if ((jsonObj.get("gpu") != null && !jsonObj.get("gpu").isJsonNull()) && !jsonObj.get("gpu").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `gpu` to be a primitive type in the JSON string but got `%s`", jsonObj.get("gpu").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("inAppBrowser") != null && !jsonObj.get("inAppBrowser").isJsonNull()) && !jsonObj.get("inAppBrowser").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `inAppBrowser` to be a primitive type in the JSON string but got `%s`", jsonObj.get("inAppBrowser").toString()));
      }
      // validate the optional field `inAppBrowser`
      if (jsonObj.get("inAppBrowser") != null && !jsonObj.get("inAppBrowser").isJsonNull()) {
        InAppBrowserEnum.validateJsonElement(jsonObj.get("inAppBrowser"));
      }
      // validate the optional field `inAppBrowserDetails`
      if (jsonObj.get("inAppBrowserDetails") != null && !jsonObj.get("inAppBrowserDetails").isJsonNull()) {
        InAppBrowserDetails.validateJsonElement(jsonObj.get("inAppBrowserDetails"));
      }
      if ((jsonObj.get("inAppBrowserVersion") != null && !jsonObj.get("inAppBrowserVersion").isJsonNull()) && !jsonObj.get("inAppBrowserVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `inAppBrowserVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("inAppBrowserVersion").toString()));
      }
      if ((jsonObj.get("ipAddress") != null && !jsonObj.get("ipAddress").isJsonNull()) && !jsonObj.get("ipAddress").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `ipAddress` to be a primitive type in the JSON string but got `%s`", jsonObj.get("ipAddress").toString()));
      }
      if ((jsonObj.get("isp") != null && !jsonObj.get("isp").isJsonNull()) && !jsonObj.get("isp").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `isp` to be a primitive type in the JSON string but got `%s`", jsonObj.get("isp").toString()));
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
      if ((jsonObj.get("region") != null && !jsonObj.get("region").isJsonNull()) && !jsonObj.get("region").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `region` to be a primitive type in the JSON string but got `%s`", jsonObj.get("region").toString()));
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("timezone") != null && !jsonObj.get("timezone").isJsonNull()) && !jsonObj.get("timezone").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `timezone` to be a primitive type in the JSON string but got `%s`", jsonObj.get("timezone").toString()));
      }
      if ((jsonObj.get("userAgent") != null && !jsonObj.get("userAgent").isJsonNull()) && !jsonObj.get("userAgent").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `userAgent` to be a primitive type in the JSON string but got `%s`", jsonObj.get("userAgent").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Device.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Device' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Device> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Device.class));

       return (TypeAdapter<T>) new TypeAdapter<Device>() {
           @Override
           public void write(JsonWriter out, Device value) throws IOException {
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
           public Device read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             Device instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of Device given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Device
   * @throws IOException if the JSON string is invalid with respect to Device
   */
  public static Device fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Device.class);
  }

  /**
   * Convert an instance of Device to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

