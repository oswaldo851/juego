package com.example.juego1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.ImageView;

import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.rendering.Renderable;
import com.google.ar.sceneform.ux.TransformableNode;

public class MainActivity extends AppCompatActivity {

    private ImageView selectedFruitImage;
    private ArFragment arFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        selectedFruitImage = findViewById(R.id.selectedFruitImage);
        arFragment = (ArFragment) getSupportFragmentManager().findFragmentById(R.id.ux_fragment);
    }

    public void seleccion(View view) {
        int imageResource = 0;
        String message = "";

        switch (view.getId()) {
            case R.id.calabaza:
                message = "esto es un robot";

                if (arFragment != null) {
                    render3DModel(R.drawable.robot); // Asegúrate de que tu modelo 3D está en la carpeta 'res/raw'
                } else {
                    System.out.println("arFragment es null");
                }
                break;

            case R.id.elote:
                message = "Estos son elotes";
                imageResource = R.drawable.elote;
                break;

            default:
                Toast.makeText(this, "da click a una fruta", Toast.LENGTH_SHORT).show();
                selectedFruitImage.setVisibility(View.GONE);
                return;
        }

        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        selectedFruitImage.setImageResource(imageResource);
        selectedFruitImage.setVisibility(View.VISIBLE);
    }

    private void render3DModel(int modelResource) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            ModelRenderable.builder()
                    .setSource(this, modelResource)
                    .build()
                    .thenAccept(renderable -> {
                        if (arFragment != null && arFragment.getArSceneView().getScene() != null) {
                            addModelToScene(renderable);
                        }
                    })
                    .exceptionally(throwable -> {
                        Toast.makeText(this, "Unable to load model", Toast.LENGTH_SHORT).show();
                        return null;
                    });
        }
    }

    private void addModelToScene(Renderable renderable) {
        TransformableNode node = new TransformableNode(arFragment.getTransformationSystem());
        node.setParent(arFragment.getArSceneView().getScene());
        node.setRenderable(renderable);
        node.select();
    }
}



