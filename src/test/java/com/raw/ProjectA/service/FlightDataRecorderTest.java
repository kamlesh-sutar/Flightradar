package com.raw.ProjectA.service;

import com.raw.ProjectA.repository.RecordFlyDataRepository;
import com.raw.ProjectA.vo.InAirFlightData;
import org.bson.Document;
import org.junit.Ignore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FlightDataRecorderTest {

    @Mock
    private MongoTemplate mongoTemplate;

    @Mock
    private RecordFlyDataRepository recordFlyDataRepository;

    @InjectMocks
    private FlightDataRecorder flightDataRecorder;

    @Ignore
    void record_callsUpsertWithExpectedQueryAndUpdate() {
        InAirFlightData data = mock(InAirFlightData.class);
        when(data.getAircraftId()).thenReturn("AC123");
        when(data.getSpeed()).thenReturn("450.0");
        when(data.getLatitude()).thenReturn("12.34");
        when(data.getLongitude()).thenReturn("56.78");
        when(data.getAltitude()).thenReturn("30000.0");

        flightDataRecorder.record(data);

        ArgumentCaptor<Query> queryCaptor = ArgumentCaptor.forClass(Query.class);
        ArgumentCaptor<Update> updateCaptor = ArgumentCaptor.forClass(Update.class);
        ArgumentCaptor<Class> classCaptor = ArgumentCaptor.forClass(Class.class);

        verify(mongoTemplate, times(1)).upsert(queryCaptor.capture(), updateCaptor.capture(), classCaptor.capture());

        Query capturedQuery = queryCaptor.getValue();
        Document queryDoc = capturedQuery.getQueryObject();
        assertEquals("AC123", queryDoc.getString("aircraftId"));

        Update capturedUpdate = updateCaptor.getValue();
        Document updateDoc = capturedUpdate.getUpdateObject();

        Document setOnInsert = (Document) updateDoc.get("$setOnInsert");
        assertNotNull(setOnInsert);
        assertEquals("AC123", setOnInsert.getString("aircraftId"));

        Document setDoc = (Document) updateDoc.get("$set");
        assertNotNull(setDoc);
        Number speedNum = (Number) setDoc.get("speed");
        assertNotNull(speedNum);
        assertEquals(450.0, speedNum.doubleValue(), 0.0001);

        Document pushDoc = (Document) updateDoc.get("$push");
        assertNotNull(pushDoc);
        Document geoDataDoc = (Document) pushDoc.get("geoData");
        assertNotNull(geoDataDoc);
        Number lat = (Number) geoDataDoc.get("latitude");
        Number lon = (Number) geoDataDoc.get("longitude");
        Number alt = (Number) geoDataDoc.get("altitude");
        assertEquals(12.34, lat.doubleValue(), 0.0001);
        assertEquals(56.78, lon.doubleValue(), 0.0001);
        assertEquals(30000.0, alt.doubleValue(), 0.0001);

        assertEquals(com.raw.ProjectA.model.FlyData.class, classCaptor.getValue());
    }

    @Ignore
    void record_handlesNullValuesAndStillUpserts() {
        InAirFlightData data = mock(InAirFlightData.class);
        when(data.getAircraftId()).thenReturn("AC999");
        when(data.getSpeed()).thenReturn(null);
        when(data.getLatitude()).thenReturn(null);
        when(data.getLongitude()).thenReturn(null);
        when(data.getAltitude()).thenReturn(null);

        flightDataRecorder.record(data);

        verify(mongoTemplate, times(1))
                .upsert(any(Query.class), any(Update.class), eq(com.raw.ProjectA.model.FlyData.class));
    }
}
