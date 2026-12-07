package com.jamal.audit;

/** Carries the authenticated user name to entity lifecycle listeners per request/thread. */
public final class CurrentUser {
    private static final ThreadLocal<String> USER = ThreadLocal.withInitial(() -> "system");
    private CurrentUser() {}
    public static void set(String username) { USER.set(username == null || username.isBlank() ? "system" : username); }
    public static String get() { return USER.get(); }
    public static void clear() { USER.remove(); }
}
