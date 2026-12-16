package io.teaql.core.sqlite;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.teaql.core.utils.LocalDateTimeUtil;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import org.junit.Test;
import static org.junit.Assert.*;

public class UtcCommittedJdbcLocalDateTimeTest {
    @Test public void matchesActualJdbcWriterForEveryMillisecondFractionShape() {
        var json = new ObjectMapper();
        for (int millis : new int[] {0, 1, 10, 100, 120, 640, 999}) {
            var value = LocalDateTime.of(2026, 12, 10, 0, 32, 25, millis * 1_000_000);
            String actualJdbcText = LocalDateTimeUtil.formatSql(value);
            String wire = UtcCommittedLocalDateTime.encodeStorage(ZoneOffset.UTC, actualJdbcText);
            assertEquals(Long.toString(value.toInstant(ZoneOffset.UTC).toEpochMilli()), wire);
            assertEquals(actualJdbcText, UtcCommittedLocalDateTime.decodeStorage(
                    ZoneOffset.UTC, json.getNodeFactory().textNode(wire)));
        }
    }
}
