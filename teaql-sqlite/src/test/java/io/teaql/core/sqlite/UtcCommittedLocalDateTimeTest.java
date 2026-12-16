package io.teaql.core.sqlite;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class UtcCommittedLocalDateTimeTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    @Test public void explicitUtcPreservesPhysicalMillisBeforeAndAfterEpoch() {
        for (String input : List.of("0001-01-01 00:00:00.000", "1969-12-31 23:59:59.999",
                "1970-01-01 00:00:00.000", "2026-12-10 07:31:04.123", "9999-12-31 23:59:59.999")) {
            // Keep every original instant/boundary assertion, using the actual
            // public JDBC writer's spelling instead of an invented fixed scale.
            String storage = io.teaql.core.utils.LocalDateTimeUtil.formatSql(
                    java.time.LocalDateTime.parse(input.replace(' ', 'T')));
            String wire = UtcCommittedLocalDateTime.encodeStorage(ZoneOffset.UTC, storage);
            assertEquals(storage, UtcCommittedLocalDateTime.decodeStorage(
                    ZoneId.of("UTC"), JSON.getNodeFactory().textNode(wire)));
        }
        assertEquals("-1", UtcCommittedLocalDateTime.encodeStorage(
                ZoneId.of("Etc/UTC"), "1969-12-31 23:59:59.999"));
    }

    @Test public void missingOrRegionalZoneNeverFallsBackToHost() {
        for (Object zone : new Object[] {null, "UTC", ZoneId.of("Asia/Shanghai"),
                ZoneId.of("America/New_York"), ZoneOffset.ofHours(1)}) {
            var error = assertThrows(SqliteCommittedEventStore.CommittedEventException.class,
                    () -> UtcCommittedLocalDateTime.encodeStorage(zone, "2026-12-10 07:31:04.123"));
            assertEquals("INVALID_ENVELOPE", error.code());
            assertThrows(SqliteCommittedEventStore.CommittedEventException.class,
                    () -> UtcCommittedLocalDateTime.decodeStorage(zone, JSON.getNodeFactory().textNode("0")));
        }
    }

    @Test public void timestampControlsStayCanonicalAndBounded() throws Exception {
        for (String wire : List.of("0.0", "+0", "-0", "00", " 0", "9223372036854775808",
                "-9223372036854775809", "253402300800000", "-62135596800001")) {
            assertThrows(SqliteCommittedEventStore.CommittedEventException.class,
                    () -> UtcCommittedLocalDateTime.decodeStorage(ZoneOffset.UTC,
                            JSON.getNodeFactory().textNode(wire)));
        }
        for (String wire : List.of("0", "true", "null", "{}", "[]")) {
            var value = JSON.readTree(wire);
            assertThrows(SqliteCommittedEventStore.CommittedEventException.class,
                    () -> UtcCommittedLocalDateTime.decodeStorage(ZoneOffset.UTC, value));
        }
    }

    @Test public void sourceStorageCannotSilentlyNormalizeOrRound() {
        for (String text : List.of("2026-12-10T07:31:04.123", "2026-12-10 07:31:04.123456",
                "2026-12-10 07:31:04.640", "2026-12-10 07:31:04.000",
                "2026-02-30 07:31:04.123", "2026-12-10 07:31:04", "2026-12-10 07:31:04.123Z",
                "0000-01-01 00:00:00.000", "sensitive-invalid-value")) {
            var error = assertThrows(SqliteCommittedEventStore.CommittedEventException.class,
                    () -> UtcCommittedLocalDateTime.encodeStorage(ZoneOffset.UTC, text));
            assertFalse(error.toString().contains(text));
        }
        assertThrows(SqliteCommittedEventStore.CommittedEventException.class,
                () -> UtcCommittedLocalDateTime.encodeStorage(ZoneOffset.UTC, 0L));
    }
}
