package ca.qc.banq.sqtd.z3950.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;


/**
 * Sérialise les timestamps (type Datetime de SQL Server) en format yyyy-MM-dd HH:mm.
 */
public class TimestampSerializer extends JsonSerializer<Timestamp> {

    public static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final SimpleDateFormat datetimeFormat = new SimpleDateFormat(DEFAULT_DATETIME_FORMAT);

    @Override
    public void serialize(Timestamp timestamp,
                          JsonGenerator jsonGenerator,
                          SerializerProvider serializerProvider)
            throws IOException, JsonProcessingException {
        jsonGenerator.writeObject(datetimeFormat.format(timestamp.getTime()));
    }
}
