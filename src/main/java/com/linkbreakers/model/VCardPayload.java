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
import com.linkbreakers.model.VCardSocialLink;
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
 * VCardPayload
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class VCardPayload {
  public static final String SERIALIZED_NAME_AVATAR_MEDIA_ID = "avatarMediaId";
  @SerializedName(SERIALIZED_NAME_AVATAR_MEDIA_ID)
  @javax.annotation.Nullable
  private String avatarMediaId;

  public static final String SERIALIZED_NAME_BUTTON_LABEL = "buttonLabel";
  @SerializedName(SERIALIZED_NAME_BUTTON_LABEL)
  @javax.annotation.Nullable
  private String buttonLabel;

  public static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  @javax.annotation.Nullable
  private String city;

  public static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @javax.annotation.Nullable
  private String country;

  public static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  @javax.annotation.Nullable
  private String email;

  public static final String SERIALIZED_NAME_FIRST_NAME = "firstName";
  @SerializedName(SERIALIZED_NAME_FIRST_NAME)
  @javax.annotation.Nullable
  private String firstName;

  public static final String SERIALIZED_NAME_LAST_NAME = "lastName";
  @SerializedName(SERIALIZED_NAME_LAST_NAME)
  @javax.annotation.Nullable
  private String lastName;

  public static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @javax.annotation.Nullable
  private String organization;

  public static final String SERIALIZED_NAME_PHONE = "phone";
  @SerializedName(SERIALIZED_NAME_PHONE)
  @javax.annotation.Nullable
  private String phone;

  public static final String SERIALIZED_NAME_PHONE_IS_WHATSAPP = "phoneIsWhatsapp";
  @SerializedName(SERIALIZED_NAME_PHONE_IS_WHATSAPP)
  @javax.annotation.Nullable
  private Boolean phoneIsWhatsapp;

  public static final String SERIALIZED_NAME_PHONE_SMS_ENABLED = "phoneSmsEnabled";
  @SerializedName(SERIALIZED_NAME_PHONE_SMS_ENABLED)
  @javax.annotation.Nullable
  private Boolean phoneSmsEnabled;

  public static final String SERIALIZED_NAME_POSTAL_CODE = "postalCode";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE)
  @javax.annotation.Nullable
  private String postalCode;

  public static final String SERIALIZED_NAME_SAVE_BUTTON_ENABLED = "saveButtonEnabled";
  @SerializedName(SERIALIZED_NAME_SAVE_BUTTON_ENABLED)
  @javax.annotation.Nullable
  private Boolean saveButtonEnabled;

  public static final String SERIALIZED_NAME_SOCIAL_LINKS = "socialLinks";
  @SerializedName(SERIALIZED_NAME_SOCIAL_LINKS)
  @javax.annotation.Nullable
  private List<VCardSocialLink> socialLinks = new ArrayList<>();

  public static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @javax.annotation.Nullable
  private String state;

  public static final String SERIALIZED_NAME_STREET_ADDRESS = "streetAddress";
  @SerializedName(SERIALIZED_NAME_STREET_ADDRESS)
  @javax.annotation.Nullable
  private String streetAddress;

  public static final String SERIALIZED_NAME_TITLE = "title";
  @SerializedName(SERIALIZED_NAME_TITLE)
  @javax.annotation.Nullable
  private String title;

  public static final String SERIALIZED_NAME_WALLET_PASS_ENABLED = "walletPassEnabled";
  @SerializedName(SERIALIZED_NAME_WALLET_PASS_ENABLED)
  @javax.annotation.Nullable
  private Boolean walletPassEnabled;

  public static final String SERIALIZED_NAME_WEBSITE = "website";
  @SerializedName(SERIALIZED_NAME_WEBSITE)
  @javax.annotation.Nullable
  private String website;

  public VCardPayload() {
  }

  public VCardPayload avatarMediaId(@javax.annotation.Nullable String avatarMediaId) {
    this.avatarMediaId = avatarMediaId;
    return this;
  }

  /**
   * A photo of the person, from the workspace&#39;s media library (UUID): shown at the top of the card, in the page theme&#39;s badge style, and saved with the contact as its photo. The same value as the step&#39;s media.badge_media_id, which every page step has: reading the card returns it, and setting it sets the step&#39;s badge. Upload the image first (POST /v1/media/uploads, a PUT of its bytes, then its complete call) or import it from a URL, and pass the media id: the image itself is never sent here. Any READY image of at most 3 MB. An update that sends the card without media sets the badge from this field, so empty or left out removes it; an update with media uses media.
   * @return avatarMediaId
   */
  @javax.annotation.Nullable
  public String getAvatarMediaId() {
    return avatarMediaId;
  }

  public void setAvatarMediaId(@javax.annotation.Nullable String avatarMediaId) {
    this.avatarMediaId = avatarMediaId;
  }


  public VCardPayload buttonLabel(@javax.annotation.Nullable String buttonLabel) {
    this.buttonLabel = buttonLabel;
    return this;
  }

  /**
   * Get buttonLabel
   * @return buttonLabel
   */
  @javax.annotation.Nullable
  public String getButtonLabel() {
    return buttonLabel;
  }

  public void setButtonLabel(@javax.annotation.Nullable String buttonLabel) {
    this.buttonLabel = buttonLabel;
  }


  public VCardPayload city(@javax.annotation.Nullable String city) {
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


  public VCardPayload country(@javax.annotation.Nullable String country) {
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


  public VCardPayload email(@javax.annotation.Nullable String email) {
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


  public VCardPayload firstName(@javax.annotation.Nullable String firstName) {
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


  public VCardPayload lastName(@javax.annotation.Nullable String lastName) {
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


  public VCardPayload organization(@javax.annotation.Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * Get organization
   * @return organization
   */
  @javax.annotation.Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@javax.annotation.Nullable String organization) {
    this.organization = organization;
  }


  public VCardPayload phone(@javax.annotation.Nullable String phone) {
    this.phone = phone;
    return this;
  }

  /**
   * Get phone
   * @return phone
   */
  @javax.annotation.Nullable
  public String getPhone() {
    return phone;
  }

  public void setPhone(@javax.annotation.Nullable String phone) {
    this.phone = phone;
  }


  public VCardPayload phoneIsWhatsapp(@javax.annotation.Nullable Boolean phoneIsWhatsapp) {
    this.phoneIsWhatsapp = phoneIsWhatsapp;
    return this;
  }

  /**
   * Get phoneIsWhatsapp
   * @return phoneIsWhatsapp
   */
  @javax.annotation.Nullable
  public Boolean getPhoneIsWhatsapp() {
    return phoneIsWhatsapp;
  }

  public void setPhoneIsWhatsapp(@javax.annotation.Nullable Boolean phoneIsWhatsapp) {
    this.phoneIsWhatsapp = phoneIsWhatsapp;
  }


  public VCardPayload phoneSmsEnabled(@javax.annotation.Nullable Boolean phoneSmsEnabled) {
    this.phoneSmsEnabled = phoneSmsEnabled;
    return this;
  }

  /**
   * Get phoneSmsEnabled
   * @return phoneSmsEnabled
   */
  @javax.annotation.Nullable
  public Boolean getPhoneSmsEnabled() {
    return phoneSmsEnabled;
  }

  public void setPhoneSmsEnabled(@javax.annotation.Nullable Boolean phoneSmsEnabled) {
    this.phoneSmsEnabled = phoneSmsEnabled;
  }


  public VCardPayload postalCode(@javax.annotation.Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Get postalCode
   * @return postalCode
   */
  @javax.annotation.Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@javax.annotation.Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public VCardPayload saveButtonEnabled(@javax.annotation.Nullable Boolean saveButtonEnabled) {
    this.saveButtonEnabled = saveButtonEnabled;
    return this;
  }

  /**
   * Whether the card shows its save button (\&quot;Add to contacts\&quot;). Defaults to true when unset.
   * @return saveButtonEnabled
   */
  @javax.annotation.Nullable
  public Boolean getSaveButtonEnabled() {
    return saveButtonEnabled;
  }

  public void setSaveButtonEnabled(@javax.annotation.Nullable Boolean saveButtonEnabled) {
    this.saveButtonEnabled = saveButtonEnabled;
  }


  public VCardPayload socialLinks(@javax.annotation.Nullable List<VCardSocialLink> socialLinks) {
    this.socialLinks = socialLinks;
    return this;
  }

  public VCardPayload addSocialLinksItem(VCardSocialLink socialLinksItem) {
    if (this.socialLinks == null) {
      this.socialLinks = new ArrayList<>();
    }
    this.socialLinks.add(socialLinksItem);
    return this;
  }

  /**
   * Get socialLinks
   * @return socialLinks
   */
  @javax.annotation.Nullable
  public List<VCardSocialLink> getSocialLinks() {
    return socialLinks;
  }

  public void setSocialLinks(@javax.annotation.Nullable List<VCardSocialLink> socialLinks) {
    this.socialLinks = socialLinks;
  }


  public VCardPayload state(@javax.annotation.Nullable String state) {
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


  public VCardPayload streetAddress(@javax.annotation.Nullable String streetAddress) {
    this.streetAddress = streetAddress;
    return this;
  }

  /**
   * Get streetAddress
   * @return streetAddress
   */
  @javax.annotation.Nullable
  public String getStreetAddress() {
    return streetAddress;
  }

  public void setStreetAddress(@javax.annotation.Nullable String streetAddress) {
    this.streetAddress = streetAddress;
  }


  public VCardPayload title(@javax.annotation.Nullable String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
   */
  @javax.annotation.Nullable
  public String getTitle() {
    return title;
  }

  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }


  public VCardPayload walletPassEnabled(@javax.annotation.Nullable Boolean walletPassEnabled) {
    this.walletPassEnabled = walletPassEnabled;
    return this;
  }

  /**
   * Whether the card offers \&quot;Add to Apple Wallet\&quot; and \&quot;Add to Google Wallet\&quot; buttons, which save the card as a wallet pass holding a QR code of the link. Off by default. Each button only shows once that wallet is available on Linkbreakers (see GetWalletPassSupport).
   * @return walletPassEnabled
   */
  @javax.annotation.Nullable
  public Boolean getWalletPassEnabled() {
    return walletPassEnabled;
  }

  public void setWalletPassEnabled(@javax.annotation.Nullable Boolean walletPassEnabled) {
    this.walletPassEnabled = walletPassEnabled;
  }


  public VCardPayload website(@javax.annotation.Nullable String website) {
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
   * @return the VCardPayload instance itself
   */
  public VCardPayload putAdditionalProperty(String key, Object value) {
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
    VCardPayload vcardPayload = (VCardPayload) o;
    return Objects.equals(this.avatarMediaId, vcardPayload.avatarMediaId) &&
        Objects.equals(this.buttonLabel, vcardPayload.buttonLabel) &&
        Objects.equals(this.city, vcardPayload.city) &&
        Objects.equals(this.country, vcardPayload.country) &&
        Objects.equals(this.email, vcardPayload.email) &&
        Objects.equals(this.firstName, vcardPayload.firstName) &&
        Objects.equals(this.lastName, vcardPayload.lastName) &&
        Objects.equals(this.organization, vcardPayload.organization) &&
        Objects.equals(this.phone, vcardPayload.phone) &&
        Objects.equals(this.phoneIsWhatsapp, vcardPayload.phoneIsWhatsapp) &&
        Objects.equals(this.phoneSmsEnabled, vcardPayload.phoneSmsEnabled) &&
        Objects.equals(this.postalCode, vcardPayload.postalCode) &&
        Objects.equals(this.saveButtonEnabled, vcardPayload.saveButtonEnabled) &&
        Objects.equals(this.socialLinks, vcardPayload.socialLinks) &&
        Objects.equals(this.state, vcardPayload.state) &&
        Objects.equals(this.streetAddress, vcardPayload.streetAddress) &&
        Objects.equals(this.title, vcardPayload.title) &&
        Objects.equals(this.walletPassEnabled, vcardPayload.walletPassEnabled) &&
        Objects.equals(this.website, vcardPayload.website)&&
        Objects.equals(this.additionalProperties, vcardPayload.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(avatarMediaId, buttonLabel, city, country, email, firstName, lastName, organization, phone, phoneIsWhatsapp, phoneSmsEnabled, postalCode, saveButtonEnabled, socialLinks, state, streetAddress, title, walletPassEnabled, website, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VCardPayload {\n");
    sb.append("    avatarMediaId: ").append(toIndentedString(avatarMediaId)).append("\n");
    sb.append("    buttonLabel: ").append(toIndentedString(buttonLabel)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
    sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
    sb.append("    phoneIsWhatsapp: ").append(toIndentedString(phoneIsWhatsapp)).append("\n");
    sb.append("    phoneSmsEnabled: ").append(toIndentedString(phoneSmsEnabled)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    saveButtonEnabled: ").append(toIndentedString(saveButtonEnabled)).append("\n");
    sb.append("    socialLinks: ").append(toIndentedString(socialLinks)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    streetAddress: ").append(toIndentedString(streetAddress)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    walletPassEnabled: ").append(toIndentedString(walletPassEnabled)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("avatarMediaId", "buttonLabel", "city", "country", "email", "firstName", "lastName", "organization", "phone", "phoneIsWhatsapp", "phoneSmsEnabled", "postalCode", "saveButtonEnabled", "socialLinks", "state", "streetAddress", "title", "walletPassEnabled", "website"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to VCardPayload
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!VCardPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in VCardPayload is not found in the empty JSON string", VCardPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("avatarMediaId") != null && !jsonObj.get("avatarMediaId").isJsonNull()) && !jsonObj.get("avatarMediaId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `avatarMediaId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("avatarMediaId").toString()));
      }
      if ((jsonObj.get("buttonLabel") != null && !jsonObj.get("buttonLabel").isJsonNull()) && !jsonObj.get("buttonLabel").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `buttonLabel` to be a primitive type in the JSON string but got `%s`", jsonObj.get("buttonLabel").toString()));
      }
      if ((jsonObj.get("city") != null && !jsonObj.get("city").isJsonNull()) && !jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("email") != null && !jsonObj.get("email").isJsonNull()) && !jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      if ((jsonObj.get("firstName") != null && !jsonObj.get("firstName").isJsonNull()) && !jsonObj.get("firstName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `firstName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("firstName").toString()));
      }
      if ((jsonObj.get("lastName") != null && !jsonObj.get("lastName").isJsonNull()) && !jsonObj.get("lastName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastName").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("phone") != null && !jsonObj.get("phone").isJsonNull()) && !jsonObj.get("phone").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `phone` to be a primitive type in the JSON string but got `%s`", jsonObj.get("phone").toString()));
      }
      if ((jsonObj.get("postalCode") != null && !jsonObj.get("postalCode").isJsonNull()) && !jsonObj.get("postalCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCode").toString()));
      }
      if (jsonObj.get("socialLinks") != null && !jsonObj.get("socialLinks").isJsonNull()) {
        JsonArray jsonArraysocialLinks = jsonObj.getAsJsonArray("socialLinks");
        if (jsonArraysocialLinks != null) {
          // ensure the json data is an array
          if (!jsonObj.get("socialLinks").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `socialLinks` to be an array in the JSON string but got `%s`", jsonObj.get("socialLinks").toString()));
          }

          // validate the optional field `socialLinks` (array)
          for (int i = 0; i < jsonArraysocialLinks.size(); i++) {
            VCardSocialLink.validateJsonElement(jsonArraysocialLinks.get(i));
          };
        }
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("streetAddress") != null && !jsonObj.get("streetAddress").isJsonNull()) && !jsonObj.get("streetAddress").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `streetAddress` to be a primitive type in the JSON string but got `%s`", jsonObj.get("streetAddress").toString()));
      }
      if ((jsonObj.get("title") != null && !jsonObj.get("title").isJsonNull()) && !jsonObj.get("title").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `title` to be a primitive type in the JSON string but got `%s`", jsonObj.get("title").toString()));
      }
      if ((jsonObj.get("website") != null && !jsonObj.get("website").isJsonNull()) && !jsonObj.get("website").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `website` to be a primitive type in the JSON string but got `%s`", jsonObj.get("website").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!VCardPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'VCardPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<VCardPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(VCardPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<VCardPayload>() {
           @Override
           public void write(JsonWriter out, VCardPayload value) throws IOException {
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
           public VCardPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             VCardPayload instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of VCardPayload given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of VCardPayload
   * @throws IOException if the JSON string is invalid with respect to VCardPayload
   */
  public static VCardPayload fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, VCardPayload.class);
  }

  /**
   * Convert an instance of VCardPayload to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

