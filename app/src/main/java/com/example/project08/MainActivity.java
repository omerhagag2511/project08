package com.example.project08;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    public ImageButton image;
    public ImageButton image2;
    // 3rd commit
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        image = findViewById(R.id.image);
        image2 = findViewById(R.id.image2);
    }
    public void go(View view) {
        int num = (int) (Math.random() * 3);
        if (num == 2){
            image.setImageResource(R.drawable.image3);
            image2.setImageResource(R.drawable.i3);
        }
        else if (num == 1){
            image.setImageResource(R.drawable.image2);
            image2.setImageResource(R.drawable.i2);
        }
        else{
            image.setImageResource(R.drawable.image1);
            image2.setImageResource(R.drawable.i1);
        }
    }
}