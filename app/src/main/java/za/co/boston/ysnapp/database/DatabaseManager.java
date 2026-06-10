package za.co.boston.ysnapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;


import java.util.ArrayList;
import java.util.List;

import za.co.boston.ysnapp.models.Event;
import za.co.boston.ysnapp.models.Participant;

public class DatabaseManager {
    private DatabaseHelper dbHelper;

    public DatabaseManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // ------------------- EVENTS -------------------

    public long addEvent(Event event) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("eventName", event.getEventName());
        values.put("sportsCategory", event.getSportsCategory());
        values.put("eventDateTime", event.getEventDateTime());
        values.put("venue", event.getVenue());
        values.put("capacity", event.getCapacity());
        values.put("currentRegistrations", event.getCurrentRegistrations());
        values.put("eventStatus", event.getEventStatus());
        values.put("coordinatorName", event.getCoordinatorName());

        long id = db.insert("Events", null, values);
        db.close();
        return id;
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Events", null);

        if (cursor.moveToFirst()) {
            do {
                Event event = new Event();
                event.setEventId(cursor.getInt(cursor.getColumnIndexOrThrow("eventId")));
                event.setEventName(cursor.getString(cursor.getColumnIndexOrThrow("eventName")));
                event.setSportsCategory(cursor.getString(cursor.getColumnIndexOrThrow("sportsCategory")));
                event.setEventDateTime(cursor.getString(cursor.getColumnIndexOrThrow("eventDateTime")));
                event.setVenue(cursor.getString(cursor.getColumnIndexOrThrow("venue")));
                event.setCapacity(cursor.getInt(cursor.getColumnIndexOrThrow("capacity")));
                event.setCurrentRegistrations(cursor.getInt(cursor.getColumnIndexOrThrow("currentRegistrations")));
                event.setEventStatus(cursor.getString(cursor.getColumnIndexOrThrow("eventStatus")));
                event.setCoordinatorName(cursor.getString(cursor.getColumnIndexOrThrow("coordinatorName")));
                events.add(event);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return events;
    }

    public void updateEventStatus(int eventId, String status) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("eventStatus", status);
        db.update("Events", values, "eventId=?", new String[]{String.valueOf(eventId)});
        db.close();
    }

    // ------------------- PARTICIPANTS -------------------

    public long registerParticipant(int eventId, String name, String email, String phone) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("eventId", eventId);
        values.put("participantName", name);
        values.put("contactEmail", email);
        values.put("contactPhone", phone);
        values.put("registrationTimestamp", System.currentTimeMillis());
        values.put("syncStatus", 0); // pending sync

        long id = db.insert("Participants", null, values);

        // Update event registration count
        db.execSQL("UPDATE Events SET currentRegistrations = currentRegistrations + 1 WHERE eventId = ?", new Object[]{eventId});

        db.close();
        return id;
    }

    public List<Participant> getParticipantsByEvent(int eventId) {
        List<Participant> participants = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Participants WHERE eventId=?", new String[]{String.valueOf(eventId)});

        if (cursor.moveToFirst()) {
            do {
                Participant p = new Participant();
                p.setParticipantId(cursor.getInt(cursor.getColumnIndexOrThrow("participantId")));
                p.setEventId(cursor.getInt(cursor.getColumnIndexOrThrow("eventId")));
                p.setParticipantName(cursor.getString(cursor.getColumnIndexOrThrow("participantName")));
                p.setContactEmail(cursor.getString(cursor.getColumnIndexOrThrow("contactEmail")));
                p.setContactPhone(cursor.getString(cursor.getColumnIndexOrThrow("contactPhone")));
                p.setRegistrationTimestamp(cursor.getString(cursor.getColumnIndexOrThrow("registrationTimestamp")));
                participants.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return participants;
    }

    // ------------------- SYNC SUPPORT -------------------

    public List<Participant> getPendingParticipants() {
        List<Participant> pending = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Participants WHERE syncStatus=0", null);

        if (cursor.moveToFirst()) {
            do {
                Participant p = new Participant();
                p.setParticipantId(cursor.getInt(cursor.getColumnIndexOrThrow("participantId")));
                p.setEventId(cursor.getInt(cursor.getColumnIndexOrThrow("eventId")));
                p.setParticipantName(cursor.getString(cursor.getColumnIndexOrThrow("participantName")));
                p.setContactEmail(cursor.getString(cursor.getColumnIndexOrThrow("contactEmail")));
                p.setContactPhone(cursor.getString(cursor.getColumnIndexOrThrow("contactPhone")));
                p.setRegistrationTimestamp(cursor.getString(cursor.getColumnIndexOrThrow("registrationTimestamp")));
                pending.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return pending;
    }
    // Get total registrations across all events
    public int getTotalRegistrations() {
        int total = 0;
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(currentRegistrations) as total FROM Events", null);
        if (cursor.moveToFirst()) {
            total = cursor.getInt(cursor.getColumnIndexOrThrow("total"));
        }
        cursor.close();
        db.close();
        return total;
    }

    // Get total capacity across all events
    public int getTotalCapacity() {
        int total = 0;
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(capacity) as total FROM Events", null);
        if (cursor.moveToFirst()) {
            total = cursor.getInt(cursor.getColumnIndexOrThrow("total"));
        }
        cursor.close();
        db.close();
        return total;
    }

    public void markAsSynced(int participantId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("syncStatus", 1);
        db.update("Participants", values, "participantId=?", new String[]{String.valueOf(participantId)});
        db.close();
    }
}
