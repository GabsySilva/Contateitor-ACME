package com.example.contateitoracme;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class AdapterListView extends BaseAdapter {

    private LayoutInflater mInflater;
    private ArrayList<ItemListView> itens;

    // Construtor
    public AdapterListView(Context context, ArrayList<ItemListView> itens) {
        this.itens = itens;
        this.mInflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return itens.size();
    }

    @Override
    public Object getItem(int position) {
        return itens.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int posicao, View convertView, ViewGroup parent) {
        View view = convertView;

        if (view == null) {
            view = mInflater.inflate(R.layout.item_listview, parent, false);
        }

        ItemListView item = itens.get(posicao);

        TextView txtNome = view.findViewById(R.id.txtNome);
        ImageView imgFoto = view.findViewById(R.id.imgFoto);

        txtNome.setText(item.getNome());
        imgFoto.setImageResource(item.getFoto());

        return view;
    }
}
