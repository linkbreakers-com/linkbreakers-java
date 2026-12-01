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
import com.linkbreakers.model.BackgroundOptions;
import com.linkbreakers.model.CornersDotOptions;
import com.linkbreakers.model.CornersSquareOptions;
import com.linkbreakers.model.DotsOptions;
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
 * How a QR code looks: colors, shapes, export options and center image.  A design is attached to one record at a time: a link, or a QR code template that makes it reusable.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class QrcodeDesign {
  public static final String SERIALIZED_NAME_BACKGROUND_OPTIONS = "backgroundOptions";
  @SerializedName(SERIALIZED_NAME_BACKGROUND_OPTIONS)
  @javax.annotation.Nullable
  private BackgroundOptions backgroundOptions;

  public static final String SERIALIZED_NAME_CENTRAL_IMAGE_MARGIN = "centralImageMargin";
  @SerializedName(SERIALIZED_NAME_CENTRAL_IMAGE_MARGIN)
  @javax.annotation.Nullable
  private Integer centralImageMargin;

  public static final String SERIALIZED_NAME_CENTRAL_IMAGE_MEDIA_ID = "centralImageMediaId";
  @SerializedName(SERIALIZED_NAME_CENTRAL_IMAGE_MEDIA_ID)
  @javax.annotation.Nullable
  private String centralImageMediaId;

  public static final String SERIALIZED_NAME_CENTRAL_IMAGE_SIGNED_URL = "centralImageSignedUrl";
  @SerializedName(SERIALIZED_NAME_CENTRAL_IMAGE_SIGNED_URL)
  @javax.annotation.Nullable
  private String centralImageSignedUrl;

  public static final String SERIALIZED_NAME_CENTRAL_IMAGE_SIZE = "centralImageSize";
  @SerializedName(SERIALIZED_NAME_CENTRAL_IMAGE_SIZE)
  @javax.annotation.Nullable
  private Double centralImageSize;

  public static final String SERIALIZED_NAME_CORNERS_DOT_OPTIONS = "cornersDotOptions";
  @SerializedName(SERIALIZED_NAME_CORNERS_DOT_OPTIONS)
  @javax.annotation.Nullable
  private CornersDotOptions cornersDotOptions;

  public static final String SERIALIZED_NAME_CORNERS_SQUARE_OPTIONS = "cornersSquareOptions";
  @SerializedName(SERIALIZED_NAME_CORNERS_SQUARE_OPTIONS)
  @javax.annotation.Nullable
  private CornersSquareOptions cornersSquareOptions;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_DOTS_OPTIONS = "dotsOptions";
  @SerializedName(SERIALIZED_NAME_DOTS_OPTIONS)
  @javax.annotation.Nullable
  private DotsOptions dotsOptions;

  public static final String SERIALIZED_NAME_ERROR_CORRECTION_LEVEL = "errorCorrectionLevel";
  @SerializedName(SERIALIZED_NAME_ERROR_CORRECTION_LEVEL)
  @javax.annotation.Nullable
  private String errorCorrectionLevel;

  public static final String SERIALIZED_NAME_HAS_CENTRAL_IMAGE = "hasCentralImage";
  @SerializedName(SERIALIZED_NAME_HAS_CENTRAL_IMAGE)
  @javax.annotation.Nullable
  private Boolean hasCentralImage;

  public static final String SERIALIZED_NAME_HEIGHT = "height";
  @SerializedName(SERIALIZED_NAME_HEIGHT)
  @javax.annotation.Nullable
  private Integer height;

  public static final String SERIALIZED_NAME_HIDE_BACKGROUND_DOTS = "hideBackgroundDots";
  @SerializedName(SERIALIZED_NAME_HIDE_BACKGROUND_DOTS)
  @javax.annotation.Nullable
  private Boolean hideBackgroundDots;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  /**
   * - OUTPUT_FILE_FORMAT_UNSPECIFIED: Output format not specified (defaults to PNG server-side)  - OUTPUT_FILE_FORMAT_SVG: Scalable Vector Graphics format for infinite resolution  - OUTPUT_FILE_FORMAT_PNG: Portable Network Graphics format with transparency support  - OUTPUT_FILE_FORMAT_JPEG: Joint Photographic Experts Group format for compressed images  - OUTPUT_FILE_FORMAT_WEBP: WebP format for modern web-optimized compression
   */
  @JsonAdapter(OutputFileFormatEnum.Adapter.class)
  public enum OutputFileFormatEnum {
    OUTPUT_FILE_FORMAT_UNSPECIFIED("OUTPUT_FILE_FORMAT_UNSPECIFIED"),
    
    OUTPUT_FILE_FORMAT_SVG("OUTPUT_FILE_FORMAT_SVG"),
    
    OUTPUT_FILE_FORMAT_PNG("OUTPUT_FILE_FORMAT_PNG"),
    
    OUTPUT_FILE_FORMAT_JPEG("OUTPUT_FILE_FORMAT_JPEG"),
    
    OUTPUT_FILE_FORMAT_WEBP("OUTPUT_FILE_FORMAT_WEBP"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    OutputFileFormatEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static OutputFileFormatEnum fromValue(String value) {
      for (OutputFileFormatEnum b : OutputFileFormatEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<OutputFileFormatEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final OutputFileFormatEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public OutputFileFormatEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return OutputFileFormatEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      OutputFileFormatEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_OUTPUT_FILE_FORMAT = "outputFileFormat";
  @SerializedName(SERIALIZED_NAME_OUTPUT_FILE_FORMAT)
  @javax.annotation.Nullable
  private OutputFileFormatEnum outputFileFormat;

  /**
   * - SHAPE_UNSPECIFIED: Shape not specified (defaults to square modules)  - SHAPE_SQUARE: Traditional square modules for QR code data points  - SHAPE_CIRCLE: Circular modules for a rounded visual appearance
   */
  @JsonAdapter(ShapeEnum.Adapter.class)
  public enum ShapeEnum {
    SHAPE_UNSPECIFIED("SHAPE_UNSPECIFIED"),
    
    SHAPE_SQUARE("SHAPE_SQUARE"),
    
    SHAPE_CIRCLE("SHAPE_CIRCLE"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    ShapeEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static ShapeEnum fromValue(String value) {
      for (ShapeEnum b : ShapeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<ShapeEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final ShapeEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public ShapeEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return ShapeEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      ShapeEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_SHAPE = "shape";
  @SerializedName(SERIALIZED_NAME_SHAPE)
  @javax.annotation.Nullable
  private ShapeEnum shape;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_WIDTH = "width";
  @SerializedName(SERIALIZED_NAME_WIDTH)
  @javax.annotation.Nullable
  private Integer width;

  public QrcodeDesign() {
  }

  public QrcodeDesign(
     String centralImageMediaId, 
     String centralImageSignedUrl, 
     OffsetDateTime createdAt, 
     Boolean hasCentralImage, 
     OffsetDateTime updatedAt
  ) {
    this();
    this.centralImageMediaId = centralImageMediaId;
    this.centralImageSignedUrl = centralImageSignedUrl;
    this.createdAt = createdAt;
    this.hasCentralImage = hasCentralImage;
    this.updatedAt = updatedAt;
  }

  public QrcodeDesign backgroundOptions(@javax.annotation.Nullable BackgroundOptions backgroundOptions) {
    this.backgroundOptions = backgroundOptions;
    return this;
  }

  /**
   * Get backgroundOptions
   * @return backgroundOptions
   */
  @javax.annotation.Nullable
  public BackgroundOptions getBackgroundOptions() {
    return backgroundOptions;
  }

  public void setBackgroundOptions(@javax.annotation.Nullable BackgroundOptions backgroundOptions) {
    this.backgroundOptions = backgroundOptions;
  }


  public QrcodeDesign centralImageMargin(@javax.annotation.Nullable Integer centralImageMargin) {
    this.centralImageMargin = centralImageMargin;
    return this;
  }

  /**
   * Get centralImageMargin
   * @return centralImageMargin
   */
  @javax.annotation.Nullable
  public Integer getCentralImageMargin() {
    return centralImageMargin;
  }

  public void setCentralImageMargin(@javax.annotation.Nullable Integer centralImageMargin) {
    this.centralImageMargin = centralImageMargin;
  }


  /**
   * The media library item the central image (the QR code logo) was picked from (UUID). Empty when the logo came from a template or a public upload, or there is none. The design keeps its own copy of the image, so the logo survives the media being deleted; this id may then name media that no longer exists.
   * @return centralImageMediaId
   */
  @javax.annotation.Nullable
  public String getCentralImageMediaId() {
    return centralImageMediaId;
  }



  /**
   * Get centralImageSignedUrl
   * @return centralImageSignedUrl
   */
  @javax.annotation.Nullable
  public String getCentralImageSignedUrl() {
    return centralImageSignedUrl;
  }



  public QrcodeDesign centralImageSize(@javax.annotation.Nullable Double centralImageSize) {
    this.centralImageSize = centralImageSize;
    return this;
  }

  /**
   * Get centralImageSize
   * @return centralImageSize
   */
  @javax.annotation.Nullable
  public Double getCentralImageSize() {
    return centralImageSize;
  }

  public void setCentralImageSize(@javax.annotation.Nullable Double centralImageSize) {
    this.centralImageSize = centralImageSize;
  }


  public QrcodeDesign cornersDotOptions(@javax.annotation.Nullable CornersDotOptions cornersDotOptions) {
    this.cornersDotOptions = cornersDotOptions;
    return this;
  }

  /**
   * Get cornersDotOptions
   * @return cornersDotOptions
   */
  @javax.annotation.Nullable
  public CornersDotOptions getCornersDotOptions() {
    return cornersDotOptions;
  }

  public void setCornersDotOptions(@javax.annotation.Nullable CornersDotOptions cornersDotOptions) {
    this.cornersDotOptions = cornersDotOptions;
  }


  public QrcodeDesign cornersSquareOptions(@javax.annotation.Nullable CornersSquareOptions cornersSquareOptions) {
    this.cornersSquareOptions = cornersSquareOptions;
    return this;
  }

  /**
   * Get cornersSquareOptions
   * @return cornersSquareOptions
   */
  @javax.annotation.Nullable
  public CornersSquareOptions getCornersSquareOptions() {
    return cornersSquareOptions;
  }

  public void setCornersSquareOptions(@javax.annotation.Nullable CornersSquareOptions cornersSquareOptions) {
    this.cornersSquareOptions = cornersSquareOptions;
  }


  /**
   * Get createdAt
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }



  public QrcodeDesign dotsOptions(@javax.annotation.Nullable DotsOptions dotsOptions) {
    this.dotsOptions = dotsOptions;
    return this;
  }

  /**
   * Get dotsOptions
   * @return dotsOptions
   */
  @javax.annotation.Nullable
  public DotsOptions getDotsOptions() {
    return dotsOptions;
  }

  public void setDotsOptions(@javax.annotation.Nullable DotsOptions dotsOptions) {
    this.dotsOptions = dotsOptions;
  }


  public QrcodeDesign errorCorrectionLevel(@javax.annotation.Nullable String errorCorrectionLevel) {
    this.errorCorrectionLevel = errorCorrectionLevel;
    return this;
  }

  /**
   * Get errorCorrectionLevel
   * @return errorCorrectionLevel
   */
  @javax.annotation.Nullable
  public String getErrorCorrectionLevel() {
    return errorCorrectionLevel;
  }

  public void setErrorCorrectionLevel(@javax.annotation.Nullable String errorCorrectionLevel) {
    this.errorCorrectionLevel = errorCorrectionLevel;
  }


  /**
   * Whether the design has a central image (a logo) right now, however it got there: applied from a template, uploaded, or picked from the media library. An update that leaves the central image fields out keeps it.
   * @return hasCentralImage
   */
  @javax.annotation.Nullable
  public Boolean getHasCentralImage() {
    return hasCentralImage;
  }



  public QrcodeDesign height(@javax.annotation.Nullable Integer height) {
    this.height = height;
    return this;
  }

  /**
   * Get height
   * @return height
   */
  @javax.annotation.Nullable
  public Integer getHeight() {
    return height;
  }

  public void setHeight(@javax.annotation.Nullable Integer height) {
    this.height = height;
  }


  public QrcodeDesign hideBackgroundDots(@javax.annotation.Nullable Boolean hideBackgroundDots) {
    this.hideBackgroundDots = hideBackgroundDots;
    return this;
  }

  /**
   * Get hideBackgroundDots
   * @return hideBackgroundDots
   */
  @javax.annotation.Nullable
  public Boolean getHideBackgroundDots() {
    return hideBackgroundDots;
  }

  public void setHideBackgroundDots(@javax.annotation.Nullable Boolean hideBackgroundDots) {
    this.hideBackgroundDots = hideBackgroundDots;
  }


  public QrcodeDesign id(@javax.annotation.Nullable String id) {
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


  public QrcodeDesign outputFileFormat(@javax.annotation.Nullable OutputFileFormatEnum outputFileFormat) {
    this.outputFileFormat = outputFileFormat;
    return this;
  }

  /**
   * - OUTPUT_FILE_FORMAT_UNSPECIFIED: Output format not specified (defaults to PNG server-side)  - OUTPUT_FILE_FORMAT_SVG: Scalable Vector Graphics format for infinite resolution  - OUTPUT_FILE_FORMAT_PNG: Portable Network Graphics format with transparency support  - OUTPUT_FILE_FORMAT_JPEG: Joint Photographic Experts Group format for compressed images  - OUTPUT_FILE_FORMAT_WEBP: WebP format for modern web-optimized compression
   * @return outputFileFormat
   */
  @javax.annotation.Nullable
  public OutputFileFormatEnum getOutputFileFormat() {
    return outputFileFormat;
  }

  public void setOutputFileFormat(@javax.annotation.Nullable OutputFileFormatEnum outputFileFormat) {
    this.outputFileFormat = outputFileFormat;
  }


  public QrcodeDesign shape(@javax.annotation.Nullable ShapeEnum shape) {
    this.shape = shape;
    return this;
  }

  /**
   * - SHAPE_UNSPECIFIED: Shape not specified (defaults to square modules)  - SHAPE_SQUARE: Traditional square modules for QR code data points  - SHAPE_CIRCLE: Circular modules for a rounded visual appearance
   * @return shape
   */
  @javax.annotation.Nullable
  public ShapeEnum getShape() {
    return shape;
  }

  public void setShape(@javax.annotation.Nullable ShapeEnum shape) {
    this.shape = shape;
  }


  /**
   * Get updatedAt
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }



  public QrcodeDesign width(@javax.annotation.Nullable Integer width) {
    this.width = width;
    return this;
  }

  /**
   * Get width
   * @return width
   */
  @javax.annotation.Nullable
  public Integer getWidth() {
    return width;
  }

  public void setWidth(@javax.annotation.Nullable Integer width) {
    this.width = width;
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
   * @return the QrcodeDesign instance itself
   */
  public QrcodeDesign putAdditionalProperty(String key, Object value) {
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
    QrcodeDesign qrcodeDesign = (QrcodeDesign) o;
    return Objects.equals(this.backgroundOptions, qrcodeDesign.backgroundOptions) &&
        Objects.equals(this.centralImageMargin, qrcodeDesign.centralImageMargin) &&
        Objects.equals(this.centralImageMediaId, qrcodeDesign.centralImageMediaId) &&
        Objects.equals(this.centralImageSignedUrl, qrcodeDesign.centralImageSignedUrl) &&
        Objects.equals(this.centralImageSize, qrcodeDesign.centralImageSize) &&
        Objects.equals(this.cornersDotOptions, qrcodeDesign.cornersDotOptions) &&
        Objects.equals(this.cornersSquareOptions, qrcodeDesign.cornersSquareOptions) &&
        Objects.equals(this.createdAt, qrcodeDesign.createdAt) &&
        Objects.equals(this.dotsOptions, qrcodeDesign.dotsOptions) &&
        Objects.equals(this.errorCorrectionLevel, qrcodeDesign.errorCorrectionLevel) &&
        Objects.equals(this.hasCentralImage, qrcodeDesign.hasCentralImage) &&
        Objects.equals(this.height, qrcodeDesign.height) &&
        Objects.equals(this.hideBackgroundDots, qrcodeDesign.hideBackgroundDots) &&
        Objects.equals(this.id, qrcodeDesign.id) &&
        Objects.equals(this.outputFileFormat, qrcodeDesign.outputFileFormat) &&
        Objects.equals(this.shape, qrcodeDesign.shape) &&
        Objects.equals(this.updatedAt, qrcodeDesign.updatedAt) &&
        Objects.equals(this.width, qrcodeDesign.width)&&
        Objects.equals(this.additionalProperties, qrcodeDesign.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(backgroundOptions, centralImageMargin, centralImageMediaId, centralImageSignedUrl, centralImageSize, cornersDotOptions, cornersSquareOptions, createdAt, dotsOptions, errorCorrectionLevel, hasCentralImage, height, hideBackgroundDots, id, outputFileFormat, shape, updatedAt, width, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class QrcodeDesign {\n");
    sb.append("    backgroundOptions: ").append(toIndentedString(backgroundOptions)).append("\n");
    sb.append("    centralImageMargin: ").append(toIndentedString(centralImageMargin)).append("\n");
    sb.append("    centralImageMediaId: ").append(toIndentedString(centralImageMediaId)).append("\n");
    sb.append("    centralImageSignedUrl: ").append(toIndentedString(centralImageSignedUrl)).append("\n");
    sb.append("    centralImageSize: ").append(toIndentedString(centralImageSize)).append("\n");
    sb.append("    cornersDotOptions: ").append(toIndentedString(cornersDotOptions)).append("\n");
    sb.append("    cornersSquareOptions: ").append(toIndentedString(cornersSquareOptions)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    dotsOptions: ").append(toIndentedString(dotsOptions)).append("\n");
    sb.append("    errorCorrectionLevel: ").append(toIndentedString(errorCorrectionLevel)).append("\n");
    sb.append("    hasCentralImage: ").append(toIndentedString(hasCentralImage)).append("\n");
    sb.append("    height: ").append(toIndentedString(height)).append("\n");
    sb.append("    hideBackgroundDots: ").append(toIndentedString(hideBackgroundDots)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    outputFileFormat: ").append(toIndentedString(outputFileFormat)).append("\n");
    sb.append("    shape: ").append(toIndentedString(shape)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    width: ").append(toIndentedString(width)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("backgroundOptions", "centralImageMargin", "centralImageMediaId", "centralImageSignedUrl", "centralImageSize", "cornersDotOptions", "cornersSquareOptions", "createdAt", "dotsOptions", "errorCorrectionLevel", "hasCentralImage", "height", "hideBackgroundDots", "id", "outputFileFormat", "shape", "updatedAt", "width"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to QrcodeDesign
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!QrcodeDesign.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in QrcodeDesign is not found in the empty JSON string", QrcodeDesign.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `backgroundOptions`
      if (jsonObj.get("backgroundOptions") != null && !jsonObj.get("backgroundOptions").isJsonNull()) {
        BackgroundOptions.validateJsonElement(jsonObj.get("backgroundOptions"));
      }
      if ((jsonObj.get("centralImageMediaId") != null && !jsonObj.get("centralImageMediaId").isJsonNull()) && !jsonObj.get("centralImageMediaId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `centralImageMediaId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("centralImageMediaId").toString()));
      }
      if ((jsonObj.get("centralImageSignedUrl") != null && !jsonObj.get("centralImageSignedUrl").isJsonNull()) && !jsonObj.get("centralImageSignedUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `centralImageSignedUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("centralImageSignedUrl").toString()));
      }
      // validate the optional field `cornersDotOptions`
      if (jsonObj.get("cornersDotOptions") != null && !jsonObj.get("cornersDotOptions").isJsonNull()) {
        CornersDotOptions.validateJsonElement(jsonObj.get("cornersDotOptions"));
      }
      // validate the optional field `cornersSquareOptions`
      if (jsonObj.get("cornersSquareOptions") != null && !jsonObj.get("cornersSquareOptions").isJsonNull()) {
        CornersSquareOptions.validateJsonElement(jsonObj.get("cornersSquareOptions"));
      }
      // validate the optional field `dotsOptions`
      if (jsonObj.get("dotsOptions") != null && !jsonObj.get("dotsOptions").isJsonNull()) {
        DotsOptions.validateJsonElement(jsonObj.get("dotsOptions"));
      }
      if ((jsonObj.get("errorCorrectionLevel") != null && !jsonObj.get("errorCorrectionLevel").isJsonNull()) && !jsonObj.get("errorCorrectionLevel").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `errorCorrectionLevel` to be a primitive type in the JSON string but got `%s`", jsonObj.get("errorCorrectionLevel").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("outputFileFormat") != null && !jsonObj.get("outputFileFormat").isJsonNull()) && !jsonObj.get("outputFileFormat").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `outputFileFormat` to be a primitive type in the JSON string but got `%s`", jsonObj.get("outputFileFormat").toString()));
      }
      // validate the optional field `outputFileFormat`
      if (jsonObj.get("outputFileFormat") != null && !jsonObj.get("outputFileFormat").isJsonNull()) {
        OutputFileFormatEnum.validateJsonElement(jsonObj.get("outputFileFormat"));
      }
      if ((jsonObj.get("shape") != null && !jsonObj.get("shape").isJsonNull()) && !jsonObj.get("shape").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `shape` to be a primitive type in the JSON string but got `%s`", jsonObj.get("shape").toString()));
      }
      // validate the optional field `shape`
      if (jsonObj.get("shape") != null && !jsonObj.get("shape").isJsonNull()) {
        ShapeEnum.validateJsonElement(jsonObj.get("shape"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!QrcodeDesign.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'QrcodeDesign' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<QrcodeDesign> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(QrcodeDesign.class));

       return (TypeAdapter<T>) new TypeAdapter<QrcodeDesign>() {
           @Override
           public void write(JsonWriter out, QrcodeDesign value) throws IOException {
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
           public QrcodeDesign read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             QrcodeDesign instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of QrcodeDesign given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of QrcodeDesign
   * @throws IOException if the JSON string is invalid with respect to QrcodeDesign
   */
  public static QrcodeDesign fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, QrcodeDesign.class);
  }

  /**
   * Convert an instance of QrcodeDesign to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

