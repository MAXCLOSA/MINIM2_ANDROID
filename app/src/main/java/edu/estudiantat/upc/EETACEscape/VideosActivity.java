package edu.estudiantat.upc.EETACEscape;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class VideosActivity extends AppCompatActivity {
    private ListAdapter adapter;
    private ProgressBar progressBar;
    private TextView textStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_videos);

        progressBar = findViewById(R.id.progressVideos);
        textStatus = findViewById(R.id.textStatusVideos);
        RecyclerView recycler = findViewById(R.id.recyclerVideos);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ListAdapter();
        recycler.setAdapter(adapter);
        findViewById(R.id.buttonBack).setOnClickListener(v -> finish());

        loadVideos();
    }

    private void loadVideos() {
        progressBar.setVisibility(View.VISIBLE);
        RetrofitClient.getApiService().getVideos().enqueue(new Callback<List<Video>>() {
            @Override
            public void onResponse(Call<List<Video>> call, Response<List<Video>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    showVideos(response.body());
                } else {
                    textStatus.setText("Error HTTP " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Video>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                textStatus.setText("Error de connexió");
            }
        });
    }

    private void showVideos(List<Video> videos) {
        List<ListAdapter.Row> rows = new ArrayList<>();
        for (Video video : videos) {
            String description = video.getDescription();
            if (description == null) {
                description = "Sense descripció";
            }
            rows.add(new ListAdapter.Row(description, video.getVideo(), "Veure", () -> openVideo(video.getVideo()), "", "▶"));
        }
        adapter.setRows(rows);
    }

    private void openVideo(String url) {
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
    }
}
