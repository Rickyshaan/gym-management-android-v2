package com.example.gymmanagementapp;

import android.util.Log;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.launch;

import org.json.JSONObject;

public class UserService {

    public static void createUser() {
        CoroutineScope scope = new CoroutineScope(Dispatchers.getIO());

        scope.launch(() -> {
            try {
                JSONObject newUser = new JSONObject();
                newUser.put("user_name", "John Doe");
                newUser.put("user_mobile", "1234567890");
                newUser.put("user_address", "123 Street");
                newUser.put("user_email", "john@example.com");
                newUser.put("gym_id", 1);
                newUser.put("trn_id", 1);
                newUser.put("auth_uid", SupabaseConfig.getClient().getAuth().getCurrentSession().getUser().getId());

                SupabaseConfig.getClient().getPostgrest().from("USER").insert(newUser).execute();
                Log.d("Supabase", "User created successfully");
            } catch (Exception e) {
                Log.e("Supabase Error", "Failed to create user: " + e.getMessage());
            }
        });
    }
}
