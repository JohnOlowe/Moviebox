/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import com.transsion.postdetail.layer.listener.LayerFlag;

public abstract class a$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        LayerFlag layerFlag;
        int n10 = LayerFlag.values().length;
        int[] nArray = new int[n10];
        try {
            layerFlag = LayerFlag.SET_PLAYER;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SET_PARAMS;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SET_MANAGER;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.INIT_PLAY;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.RENDER_FIRST_FRAME;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.COMPLETION;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.VIDEO_SIZE_CHANGED;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.LOADING_BEGIN;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.LOADING_END;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.VIDEO_START;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.VIDEO_PAUSE;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.PROGRESS;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.PLAY_ERROR;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.LOOPING_START;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.PLAYER_RESET;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.INIT_VIEW;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.INIT_VIEW_TYPE;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.INIT_DATA;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.ADD_SURFACE;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SCREEN_ORIENTATION_CHANGED;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.LOCAL_UI_CHANGED;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.LAYER_EVENT;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.UPDATE_DATA;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.UPDATE_DOWNLOAD_DATA;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.UPDATE_TITLE;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.BACK_PRESSED;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.FRAGMENT_RESUME;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.FRAGMENT_PAUSE;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.FRAGMENT_STOP;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.RELEASE_PLAYER;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.FRAGMENT_DESTROY;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.BOTTOM_CONTROL;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SUBTITLE_CONTROL;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.DOWNLOAD_PROGRESS;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.DOWNLOAD_SPEED;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.DOWNLOAD_CALLBACK;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SHOW_TOAST;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.REMOVE_TOAST;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.NETWORK_CHANGE;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.PLAYER_TIMEOUT_TIPS;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.REQUEST_FORYOU;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SERIES_INIT;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SERIES_EVENT;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SERIES_PLAY;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SERIES_LOCAL2NET;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.UPDATE_SPEED;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.UPDATE_ROTATION;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.SHOW_FLOAT_2_WINDOW;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.INTO_PIP;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            layerFlag = LayerFlag.PLAYER_FOREGROUND;
            n9 = layerFlag.ordinal();
            nArray[n9] = n8 = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

