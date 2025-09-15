package android.fabio.recyclerviewnovo.view;

import android.fabio.recyclerviewnovo.R;
import android.fabio.recyclerviewnovo.adapter.Adapter;
import android.fabio.recyclerviewnovo.model.Filme;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    private List<Filme> listaFilmes = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);

        //configurar o adapter
        Adapter adapter = new Adapter(listaFilmes);

        // Listagem de filmes
        this.criarFilmes();

        //configurar a RecyclerView
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(adapter);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void criarFilmes(){
        Filme filme;
        filme = new Filme("Homem Aranha", 2021, "Ação");
        listaFilmes.add(filme);
        filme = new Filme("Mulher Maravilha", 2017, "Fição");
        listaFilmes.add(filme);
        filme = new Filme("Liga da Justiça", 2019, "Fantasia");
        listaFilmes.add(filme);
        filme = new Filme("Capitao América", 2024, "Aventura");
        listaFilmes.add(filme);
        filme = new Filme("It A coisa", 2021, "Terror");
        listaFilmes.add(filme);


    }
}