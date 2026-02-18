package com.example.pushnotification.activity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pushnotification.R;

public class MainActivity extends AppCompatActivity {

    private final ActivityResultLauncher<String> requusetPermmision =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(),isGranted ->{
               if (isGranted){
                   Toast.makeText(this,"Permission Granted",Toast.LENGTH_SHORT).show();

               }else {
                   Toast.makeText(this,"Permission Denied",Toast.LENGTH_SHORT).show();
               }
            });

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
    }
    private void checkAndReqPermision(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {  /// Our Android os Version >= Android Version 13}
            if(ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)!=
                    PackageManager.PERMISSION_GRANTED){
                requusetPermmision.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

    }
}