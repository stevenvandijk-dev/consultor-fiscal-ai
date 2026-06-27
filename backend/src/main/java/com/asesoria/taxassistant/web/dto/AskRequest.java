package com.asesoria.taxassistant.web.dto;

/** Incoming question from the Angular frontend. language: "nl" | "es" | "en". */
public record AskRequest(String question, String language) {}
