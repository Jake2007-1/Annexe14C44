package com.example.myapplication;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayout main;

    Ecouteur ec;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        main = findViewById(R.id.main);

        ec = new Ecouteur();



        for (int i = 0; i < main.getChildCount(); i++){
            LinearLayout layout = (LinearLayout) main.getChildAt(i);
            layout.setOnDragListener(ec);
            for (int e = 0; e < layout.getChildCount(); e++){
                layout.getChildAt(e).setOnTouchListener(ec);
            }
        }
    }

    public class Ecouteur implements View.OnDragListener, View.OnTouchListener{

        @SuppressLint("UseCompatLoadingForDrawables")
        Drawable normal = getResources().getDrawable(R.drawable.background_contenant);
        @SuppressLint("UseCompatLoadingForDrawables")
        Drawable selectionne = getResources().getDrawable(R.drawable.background_contenant_selectionne);

        View jeton = null;

        @Override
        public boolean onDrag(View v, DragEvent event) {
            switch (event.getAction()){
                case DragEvent.ACTION_DRAG_ENTERED:
                    v.setBackground(selectionne);
                    break;
                case DragEvent.ACTION_DRAG_EXITED:
                    v.setBackground(normal);
                    break;
                case DragEvent.ACTION_DROP:
                    jeton = (View) event.getLocalState(); /// il s'agit du jeton qu'on a transmis dans le shadow qu'on drag
                    LinearLayout p = (LinearLayout) jeton.getParent(); // on récupere le parent du jeton laissé invisible dans la colonne de départ
                    p.removeView(jeton); // on l 'enleve de son conteneur de départ
                    LinearLayout des = (LinearLayout) v;
                    des.addView(jeton);
                    jeton.setVisibility(VISIBLE);
                    break;
                case DragEvent.ACTION_DRAG_ENDED:


                    break;
            }
            return true;
        }

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            View.DragShadowBuilder shadowBuilder = new View.DragShadowBuilder(v);
            v.startDragAndDrop(null, shadowBuilder, v, 0);
            // cacher la source temporairement
            v.setVisibility(INVISIBLE);
            return true;
        }
    }
}