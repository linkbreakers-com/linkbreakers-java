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
import com.linkbreakers.model.ChatBotTraceData;
import com.linkbreakers.model.ContactCardTraceData;
import com.linkbreakers.model.CountryConditionTraceData;
import com.linkbreakers.model.DayOfMonthConditionTraceData;
import com.linkbreakers.model.DayOfWeekConditionTraceData;
import com.linkbreakers.model.DeviceActorConditionTraceData;
import com.linkbreakers.model.DeviceBrandConditionTraceData;
import com.linkbreakers.model.DeviceBrowserConditionTraceData;
import com.linkbreakers.model.DevicePlatformConditionTraceData;
import com.linkbreakers.model.DeviceTypeConditionTraceData;
import com.linkbreakers.model.EntryAccessTraceData;
import com.linkbreakers.model.FormTraceData;
import com.linkbreakers.model.IdentifyVisitorTraceData;
import com.linkbreakers.model.LanguageConditionTraceData;
import com.linkbreakers.model.LocationRequestTraceData;
import com.linkbreakers.model.MediaTraceData;
import com.linkbreakers.model.MultiLinkTraceData;
import com.linkbreakers.model.PasswordTraceData;
import com.linkbreakers.model.RedirectTraceData;
import com.linkbreakers.model.SocialLinksTraceData;
import com.linkbreakers.model.SpecificDateConditionTraceData;
import com.linkbreakers.model.TimeOfDayConditionTraceData;
import com.linkbreakers.model.TrafficSplitTraceData;
import com.linkbreakers.model.VisitTypeConditionTraceData;
import com.linkbreakers.model.VisitorDataConditionTraceData;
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
 * Captures the payload for a completed workflow step.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class EventTraceData {
  public static final String SERIALIZED_NAME_CHAT_BOT = "chatBot";
  @SerializedName(SERIALIZED_NAME_CHAT_BOT)
  @javax.annotation.Nullable
  private ChatBotTraceData chatBot;

  public static final String SERIALIZED_NAME_CONTACT_CARD = "contactCard";
  @SerializedName(SERIALIZED_NAME_CONTACT_CARD)
  @javax.annotation.Nullable
  private ContactCardTraceData contactCard;

  public static final String SERIALIZED_NAME_COUNTRY_CONDITION = "countryCondition";
  @SerializedName(SERIALIZED_NAME_COUNTRY_CONDITION)
  @javax.annotation.Nullable
  private CountryConditionTraceData countryCondition;

  public static final String SERIALIZED_NAME_DAY_OF_MONTH_CONDITION = "dayOfMonthCondition";
  @SerializedName(SERIALIZED_NAME_DAY_OF_MONTH_CONDITION)
  @javax.annotation.Nullable
  private DayOfMonthConditionTraceData dayOfMonthCondition;

  public static final String SERIALIZED_NAME_DAY_OF_WEEK_CONDITION = "dayOfWeekCondition";
  @SerializedName(SERIALIZED_NAME_DAY_OF_WEEK_CONDITION)
  @javax.annotation.Nullable
  private DayOfWeekConditionTraceData dayOfWeekCondition;

  public static final String SERIALIZED_NAME_DEVICE_ACTOR_CONDITION = "deviceActorCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_ACTOR_CONDITION)
  @javax.annotation.Nullable
  private DeviceActorConditionTraceData deviceActorCondition;

  public static final String SERIALIZED_NAME_DEVICE_BRAND_CONDITION = "deviceBrandCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_BRAND_CONDITION)
  @javax.annotation.Nullable
  private DeviceBrandConditionTraceData deviceBrandCondition;

  public static final String SERIALIZED_NAME_DEVICE_BROWSER_CONDITION = "deviceBrowserCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_BROWSER_CONDITION)
  @javax.annotation.Nullable
  private DeviceBrowserConditionTraceData deviceBrowserCondition;

  public static final String SERIALIZED_NAME_DEVICE_PLATFORM_CONDITION = "devicePlatformCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_PLATFORM_CONDITION)
  @javax.annotation.Nullable
  private DevicePlatformConditionTraceData devicePlatformCondition;

  public static final String SERIALIZED_NAME_DEVICE_TYPE_CONDITION = "deviceTypeCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_TYPE_CONDITION)
  @javax.annotation.Nullable
  private DeviceTypeConditionTraceData deviceTypeCondition;

  public static final String SERIALIZED_NAME_ENTRY_ACCESS = "entryAccess";
  @SerializedName(SERIALIZED_NAME_ENTRY_ACCESS)
  @javax.annotation.Nullable
  private EntryAccessTraceData entryAccess;

  public static final String SERIALIZED_NAME_FORM = "form";
  @SerializedName(SERIALIZED_NAME_FORM)
  @javax.annotation.Nullable
  private FormTraceData form;

  public static final String SERIALIZED_NAME_IDENTIFY_VISITOR = "identifyVisitor";
  @SerializedName(SERIALIZED_NAME_IDENTIFY_VISITOR)
  @javax.annotation.Nullable
  private IdentifyVisitorTraceData identifyVisitor;

  public static final String SERIALIZED_NAME_LANGUAGE_CONDITION = "languageCondition";
  @SerializedName(SERIALIZED_NAME_LANGUAGE_CONDITION)
  @javax.annotation.Nullable
  private LanguageConditionTraceData languageCondition;

  public static final String SERIALIZED_NAME_LOCATION_REQUEST = "locationRequest";
  @SerializedName(SERIALIZED_NAME_LOCATION_REQUEST)
  @javax.annotation.Nullable
  private LocationRequestTraceData locationRequest;

  public static final String SERIALIZED_NAME_MEDIA = "media";
  @SerializedName(SERIALIZED_NAME_MEDIA)
  @javax.annotation.Nullable
  private MediaTraceData media;

  public static final String SERIALIZED_NAME_MULTI_LINK = "multiLink";
  @SerializedName(SERIALIZED_NAME_MULTI_LINK)
  @javax.annotation.Nullable
  private MultiLinkTraceData multiLink;

  public static final String SERIALIZED_NAME_PASSWORD = "password";
  @SerializedName(SERIALIZED_NAME_PASSWORD)
  @javax.annotation.Nullable
  private PasswordTraceData password;

  public static final String SERIALIZED_NAME_REDIRECT = "redirect";
  @SerializedName(SERIALIZED_NAME_REDIRECT)
  @javax.annotation.Nullable
  private RedirectTraceData redirect;

  public static final String SERIALIZED_NAME_SOCIAL_LINKS = "socialLinks";
  @SerializedName(SERIALIZED_NAME_SOCIAL_LINKS)
  @javax.annotation.Nullable
  private SocialLinksTraceData socialLinks;

  public static final String SERIALIZED_NAME_SPECIFIC_DATE_CONDITION = "specificDateCondition";
  @SerializedName(SERIALIZED_NAME_SPECIFIC_DATE_CONDITION)
  @javax.annotation.Nullable
  private SpecificDateConditionTraceData specificDateCondition;

  public static final String SERIALIZED_NAME_TIME_OF_DAY_CONDITION = "timeOfDayCondition";
  @SerializedName(SERIALIZED_NAME_TIME_OF_DAY_CONDITION)
  @javax.annotation.Nullable
  private TimeOfDayConditionTraceData timeOfDayCondition;

  public static final String SERIALIZED_NAME_TRAFFIC_SPLIT = "trafficSplit";
  @SerializedName(SERIALIZED_NAME_TRAFFIC_SPLIT)
  @javax.annotation.Nullable
  private TrafficSplitTraceData trafficSplit;

  public static final String SERIALIZED_NAME_VISIT_TYPE_CONDITION = "visitTypeCondition";
  @SerializedName(SERIALIZED_NAME_VISIT_TYPE_CONDITION)
  @javax.annotation.Nullable
  private VisitTypeConditionTraceData visitTypeCondition;

  public static final String SERIALIZED_NAME_VISITOR_DATA_CONDITION = "visitorDataCondition";
  @SerializedName(SERIALIZED_NAME_VISITOR_DATA_CONDITION)
  @javax.annotation.Nullable
  private VisitorDataConditionTraceData visitorDataCondition;

  public EventTraceData() {
  }

  public EventTraceData chatBot(@javax.annotation.Nullable ChatBotTraceData chatBot) {
    this.chatBot = chatBot;
    return this;
  }

  /**
   * Get chatBot
   * @return chatBot
   */
  @javax.annotation.Nullable
  public ChatBotTraceData getChatBot() {
    return chatBot;
  }

  public void setChatBot(@javax.annotation.Nullable ChatBotTraceData chatBot) {
    this.chatBot = chatBot;
  }


  public EventTraceData contactCard(@javax.annotation.Nullable ContactCardTraceData contactCard) {
    this.contactCard = contactCard;
    return this;
  }

  /**
   * Get contactCard
   * @return contactCard
   */
  @javax.annotation.Nullable
  public ContactCardTraceData getContactCard() {
    return contactCard;
  }

  public void setContactCard(@javax.annotation.Nullable ContactCardTraceData contactCard) {
    this.contactCard = contactCard;
  }


  public EventTraceData countryCondition(@javax.annotation.Nullable CountryConditionTraceData countryCondition) {
    this.countryCondition = countryCondition;
    return this;
  }

  /**
   * Get countryCondition
   * @return countryCondition
   */
  @javax.annotation.Nullable
  public CountryConditionTraceData getCountryCondition() {
    return countryCondition;
  }

  public void setCountryCondition(@javax.annotation.Nullable CountryConditionTraceData countryCondition) {
    this.countryCondition = countryCondition;
  }


  public EventTraceData dayOfMonthCondition(@javax.annotation.Nullable DayOfMonthConditionTraceData dayOfMonthCondition) {
    this.dayOfMonthCondition = dayOfMonthCondition;
    return this;
  }

  /**
   * Get dayOfMonthCondition
   * @return dayOfMonthCondition
   */
  @javax.annotation.Nullable
  public DayOfMonthConditionTraceData getDayOfMonthCondition() {
    return dayOfMonthCondition;
  }

  public void setDayOfMonthCondition(@javax.annotation.Nullable DayOfMonthConditionTraceData dayOfMonthCondition) {
    this.dayOfMonthCondition = dayOfMonthCondition;
  }


  public EventTraceData dayOfWeekCondition(@javax.annotation.Nullable DayOfWeekConditionTraceData dayOfWeekCondition) {
    this.dayOfWeekCondition = dayOfWeekCondition;
    return this;
  }

  /**
   * Get dayOfWeekCondition
   * @return dayOfWeekCondition
   */
  @javax.annotation.Nullable
  public DayOfWeekConditionTraceData getDayOfWeekCondition() {
    return dayOfWeekCondition;
  }

  public void setDayOfWeekCondition(@javax.annotation.Nullable DayOfWeekConditionTraceData dayOfWeekCondition) {
    this.dayOfWeekCondition = dayOfWeekCondition;
  }


  public EventTraceData deviceActorCondition(@javax.annotation.Nullable DeviceActorConditionTraceData deviceActorCondition) {
    this.deviceActorCondition = deviceActorCondition;
    return this;
  }

  /**
   * Get deviceActorCondition
   * @return deviceActorCondition
   */
  @javax.annotation.Nullable
  public DeviceActorConditionTraceData getDeviceActorCondition() {
    return deviceActorCondition;
  }

  public void setDeviceActorCondition(@javax.annotation.Nullable DeviceActorConditionTraceData deviceActorCondition) {
    this.deviceActorCondition = deviceActorCondition;
  }


  public EventTraceData deviceBrandCondition(@javax.annotation.Nullable DeviceBrandConditionTraceData deviceBrandCondition) {
    this.deviceBrandCondition = deviceBrandCondition;
    return this;
  }

  /**
   * Get deviceBrandCondition
   * @return deviceBrandCondition
   */
  @javax.annotation.Nullable
  public DeviceBrandConditionTraceData getDeviceBrandCondition() {
    return deviceBrandCondition;
  }

  public void setDeviceBrandCondition(@javax.annotation.Nullable DeviceBrandConditionTraceData deviceBrandCondition) {
    this.deviceBrandCondition = deviceBrandCondition;
  }


  public EventTraceData deviceBrowserCondition(@javax.annotation.Nullable DeviceBrowserConditionTraceData deviceBrowserCondition) {
    this.deviceBrowserCondition = deviceBrowserCondition;
    return this;
  }

  /**
   * Get deviceBrowserCondition
   * @return deviceBrowserCondition
   */
  @javax.annotation.Nullable
  public DeviceBrowserConditionTraceData getDeviceBrowserCondition() {
    return deviceBrowserCondition;
  }

  public void setDeviceBrowserCondition(@javax.annotation.Nullable DeviceBrowserConditionTraceData deviceBrowserCondition) {
    this.deviceBrowserCondition = deviceBrowserCondition;
  }


  public EventTraceData devicePlatformCondition(@javax.annotation.Nullable DevicePlatformConditionTraceData devicePlatformCondition) {
    this.devicePlatformCondition = devicePlatformCondition;
    return this;
  }

  /**
   * Get devicePlatformCondition
   * @return devicePlatformCondition
   */
  @javax.annotation.Nullable
  public DevicePlatformConditionTraceData getDevicePlatformCondition() {
    return devicePlatformCondition;
  }

  public void setDevicePlatformCondition(@javax.annotation.Nullable DevicePlatformConditionTraceData devicePlatformCondition) {
    this.devicePlatformCondition = devicePlatformCondition;
  }


  public EventTraceData deviceTypeCondition(@javax.annotation.Nullable DeviceTypeConditionTraceData deviceTypeCondition) {
    this.deviceTypeCondition = deviceTypeCondition;
    return this;
  }

  /**
   * Get deviceTypeCondition
   * @return deviceTypeCondition
   */
  @javax.annotation.Nullable
  public DeviceTypeConditionTraceData getDeviceTypeCondition() {
    return deviceTypeCondition;
  }

  public void setDeviceTypeCondition(@javax.annotation.Nullable DeviceTypeConditionTraceData deviceTypeCondition) {
    this.deviceTypeCondition = deviceTypeCondition;
  }


  public EventTraceData entryAccess(@javax.annotation.Nullable EntryAccessTraceData entryAccess) {
    this.entryAccess = entryAccess;
    return this;
  }

  /**
   * Get entryAccess
   * @return entryAccess
   */
  @javax.annotation.Nullable
  public EntryAccessTraceData getEntryAccess() {
    return entryAccess;
  }

  public void setEntryAccess(@javax.annotation.Nullable EntryAccessTraceData entryAccess) {
    this.entryAccess = entryAccess;
  }


  public EventTraceData form(@javax.annotation.Nullable FormTraceData form) {
    this.form = form;
    return this;
  }

  /**
   * Get form
   * @return form
   */
  @javax.annotation.Nullable
  public FormTraceData getForm() {
    return form;
  }

  public void setForm(@javax.annotation.Nullable FormTraceData form) {
    this.form = form;
  }


  public EventTraceData identifyVisitor(@javax.annotation.Nullable IdentifyVisitorTraceData identifyVisitor) {
    this.identifyVisitor = identifyVisitor;
    return this;
  }

  /**
   * Get identifyVisitor
   * @return identifyVisitor
   */
  @javax.annotation.Nullable
  public IdentifyVisitorTraceData getIdentifyVisitor() {
    return identifyVisitor;
  }

  public void setIdentifyVisitor(@javax.annotation.Nullable IdentifyVisitorTraceData identifyVisitor) {
    this.identifyVisitor = identifyVisitor;
  }


  public EventTraceData languageCondition(@javax.annotation.Nullable LanguageConditionTraceData languageCondition) {
    this.languageCondition = languageCondition;
    return this;
  }

  /**
   * Get languageCondition
   * @return languageCondition
   */
  @javax.annotation.Nullable
  public LanguageConditionTraceData getLanguageCondition() {
    return languageCondition;
  }

  public void setLanguageCondition(@javax.annotation.Nullable LanguageConditionTraceData languageCondition) {
    this.languageCondition = languageCondition;
  }


  public EventTraceData locationRequest(@javax.annotation.Nullable LocationRequestTraceData locationRequest) {
    this.locationRequest = locationRequest;
    return this;
  }

  /**
   * Get locationRequest
   * @return locationRequest
   */
  @javax.annotation.Nullable
  public LocationRequestTraceData getLocationRequest() {
    return locationRequest;
  }

  public void setLocationRequest(@javax.annotation.Nullable LocationRequestTraceData locationRequest) {
    this.locationRequest = locationRequest;
  }


  public EventTraceData media(@javax.annotation.Nullable MediaTraceData media) {
    this.media = media;
    return this;
  }

  /**
   * Get media
   * @return media
   */
  @javax.annotation.Nullable
  public MediaTraceData getMedia() {
    return media;
  }

  public void setMedia(@javax.annotation.Nullable MediaTraceData media) {
    this.media = media;
  }


  public EventTraceData multiLink(@javax.annotation.Nullable MultiLinkTraceData multiLink) {
    this.multiLink = multiLink;
    return this;
  }

  /**
   * Get multiLink
   * @return multiLink
   */
  @javax.annotation.Nullable
  public MultiLinkTraceData getMultiLink() {
    return multiLink;
  }

  public void setMultiLink(@javax.annotation.Nullable MultiLinkTraceData multiLink) {
    this.multiLink = multiLink;
  }


  public EventTraceData password(@javax.annotation.Nullable PasswordTraceData password) {
    this.password = password;
    return this;
  }

  /**
   * Get password
   * @return password
   */
  @javax.annotation.Nullable
  public PasswordTraceData getPassword() {
    return password;
  }

  public void setPassword(@javax.annotation.Nullable PasswordTraceData password) {
    this.password = password;
  }


  public EventTraceData redirect(@javax.annotation.Nullable RedirectTraceData redirect) {
    this.redirect = redirect;
    return this;
  }

  /**
   * Get redirect
   * @return redirect
   */
  @javax.annotation.Nullable
  public RedirectTraceData getRedirect() {
    return redirect;
  }

  public void setRedirect(@javax.annotation.Nullable RedirectTraceData redirect) {
    this.redirect = redirect;
  }


  public EventTraceData socialLinks(@javax.annotation.Nullable SocialLinksTraceData socialLinks) {
    this.socialLinks = socialLinks;
    return this;
  }

  /**
   * Get socialLinks
   * @return socialLinks
   */
  @javax.annotation.Nullable
  public SocialLinksTraceData getSocialLinks() {
    return socialLinks;
  }

  public void setSocialLinks(@javax.annotation.Nullable SocialLinksTraceData socialLinks) {
    this.socialLinks = socialLinks;
  }


  public EventTraceData specificDateCondition(@javax.annotation.Nullable SpecificDateConditionTraceData specificDateCondition) {
    this.specificDateCondition = specificDateCondition;
    return this;
  }

  /**
   * Get specificDateCondition
   * @return specificDateCondition
   */
  @javax.annotation.Nullable
  public SpecificDateConditionTraceData getSpecificDateCondition() {
    return specificDateCondition;
  }

  public void setSpecificDateCondition(@javax.annotation.Nullable SpecificDateConditionTraceData specificDateCondition) {
    this.specificDateCondition = specificDateCondition;
  }


  public EventTraceData timeOfDayCondition(@javax.annotation.Nullable TimeOfDayConditionTraceData timeOfDayCondition) {
    this.timeOfDayCondition = timeOfDayCondition;
    return this;
  }

  /**
   * Get timeOfDayCondition
   * @return timeOfDayCondition
   */
  @javax.annotation.Nullable
  public TimeOfDayConditionTraceData getTimeOfDayCondition() {
    return timeOfDayCondition;
  }

  public void setTimeOfDayCondition(@javax.annotation.Nullable TimeOfDayConditionTraceData timeOfDayCondition) {
    this.timeOfDayCondition = timeOfDayCondition;
  }


  public EventTraceData trafficSplit(@javax.annotation.Nullable TrafficSplitTraceData trafficSplit) {
    this.trafficSplit = trafficSplit;
    return this;
  }

  /**
   * Get trafficSplit
   * @return trafficSplit
   */
  @javax.annotation.Nullable
  public TrafficSplitTraceData getTrafficSplit() {
    return trafficSplit;
  }

  public void setTrafficSplit(@javax.annotation.Nullable TrafficSplitTraceData trafficSplit) {
    this.trafficSplit = trafficSplit;
  }


  public EventTraceData visitTypeCondition(@javax.annotation.Nullable VisitTypeConditionTraceData visitTypeCondition) {
    this.visitTypeCondition = visitTypeCondition;
    return this;
  }

  /**
   * Get visitTypeCondition
   * @return visitTypeCondition
   */
  @javax.annotation.Nullable
  public VisitTypeConditionTraceData getVisitTypeCondition() {
    return visitTypeCondition;
  }

  public void setVisitTypeCondition(@javax.annotation.Nullable VisitTypeConditionTraceData visitTypeCondition) {
    this.visitTypeCondition = visitTypeCondition;
  }


  public EventTraceData visitorDataCondition(@javax.annotation.Nullable VisitorDataConditionTraceData visitorDataCondition) {
    this.visitorDataCondition = visitorDataCondition;
    return this;
  }

  /**
   * Get visitorDataCondition
   * @return visitorDataCondition
   */
  @javax.annotation.Nullable
  public VisitorDataConditionTraceData getVisitorDataCondition() {
    return visitorDataCondition;
  }

  public void setVisitorDataCondition(@javax.annotation.Nullable VisitorDataConditionTraceData visitorDataCondition) {
    this.visitorDataCondition = visitorDataCondition;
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
   * @return the EventTraceData instance itself
   */
  public EventTraceData putAdditionalProperty(String key, Object value) {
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
    EventTraceData eventTraceData = (EventTraceData) o;
    return Objects.equals(this.chatBot, eventTraceData.chatBot) &&
        Objects.equals(this.contactCard, eventTraceData.contactCard) &&
        Objects.equals(this.countryCondition, eventTraceData.countryCondition) &&
        Objects.equals(this.dayOfMonthCondition, eventTraceData.dayOfMonthCondition) &&
        Objects.equals(this.dayOfWeekCondition, eventTraceData.dayOfWeekCondition) &&
        Objects.equals(this.deviceActorCondition, eventTraceData.deviceActorCondition) &&
        Objects.equals(this.deviceBrandCondition, eventTraceData.deviceBrandCondition) &&
        Objects.equals(this.deviceBrowserCondition, eventTraceData.deviceBrowserCondition) &&
        Objects.equals(this.devicePlatformCondition, eventTraceData.devicePlatformCondition) &&
        Objects.equals(this.deviceTypeCondition, eventTraceData.deviceTypeCondition) &&
        Objects.equals(this.entryAccess, eventTraceData.entryAccess) &&
        Objects.equals(this.form, eventTraceData.form) &&
        Objects.equals(this.identifyVisitor, eventTraceData.identifyVisitor) &&
        Objects.equals(this.languageCondition, eventTraceData.languageCondition) &&
        Objects.equals(this.locationRequest, eventTraceData.locationRequest) &&
        Objects.equals(this.media, eventTraceData.media) &&
        Objects.equals(this.multiLink, eventTraceData.multiLink) &&
        Objects.equals(this.password, eventTraceData.password) &&
        Objects.equals(this.redirect, eventTraceData.redirect) &&
        Objects.equals(this.socialLinks, eventTraceData.socialLinks) &&
        Objects.equals(this.specificDateCondition, eventTraceData.specificDateCondition) &&
        Objects.equals(this.timeOfDayCondition, eventTraceData.timeOfDayCondition) &&
        Objects.equals(this.trafficSplit, eventTraceData.trafficSplit) &&
        Objects.equals(this.visitTypeCondition, eventTraceData.visitTypeCondition) &&
        Objects.equals(this.visitorDataCondition, eventTraceData.visitorDataCondition)&&
        Objects.equals(this.additionalProperties, eventTraceData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(chatBot, contactCard, countryCondition, dayOfMonthCondition, dayOfWeekCondition, deviceActorCondition, deviceBrandCondition, deviceBrowserCondition, devicePlatformCondition, deviceTypeCondition, entryAccess, form, identifyVisitor, languageCondition, locationRequest, media, multiLink, password, redirect, socialLinks, specificDateCondition, timeOfDayCondition, trafficSplit, visitTypeCondition, visitorDataCondition, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EventTraceData {\n");
    sb.append("    chatBot: ").append(toIndentedString(chatBot)).append("\n");
    sb.append("    contactCard: ").append(toIndentedString(contactCard)).append("\n");
    sb.append("    countryCondition: ").append(toIndentedString(countryCondition)).append("\n");
    sb.append("    dayOfMonthCondition: ").append(toIndentedString(dayOfMonthCondition)).append("\n");
    sb.append("    dayOfWeekCondition: ").append(toIndentedString(dayOfWeekCondition)).append("\n");
    sb.append("    deviceActorCondition: ").append(toIndentedString(deviceActorCondition)).append("\n");
    sb.append("    deviceBrandCondition: ").append(toIndentedString(deviceBrandCondition)).append("\n");
    sb.append("    deviceBrowserCondition: ").append(toIndentedString(deviceBrowserCondition)).append("\n");
    sb.append("    devicePlatformCondition: ").append(toIndentedString(devicePlatformCondition)).append("\n");
    sb.append("    deviceTypeCondition: ").append(toIndentedString(deviceTypeCondition)).append("\n");
    sb.append("    entryAccess: ").append(toIndentedString(entryAccess)).append("\n");
    sb.append("    form: ").append(toIndentedString(form)).append("\n");
    sb.append("    identifyVisitor: ").append(toIndentedString(identifyVisitor)).append("\n");
    sb.append("    languageCondition: ").append(toIndentedString(languageCondition)).append("\n");
    sb.append("    locationRequest: ").append(toIndentedString(locationRequest)).append("\n");
    sb.append("    media: ").append(toIndentedString(media)).append("\n");
    sb.append("    multiLink: ").append(toIndentedString(multiLink)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    redirect: ").append(toIndentedString(redirect)).append("\n");
    sb.append("    socialLinks: ").append(toIndentedString(socialLinks)).append("\n");
    sb.append("    specificDateCondition: ").append(toIndentedString(specificDateCondition)).append("\n");
    sb.append("    timeOfDayCondition: ").append(toIndentedString(timeOfDayCondition)).append("\n");
    sb.append("    trafficSplit: ").append(toIndentedString(trafficSplit)).append("\n");
    sb.append("    visitTypeCondition: ").append(toIndentedString(visitTypeCondition)).append("\n");
    sb.append("    visitorDataCondition: ").append(toIndentedString(visitorDataCondition)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("chatBot", "contactCard", "countryCondition", "dayOfMonthCondition", "dayOfWeekCondition", "deviceActorCondition", "deviceBrandCondition", "deviceBrowserCondition", "devicePlatformCondition", "deviceTypeCondition", "entryAccess", "form", "identifyVisitor", "languageCondition", "locationRequest", "media", "multiLink", "password", "redirect", "socialLinks", "specificDateCondition", "timeOfDayCondition", "trafficSplit", "visitTypeCondition", "visitorDataCondition"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to EventTraceData
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!EventTraceData.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in EventTraceData is not found in the empty JSON string", EventTraceData.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `chatBot`
      if (jsonObj.get("chatBot") != null && !jsonObj.get("chatBot").isJsonNull()) {
        ChatBotTraceData.validateJsonElement(jsonObj.get("chatBot"));
      }
      // validate the optional field `contactCard`
      if (jsonObj.get("contactCard") != null && !jsonObj.get("contactCard").isJsonNull()) {
        ContactCardTraceData.validateJsonElement(jsonObj.get("contactCard"));
      }
      // validate the optional field `countryCondition`
      if (jsonObj.get("countryCondition") != null && !jsonObj.get("countryCondition").isJsonNull()) {
        CountryConditionTraceData.validateJsonElement(jsonObj.get("countryCondition"));
      }
      // validate the optional field `dayOfMonthCondition`
      if (jsonObj.get("dayOfMonthCondition") != null && !jsonObj.get("dayOfMonthCondition").isJsonNull()) {
        DayOfMonthConditionTraceData.validateJsonElement(jsonObj.get("dayOfMonthCondition"));
      }
      // validate the optional field `dayOfWeekCondition`
      if (jsonObj.get("dayOfWeekCondition") != null && !jsonObj.get("dayOfWeekCondition").isJsonNull()) {
        DayOfWeekConditionTraceData.validateJsonElement(jsonObj.get("dayOfWeekCondition"));
      }
      // validate the optional field `deviceActorCondition`
      if (jsonObj.get("deviceActorCondition") != null && !jsonObj.get("deviceActorCondition").isJsonNull()) {
        DeviceActorConditionTraceData.validateJsonElement(jsonObj.get("deviceActorCondition"));
      }
      // validate the optional field `deviceBrandCondition`
      if (jsonObj.get("deviceBrandCondition") != null && !jsonObj.get("deviceBrandCondition").isJsonNull()) {
        DeviceBrandConditionTraceData.validateJsonElement(jsonObj.get("deviceBrandCondition"));
      }
      // validate the optional field `deviceBrowserCondition`
      if (jsonObj.get("deviceBrowserCondition") != null && !jsonObj.get("deviceBrowserCondition").isJsonNull()) {
        DeviceBrowserConditionTraceData.validateJsonElement(jsonObj.get("deviceBrowserCondition"));
      }
      // validate the optional field `devicePlatformCondition`
      if (jsonObj.get("devicePlatformCondition") != null && !jsonObj.get("devicePlatformCondition").isJsonNull()) {
        DevicePlatformConditionTraceData.validateJsonElement(jsonObj.get("devicePlatformCondition"));
      }
      // validate the optional field `deviceTypeCondition`
      if (jsonObj.get("deviceTypeCondition") != null && !jsonObj.get("deviceTypeCondition").isJsonNull()) {
        DeviceTypeConditionTraceData.validateJsonElement(jsonObj.get("deviceTypeCondition"));
      }
      // validate the optional field `entryAccess`
      if (jsonObj.get("entryAccess") != null && !jsonObj.get("entryAccess").isJsonNull()) {
        EntryAccessTraceData.validateJsonElement(jsonObj.get("entryAccess"));
      }
      // validate the optional field `form`
      if (jsonObj.get("form") != null && !jsonObj.get("form").isJsonNull()) {
        FormTraceData.validateJsonElement(jsonObj.get("form"));
      }
      // validate the optional field `identifyVisitor`
      if (jsonObj.get("identifyVisitor") != null && !jsonObj.get("identifyVisitor").isJsonNull()) {
        IdentifyVisitorTraceData.validateJsonElement(jsonObj.get("identifyVisitor"));
      }
      // validate the optional field `languageCondition`
      if (jsonObj.get("languageCondition") != null && !jsonObj.get("languageCondition").isJsonNull()) {
        LanguageConditionTraceData.validateJsonElement(jsonObj.get("languageCondition"));
      }
      // validate the optional field `locationRequest`
      if (jsonObj.get("locationRequest") != null && !jsonObj.get("locationRequest").isJsonNull()) {
        LocationRequestTraceData.validateJsonElement(jsonObj.get("locationRequest"));
      }
      // validate the optional field `media`
      if (jsonObj.get("media") != null && !jsonObj.get("media").isJsonNull()) {
        MediaTraceData.validateJsonElement(jsonObj.get("media"));
      }
      // validate the optional field `multiLink`
      if (jsonObj.get("multiLink") != null && !jsonObj.get("multiLink").isJsonNull()) {
        MultiLinkTraceData.validateJsonElement(jsonObj.get("multiLink"));
      }
      // validate the optional field `password`
      if (jsonObj.get("password") != null && !jsonObj.get("password").isJsonNull()) {
        PasswordTraceData.validateJsonElement(jsonObj.get("password"));
      }
      // validate the optional field `redirect`
      if (jsonObj.get("redirect") != null && !jsonObj.get("redirect").isJsonNull()) {
        RedirectTraceData.validateJsonElement(jsonObj.get("redirect"));
      }
      // validate the optional field `socialLinks`
      if (jsonObj.get("socialLinks") != null && !jsonObj.get("socialLinks").isJsonNull()) {
        SocialLinksTraceData.validateJsonElement(jsonObj.get("socialLinks"));
      }
      // validate the optional field `specificDateCondition`
      if (jsonObj.get("specificDateCondition") != null && !jsonObj.get("specificDateCondition").isJsonNull()) {
        SpecificDateConditionTraceData.validateJsonElement(jsonObj.get("specificDateCondition"));
      }
      // validate the optional field `timeOfDayCondition`
      if (jsonObj.get("timeOfDayCondition") != null && !jsonObj.get("timeOfDayCondition").isJsonNull()) {
        TimeOfDayConditionTraceData.validateJsonElement(jsonObj.get("timeOfDayCondition"));
      }
      // validate the optional field `trafficSplit`
      if (jsonObj.get("trafficSplit") != null && !jsonObj.get("trafficSplit").isJsonNull()) {
        TrafficSplitTraceData.validateJsonElement(jsonObj.get("trafficSplit"));
      }
      // validate the optional field `visitTypeCondition`
      if (jsonObj.get("visitTypeCondition") != null && !jsonObj.get("visitTypeCondition").isJsonNull()) {
        VisitTypeConditionTraceData.validateJsonElement(jsonObj.get("visitTypeCondition"));
      }
      // validate the optional field `visitorDataCondition`
      if (jsonObj.get("visitorDataCondition") != null && !jsonObj.get("visitorDataCondition").isJsonNull()) {
        VisitorDataConditionTraceData.validateJsonElement(jsonObj.get("visitorDataCondition"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!EventTraceData.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'EventTraceData' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<EventTraceData> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(EventTraceData.class));

       return (TypeAdapter<T>) new TypeAdapter<EventTraceData>() {
           @Override
           public void write(JsonWriter out, EventTraceData value) throws IOException {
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
           public EventTraceData read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             EventTraceData instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of EventTraceData given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of EventTraceData
   * @throws IOException if the JSON string is invalid with respect to EventTraceData
   */
  public static EventTraceData fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, EventTraceData.class);
  }

  /**
   * Convert an instance of EventTraceData to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

