package za.co.boston.ysnapp.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
        private static final String DATABASE_NAME = "ysan.db";
        private static final int DATABASE_VERSION = 1;

        public DatabaseHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE Events (" +
                    "eventId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "eventName TEXT," +
                    "sportsCategory TEXT," +
                    "eventDateTime TEXT," +
                    "venue TEXT," +
                    "capacity INTEGER," +
                    "currentRegistrations INTEGER," +
                    "eventStatus TEXT," +
                    "coordinatorName TEXT)");

            db.execSQL("CREATE TABLE Participants (" +
                    "participantId INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "eventId INTEGER," +
                    "participantName TEXT," +
                    "contactEmail TEXT," +
                    "contactPhone TEXT," +
                    "registrationTimestamp TEXT," +
                    "FOREIGN KEY(eventId) REFERENCES Events(eventId))");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS Events");
            db.execSQL("DROP TABLE IF EXISTS Participants");
            onCreate(db);
        }

}

