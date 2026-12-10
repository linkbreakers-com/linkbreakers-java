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
import com.linkbreakers.model.ChatBotPayload;
import com.linkbreakers.model.ClientRedirectPayload;
import com.linkbreakers.model.CountryConditionPayload;
import com.linkbreakers.model.DayOfMonthConditionPayload;
import com.linkbreakers.model.DayOfWeekConditionPayload;
import com.linkbreakers.model.DeviceActorConditionPayload;
import com.linkbreakers.model.DeviceBrandConditionPayload;
import com.linkbreakers.model.DeviceBrowserConditionPayload;
import com.linkbreakers.model.DevicePlatformConditionPayload;
import com.linkbreakers.model.DeviceTypeConditionPayload;
import com.linkbreakers.model.FormPayload;
import com.linkbreakers.model.LanguageConditionPayload;
import com.linkbreakers.model.LocationRequestPayload;
import com.linkbreakers.model.MessagePagePayload;
import com.linkbreakers.model.MultiLinkPayload;
import com.linkbreakers.model.OpenMediaPayload;
import com.linkbreakers.model.PasswordPayload;
import com.linkbreakers.model.SocialLinksPayload;
import com.linkbreakers.model.SpecificDateConditionPayload;
import com.linkbreakers.model.ThankYouPagePayload;
import com.linkbreakers.model.TimeOfDayConditionPayload;
import com.linkbreakers.model.TrafficSplitPayload;
import com.linkbreakers.model.VCardPayload;
import com.linkbreakers.model.VisitTypeConditionPayload;
import com.linkbreakers.model.VisitorDataConditionPayload;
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
 * WorkflowStepPayload
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class WorkflowStepPayload {
  public static final String SERIALIZED_NAME_CHAT_BOT = "chatBot";
  @SerializedName(SERIALIZED_NAME_CHAT_BOT)
  @javax.annotation.Nullable
  private ChatBotPayload chatBot;

  public static final String SERIALIZED_NAME_CLIENT_REDIRECT = "clientRedirect";
  @SerializedName(SERIALIZED_NAME_CLIENT_REDIRECT)
  @javax.annotation.Nullable
  private ClientRedirectPayload clientRedirect;

  public static final String SERIALIZED_NAME_COUNTRY_CONDITION = "countryCondition";
  @SerializedName(SERIALIZED_NAME_COUNTRY_CONDITION)
  @javax.annotation.Nullable
  private CountryConditionPayload countryCondition;

  public static final String SERIALIZED_NAME_DAY_OF_MONTH_CONDITION = "dayOfMonthCondition";
  @SerializedName(SERIALIZED_NAME_DAY_OF_MONTH_CONDITION)
  @javax.annotation.Nullable
  private DayOfMonthConditionPayload dayOfMonthCondition;

  public static final String SERIALIZED_NAME_DAY_OF_WEEK_CONDITION = "dayOfWeekCondition";
  @SerializedName(SERIALIZED_NAME_DAY_OF_WEEK_CONDITION)
  @javax.annotation.Nullable
  private DayOfWeekConditionPayload dayOfWeekCondition;

  public static final String SERIALIZED_NAME_DEVICE_ACTOR_CONDITION = "deviceActorCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_ACTOR_CONDITION)
  @javax.annotation.Nullable
  private DeviceActorConditionPayload deviceActorCondition;

  public static final String SERIALIZED_NAME_DEVICE_BRAND_CONDITION = "deviceBrandCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_BRAND_CONDITION)
  @javax.annotation.Nullable
  private DeviceBrandConditionPayload deviceBrandCondition;

  public static final String SERIALIZED_NAME_DEVICE_BROWSER_CONDITION = "deviceBrowserCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_BROWSER_CONDITION)
  @javax.annotation.Nullable
  private DeviceBrowserConditionPayload deviceBrowserCondition;

  public static final String SERIALIZED_NAME_DEVICE_PLATFORM_CONDITION = "devicePlatformCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_PLATFORM_CONDITION)
  @javax.annotation.Nullable
  private DevicePlatformConditionPayload devicePlatformCondition;

  public static final String SERIALIZED_NAME_DEVICE_TYPE_CONDITION = "deviceTypeCondition";
  @SerializedName(SERIALIZED_NAME_DEVICE_TYPE_CONDITION)
  @javax.annotation.Nullable
  private DeviceTypeConditionPayload deviceTypeCondition;

  public static final String SERIALIZED_NAME_FORM = "form";
  @SerializedName(SERIALIZED_NAME_FORM)
  @javax.annotation.Nullable
  private FormPayload form;

  public static final String SERIALIZED_NAME_LANGUAGE_CONDITION = "languageCondition";
  @SerializedName(SERIALIZED_NAME_LANGUAGE_CONDITION)
  @javax.annotation.Nullable
  private LanguageConditionPayload languageCondition;

  public static final String SERIALIZED_NAME_LINK_VISIT = "linkVisit";
  @SerializedName(SERIALIZED_NAME_LINK_VISIT)
  @javax.annotation.Nullable
  private Object linkVisit;

  public static final String SERIALIZED_NAME_LOCATION_REQUEST = "locationRequest";
  @SerializedName(SERIALIZED_NAME_LOCATION_REQUEST)
  @javax.annotation.Nullable
  private LocationRequestPayload locationRequest;

  public static final String SERIALIZED_NAME_MESSAGE_PAGE = "messagePage";
  @SerializedName(SERIALIZED_NAME_MESSAGE_PAGE)
  @javax.annotation.Nullable
  private MessagePagePayload messagePage;

  public static final String SERIALIZED_NAME_MULTI_LINK = "multiLink";
  @SerializedName(SERIALIZED_NAME_MULTI_LINK)
  @javax.annotation.Nullable
  private MultiLinkPayload multiLink;

  public static final String SERIALIZED_NAME_OPEN_MEDIA = "openMedia";
  @SerializedName(SERIALIZED_NAME_OPEN_MEDIA)
  @javax.annotation.Nullable
  private OpenMediaPayload openMedia;

  public static final String SERIALIZED_NAME_PASSWORD = "password";
  @SerializedName(SERIALIZED_NAME_PASSWORD)
  @javax.annotation.Nullable
  private PasswordPayload password;

  public static final String SERIALIZED_NAME_SOCIAL_LINKS = "socialLinks";
  @SerializedName(SERIALIZED_NAME_SOCIAL_LINKS)
  @javax.annotation.Nullable
  private SocialLinksPayload socialLinks;

  public static final String SERIALIZED_NAME_SPECIFIC_DATE_CONDITION = "specificDateCondition";
  @SerializedName(SERIALIZED_NAME_SPECIFIC_DATE_CONDITION)
  @javax.annotation.Nullable
  private SpecificDateConditionPayload specificDateCondition;

  public static final String SERIALIZED_NAME_THANK_YOU_PAGE = "thankYouPage";
  @SerializedName(SERIALIZED_NAME_THANK_YOU_PAGE)
  @javax.annotation.Nullable
  private ThankYouPagePayload thankYouPage;

  public static final String SERIALIZED_NAME_TIME_OF_DAY_CONDITION = "timeOfDayCondition";
  @SerializedName(SERIALIZED_NAME_TIME_OF_DAY_CONDITION)
  @javax.annotation.Nullable
  private TimeOfDayConditionPayload timeOfDayCondition;

  public static final String SERIALIZED_NAME_TRAFFIC_SPLIT = "trafficSplit";
  @SerializedName(SERIALIZED_NAME_TRAFFIC_SPLIT)
  @javax.annotation.Nullable
  private TrafficSplitPayload trafficSplit;

  public static final String SERIALIZED_NAME_VCARD = "vcard";
  @SerializedName(SERIALIZED_NAME_VCARD)
  @javax.annotation.Nullable
  private VCardPayload vcard;

  public static final String SERIALIZED_NAME_VISIT_TYPE_CONDITION = "visitTypeCondition";
  @SerializedName(SERIALIZED_NAME_VISIT_TYPE_CONDITION)
  @javax.annotation.Nullable
  private VisitTypeConditionPayload visitTypeCondition;

  public static final String SERIALIZED_NAME_VISITOR_DATA_CONDITION = "visitorDataCondition";
  @SerializedName(SERIALIZED_NAME_VISITOR_DATA_CONDITION)
  @javax.annotation.Nullable
  private VisitorDataConditionPayload visitorDataCondition;

  public WorkflowStepPayload() {
  }

  public WorkflowStepPayload chatBot(@javax.annotation.Nullable ChatBotPayload chatBot) {
    this.chatBot = chatBot;
    return this;
  }

  /**
   * Get chatBot
   * @return chatBot
   */
  @javax.annotation.Nullable
  public ChatBotPayload getChatBot() {
    return chatBot;
  }

  public void setChatBot(@javax.annotation.Nullable ChatBotPayload chatBot) {
    this.chatBot = chatBot;
  }


  public WorkflowStepPayload clientRedirect(@javax.annotation.Nullable ClientRedirectPayload clientRedirect) {
    this.clientRedirect = clientRedirect;
    return this;
  }

  /**
   * Get clientRedirect
   * @return clientRedirect
   */
  @javax.annotation.Nullable
  public ClientRedirectPayload getClientRedirect() {
    return clientRedirect;
  }

  public void setClientRedirect(@javax.annotation.Nullable ClientRedirectPayload clientRedirect) {
    this.clientRedirect = clientRedirect;
  }


  public WorkflowStepPayload countryCondition(@javax.annotation.Nullable CountryConditionPayload countryCondition) {
    this.countryCondition = countryCondition;
    return this;
  }

  /**
   * Get countryCondition
   * @return countryCondition
   */
  @javax.annotation.Nullable
  public CountryConditionPayload getCountryCondition() {
    return countryCondition;
  }

  public void setCountryCondition(@javax.annotation.Nullable CountryConditionPayload countryCondition) {
    this.countryCondition = countryCondition;
  }


  public WorkflowStepPayload dayOfMonthCondition(@javax.annotation.Nullable DayOfMonthConditionPayload dayOfMonthCondition) {
    this.dayOfMonthCondition = dayOfMonthCondition;
    return this;
  }

  /**
   * Get dayOfMonthCondition
   * @return dayOfMonthCondition
   */
  @javax.annotation.Nullable
  public DayOfMonthConditionPayload getDayOfMonthCondition() {
    return dayOfMonthCondition;
  }

  public void setDayOfMonthCondition(@javax.annotation.Nullable DayOfMonthConditionPayload dayOfMonthCondition) {
    this.dayOfMonthCondition = dayOfMonthCondition;
  }


  public WorkflowStepPayload dayOfWeekCondition(@javax.annotation.Nullable DayOfWeekConditionPayload dayOfWeekCondition) {
    this.dayOfWeekCondition = dayOfWeekCondition;
    return this;
  }

  /**
   * Get dayOfWeekCondition
   * @return dayOfWeekCondition
   */
  @javax.annotation.Nullable
  public DayOfWeekConditionPayload getDayOfWeekCondition() {
    return dayOfWeekCondition;
  }

  public void setDayOfWeekCondition(@javax.annotation.Nullable DayOfWeekConditionPayload dayOfWeekCondition) {
    this.dayOfWeekCondition = dayOfWeekCondition;
  }


  public WorkflowStepPayload deviceActorCondition(@javax.annotation.Nullable DeviceActorConditionPayload deviceActorCondition) {
    this.deviceActorCondition = deviceActorCondition;
    return this;
  }

  /**
   * Get deviceActorCondition
   * @return deviceActorCondition
   */
  @javax.annotation.Nullable
  public DeviceActorConditionPayload getDeviceActorCondition() {
    return deviceActorCondition;
  }

  public void setDeviceActorCondition(@javax.annotation.Nullable DeviceActorConditionPayload deviceActorCondition) {
    this.deviceActorCondition = deviceActorCondition;
  }


  public WorkflowStepPayload deviceBrandCondition(@javax.annotation.Nullable DeviceBrandConditionPayload deviceBrandCondition) {
    this.deviceBrandCondition = deviceBrandCondition;
    return this;
  }

  /**
   * Get deviceBrandCondition
   * @return deviceBrandCondition
   */
  @javax.annotation.Nullable
  public DeviceBrandConditionPayload getDeviceBrandCondition() {
    return deviceBrandCondition;
  }

  public void setDeviceBrandCondition(@javax.annotation.Nullable DeviceBrandConditionPayload deviceBrandCondition) {
    this.deviceBrandCondition = deviceBrandCondition;
  }


  public WorkflowStepPayload deviceBrowserCondition(@javax.annotation.Nullable DeviceBrowserConditionPayload deviceBrowserCondition) {
    this.deviceBrowserCondition = deviceBrowserCondition;
    return this;
  }

  /**
   * Get deviceBrowserCondition
   * @return deviceBrowserCondition
   */
  @javax.annotation.Nullable
  public DeviceBrowserConditionPayload getDeviceBrowserCondition() {
    return deviceBrowserCondition;
  }

  public void setDeviceBrowserCondition(@javax.annotation.Nullable DeviceBrowserConditionPayload deviceBrowserCondition) {
    this.deviceBrowserCondition = deviceBrowserCondition;
  }


  public WorkflowStepPayload devicePlatformCondition(@javax.annotation.Nullable DevicePlatformConditionPayload devicePlatformCondition) {
    this.devicePlatformCondition = devicePlatformCondition;
    return this;
  }

  /**
   * Get devicePlatformCondition
   * @return devicePlatformCondition
   */
  @javax.annotation.Nullable
  public DevicePlatformConditionPayload getDevicePlatformCondition() {
    return devicePlatformCondition;
  }

  public void setDevicePlatformCondition(@javax.annotation.Nullable DevicePlatformConditionPayload devicePlatformCondition) {
    this.devicePlatformCondition = devicePlatformCondition;
  }


  public WorkflowStepPayload deviceTypeCondition(@javax.annotation.Nullable DeviceTypeConditionPayload deviceTypeCondition) {
    this.deviceTypeCondition = deviceTypeCondition;
    return this;
  }

  /**
   * Get deviceTypeCondition
   * @return deviceTypeCondition
   */
  @javax.annotation.Nullable
  public DeviceTypeConditionPayload getDeviceTypeCondition() {
    return deviceTypeCondition;
  }

  public void setDeviceTypeCondition(@javax.annotation.Nullable DeviceTypeConditionPayload deviceTypeCondition) {
    this.deviceTypeCondition = deviceTypeCondition;
  }


  public WorkflowStepPayload form(@javax.annotation.Nullable FormPayload form) {
    this.form = form;
    return this;
  }

  /**
   * Get form
   * @return form
   */
  @javax.annotation.Nullable
  public FormPayload getForm() {
    return form;
  }

  public void setForm(@javax.annotation.Nullable FormPayload form) {
    this.form = form;
  }


  public WorkflowStepPayload languageCondition(@javax.annotation.Nullable LanguageConditionPayload languageCondition) {
    this.languageCondition = languageCondition;
    return this;
  }

  /**
   * Get languageCondition
   * @return languageCondition
   */
  @javax.annotation.Nullable
  public LanguageConditionPayload getLanguageCondition() {
    return languageCondition;
  }

  public void setLanguageCondition(@javax.annotation.Nullable LanguageConditionPayload languageCondition) {
    this.languageCondition = languageCondition;
  }


  public WorkflowStepPayload linkVisit(@javax.annotation.Nullable Object linkVisit) {
    this.linkVisit = linkVisit;
    return this;
  }

  /**
   * Reserved for future link visit specific configuration
   * @return linkVisit
   */
  @javax.annotation.Nullable
  public Object getLinkVisit() {
    return linkVisit;
  }

  public void setLinkVisit(@javax.annotation.Nullable Object linkVisit) {
    this.linkVisit = linkVisit;
  }


  public WorkflowStepPayload locationRequest(@javax.annotation.Nullable LocationRequestPayload locationRequest) {
    this.locationRequest = locationRequest;
    return this;
  }

  /**
   * Get locationRequest
   * @return locationRequest
   */
  @javax.annotation.Nullable
  public LocationRequestPayload getLocationRequest() {
    return locationRequest;
  }

  public void setLocationRequest(@javax.annotation.Nullable LocationRequestPayload locationRequest) {
    this.locationRequest = locationRequest;
  }


  public WorkflowStepPayload messagePage(@javax.annotation.Nullable MessagePagePayload messagePage) {
    this.messagePage = messagePage;
    return this;
  }

  /**
   * Get messagePage
   * @return messagePage
   */
  @javax.annotation.Nullable
  public MessagePagePayload getMessagePage() {
    return messagePage;
  }

  public void setMessagePage(@javax.annotation.Nullable MessagePagePayload messagePage) {
    this.messagePage = messagePage;
  }


  public WorkflowStepPayload multiLink(@javax.annotation.Nullable MultiLinkPayload multiLink) {
    this.multiLink = multiLink;
    return this;
  }

  /**
   * Get multiLink
   * @return multiLink
   */
  @javax.annotation.Nullable
  public MultiLinkPayload getMultiLink() {
    return multiLink;
  }

  public void setMultiLink(@javax.annotation.Nullable MultiLinkPayload multiLink) {
    this.multiLink = multiLink;
  }


  public WorkflowStepPayload openMedia(@javax.annotation.Nullable OpenMediaPayload openMedia) {
    this.openMedia = openMedia;
    return this;
  }

  /**
   * Get openMedia
   * @return openMedia
   */
  @javax.annotation.Nullable
  public OpenMediaPayload getOpenMedia() {
    return openMedia;
  }

  public void setOpenMedia(@javax.annotation.Nullable OpenMediaPayload openMedia) {
    this.openMedia = openMedia;
  }


  public WorkflowStepPayload password(@javax.annotation.Nullable PasswordPayload password) {
    this.password = password;
    return this;
  }

  /**
   * Get password
   * @return password
   */
  @javax.annotation.Nullable
  public PasswordPayload getPassword() {
    return password;
  }

  public void setPassword(@javax.annotation.Nullable PasswordPayload password) {
    this.password = password;
  }


  public WorkflowStepPayload socialLinks(@javax.annotation.Nullable SocialLinksPayload socialLinks) {
    this.socialLinks = socialLinks;
    return this;
  }

  /**
   * Get socialLinks
   * @return socialLinks
   */
  @javax.annotation.Nullable
  public SocialLinksPayload getSocialLinks() {
    return socialLinks;
  }

  public void setSocialLinks(@javax.annotation.Nullable SocialLinksPayload socialLinks) {
    this.socialLinks = socialLinks;
  }


  public WorkflowStepPayload specificDateCondition(@javax.annotation.Nullable SpecificDateConditionPayload specificDateCondition) {
    this.specificDateCondition = specificDateCondition;
    return this;
  }

  /**
   * Get specificDateCondition
   * @return specificDateCondition
   */
  @javax.annotation.Nullable
  public SpecificDateConditionPayload getSpecificDateCondition() {
    return specificDateCondition;
  }

  public void setSpecificDateCondition(@javax.annotation.Nullable SpecificDateConditionPayload specificDateCondition) {
    this.specificDateCondition = specificDateCondition;
  }


  public WorkflowStepPayload thankYouPage(@javax.annotation.Nullable ThankYouPagePayload thankYouPage) {
    this.thankYouPage = thankYouPage;
    return this;
  }

  /**
   * Get thankYouPage
   * @return thankYouPage
   */
  @javax.annotation.Nullable
  public ThankYouPagePayload getThankYouPage() {
    return thankYouPage;
  }

  public void setThankYouPage(@javax.annotation.Nullable ThankYouPagePayload thankYouPage) {
    this.thankYouPage = thankYouPage;
  }


  public WorkflowStepPayload timeOfDayCondition(@javax.annotation.Nullable TimeOfDayConditionPayload timeOfDayCondition) {
    this.timeOfDayCondition = timeOfDayCondition;
    return this;
  }

  /**
   * Get timeOfDayCondition
   * @return timeOfDayCondition
   */
  @javax.annotation.Nullable
  public TimeOfDayConditionPayload getTimeOfDayCondition() {
    return timeOfDayCondition;
  }

  public void setTimeOfDayCondition(@javax.annotation.Nullable TimeOfDayConditionPayload timeOfDayCondition) {
    this.timeOfDayCondition = timeOfDayCondition;
  }


  public WorkflowStepPayload trafficSplit(@javax.annotation.Nullable TrafficSplitPayload trafficSplit) {
    this.trafficSplit = trafficSplit;
    return this;
  }

  /**
   * Get trafficSplit
   * @return trafficSplit
   */
  @javax.annotation.Nullable
  public TrafficSplitPayload getTrafficSplit() {
    return trafficSplit;
  }

  public void setTrafficSplit(@javax.annotation.Nullable TrafficSplitPayload trafficSplit) {
    this.trafficSplit = trafficSplit;
  }


  public WorkflowStepPayload vcard(@javax.annotation.Nullable VCardPayload vcard) {
    this.vcard = vcard;
    return this;
  }

  /**
   * Get vcard
   * @return vcard
   */
  @javax.annotation.Nullable
  public VCardPayload getVcard() {
    return vcard;
  }

  public void setVcard(@javax.annotation.Nullable VCardPayload vcard) {
    this.vcard = vcard;
  }


  public WorkflowStepPayload visitTypeCondition(@javax.annotation.Nullable VisitTypeConditionPayload visitTypeCondition) {
    this.visitTypeCondition = visitTypeCondition;
    return this;
  }

  /**
   * Get visitTypeCondition
   * @return visitTypeCondition
   */
  @javax.annotation.Nullable
  public VisitTypeConditionPayload getVisitTypeCondition() {
    return visitTypeCondition;
  }

  public void setVisitTypeCondition(@javax.annotation.Nullable VisitTypeConditionPayload visitTypeCondition) {
    this.visitTypeCondition = visitTypeCondition;
  }


  public WorkflowStepPayload visitorDataCondition(@javax.annotation.Nullable VisitorDataConditionPayload visitorDataCondition) {
    this.visitorDataCondition = visitorDataCondition;
    return this;
  }

  /**
   * Get visitorDataCondition
   * @return visitorDataCondition
   */
  @javax.annotation.Nullable
  public VisitorDataConditionPayload getVisitorDataCondition() {
    return visitorDataCondition;
  }

  public void setVisitorDataCondition(@javax.annotation.Nullable VisitorDataConditionPayload visitorDataCondition) {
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
   * @return the WorkflowStepPayload instance itself
   */
  public WorkflowStepPayload putAdditionalProperty(String key, Object value) {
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
    WorkflowStepPayload workflowStepPayload = (WorkflowStepPayload) o;
    return Objects.equals(this.chatBot, workflowStepPayload.chatBot) &&
        Objects.equals(this.clientRedirect, workflowStepPayload.clientRedirect) &&
        Objects.equals(this.countryCondition, workflowStepPayload.countryCondition) &&
        Objects.equals(this.dayOfMonthCondition, workflowStepPayload.dayOfMonthCondition) &&
        Objects.equals(this.dayOfWeekCondition, workflowStepPayload.dayOfWeekCondition) &&
        Objects.equals(this.deviceActorCondition, workflowStepPayload.deviceActorCondition) &&
        Objects.equals(this.deviceBrandCondition, workflowStepPayload.deviceBrandCondition) &&
        Objects.equals(this.deviceBrowserCondition, workflowStepPayload.deviceBrowserCondition) &&
        Objects.equals(this.devicePlatformCondition, workflowStepPayload.devicePlatformCondition) &&
        Objects.equals(this.deviceTypeCondition, workflowStepPayload.deviceTypeCondition) &&
        Objects.equals(this.form, workflowStepPayload.form) &&
        Objects.equals(this.languageCondition, workflowStepPayload.languageCondition) &&
        Objects.equals(this.linkVisit, workflowStepPayload.linkVisit) &&
        Objects.equals(this.locationRequest, workflowStepPayload.locationRequest) &&
        Objects.equals(this.messagePage, workflowStepPayload.messagePage) &&
        Objects.equals(this.multiLink, workflowStepPayload.multiLink) &&
        Objects.equals(this.openMedia, workflowStepPayload.openMedia) &&
        Objects.equals(this.password, workflowStepPayload.password) &&
        Objects.equals(this.socialLinks, workflowStepPayload.socialLinks) &&
        Objects.equals(this.specificDateCondition, workflowStepPayload.specificDateCondition) &&
        Objects.equals(this.thankYouPage, workflowStepPayload.thankYouPage) &&
        Objects.equals(this.timeOfDayCondition, workflowStepPayload.timeOfDayCondition) &&
        Objects.equals(this.trafficSplit, workflowStepPayload.trafficSplit) &&
        Objects.equals(this.vcard, workflowStepPayload.vcard) &&
        Objects.equals(this.visitTypeCondition, workflowStepPayload.visitTypeCondition) &&
        Objects.equals(this.visitorDataCondition, workflowStepPayload.visitorDataCondition)&&
        Objects.equals(this.additionalProperties, workflowStepPayload.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(chatBot, clientRedirect, countryCondition, dayOfMonthCondition, dayOfWeekCondition, deviceActorCondition, deviceBrandCondition, deviceBrowserCondition, devicePlatformCondition, deviceTypeCondition, form, languageCondition, linkVisit, locationRequest, messagePage, multiLink, openMedia, password, socialLinks, specificDateCondition, thankYouPage, timeOfDayCondition, trafficSplit, vcard, visitTypeCondition, visitorDataCondition, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WorkflowStepPayload {\n");
    sb.append("    chatBot: ").append(toIndentedString(chatBot)).append("\n");
    sb.append("    clientRedirect: ").append(toIndentedString(clientRedirect)).append("\n");
    sb.append("    countryCondition: ").append(toIndentedString(countryCondition)).append("\n");
    sb.append("    dayOfMonthCondition: ").append(toIndentedString(dayOfMonthCondition)).append("\n");
    sb.append("    dayOfWeekCondition: ").append(toIndentedString(dayOfWeekCondition)).append("\n");
    sb.append("    deviceActorCondition: ").append(toIndentedString(deviceActorCondition)).append("\n");
    sb.append("    deviceBrandCondition: ").append(toIndentedString(deviceBrandCondition)).append("\n");
    sb.append("    deviceBrowserCondition: ").append(toIndentedString(deviceBrowserCondition)).append("\n");
    sb.append("    devicePlatformCondition: ").append(toIndentedString(devicePlatformCondition)).append("\n");
    sb.append("    deviceTypeCondition: ").append(toIndentedString(deviceTypeCondition)).append("\n");
    sb.append("    form: ").append(toIndentedString(form)).append("\n");
    sb.append("    languageCondition: ").append(toIndentedString(languageCondition)).append("\n");
    sb.append("    linkVisit: ").append(toIndentedString(linkVisit)).append("\n");
    sb.append("    locationRequest: ").append(toIndentedString(locationRequest)).append("\n");
    sb.append("    messagePage: ").append(toIndentedString(messagePage)).append("\n");
    sb.append("    multiLink: ").append(toIndentedString(multiLink)).append("\n");
    sb.append("    openMedia: ").append(toIndentedString(openMedia)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    socialLinks: ").append(toIndentedString(socialLinks)).append("\n");
    sb.append("    specificDateCondition: ").append(toIndentedString(specificDateCondition)).append("\n");
    sb.append("    thankYouPage: ").append(toIndentedString(thankYouPage)).append("\n");
    sb.append("    timeOfDayCondition: ").append(toIndentedString(timeOfDayCondition)).append("\n");
    sb.append("    trafficSplit: ").append(toIndentedString(trafficSplit)).append("\n");
    sb.append("    vcard: ").append(toIndentedString(vcard)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("chatBot", "clientRedirect", "countryCondition", "dayOfMonthCondition", "dayOfWeekCondition", "deviceActorCondition", "deviceBrandCondition", "deviceBrowserCondition", "devicePlatformCondition", "deviceTypeCondition", "form", "languageCondition", "linkVisit", "locationRequest", "messagePage", "multiLink", "openMedia", "password", "socialLinks", "specificDateCondition", "thankYouPage", "timeOfDayCondition", "trafficSplit", "vcard", "visitTypeCondition", "visitorDataCondition"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WorkflowStepPayload
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WorkflowStepPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in WorkflowStepPayload is not found in the empty JSON string", WorkflowStepPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `chatBot`
      if (jsonObj.get("chatBot") != null && !jsonObj.get("chatBot").isJsonNull()) {
        ChatBotPayload.validateJsonElement(jsonObj.get("chatBot"));
      }
      // validate the optional field `clientRedirect`
      if (jsonObj.get("clientRedirect") != null && !jsonObj.get("clientRedirect").isJsonNull()) {
        ClientRedirectPayload.validateJsonElement(jsonObj.get("clientRedirect"));
      }
      // validate the optional field `countryCondition`
      if (jsonObj.get("countryCondition") != null && !jsonObj.get("countryCondition").isJsonNull()) {
        CountryConditionPayload.validateJsonElement(jsonObj.get("countryCondition"));
      }
      // validate the optional field `dayOfMonthCondition`
      if (jsonObj.get("dayOfMonthCondition") != null && !jsonObj.get("dayOfMonthCondition").isJsonNull()) {
        DayOfMonthConditionPayload.validateJsonElement(jsonObj.get("dayOfMonthCondition"));
      }
      // validate the optional field `dayOfWeekCondition`
      if (jsonObj.get("dayOfWeekCondition") != null && !jsonObj.get("dayOfWeekCondition").isJsonNull()) {
        DayOfWeekConditionPayload.validateJsonElement(jsonObj.get("dayOfWeekCondition"));
      }
      // validate the optional field `deviceActorCondition`
      if (jsonObj.get("deviceActorCondition") != null && !jsonObj.get("deviceActorCondition").isJsonNull()) {
        DeviceActorConditionPayload.validateJsonElement(jsonObj.get("deviceActorCondition"));
      }
      // validate the optional field `deviceBrandCondition`
      if (jsonObj.get("deviceBrandCondition") != null && !jsonObj.get("deviceBrandCondition").isJsonNull()) {
        DeviceBrandConditionPayload.validateJsonElement(jsonObj.get("deviceBrandCondition"));
      }
      // validate the optional field `deviceBrowserCondition`
      if (jsonObj.get("deviceBrowserCondition") != null && !jsonObj.get("deviceBrowserCondition").isJsonNull()) {
        DeviceBrowserConditionPayload.validateJsonElement(jsonObj.get("deviceBrowserCondition"));
      }
      // validate the optional field `devicePlatformCondition`
      if (jsonObj.get("devicePlatformCondition") != null && !jsonObj.get("devicePlatformCondition").isJsonNull()) {
        DevicePlatformConditionPayload.validateJsonElement(jsonObj.get("devicePlatformCondition"));
      }
      // validate the optional field `deviceTypeCondition`
      if (jsonObj.get("deviceTypeCondition") != null && !jsonObj.get("deviceTypeCondition").isJsonNull()) {
        DeviceTypeConditionPayload.validateJsonElement(jsonObj.get("deviceTypeCondition"));
      }
      // validate the optional field `form`
      if (jsonObj.get("form") != null && !jsonObj.get("form").isJsonNull()) {
        FormPayload.validateJsonElement(jsonObj.get("form"));
      }
      // validate the optional field `languageCondition`
      if (jsonObj.get("languageCondition") != null && !jsonObj.get("languageCondition").isJsonNull()) {
        LanguageConditionPayload.validateJsonElement(jsonObj.get("languageCondition"));
      }
      // validate the optional field `locationRequest`
      if (jsonObj.get("locationRequest") != null && !jsonObj.get("locationRequest").isJsonNull()) {
        LocationRequestPayload.validateJsonElement(jsonObj.get("locationRequest"));
      }
      // validate the optional field `messagePage`
      if (jsonObj.get("messagePage") != null && !jsonObj.get("messagePage").isJsonNull()) {
        MessagePagePayload.validateJsonElement(jsonObj.get("messagePage"));
      }
      // validate the optional field `multiLink`
      if (jsonObj.get("multiLink") != null && !jsonObj.get("multiLink").isJsonNull()) {
        MultiLinkPayload.validateJsonElement(jsonObj.get("multiLink"));
      }
      // validate the optional field `openMedia`
      if (jsonObj.get("openMedia") != null && !jsonObj.get("openMedia").isJsonNull()) {
        OpenMediaPayload.validateJsonElement(jsonObj.get("openMedia"));
      }
      // validate the optional field `password`
      if (jsonObj.get("password") != null && !jsonObj.get("password").isJsonNull()) {
        PasswordPayload.validateJsonElement(jsonObj.get("password"));
      }
      // validate the optional field `socialLinks`
      if (jsonObj.get("socialLinks") != null && !jsonObj.get("socialLinks").isJsonNull()) {
        SocialLinksPayload.validateJsonElement(jsonObj.get("socialLinks"));
      }
      // validate the optional field `specificDateCondition`
      if (jsonObj.get("specificDateCondition") != null && !jsonObj.get("specificDateCondition").isJsonNull()) {
        SpecificDateConditionPayload.validateJsonElement(jsonObj.get("specificDateCondition"));
      }
      // validate the optional field `thankYouPage`
      if (jsonObj.get("thankYouPage") != null && !jsonObj.get("thankYouPage").isJsonNull()) {
        ThankYouPagePayload.validateJsonElement(jsonObj.get("thankYouPage"));
      }
      // validate the optional field `timeOfDayCondition`
      if (jsonObj.get("timeOfDayCondition") != null && !jsonObj.get("timeOfDayCondition").isJsonNull()) {
        TimeOfDayConditionPayload.validateJsonElement(jsonObj.get("timeOfDayCondition"));
      }
      // validate the optional field `trafficSplit`
      if (jsonObj.get("trafficSplit") != null && !jsonObj.get("trafficSplit").isJsonNull()) {
        TrafficSplitPayload.validateJsonElement(jsonObj.get("trafficSplit"));
      }
      // validate the optional field `vcard`
      if (jsonObj.get("vcard") != null && !jsonObj.get("vcard").isJsonNull()) {
        VCardPayload.validateJsonElement(jsonObj.get("vcard"));
      }
      // validate the optional field `visitTypeCondition`
      if (jsonObj.get("visitTypeCondition") != null && !jsonObj.get("visitTypeCondition").isJsonNull()) {
        VisitTypeConditionPayload.validateJsonElement(jsonObj.get("visitTypeCondition"));
      }
      // validate the optional field `visitorDataCondition`
      if (jsonObj.get("visitorDataCondition") != null && !jsonObj.get("visitorDataCondition").isJsonNull()) {
        VisitorDataConditionPayload.validateJsonElement(jsonObj.get("visitorDataCondition"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WorkflowStepPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WorkflowStepPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WorkflowStepPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WorkflowStepPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<WorkflowStepPayload>() {
           @Override
           public void write(JsonWriter out, WorkflowStepPayload value) throws IOException {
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
           public WorkflowStepPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WorkflowStepPayload instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of WorkflowStepPayload given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WorkflowStepPayload
   * @throws IOException if the JSON string is invalid with respect to WorkflowStepPayload
   */
  public static WorkflowStepPayload fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WorkflowStepPayload.class);
  }

  /**
   * Convert an instance of WorkflowStepPayload to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

