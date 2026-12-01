/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.205.4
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
 * The tenant boundary: the organization that owns links, members, settings, billing and analytics.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class Workspace {
  public static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @javax.annotation.Nullable
  private String country;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  /**
   * - DIGEST_FREQUENCY_UNSPECIFIED: Not specified; defaults to monthly  - DIGEST_FREQUENCY_NONE: No digest emails  - DIGEST_FREQUENCY_WEEKLY: Weekly digest every Monday  - DIGEST_FREQUENCY_MONTHLY: Monthly digest on the 1st of each month
   */
  @JsonAdapter(DigestFrequencyEnum.Adapter.class)
  public enum DigestFrequencyEnum {
    DIGEST_FREQUENCY_UNSPECIFIED("DIGEST_FREQUENCY_UNSPECIFIED"),
    
    DIGEST_FREQUENCY_NONE("DIGEST_FREQUENCY_NONE"),
    
    DIGEST_FREQUENCY_WEEKLY("DIGEST_FREQUENCY_WEEKLY"),
    
    DIGEST_FREQUENCY_MONTHLY("DIGEST_FREQUENCY_MONTHLY"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    DigestFrequencyEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static DigestFrequencyEnum fromValue(String value) {
      for (DigestFrequencyEnum b : DigestFrequencyEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<DigestFrequencyEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final DigestFrequencyEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public DigestFrequencyEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return DigestFrequencyEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      DigestFrequencyEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_DIGEST_FREQUENCY = "digestFrequency";
  @SerializedName(SERIALIZED_NAME_DIGEST_FREQUENCY)
  @javax.annotation.Nullable
  private DigestFrequencyEnum digestFrequency;

  public static final String SERIALIZED_NAME_ENFORCE_MFA = "enforceMfa";
  @SerializedName(SERIALIZED_NAME_ENFORCE_MFA)
  @javax.annotation.Nullable
  private Boolean enforceMfa;

  public static final String SERIALIZED_NAME_ENROLL_REQUESTED_AT = "enrollRequestedAt";
  @SerializedName(SERIALIZED_NAME_ENROLL_REQUESTED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime enrollRequestedAt;

  public static final String SERIALIZED_NAME_FAQ = "faq";
  @SerializedName(SERIALIZED_NAME_FAQ)
  @javax.annotation.Nullable
  private String faq;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_INACTIVE_SINCE = "inactiveSince";
  @SerializedName(SERIALIZED_NAME_INACTIVE_SINCE)
  @javax.annotation.Nullable
  private OffsetDateTime inactiveSince;

  public static final String SERIALIZED_NAME_LINK_SETTING_ID = "linkSettingId";
  @SerializedName(SERIALIZED_NAME_LINK_SETTING_ID)
  @javax.annotation.Nullable
  private String linkSettingId;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_PUBLISHED_AT = "publishedAt";
  @SerializedName(SERIALIZED_NAME_PUBLISHED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime publishedAt;

  public static final String SERIALIZED_NAME_SHORT_DESCRIPTION = "shortDescription";
  @SerializedName(SERIALIZED_NAME_SHORT_DESCRIPTION)
  @javax.annotation.Nullable
  private String shortDescription;

  public static final String SERIALIZED_NAME_SLUG = "slug";
  @SerializedName(SERIALIZED_NAME_SLUG)
  @javax.annotation.Nullable
  private String slug;

  /**
   * - SUBSCRIPTION_TYPE_UNSPECIFIED: Subscription plan not yet assigned  - SUBSCRIPTION_TYPE_FREE_TRIAL: Workspace is currently in the free trial period  - SUBSCRIPTION_TYPE_SPONSORED_PRO: Workspace is on the sponsored pro plan with full pro features  - SUBSCRIPTION_TYPE_PRO_PLAN: Workspace has an active Pro plan subscription  - SUBSCRIPTION_TYPE_ENTERPRISE_PLAN: Workspace is managed under an Enterprise contract  - SUBSCRIPTION_TYPE_LIGHT_PLAN: Workspace has an active Light plan subscription  - SUBSCRIPTION_TYPE_REVIEW_REWARD: Workspace has the Pro plan for free for a while, in exchange for a review
   */
  @JsonAdapter(SubscriptionTypeEnum.Adapter.class)
  public enum SubscriptionTypeEnum {
    SUBSCRIPTION_TYPE_UNSPECIFIED("SUBSCRIPTION_TYPE_UNSPECIFIED"),
    
    SUBSCRIPTION_TYPE_FREE_TRIAL("SUBSCRIPTION_TYPE_FREE_TRIAL"),
    
    SUBSCRIPTION_TYPE_SPONSORED_PRO("SUBSCRIPTION_TYPE_SPONSORED_PRO"),
    
    SUBSCRIPTION_TYPE_PRO_PLAN("SUBSCRIPTION_TYPE_PRO_PLAN"),
    
    SUBSCRIPTION_TYPE_ENTERPRISE_PLAN("SUBSCRIPTION_TYPE_ENTERPRISE_PLAN"),
    
    SUBSCRIPTION_TYPE_LIGHT_PLAN("SUBSCRIPTION_TYPE_LIGHT_PLAN"),
    
    SUBSCRIPTION_TYPE_REVIEW_REWARD("SUBSCRIPTION_TYPE_REVIEW_REWARD"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    SubscriptionTypeEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static SubscriptionTypeEnum fromValue(String value) {
      for (SubscriptionTypeEnum b : SubscriptionTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<SubscriptionTypeEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final SubscriptionTypeEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public SubscriptionTypeEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return SubscriptionTypeEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      SubscriptionTypeEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_SUBSCRIPTION_TYPE = "subscriptionType";
  @SerializedName(SERIALIZED_NAME_SUBSCRIPTION_TYPE)
  @javax.annotation.Nullable
  private SubscriptionTypeEnum subscriptionType;

  public static final String SERIALIZED_NAME_TAGS = "tags";
  @SerializedName(SERIALIZED_NAME_TAGS)
  @javax.annotation.Nullable
  private String tags;

  public static final String SERIALIZED_NAME_TIMEZONE = "timezone";
  @SerializedName(SERIALIZED_NAME_TIMEZONE)
  @javax.annotation.Nullable
  private String timezone;

  public static final String SERIALIZED_NAME_TRIAL_ENDS_AT = "trialEndsAt";
  @SerializedName(SERIALIZED_NAME_TRIAL_ENDS_AT)
  @javax.annotation.Nullable
  private OffsetDateTime trialEndsAt;

  public static final String SERIALIZED_NAME_UNVERIFIED_PAUSE_AT = "unverifiedPauseAt";
  @SerializedName(SERIALIZED_NAME_UNVERIFIED_PAUSE_AT)
  @javax.annotation.Nullable
  private OffsetDateTime unverifiedPauseAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_VERIFIED_AT = "verifiedAt";
  @SerializedName(SERIALIZED_NAME_VERIFIED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime verifiedAt;

  public static final String SERIALIZED_NAME_WEBSITE = "website";
  @SerializedName(SERIALIZED_NAME_WEBSITE)
  @javax.annotation.Nullable
  private String website;

  public Workspace() {
  }

  public Workspace(
     OffsetDateTime unverifiedPauseAt
  ) {
    this();
    this.unverifiedPauseAt = unverifiedPauseAt;
  }

  public Workspace country(@javax.annotation.Nullable String country) {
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


  public Workspace createdAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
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


  public Workspace description(@javax.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  @javax.annotation.Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }


  public Workspace digestFrequency(@javax.annotation.Nullable DigestFrequencyEnum digestFrequency) {
    this.digestFrequency = digestFrequency;
    return this;
  }

  /**
   * - DIGEST_FREQUENCY_UNSPECIFIED: Not specified; defaults to monthly  - DIGEST_FREQUENCY_NONE: No digest emails  - DIGEST_FREQUENCY_WEEKLY: Weekly digest every Monday  - DIGEST_FREQUENCY_MONTHLY: Monthly digest on the 1st of each month
   * @return digestFrequency
   */
  @javax.annotation.Nullable
  public DigestFrequencyEnum getDigestFrequency() {
    return digestFrequency;
  }

  public void setDigestFrequency(@javax.annotation.Nullable DigestFrequencyEnum digestFrequency) {
    this.digestFrequency = digestFrequency;
  }


  public Workspace enforceMfa(@javax.annotation.Nullable Boolean enforceMfa) {
    this.enforceMfa = enforceMfa;
    return this;
  }

  /**
   * Get enforceMfa
   * @return enforceMfa
   */
  @javax.annotation.Nullable
  public Boolean getEnforceMfa() {
    return enforceMfa;
  }

  public void setEnforceMfa(@javax.annotation.Nullable Boolean enforceMfa) {
    this.enforceMfa = enforceMfa;
  }


  public Workspace enrollRequestedAt(@javax.annotation.Nullable OffsetDateTime enrollRequestedAt) {
    this.enrollRequestedAt = enrollRequestedAt;
    return this;
  }

  /**
   * Get enrollRequestedAt
   * @return enrollRequestedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getEnrollRequestedAt() {
    return enrollRequestedAt;
  }

  public void setEnrollRequestedAt(@javax.annotation.Nullable OffsetDateTime enrollRequestedAt) {
    this.enrollRequestedAt = enrollRequestedAt;
  }


  public Workspace faq(@javax.annotation.Nullable String faq) {
    this.faq = faq;
    return this;
  }

  /**
   * Frequently Asked Questions about this workspace stored as JSON
   * @return faq
   */
  @javax.annotation.Nullable
  public String getFaq() {
    return faq;
  }

  public void setFaq(@javax.annotation.Nullable String faq) {
    this.faq = faq;
  }


  public Workspace id(@javax.annotation.Nullable String id) {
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


  public Workspace inactiveSince(@javax.annotation.Nullable OffsetDateTime inactiveSince) {
    this.inactiveSince = inactiveSince;
    return this;
  }

  /**
   * Get inactiveSince
   * @return inactiveSince
   */
  @javax.annotation.Nullable
  public OffsetDateTime getInactiveSince() {
    return inactiveSince;
  }

  public void setInactiveSince(@javax.annotation.Nullable OffsetDateTime inactiveSince) {
    this.inactiveSince = inactiveSince;
  }


  public Workspace linkSettingId(@javax.annotation.Nullable String linkSettingId) {
    this.linkSettingId = linkSettingId;
    return this;
  }

  /**
   * Get linkSettingId
   * @return linkSettingId
   */
  @javax.annotation.Nullable
  public String getLinkSettingId() {
    return linkSettingId;
  }

  public void setLinkSettingId(@javax.annotation.Nullable String linkSettingId) {
    this.linkSettingId = linkSettingId;
  }


  public Workspace name(@javax.annotation.Nullable String name) {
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


  public Workspace publishedAt(@javax.annotation.Nullable OffsetDateTime publishedAt) {
    this.publishedAt = publishedAt;
    return this;
  }

  /**
   * Get publishedAt
   * @return publishedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getPublishedAt() {
    return publishedAt;
  }

  public void setPublishedAt(@javax.annotation.Nullable OffsetDateTime publishedAt) {
    this.publishedAt = publishedAt;
  }


  public Workspace shortDescription(@javax.annotation.Nullable String shortDescription) {
    this.shortDescription = shortDescription;
    return this;
  }

  /**
   * Get shortDescription
   * @return shortDescription
   */
  @javax.annotation.Nullable
  public String getShortDescription() {
    return shortDescription;
  }

  public void setShortDescription(@javax.annotation.Nullable String shortDescription) {
    this.shortDescription = shortDescription;
  }


  public Workspace slug(@javax.annotation.Nullable String slug) {
    this.slug = slug;
    return this;
  }

  /**
   * Get slug
   * @return slug
   */
  @javax.annotation.Nullable
  public String getSlug() {
    return slug;
  }

  public void setSlug(@javax.annotation.Nullable String slug) {
    this.slug = slug;
  }


  public Workspace subscriptionType(@javax.annotation.Nullable SubscriptionTypeEnum subscriptionType) {
    this.subscriptionType = subscriptionType;
    return this;
  }

  /**
   * - SUBSCRIPTION_TYPE_UNSPECIFIED: Subscription plan not yet assigned  - SUBSCRIPTION_TYPE_FREE_TRIAL: Workspace is currently in the free trial period  - SUBSCRIPTION_TYPE_SPONSORED_PRO: Workspace is on the sponsored pro plan with full pro features  - SUBSCRIPTION_TYPE_PRO_PLAN: Workspace has an active Pro plan subscription  - SUBSCRIPTION_TYPE_ENTERPRISE_PLAN: Workspace is managed under an Enterprise contract  - SUBSCRIPTION_TYPE_LIGHT_PLAN: Workspace has an active Light plan subscription  - SUBSCRIPTION_TYPE_REVIEW_REWARD: Workspace has the Pro plan for free for a while, in exchange for a review
   * @return subscriptionType
   */
  @javax.annotation.Nullable
  public SubscriptionTypeEnum getSubscriptionType() {
    return subscriptionType;
  }

  public void setSubscriptionType(@javax.annotation.Nullable SubscriptionTypeEnum subscriptionType) {
    this.subscriptionType = subscriptionType;
  }


  public Workspace tags(@javax.annotation.Nullable String tags) {
    this.tags = tags;
    return this;
  }

  /**
   * Get tags
   * @return tags
   */
  @javax.annotation.Nullable
  public String getTags() {
    return tags;
  }

  public void setTags(@javax.annotation.Nullable String tags) {
    this.tags = tags;
  }


  public Workspace timezone(@javax.annotation.Nullable String timezone) {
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


  public Workspace trialEndsAt(@javax.annotation.Nullable OffsetDateTime trialEndsAt) {
    this.trialEndsAt = trialEndsAt;
    return this;
  }

  /**
   * Get trialEndsAt
   * @return trialEndsAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getTrialEndsAt() {
    return trialEndsAt;
  }

  public void setTrialEndsAt(@javax.annotation.Nullable OffsetDateTime trialEndsAt) {
    this.trialEndsAt = trialEndsAt;
  }


  /**
   * When the workspace is paused for not having a verified email address. While it is in the future, the workspace works normally and a member has until then to verify their email. Once it has passed, every API call other than signing in, reading the member and workspace, switching workspace and requesting a verification email answers WORKSPACE_UNVERIFIED, until a member verifies their email. To lift it, ask the owner to verify their email: POST /v1/members/email-verification sends the verification email again. QR codes and links keep working for visitors throughout. Empty when the workspace is verified or paying.
   * @return unverifiedPauseAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUnverifiedPauseAt() {
    return unverifiedPauseAt;
  }



  public Workspace updatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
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


  public Workspace verifiedAt(@javax.annotation.Nullable OffsetDateTime verifiedAt) {
    this.verifiedAt = verifiedAt;
    return this;
  }

  /**
   * Get verifiedAt
   * @return verifiedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getVerifiedAt() {
    return verifiedAt;
  }

  public void setVerifiedAt(@javax.annotation.Nullable OffsetDateTime verifiedAt) {
    this.verifiedAt = verifiedAt;
  }


  public Workspace website(@javax.annotation.Nullable String website) {
    this.website = website;
    return this;
  }

  /**
   * Get website
   * @return website
   */
  @javax.annotation.Nullable
  public String getWebsite() {
    return website;
  }

  public void setWebsite(@javax.annotation.Nullable String website) {
    this.website = website;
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
   * @return the Workspace instance itself
   */
  public Workspace putAdditionalProperty(String key, Object value) {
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
    Workspace workspace = (Workspace) o;
    return Objects.equals(this.country, workspace.country) &&
        Objects.equals(this.createdAt, workspace.createdAt) &&
        Objects.equals(this.description, workspace.description) &&
        Objects.equals(this.digestFrequency, workspace.digestFrequency) &&
        Objects.equals(this.enforceMfa, workspace.enforceMfa) &&
        Objects.equals(this.enrollRequestedAt, workspace.enrollRequestedAt) &&
        Objects.equals(this.faq, workspace.faq) &&
        Objects.equals(this.id, workspace.id) &&
        Objects.equals(this.inactiveSince, workspace.inactiveSince) &&
        Objects.equals(this.linkSettingId, workspace.linkSettingId) &&
        Objects.equals(this.name, workspace.name) &&
        Objects.equals(this.publishedAt, workspace.publishedAt) &&
        Objects.equals(this.shortDescription, workspace.shortDescription) &&
        Objects.equals(this.slug, workspace.slug) &&
        Objects.equals(this.subscriptionType, workspace.subscriptionType) &&
        Objects.equals(this.tags, workspace.tags) &&
        Objects.equals(this.timezone, workspace.timezone) &&
        Objects.equals(this.trialEndsAt, workspace.trialEndsAt) &&
        Objects.equals(this.unverifiedPauseAt, workspace.unverifiedPauseAt) &&
        Objects.equals(this.updatedAt, workspace.updatedAt) &&
        Objects.equals(this.verifiedAt, workspace.verifiedAt) &&
        Objects.equals(this.website, workspace.website)&&
        Objects.equals(this.additionalProperties, workspace.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(country, createdAt, description, digestFrequency, enforceMfa, enrollRequestedAt, faq, id, inactiveSince, linkSettingId, name, publishedAt, shortDescription, slug, subscriptionType, tags, timezone, trialEndsAt, unverifiedPauseAt, updatedAt, verifiedAt, website, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Workspace {\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    digestFrequency: ").append(toIndentedString(digestFrequency)).append("\n");
    sb.append("    enforceMfa: ").append(toIndentedString(enforceMfa)).append("\n");
    sb.append("    enrollRequestedAt: ").append(toIndentedString(enrollRequestedAt)).append("\n");
    sb.append("    faq: ").append(toIndentedString(faq)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    inactiveSince: ").append(toIndentedString(inactiveSince)).append("\n");
    sb.append("    linkSettingId: ").append(toIndentedString(linkSettingId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    publishedAt: ").append(toIndentedString(publishedAt)).append("\n");
    sb.append("    shortDescription: ").append(toIndentedString(shortDescription)).append("\n");
    sb.append("    slug: ").append(toIndentedString(slug)).append("\n");
    sb.append("    subscriptionType: ").append(toIndentedString(subscriptionType)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    timezone: ").append(toIndentedString(timezone)).append("\n");
    sb.append("    trialEndsAt: ").append(toIndentedString(trialEndsAt)).append("\n");
    sb.append("    unverifiedPauseAt: ").append(toIndentedString(unverifiedPauseAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    verifiedAt: ").append(toIndentedString(verifiedAt)).append("\n");
    sb.append("    website: ").append(toIndentedString(website)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("country", "createdAt", "description", "digestFrequency", "enforceMfa", "enrollRequestedAt", "faq", "id", "inactiveSince", "linkSettingId", "name", "publishedAt", "shortDescription", "slug", "subscriptionType", "tags", "timezone", "trialEndsAt", "unverifiedPauseAt", "updatedAt", "verifiedAt", "website"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Workspace
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Workspace.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Workspace is not found in the empty JSON string", Workspace.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if ((jsonObj.get("digestFrequency") != null && !jsonObj.get("digestFrequency").isJsonNull()) && !jsonObj.get("digestFrequency").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `digestFrequency` to be a primitive type in the JSON string but got `%s`", jsonObj.get("digestFrequency").toString()));
      }
      // validate the optional field `digestFrequency`
      if (jsonObj.get("digestFrequency") != null && !jsonObj.get("digestFrequency").isJsonNull()) {
        DigestFrequencyEnum.validateJsonElement(jsonObj.get("digestFrequency"));
      }
      if ((jsonObj.get("faq") != null && !jsonObj.get("faq").isJsonNull()) && !jsonObj.get("faq").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `faq` to be a primitive type in the JSON string but got `%s`", jsonObj.get("faq").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("linkSettingId") != null && !jsonObj.get("linkSettingId").isJsonNull()) && !jsonObj.get("linkSettingId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkSettingId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkSettingId").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("shortDescription") != null && !jsonObj.get("shortDescription").isJsonNull()) && !jsonObj.get("shortDescription").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `shortDescription` to be a primitive type in the JSON string but got `%s`", jsonObj.get("shortDescription").toString()));
      }
      if ((jsonObj.get("slug") != null && !jsonObj.get("slug").isJsonNull()) && !jsonObj.get("slug").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `slug` to be a primitive type in the JSON string but got `%s`", jsonObj.get("slug").toString()));
      }
      if ((jsonObj.get("subscriptionType") != null && !jsonObj.get("subscriptionType").isJsonNull()) && !jsonObj.get("subscriptionType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `subscriptionType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("subscriptionType").toString()));
      }
      // validate the optional field `subscriptionType`
      if (jsonObj.get("subscriptionType") != null && !jsonObj.get("subscriptionType").isJsonNull()) {
        SubscriptionTypeEnum.validateJsonElement(jsonObj.get("subscriptionType"));
      }
      if ((jsonObj.get("tags") != null && !jsonObj.get("tags").isJsonNull()) && !jsonObj.get("tags").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tags` to be a primitive type in the JSON string but got `%s`", jsonObj.get("tags").toString()));
      }
      if ((jsonObj.get("timezone") != null && !jsonObj.get("timezone").isJsonNull()) && !jsonObj.get("timezone").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `timezone` to be a primitive type in the JSON string but got `%s`", jsonObj.get("timezone").toString()));
      }
      if ((jsonObj.get("website") != null && !jsonObj.get("website").isJsonNull()) && !jsonObj.get("website").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `website` to be a primitive type in the JSON string but got `%s`", jsonObj.get("website").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Workspace.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Workspace' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Workspace> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Workspace.class));

       return (TypeAdapter<T>) new TypeAdapter<Workspace>() {
           @Override
           public void write(JsonWriter out, Workspace value) throws IOException {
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
           public Workspace read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             Workspace instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of Workspace given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Workspace
   * @throws IOException if the JSON string is invalid with respect to Workspace
   */
  public static Workspace fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Workspace.class);
  }

  /**
   * Convert an instance of Workspace to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

