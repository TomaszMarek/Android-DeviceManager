package com.example.projekt2;

import android.app.Application;


import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class ElementViewModel extends AndroidViewModel {

    // Pobiera dane z repozytorium i dostarcza je do UI poprzez LiveData.
    //wywołują TU odpowiednie metody w ElementRepository, które wykonują operacje na bazie danych.
    private ElementRepository mRepository;
    private LiveData<List<Element>> mAllElements; //wszystkie elementy

    public ElementViewModel(@NonNull Application application) {
        super(application);
        mRepository = new ElementRepository(application);
        mAllElements = mRepository.getAllElements();
    }

    public LiveData<List<Element>> getAllElements() {
        return mAllElements;
    }

    public void deleteAll() {
        mRepository.deleteAll();
    }
    public void delete(Element element) {
        mRepository.delete(element);
    }
    public void insert(Element element) {
        mRepository.insert(element);
    }
    public void update(Element element) {
        mRepository.update(element);
    }
}