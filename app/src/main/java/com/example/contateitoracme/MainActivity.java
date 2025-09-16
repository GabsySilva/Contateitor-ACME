package com.example.contateitoracme;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {

    private ListView lsvContatos;
    private AdapterListView adapterListView;
    private ArrayList<ItemListView> itens;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lsvContatos = findViewById(R.id.lsvContatos);

        CriarLista();

        // adiciona listener de clique nos itens
        lsvContatos.setOnItemClickListener(this);
    }

    private void CriarLista() {

        itens = new ArrayList<>();

        itens.add(new ItemListView(R.drawable.foto1, "A"));
        itens.add(new ItemListView(R.drawable.foto2, "B"));
        itens.add(new ItemListView(R.drawable.foto3, "B"));
        itens.add(new ItemListView(R.drawable.foto4, "D"));
        itens.add(new ItemListView(R.drawable.foto5, "E"));
        itens.add(new ItemListView(R.drawable.foto6, "F"));
        itens.add(new ItemListView(R.drawable.foto7, "G"));

        adapterListView = new AdapterListView(this, itens);
        lsvContatos.setAdapter(adapterListView);
        lsvContatos.setCacheColorHint(Color.TRANSPARENT);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        ItemListView item = (ItemListView) parent.getItemAtPosition(position);
        Toast.makeText(this, "Contato selecionado: " + item.getNome(),
                Toast.LENGTH_LONG).show();
    }
}
