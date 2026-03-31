package com.example.projekt2;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class ElementRepository {
    //ElementRepository działa jako pośrednik między ViewModel a ElementDao
    private ElementDao mElementDao;
    private LiveData<List<Element>> mAllElements; //przechowuje wszystkie elementy z tabeli


    ElementRepository(Application application) {
        ElementRoomDatabase db = ElementRoomDatabase.getDatabase(application);
        mElementDao = db.elementDao();
        mAllElements = mElementDao.getAlphabetizedElements(); //POBRANIE wszystkich elementow z bazy
    }

    LiveData<List<Element>> getAllElements() {
        return mAllElements;
    }

    void deleteAll() {
        ElementRoomDatabase.databaseWriteExecutor.execute(() -> {
            mElementDao.deleteAll();
        });
    }

    void delete(Element element) {
        ElementRoomDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                mElementDao.delete(element);
            }
        });
    }

    void insert(Element element) {
        ElementRoomDatabase.databaseWriteExecutor.execute(() -> {
            mElementDao.insert(element);
        });
    }

    public void update(Element element) {
        ElementRoomDatabase.databaseWriteExecutor.execute(() -> {
            mElementDao.update(element);
        });
    }
}