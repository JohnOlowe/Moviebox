package com;

/**
 * Neutralized replacement for com.GETMODPC so libGETMODPC.so is never loaded
 * and JNI hooks for unofficial-build warnings / update popups are never registered.
 */
public class GETMODPC {
    public static void classesInit0(int i) {
        // No-op: do not load libGETMODPC.so or register native warning hooks.
    }
}
