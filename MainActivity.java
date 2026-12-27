package com.example.affirmations_rs;

import android.content.Context;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        List<AffirmationItem> affirmations = loadAffirmations();

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AffirmationAdapter(this, affirmations));
        recyclerView.setHasFixedSize(true);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private List<AffirmationItem> loadAffirmations() {
        List<AffirmationItem> items = new ArrayList<>();
        items.add(new AffirmationItem(R.string.affirmation_1, R.drawable.image1));
        items.add(new AffirmationItem(R.string.affirmation_2, R.drawable.image2));
        items.add(new AffirmationItem(R.string.affirmation_3, R.drawable.image3));
        items.add(new AffirmationItem(R.string.affirmation_4, R.drawable.image1));
        items.add(new AffirmationItem(R.string.affirmation_5, R.drawable.image2));
        items.add(new AffirmationItem(R.string.affirmation_6, R.drawable.image3));
        return items;
    }

    private static class AffirmationItem {
        @StringRes
        private final int stringResId;
        @DrawableRes
        private final int imageResId;

        AffirmationItem(@StringRes int stringResId, @DrawableRes int imageResId) {
            this.stringResId = stringResId;
            this.imageResId = imageResId;
        }
    }

    private static class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

        private final Context context;
        private final List<AffirmationItem> items;

        AffirmationAdapter(Context context, List<AffirmationItem> items) {
            this.context = context;
            this.items = items;
        }

        static class AffirmationViewHolder extends RecyclerView.ViewHolder {
            final ImageView imageView;
            final TextView titleTextView;

            AffirmationViewHolder(@NonNull View itemView) {
                super(itemView);
                imageView = itemView.findViewById(R.id.item_image);
                titleTextView = itemView.findViewById(R.id.item_title);
            }
        }

        @NonNull
        @Override
        public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.list_item, parent, false);
            return new AffirmationViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
            AffirmationItem item = items.get(position);
            holder.titleTextView.setText(context.getString(item.stringResId));
            holder.imageView.setImageResource(item.imageResId);
        }

        @Override
        public int getItemCount() {
            return items.size();
        }
    }
}