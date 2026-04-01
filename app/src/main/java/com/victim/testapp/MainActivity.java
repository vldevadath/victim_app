package com.victim.testapp;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import android.app.Activity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Fetch the FCM Registration Token
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(new OnCompleteListener<String>() {
                    @Override
                    public void onComplete(@NonNull Task<String> task) {
                        if (!task.isSuccessful()) {
                            Log.w("FCM_POC", "Fetching FCM registration token failed", task.getException());
                            return;
                        }

                        // Get new FCM registration token
                        String token = task.getResult();

                        // Log and toast
                        Log.e("FCM_POC", "=================================================");
                        Log.e("FCM_POC", "TARGET DEVICE TOKEN: " + token);
                        Log.e("FCM_POC", "=================================================");
                    }
                });
    }
}
