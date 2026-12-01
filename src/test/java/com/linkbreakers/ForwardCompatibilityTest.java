package com.linkbreakers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.linkbreakers.model.CreateLinkResponse;
import com.linkbreakers.model.ListLinksResponse;
import com.linkbreakers.model.SocketErrorCode;
import com.linkbreakers.model.WorkflowStep;
import org.junit.jupiter.api.Test;

// The API only changes additively within /v1: new response fields and new enum
// values. A released SDK has to read responses carrying either.
class ForwardCompatibilityTest {

  @Test
  void readsAWorkflowStepWithAFieldAddedLater() {
    WorkflowStep step = JSON.deserialize(
        "{\"id\":\"step-1\",\"eventAction\":\"EVENT_ACTION_CLIENT_REDIRECT\",\"addedLater\":{\"a\":1},\"alsoNew\":null}",
        WorkflowStep.class);

    assertEquals("step-1", step.getId());
    assertEquals(WorkflowStep.EventActionEnum.EVENT_ACTION_CLIENT_REDIRECT, step.getEventAction());
  }

  @Test
  void readsACreateLinkResponseWhoseNestedModelsCarryFieldsAddedLater() {
    CreateLinkResponse response = JSON.deserialize(
        "{\"link\":{\"id\":\"link-1\",\"shortlink\":\"https://lbr.ai/x\",\"addedLater\":true},"
            + "\"workflowSteps\":[{\"id\":\"step-1\",\"addedLater\":null}],"
            + "\"addedLater\":\"x\"}",
        CreateLinkResponse.class);

    assertEquals("link-1", response.getLink().getId());
    assertEquals("step-1", response.getWorkflowSteps().get(0).getId());
  }

  @Test
  void readsAListLinksResponseWithFieldsAddedLater() {
    ListLinksResponse response = JSON.deserialize(
        "{\"links\":[{\"id\":\"link-1\",\"addedLater\":[1,2]}],\"nextPageToken\":\"next\",\"addedLater\":1}",
        ListLinksResponse.class);

    assertEquals(1, response.getLinks().size());
    assertEquals("link-1", response.getLinks().get(0).getId());
    assertEquals("next", response.getNextPageToken());
  }

  @Test
  void readsAnInlineEnumValueAddedLater() {
    WorkflowStep step = JSON.deserialize(
        "{\"id\":\"step-1\",\"eventAction\":\"EVENT_ACTION_ADDED_LATER\",\"nodeType\":\"NODE_TYPE_ADDED_LATER\"}",
        WorkflowStep.class);

    assertEquals("step-1", step.getId());
    assertEquals(WorkflowStep.EventActionEnum.UNKNOWN_DEFAULT_OPEN_API, step.getEventAction());
    assertEquals(WorkflowStep.NodeTypeEnum.UNKNOWN_DEFAULT_OPEN_API, step.getNodeType());
  }

  @Test
  void readsAStandaloneEnumValueAddedLater() {
    SocketErrorCode code = JSON.deserialize("\"SOCKET_ERROR_CODE_ADDED_LATER\"", SocketErrorCode.class);

    assertEquals(SocketErrorCode.UNKNOWN_DEFAULT_OPEN_API, code);
  }

  @Test
  void stillReadsKnownEnumValues() {
    WorkflowStep step = JSON.deserialize("{\"nodeType\":\"NODE_TYPE_ATOMIC\"}", WorkflowStep.class);

    assertEquals(WorkflowStep.NodeTypeEnum.NODE_TYPE_ATOMIC, step.getNodeType());
  }
}
