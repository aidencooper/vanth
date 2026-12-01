package net.aidencooper.vanth.media.library.parser;

import java.util.Map;
import java.util.Optional;

public record ParsedMedia(
    Optional<String> title,
    Optional<String> year,
    Map<Provider, String> providers
) {}
