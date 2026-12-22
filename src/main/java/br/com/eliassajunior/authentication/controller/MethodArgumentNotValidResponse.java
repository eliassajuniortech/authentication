package br.com.eliassajunior.authentication.controller;

import java.util.Map;

public record MethodArgumentNotValidResponse(Map<String, String> errors) { }
