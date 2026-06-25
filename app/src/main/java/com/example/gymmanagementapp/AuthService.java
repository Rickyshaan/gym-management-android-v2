public void signUpUser(Context context, String email, String password) {
    SupabaseClient client = SupabaseClientProvider.getClient(context);

    client.getPlugin(GoTrue.INSTANCE).signUp(
            new Email(email, password),
            result -> {
                // Success
                Log.d("AUTH", "User signed up successfully!");
                return null;
            },
            error -> {
                // Error
                Log.e("AUTH", "Signup error: " + error.getMessage());
                return null;
            }
    );
}
