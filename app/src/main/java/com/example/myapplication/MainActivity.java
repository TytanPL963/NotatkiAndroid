package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button addBtn, imageBtn;
    ImageView imagePreview;
    ListView listView;

    ArrayList<String> texts = new ArrayList<>();
    ArrayList<String> images = new ArrayList<>();

    String selectedImage = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        addBtn = findViewById(R.id.addBtn);
        imageBtn = findViewById(R.id.imageBtn);
        imagePreview = findViewById(R.id.imagePreview);
        listView = findViewById(R.id.listView);

        BaseAdapter adapter = new BaseAdapter() {
            @Override
            public int getCount() {
                return texts.size();
            }

            @Override
            public Object getItem(int position) {
                return texts.get(position);
            }

            @Override
            public long getItemId(int position) {
                return position;
            }

            @Override
            public View getView(int position, View view, ViewGroup parent) {

                if (view == null) {
                    view = LayoutInflater.from(MainActivity.this)
                            .inflate(R.layout.note_item, parent, false);
                }

                TextView text = view.findViewById(R.id.text);
                ImageView image = view.findViewById(R.id.image);
                Button deleteBtn = view.findViewById(R.id.deleteBtn);

                text.setText(texts.get(position));
                deleteBtn.setOnClickListener(v -> {
                    texts.remove(position);
                    images.remove(position);
                    notifyDataSetChanged();
                });
                String uri = images.get(position);
                if (!uri.isEmpty()) {
                    image.setImageURI(Uri.parse(uri));
                } else {
                    image.setImageDrawable(null);
                }

                return view;
            }
        };

        listView.setAdapter(adapter);

        imageBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            startActivityForResult(intent, 1);
        });

        addBtn.setOnClickListener(v -> {
            String text = editText.getText().toString();

            if (!text.isEmpty()) {
                texts.add(text);
                images.add(selectedImage);

                adapter.notifyDataSetChanged();

                editText.setText("");
                imagePreview.setImageDrawable(null);
                selectedImage = "";
            }
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            texts.remove(position);
            images.remove(position);
            adapter.notifyDataSetChanged();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1 && resultCode == RESULT_OK) {
            Uri uri = data.getData();
            selectedImage = uri.toString();
            imagePreview.setImageURI(uri);
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}