package com.example.projekt2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ElementListAdapter extends RecyclerView.Adapter<ElementListAdapter.ElementViewHolder> {
    private final LayoutInflater mInflater;
    private List<Element> mElements;
    private OnItemClickListener mListener;

    public ElementListAdapter(Context context) {
        mInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    //tworzenie widoku z wykorzystaniem xmla
    public ElementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = mInflater.inflate(R.layout.recyclerview_item, parent, false);
        return new ElementViewHolder(itemView);
    }

    //Przypisanie danych do pozycji na liscie
    @Override
    public void onBindViewHolder(@NonNull ElementViewHolder holder, int position) {
        //ustawia teksty w textview
        //ustawia nasluchiwanie
        if (mElements != null) {
            Element current = mElements.get(position); //pobiera aktualny element
            holder.textViewManufacturer.setText(current.getManufacturer());
            holder.textViewModel.setText(current.getModel());
            holder.itemView.setOnClickListener(view -> {
                if (mListener != null) {
                    mListener.onItemClick(current);
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        if (mElements != null)
            return mElements.size();
        else return 0;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setElements(List<Element> elements) {
        mElements = elements;
        notifyDataSetChanged(); //uleglo zmianie, widok trzeba odswiezyc.
    }

    public Element getElementAtPosition(int position) {
        return mElements.get(position);
    }

    public interface OnItemClickListener {
        void onItemClick(Element element);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        mListener = listener;
    }

    class ElementViewHolder extends RecyclerView.ViewHolder {
        private final TextView textViewManufacturer;
        private final TextView textViewModel;

        //definicja pojedynczego elementu listy
        private ElementViewHolder(View itemView) {
            super(itemView);
            textViewManufacturer = itemView.findViewById(R.id.textViewManufacturer);
            textViewModel = itemView.findViewById(R.id.textViewModel);
        }
    }
}
