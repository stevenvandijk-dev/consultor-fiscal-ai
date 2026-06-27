package com.asesoria.taxassistant.web.dto;

/** Reply to the frontend. Exactly one of answer/error is set. */
public record AskResponse(String answer, String error) {}
