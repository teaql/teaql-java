package io.teaql.core.sqlite;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/** Explicit, lossless SQLite UTC/millisecond local-time binding; not a host-zone default. */
final class UtcCommittedLocalDateTime {
    private static final DateTimeFormatter STORAGE = DateTimeFormatter
            .ofPattern("uuuu-MM-dd HH:mm:ss.SSS").withResolverStyle(ResolverStyle.STRICT);

    private UtcCommittedLocalDateTime() { }

    private static void requireUtc(Object configured) {
        if (!(configured instanceof ZoneId zone) || !zone.normalized().equals(ZoneOffset.UTC)) {
            throw invalid("zone-free LocalDateTime has no committed instant mapping");
        }
    }

    static String encodeStorage(Object configured, Object value) {
        requireUtc(configured);
        if (!(value instanceof String text)) throw invalid("UTC local-time storage is not text");
        try {
            LocalDateTime local = LocalDateTime.parse(text, STORAGE);
            if (local.getYear() < 1 || local.getYear() > 9999 || !STORAGE.format(local).equals(text)) {
                throw invalid("UTC local-time storage is not canonical");
            }
            return Long.toString(local.toInstant(ZoneOffset.UTC).toEpochMilli());
        } catch (java.time.DateTimeException | ArithmeticException failure) {
            throw invalid("UTC local-time storage is not representable");
        }
    }

    static String decodeStorage(Object configured, JsonNode value) {
        requireUtc(configured);
        if (!value.isTextual() || !value.textValue().matches("-?(0|[1-9][0-9]*)")
                || "-0".equals(value.textValue())) {
            throw invalid("UTC local-time timestamp has wrong type");
        }
        try {
            LocalDateTime local = LocalDateTime.ofInstant(
                    Instant.ofEpochMilli(Long.parseLong(value.textValue())), ZoneOffset.UTC);
            if (local.getYear() < 1 || local.getYear() > 9999) {
                throw invalid("UTC local-time timestamp is not representable");
            }
            return STORAGE.format(local);
        } catch (java.time.DateTimeException | ArithmeticException | NumberFormatException failure) {
            throw invalid("UTC local-time timestamp is not representable");
        }
    }

    private static SqliteCommittedEventStore.CommittedEventException invalid(String message) {
        return new SqliteCommittedEventStore.CommittedEventException(
                "INVALID_ENVELOPE", "invalid committed-event envelope: " + message);
    }
}
