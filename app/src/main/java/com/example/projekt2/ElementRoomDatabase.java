package com.example.projekt2;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Element.class}, version = 2, exportSchema = false)
public abstract class ElementRoomDatabase extends RoomDatabase {
    //Dziedziczeni po RoomDatabase,
    public abstract ElementDao elementDao();

    //implementacja singletona
    //Baza danych jest inicjalizowana jako singleton, aby zapewnić,
    // że tylko jedna instancja bazy danych jest tworzona w całej aplikacji.
    private static volatile ElementRoomDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static ElementRoomDatabase getDatabase(final Context context) {
        //tworzymy nowy obiekt tylko gdy żaden nie istnieje
        if (INSTANCE == null) {
            synchronized (ElementRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    ElementRoomDatabase.class, "element_database")
                            //niszczy i ponownie tworzy baze przy zmianach
                            .fallbackToDestructiveMigration()
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
    //gwarancja, ze tylko jedna instancja jest tworzona.

    private static RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            //wywolywany po uruchomieniu bazy danych.
            //inicjalizacja danych po uruchomieniu bazy
            super.onCreate(db);
            databaseWriteExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    ElementDao dao = INSTANCE.elementDao();
                    dao.deleteAll(); // Usunięcie wszystkich danych z bazy
                    Element[] elements = {
                            new Element("Iphone", "15 MAX PRO", "17", "www.wyspagier.pl"),
                            new Element("Pihone", "17 PRO MAX", "15", "www.onet.pl")
                    };
                    for (Element element : elements) {
                        dao.insert(element);
                    }
                }
            });
        }
    };
}