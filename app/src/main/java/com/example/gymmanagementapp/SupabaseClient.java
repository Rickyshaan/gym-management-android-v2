package com.example.gymmanagementapp;

import android.util.Log;
import org.jetbrains.annotations.NotNull;
import io.github.jan.supabase.SupabaseClient;
import io.github.jan.supabase.SupabaseClientBuilder;
import io.github.jan.supabase.gotrue.GoTrue;
import io.github.jan.supabase.gotrue.auth.Auth;
import io.github.jan.supabase.postgrest.Postgrest;

public class SupabaseConfig {
    private static SupabaseClient client;

    public static SupabaseClient initialize() {
        if (client == null) {
            client = new SupabaseClientBuilder()
                    .supabaseUrl("https://your-project.supabase.co")
                    .supabaseKey("your-anon-or-service-role-key")
                    .install(Postgrest.INSTANCE)
                    .install(GoTrue.INSTANCE)
                    .build();
        }
        return client;
    }

    public static SupabaseClient getClient() {
        return client;
    }
}
