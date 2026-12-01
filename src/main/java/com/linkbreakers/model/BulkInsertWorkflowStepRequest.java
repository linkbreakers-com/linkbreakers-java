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
import com.linkbreakers.model.BulkInsertWorkflowStepOverride;
import com.linkbreakers.model.BulkStepBranch;
import com.linkbreakers.model.WorkflowStepPayload;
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
 * Inserts one step into the workflow of many links.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class BulkInsertWorkflowStepRequest {
  public static final String SERIALIZED_NAME_BRANCHES = "branches";
  @SerializedName(SERIALIZED_NAME_BRANCHES)
  @javax.annotation.Nullable
  private List<BulkStepBranch> branches = new ArrayList<>();

  /**
   * The step to insert. Conditions and interaction steps only: an exit step would strand what comes after it.  - EVENT_ACTION_UNSPECIFIED: Event action not specified  - EVENT_ACTION_CLIENT_REDIRECT: Redirect visitors to a destination URL  - EVENT_ACTION_LINK_VISIT: Entry step triggered when the link is visited.  - EVENT_ACTION_PASSWORD_VERIFY: Require visitors to enter a password before proceeding  - EVENT_ACTION_FORM_SUBMIT: Present a data collection form to visitors  - EVENT_ACTION_CONTACT_CARD: Generate a vCard (VCF) response with contact information  - EVENT_ACTION_MULTI_LINK: A page of buttons where each one continues into more workflow: the button leads to a next step, not straight out. Records which button the visitor pressed, so use it over SOCIAL_LINKS_PAGE when that choice is worth measuring or when a branch needs to do more than redirect. This is the menu step: for several documents or PDFs, give each one a button connected to an OPEN_MEDIA step for media uploaded to the media library, or to a CLIENT_REDIRECT when the document is already hosted at a URL.  - EVENT_ACTION_VISIT_TYPE_CONDITION: Route visitors based on whether it&#39;s a first or returning visit  - EVENT_ACTION_COUNTRY_CONDITION: Route visitors based on their country location  - EVENT_ACTION_DAY_OF_WEEK_CONDITION: Route visitors based on day of week  - EVENT_ACTION_TIME_OF_DAY_CONDITION: Route visitors based on time of day  - EVENT_ACTION_DAY_OF_MONTH_CONDITION: Route visitors based on day of month  - EVENT_ACTION_SPECIFIC_DATE_CONDITION: Route visitors based on specific calendar dates  - EVENT_ACTION_SOCIAL_LINKS_PAGE: A page of buttons that each leave for an external URL. Social profiles are the common case, not the only one: app stores, docs, booking pages and storefronts all work, and the name is the only thing about it that is social. It is an exit step, so the visitor leaves from here.  - EVENT_ACTION_DEVICE_TYPE_CONDITION: Route visitors based on device type (e.g. MOBILE, DESKTOP, TABLET)  - EVENT_ACTION_DEVICE_PLATFORM_CONDITION: Route visitors based on device platform / operating system (e.g. iOS, Android, macOS)  - EVENT_ACTION_DEVICE_BROWSER_CONDITION: Route visitors based on their browser: a browser family (Chrome, Safari, Firefox...) or the in-app browser of the app a link was opened in (Instagram, TikTok, Facebook, LinkedIn...)  - EVENT_ACTION_DEVICE_BRAND_CONDITION: Route visitors based on hardware brand (e.g. Apple, Samsung, Google)  - EVENT_ACTION_DEVICE_ACTOR_CONDITION: Route visitors based on actor classification: HUMAN, BOT, AGENT, AUTOMATED or UNKNOWN. AGENT is an AI agent that names itself (GPTBot, Claude-User, Perplexity-User...). AUTOMATED is a browser driven by software, whoever is behind it: headless Chrome from its request, and a visible browser under automation once a link with the Advanced data collection level has read navigator.webdriver, from that device&#39;s next visit on.  - EVENT_ACTION_VISITOR_DATA_CONDITION: Route visitors based on their profile data or custom attributes  - EVENT_ACTION_THANK_YOU_PAGE: Display a final thank you / completion message (exit step)  - EVENT_ACTION_MESSAGE_PAGE: Text with ONE way onward: a single button, or a timer that moves the visitor automatically. It carries no list of destinations, so a page that should offer a choice between two or more places is not this step. Use SOCIAL_LINKS_PAGE when the choices leave for external URLs, or MULTI_LINK when each choice continues into more workflow. Never put links, documents or PDFs on it: it is a message, nothing else.  - EVENT_ACTION_OPEN_MEDIA: Hand the visitor one piece of uploaded media, opened in their browser (exit step): a PDF, an image (PNG, JPEG, WebP, SVG) or an MP4 video. The visitor is sent straight to the media, with no page of its own. Any media of the library can be opened: it is uploaded once and referenced by its mediaId; swapping it means pointing the step at another media item, and the QR code never changes.  - EVENT_ACTION_LOCATION_REQUEST: Ask the visitor for their precise location (GPS) through the browser, with their permission (composite: two branches, \&quot;location\&quot; when it was shared, \&quot;else\&quot; when it was refused, skipped or is unavailable).  - EVENT_ACTION_LANGUAGE_CONDITION: Route visitors based on their phone or browser language (the first language it sends, matched on its two-letter ISO 639-1 base, so \&quot;fr\&quot; catches fr-FR and fr-CA)  - EVENT_ACTION_CHAT_BOT: A conversation with one of the workspace&#39;s agents that collects visitor attributes (composite: two branches, \&quot;completed\&quot; when every required objective is known, \&quot;else\&quot; otherwise)  - EVENT_ACTION_TRAFFIC_SPLIT: Split visitors between 2 to 20 variants by percentage, for an A/B test (composite: one branch per variant, no \&quot;else\&quot;). Assignment is deterministic and sticky per device by default. See TrafficSplitPayload.
   */
  @JsonAdapter(EventActionEnum.Adapter.class)
  public enum EventActionEnum {
    EVENT_ACTION_UNSPECIFIED("EVENT_ACTION_UNSPECIFIED"),
    
    EVENT_ACTION_CLIENT_REDIRECT("EVENT_ACTION_CLIENT_REDIRECT"),
    
    EVENT_ACTION_LINK_VISIT("EVENT_ACTION_LINK_VISIT"),
    
    EVENT_ACTION_PASSWORD_VERIFY("EVENT_ACTION_PASSWORD_VERIFY"),
    
    EVENT_ACTION_FORM_SUBMIT("EVENT_ACTION_FORM_SUBMIT"),
    
    EVENT_ACTION_CONTACT_CARD("EVENT_ACTION_CONTACT_CARD"),
    
    EVENT_ACTION_MULTI_LINK("EVENT_ACTION_MULTI_LINK"),
    
    EVENT_ACTION_VISIT_TYPE_CONDITION("EVENT_ACTION_VISIT_TYPE_CONDITION"),
    
    EVENT_ACTION_COUNTRY_CONDITION("EVENT_ACTION_COUNTRY_CONDITION"),
    
    EVENT_ACTION_DAY_OF_WEEK_CONDITION("EVENT_ACTION_DAY_OF_WEEK_CONDITION"),
    
    EVENT_ACTION_TIME_OF_DAY_CONDITION("EVENT_ACTION_TIME_OF_DAY_CONDITION"),
    
    EVENT_ACTION_DAY_OF_MONTH_CONDITION("EVENT_ACTION_DAY_OF_MONTH_CONDITION"),
    
    EVENT_ACTION_SPECIFIC_DATE_CONDITION("EVENT_ACTION_SPECIFIC_DATE_CONDITION"),
    
    EVENT_ACTION_SOCIAL_LINKS_PAGE("EVENT_ACTION_SOCIAL_LINKS_PAGE"),
    
    EVENT_ACTION_DEVICE_TYPE_CONDITION("EVENT_ACTION_DEVICE_TYPE_CONDITION"),
    
    EVENT_ACTION_DEVICE_PLATFORM_CONDITION("EVENT_ACTION_DEVICE_PLATFORM_CONDITION"),
    
    EVENT_ACTION_DEVICE_BROWSER_CONDITION("EVENT_ACTION_DEVICE_BROWSER_CONDITION"),
    
    EVENT_ACTION_DEVICE_BRAND_CONDITION("EVENT_ACTION_DEVICE_BRAND_CONDITION"),
    
    EVENT_ACTION_DEVICE_ACTOR_CONDITION("EVENT_ACTION_DEVICE_ACTOR_CONDITION"),
    
    EVENT_ACTION_VISITOR_DATA_CONDITION("EVENT_ACTION_VISITOR_DATA_CONDITION"),
    
    EVENT_ACTION_THANK_YOU_PAGE("EVENT_ACTION_THANK_YOU_PAGE"),
    
    EVENT_ACTION_MESSAGE_PAGE("EVENT_ACTION_MESSAGE_PAGE"),
    
    EVENT_ACTION_OPEN_MEDIA("EVENT_ACTION_OPEN_MEDIA"),
    
    EVENT_ACTION_LOCATION_REQUEST("EVENT_ACTION_LOCATION_REQUEST"),
    
    EVENT_ACTION_LANGUAGE_CONDITION("EVENT_ACTION_LANGUAGE_CONDITION"),
    
    EVENT_ACTION_CHAT_BOT("EVENT_ACTION_CHAT_BOT"),
    
    EVENT_ACTION_TRAFFIC_SPLIT("EVENT_ACTION_TRAFFIC_SPLIT"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    EventActionEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static EventActionEnum fromValue(String value) {
      for (EventActionEnum b : EventActionEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<EventActionEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final EventActionEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public EventActionEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return EventActionEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      EventActionEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_EVENT_ACTION = "eventAction";
  @SerializedName(SERIALIZED_NAME_EVENT_ACTION)
  @javax.annotation.Nonnull
  private EventActionEnum eventAction;

  public static final String SERIALIZED_NAME_LINKS = "links";
  @SerializedName(SERIALIZED_NAME_LINKS)
  @javax.annotation.Nullable
  private List<String> links = new ArrayList<>();

  public static final String SERIALIZED_NAME_OVERRIDES = "overrides";
  @SerializedName(SERIALIZED_NAME_OVERRIDES)
  @javax.annotation.Nullable
  private List<BulkInsertWorkflowStepOverride> overrides = new ArrayList<>();

  public static final String SERIALIZED_NAME_PAYLOAD = "payload";
  @SerializedName(SERIALIZED_NAME_PAYLOAD)
  @javax.annotation.Nullable
  private WorkflowStepPayload payload;

  public BulkInsertWorkflowStepRequest() {
  }

  public BulkInsertWorkflowStepRequest branches(@javax.annotation.Nullable List<BulkStepBranch> branches) {
    this.branches = branches;
    return this;
  }

  public BulkInsertWorkflowStepRequest addBranchesItem(BulkStepBranch branchesItem) {
    if (this.branches == null) {
      this.branches = new ArrayList<>();
    }
    this.branches.add(branchesItem);
    return this;
  }

  /**
   * Where branches of the step lead on every link. A branch not listed keeps going to the step the new one was inserted in front of.
   * @return branches
   */
  @javax.annotation.Nullable
  public List<BulkStepBranch> getBranches() {
    return branches;
  }

  public void setBranches(@javax.annotation.Nullable List<BulkStepBranch> branches) {
    this.branches = branches;
  }


  public BulkInsertWorkflowStepRequest eventAction(@javax.annotation.Nonnull EventActionEnum eventAction) {
    this.eventAction = eventAction;
    return this;
  }

  /**
   * The step to insert. Conditions and interaction steps only: an exit step would strand what comes after it.  - EVENT_ACTION_UNSPECIFIED: Event action not specified  - EVENT_ACTION_CLIENT_REDIRECT: Redirect visitors to a destination URL  - EVENT_ACTION_LINK_VISIT: Entry step triggered when the link is visited.  - EVENT_ACTION_PASSWORD_VERIFY: Require visitors to enter a password before proceeding  - EVENT_ACTION_FORM_SUBMIT: Present a data collection form to visitors  - EVENT_ACTION_CONTACT_CARD: Generate a vCard (VCF) response with contact information  - EVENT_ACTION_MULTI_LINK: A page of buttons where each one continues into more workflow: the button leads to a next step, not straight out. Records which button the visitor pressed, so use it over SOCIAL_LINKS_PAGE when that choice is worth measuring or when a branch needs to do more than redirect. This is the menu step: for several documents or PDFs, give each one a button connected to an OPEN_MEDIA step for media uploaded to the media library, or to a CLIENT_REDIRECT when the document is already hosted at a URL.  - EVENT_ACTION_VISIT_TYPE_CONDITION: Route visitors based on whether it&#39;s a first or returning visit  - EVENT_ACTION_COUNTRY_CONDITION: Route visitors based on their country location  - EVENT_ACTION_DAY_OF_WEEK_CONDITION: Route visitors based on day of week  - EVENT_ACTION_TIME_OF_DAY_CONDITION: Route visitors based on time of day  - EVENT_ACTION_DAY_OF_MONTH_CONDITION: Route visitors based on day of month  - EVENT_ACTION_SPECIFIC_DATE_CONDITION: Route visitors based on specific calendar dates  - EVENT_ACTION_SOCIAL_LINKS_PAGE: A page of buttons that each leave for an external URL. Social profiles are the common case, not the only one: app stores, docs, booking pages and storefronts all work, and the name is the only thing about it that is social. It is an exit step, so the visitor leaves from here.  - EVENT_ACTION_DEVICE_TYPE_CONDITION: Route visitors based on device type (e.g. MOBILE, DESKTOP, TABLET)  - EVENT_ACTION_DEVICE_PLATFORM_CONDITION: Route visitors based on device platform / operating system (e.g. iOS, Android, macOS)  - EVENT_ACTION_DEVICE_BROWSER_CONDITION: Route visitors based on their browser: a browser family (Chrome, Safari, Firefox...) or the in-app browser of the app a link was opened in (Instagram, TikTok, Facebook, LinkedIn...)  - EVENT_ACTION_DEVICE_BRAND_CONDITION: Route visitors based on hardware brand (e.g. Apple, Samsung, Google)  - EVENT_ACTION_DEVICE_ACTOR_CONDITION: Route visitors based on actor classification: HUMAN, BOT, AGENT, AUTOMATED or UNKNOWN. AGENT is an AI agent that names itself (GPTBot, Claude-User, Perplexity-User...). AUTOMATED is a browser driven by software, whoever is behind it: headless Chrome from its request, and a visible browser under automation once a link with the Advanced data collection level has read navigator.webdriver, from that device&#39;s next visit on.  - EVENT_ACTION_VISITOR_DATA_CONDITION: Route visitors based on their profile data or custom attributes  - EVENT_ACTION_THANK_YOU_PAGE: Display a final thank you / completion message (exit step)  - EVENT_ACTION_MESSAGE_PAGE: Text with ONE way onward: a single button, or a timer that moves the visitor automatically. It carries no list of destinations, so a page that should offer a choice between two or more places is not this step. Use SOCIAL_LINKS_PAGE when the choices leave for external URLs, or MULTI_LINK when each choice continues into more workflow. Never put links, documents or PDFs on it: it is a message, nothing else.  - EVENT_ACTION_OPEN_MEDIA: Hand the visitor one piece of uploaded media, opened in their browser (exit step): a PDF, an image (PNG, JPEG, WebP, SVG) or an MP4 video. The visitor is sent straight to the media, with no page of its own. Any media of the library can be opened: it is uploaded once and referenced by its mediaId; swapping it means pointing the step at another media item, and the QR code never changes.  - EVENT_ACTION_LOCATION_REQUEST: Ask the visitor for their precise location (GPS) through the browser, with their permission (composite: two branches, \&quot;location\&quot; when it was shared, \&quot;else\&quot; when it was refused, skipped or is unavailable).  - EVENT_ACTION_LANGUAGE_CONDITION: Route visitors based on their phone or browser language (the first language it sends, matched on its two-letter ISO 639-1 base, so \&quot;fr\&quot; catches fr-FR and fr-CA)  - EVENT_ACTION_CHAT_BOT: A conversation with one of the workspace&#39;s agents that collects visitor attributes (composite: two branches, \&quot;completed\&quot; when every required objective is known, \&quot;else\&quot; otherwise)  - EVENT_ACTION_TRAFFIC_SPLIT: Split visitors between 2 to 20 variants by percentage, for an A/B test (composite: one branch per variant, no \&quot;else\&quot;). Assignment is deterministic and sticky per device by default. See TrafficSplitPayload.
   * @return eventAction
   */
  @javax.annotation.Nonnull
  public EventActionEnum getEventAction() {
    return eventAction;
  }

  public void setEventAction(@javax.annotation.Nonnull EventActionEnum eventAction) {
    this.eventAction = eventAction;
  }


  public BulkInsertWorkflowStepRequest links(@javax.annotation.Nullable List<String> links) {
    this.links = links;
    return this;
  }

  public BulkInsertWorkflowStepRequest addLinksItem(String linksItem) {
    if (this.links == null) {
      this.links = new ArrayList<>();
    }
    this.links.add(linksItem);
    return this;
  }

  /**
   * The links that take the step, each named by id or short link. Up to 50, counting the links named only in overrides.
   * @return links
   */
  @javax.annotation.Nullable
  public List<String> getLinks() {
    return links;
  }

  public void setLinks(@javax.annotation.Nullable List<String> links) {
    this.links = links;
  }


  public BulkInsertWorkflowStepRequest overrides(@javax.annotation.Nullable List<BulkInsertWorkflowStepOverride> overrides) {
    this.overrides = overrides;
    return this;
  }

  public BulkInsertWorkflowStepRequest addOverridesItem(BulkInsertWorkflowStepOverride overridesItem) {
    if (this.overrides == null) {
      this.overrides = new ArrayList<>();
    }
    this.overrides.add(overridesItem);
    return this;
  }

  /**
   * Links that differ from the shared change.
   * @return overrides
   */
  @javax.annotation.Nullable
  public List<BulkInsertWorkflowStepOverride> getOverrides() {
    return overrides;
  }

  public void setOverrides(@javax.annotation.Nullable List<BulkInsertWorkflowStepOverride> overrides) {
    this.overrides = overrides;
  }


  public BulkInsertWorkflowStepRequest payload(@javax.annotation.Nullable WorkflowStepPayload payload) {
    this.payload = payload;
    return this;
  }

  /**
   * The step&#39;s payload, the same for every link.
   * @return payload
   */
  @javax.annotation.Nullable
  public WorkflowStepPayload getPayload() {
    return payload;
  }

  public void setPayload(@javax.annotation.Nullable WorkflowStepPayload payload) {
    this.payload = payload;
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
   * @return the BulkInsertWorkflowStepRequest instance itself
   */
  public BulkInsertWorkflowStepRequest putAdditionalProperty(String key, Object value) {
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
    BulkInsertWorkflowStepRequest bulkInsertWorkflowStepRequest = (BulkInsertWorkflowStepRequest) o;
    return Objects.equals(this.branches, bulkInsertWorkflowStepRequest.branches) &&
        Objects.equals(this.eventAction, bulkInsertWorkflowStepRequest.eventAction) &&
        Objects.equals(this.links, bulkInsertWorkflowStepRequest.links) &&
        Objects.equals(this.overrides, bulkInsertWorkflowStepRequest.overrides) &&
        Objects.equals(this.payload, bulkInsertWorkflowStepRequest.payload)&&
        Objects.equals(this.additionalProperties, bulkInsertWorkflowStepRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(branches, eventAction, links, overrides, payload, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BulkInsertWorkflowStepRequest {\n");
    sb.append("    branches: ").append(toIndentedString(branches)).append("\n");
    sb.append("    eventAction: ").append(toIndentedString(eventAction)).append("\n");
    sb.append("    links: ").append(toIndentedString(links)).append("\n");
    sb.append("    overrides: ").append(toIndentedString(overrides)).append("\n");
    sb.append("    payload: ").append(toIndentedString(payload)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("branches", "eventAction", "links", "overrides", "payload"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("eventAction"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to BulkInsertWorkflowStepRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!BulkInsertWorkflowStepRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in BulkInsertWorkflowStepRequest is not found in the empty JSON string", BulkInsertWorkflowStepRequest.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : BulkInsertWorkflowStepRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("branches") != null && !jsonObj.get("branches").isJsonNull()) {
        JsonArray jsonArraybranches = jsonObj.getAsJsonArray("branches");
        if (jsonArraybranches != null) {
          // ensure the json data is an array
          if (!jsonObj.get("branches").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `branches` to be an array in the JSON string but got `%s`", jsonObj.get("branches").toString()));
          }

          // validate the optional field `branches` (array)
          for (int i = 0; i < jsonArraybranches.size(); i++) {
            BulkStepBranch.validateJsonElement(jsonArraybranches.get(i));
          };
        }
      }
      if (!jsonObj.get("eventAction").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `eventAction` to be a primitive type in the JSON string but got `%s`", jsonObj.get("eventAction").toString()));
      }
      // validate the required field `eventAction`
      EventActionEnum.validateJsonElement(jsonObj.get("eventAction"));
      // ensure the optional json data is an array if present
      if (jsonObj.get("links") != null && !jsonObj.get("links").isJsonNull() && !jsonObj.get("links").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `links` to be an array in the JSON string but got `%s`", jsonObj.get("links").toString()));
      }
      if (jsonObj.get("overrides") != null && !jsonObj.get("overrides").isJsonNull()) {
        JsonArray jsonArrayoverrides = jsonObj.getAsJsonArray("overrides");
        if (jsonArrayoverrides != null) {
          // ensure the json data is an array
          if (!jsonObj.get("overrides").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `overrides` to be an array in the JSON string but got `%s`", jsonObj.get("overrides").toString()));
          }

          // validate the optional field `overrides` (array)
          for (int i = 0; i < jsonArrayoverrides.size(); i++) {
            BulkInsertWorkflowStepOverride.validateJsonElement(jsonArrayoverrides.get(i));
          };
        }
      }
      // validate the optional field `payload`
      if (jsonObj.get("payload") != null && !jsonObj.get("payload").isJsonNull()) {
        WorkflowStepPayload.validateJsonElement(jsonObj.get("payload"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!BulkInsertWorkflowStepRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'BulkInsertWorkflowStepRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<BulkInsertWorkflowStepRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(BulkInsertWorkflowStepRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<BulkInsertWorkflowStepRequest>() {
           @Override
           public void write(JsonWriter out, BulkInsertWorkflowStepRequest value) throws IOException {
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
           public BulkInsertWorkflowStepRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             BulkInsertWorkflowStepRequest instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of BulkInsertWorkflowStepRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of BulkInsertWorkflowStepRequest
   * @throws IOException if the JSON string is invalid with respect to BulkInsertWorkflowStepRequest
   */
  public static BulkInsertWorkflowStepRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, BulkInsertWorkflowStepRequest.class);
  }

  /**
   * Convert an instance of BulkInsertWorkflowStepRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

