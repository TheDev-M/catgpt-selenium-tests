package com.codecool.catgpt.config;

public class TestConfig {
    public static final String BASE_URL = "http://localhost:3000";
    public static final String LOGIN_URL = BASE_URL + "/login";
    public static final String SIGNUP_URL = BASE_URL + "/signup";
    public static final String HOME_URL = BASE_URL + "/";
    public static final String CATBOX_URL = BASE_URL + "/catbox";

    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 15;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    // With the app's default config the first running cat spawns 2-5 minutes after the
    // home page mounts. Set VITE_RUN_MIN_INTERVAL_MS / VITE_RUN_MAX_INTERVAL_MS in
    // catgpt/frontend/.env to make it appear faster during test runs.
    public static final int RUNNING_CAT_TIMEOUT = 330;

    public static final String TEST_USERNAME = "testuser";
    public static final String TEST_PASSWORD = "Test1234!";
    public static final String INVALID_USERNAME = "invaliduser123";
    public static final String INVALID_PASSWORD = "wrongpassword";
    
    private TestConfig() {}
}
