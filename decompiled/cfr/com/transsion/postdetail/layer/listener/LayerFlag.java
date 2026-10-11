/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.listener;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LayerFlag
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayerFlag[] $VALUES;
    public static final /* enum */ LayerFlag ADD_SURFACE;
    public static final /* enum */ LayerFlag BACK_PRESSED;
    public static final /* enum */ LayerFlag BOTTOM_CONTROL;
    public static final /* enum */ LayerFlag COMPLETION;
    public static final /* enum */ LayerFlag DOWNLOAD_CALLBACK;
    public static final /* enum */ LayerFlag DOWNLOAD_PROGRESS;
    public static final /* enum */ LayerFlag DOWNLOAD_SPEED;
    public static final /* enum */ LayerFlag FRAGMENT_DESTROY;
    public static final /* enum */ LayerFlag FRAGMENT_PAUSE;
    public static final /* enum */ LayerFlag FRAGMENT_RESUME;
    public static final /* enum */ LayerFlag FRAGMENT_STOP;
    public static final /* enum */ LayerFlag INIT_DATA;
    public static final /* enum */ LayerFlag INIT_PLAY;
    public static final /* enum */ LayerFlag INIT_VIEW;
    public static final /* enum */ LayerFlag INIT_VIEW_TYPE;
    public static final /* enum */ LayerFlag INTO_PIP;
    public static final /* enum */ LayerFlag LAYER_EVENT;
    public static final /* enum */ LayerFlag LOADING_BEGIN;
    public static final /* enum */ LayerFlag LOADING_END;
    public static final /* enum */ LayerFlag LOCAL_UI_CHANGED;
    public static final /* enum */ LayerFlag LOOPING_START;
    public static final /* enum */ LayerFlag NETWORK_CHANGE;
    public static final /* enum */ LayerFlag PLAYER_FOREGROUND;
    public static final /* enum */ LayerFlag PLAYER_RESET;
    public static final /* enum */ LayerFlag PLAYER_TIMEOUT_TIPS;
    public static final /* enum */ LayerFlag PLAY_ERROR;
    public static final /* enum */ LayerFlag PROGRESS;
    public static final /* enum */ LayerFlag RELEASE_PLAYER;
    public static final /* enum */ LayerFlag REMOVE_TOAST;
    public static final /* enum */ LayerFlag RENDER_FIRST_FRAME;
    public static final /* enum */ LayerFlag REQUEST_FORYOU;
    public static final /* enum */ LayerFlag SCREEN_ORIENTATION_CHANGED;
    public static final /* enum */ LayerFlag SERIES_EVENT;
    public static final /* enum */ LayerFlag SERIES_INIT;
    public static final /* enum */ LayerFlag SERIES_LOCAL2NET;
    public static final /* enum */ LayerFlag SERIES_PLAY;
    public static final /* enum */ LayerFlag SET_MANAGER;
    public static final /* enum */ LayerFlag SET_PARAMS;
    public static final /* enum */ LayerFlag SET_PLAYER;
    public static final /* enum */ LayerFlag SHOW_FLOAT_2_WINDOW;
    public static final /* enum */ LayerFlag SHOW_TOAST;
    public static final /* enum */ LayerFlag SUBTITLE_CONTROL;
    public static final /* enum */ LayerFlag UPDATE_DATA;
    public static final /* enum */ LayerFlag UPDATE_DOWNLOAD_DATA;
    public static final /* enum */ LayerFlag UPDATE_ROTATION;
    public static final /* enum */ LayerFlag UPDATE_SPEED;
    public static final /* enum */ LayerFlag UPDATE_TITLE;
    public static final /* enum */ LayerFlag VIDEO_PAUSE;
    public static final /* enum */ LayerFlag VIDEO_SIZE_CHANGED;
    public static final /* enum */ LayerFlag VIDEO_START;

    private static final /* synthetic */ LayerFlag[] $values() {
        LayerFlag layerFlag = INIT_PLAY;
        layerFlag = RENDER_FIRST_FRAME;
        layerFlag = COMPLETION;
        layerFlag = VIDEO_PAUSE;
        layerFlag = VIDEO_START;
        layerFlag = PLAY_ERROR;
        layerFlag = VIDEO_SIZE_CHANGED;
        layerFlag = LOADING_BEGIN;
        layerFlag = PROGRESS;
        layerFlag = LOADING_END;
        layerFlag = PLAYER_RESET;
        layerFlag = INIT_VIEW;
        layerFlag = INIT_VIEW_TYPE;
        layerFlag = INIT_DATA;
        layerFlag = ADD_SURFACE;
        layerFlag = SCREEN_ORIENTATION_CHANGED;
        layerFlag = LOCAL_UI_CHANGED;
        layerFlag = LAYER_EVENT;
        layerFlag = SET_PARAMS;
        layerFlag = UPDATE_DATA;
        layerFlag = UPDATE_DOWNLOAD_DATA;
        layerFlag = UPDATE_TITLE;
        layerFlag = SET_PLAYER;
        layerFlag = SET_MANAGER;
        layerFlag = BACK_PRESSED;
        layerFlag = LOOPING_START;
        layerFlag = BOTTOM_CONTROL;
        layerFlag = SUBTITLE_CONTROL;
        layerFlag = DOWNLOAD_PROGRESS;
        layerFlag = DOWNLOAD_SPEED;
        layerFlag = DOWNLOAD_CALLBACK;
        layerFlag = SHOW_TOAST;
        layerFlag = REMOVE_TOAST;
        layerFlag = NETWORK_CHANGE;
        layerFlag = PLAYER_TIMEOUT_TIPS;
        layerFlag = REQUEST_FORYOU;
        layerFlag = SERIES_INIT;
        layerFlag = SERIES_EVENT;
        layerFlag = SERIES_PLAY;
        layerFlag = SERIES_LOCAL2NET;
        layerFlag = UPDATE_SPEED;
        layerFlag = UPDATE_ROTATION;
        layerFlag = RELEASE_PLAYER;
        layerFlag = SHOW_FLOAT_2_WINDOW;
        layerFlag = INTO_PIP;
        layerFlag = PLAYER_FOREGROUND;
        layerFlag = FRAGMENT_PAUSE;
        layerFlag = FRAGMENT_STOP;
        layerFlag = FRAGMENT_RESUME;
        layerFlag = FRAGMENT_DESTROY;
        LayerFlag[] layerFlagArray = new LayerFlag[]{layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag, layerFlag};
        return layerFlagArray;
    }

    static {
        Enum[] enumArray = new LayerFlag("INIT_PLAY", 0);
        INIT_PLAY = enumArray;
        enumArray = new LayerFlag("RENDER_FIRST_FRAME", 1);
        RENDER_FIRST_FRAME = enumArray;
        enumArray = new LayerFlag("COMPLETION", 2);
        COMPLETION = enumArray;
        enumArray = new LayerFlag("VIDEO_PAUSE", 3);
        VIDEO_PAUSE = enumArray;
        enumArray = new LayerFlag("VIDEO_START", 4);
        VIDEO_START = enumArray;
        enumArray = new LayerFlag("PLAY_ERROR", 5);
        PLAY_ERROR = enumArray;
        enumArray = new LayerFlag("VIDEO_SIZE_CHANGED", 6);
        VIDEO_SIZE_CHANGED = enumArray;
        enumArray = new LayerFlag("LOADING_BEGIN", 7);
        LOADING_BEGIN = enumArray;
        enumArray = new LayerFlag("PROGRESS", 8);
        PROGRESS = enumArray;
        enumArray = new LayerFlag("LOADING_END", 9);
        LOADING_END = enumArray;
        enumArray = new LayerFlag("PLAYER_RESET", 10);
        PLAYER_RESET = enumArray;
        enumArray = new LayerFlag("INIT_VIEW", 11);
        INIT_VIEW = enumArray;
        enumArray = new LayerFlag("INIT_VIEW_TYPE", 12);
        INIT_VIEW_TYPE = enumArray;
        enumArray = new LayerFlag("INIT_DATA", 13);
        INIT_DATA = enumArray;
        enumArray = new LayerFlag("ADD_SURFACE", 14);
        ADD_SURFACE = enumArray;
        enumArray = new LayerFlag("SCREEN_ORIENTATION_CHANGED", 15);
        SCREEN_ORIENTATION_CHANGED = enumArray;
        enumArray = new LayerFlag("LOCAL_UI_CHANGED", 16);
        LOCAL_UI_CHANGED = enumArray;
        enumArray = new LayerFlag("LAYER_EVENT", 17);
        LAYER_EVENT = enumArray;
        enumArray = new LayerFlag("SET_PARAMS", 18);
        SET_PARAMS = enumArray;
        enumArray = new LayerFlag("UPDATE_DATA", 19);
        UPDATE_DATA = enumArray;
        enumArray = new LayerFlag("UPDATE_DOWNLOAD_DATA", 20);
        UPDATE_DOWNLOAD_DATA = enumArray;
        enumArray = new LayerFlag("UPDATE_TITLE", 21);
        UPDATE_TITLE = enumArray;
        enumArray = new LayerFlag("SET_PLAYER", 22);
        SET_PLAYER = enumArray;
        enumArray = new LayerFlag("SET_MANAGER", 23);
        SET_MANAGER = enumArray;
        enumArray = new LayerFlag("BACK_PRESSED", 24);
        BACK_PRESSED = enumArray;
        enumArray = new LayerFlag("LOOPING_START", 25);
        LOOPING_START = enumArray;
        enumArray = new LayerFlag("BOTTOM_CONTROL", 26);
        BOTTOM_CONTROL = enumArray;
        enumArray = new LayerFlag("SUBTITLE_CONTROL", 27);
        SUBTITLE_CONTROL = enumArray;
        enumArray = new LayerFlag("DOWNLOAD_PROGRESS", 28);
        DOWNLOAD_PROGRESS = enumArray;
        enumArray = new LayerFlag("DOWNLOAD_SPEED", 29);
        DOWNLOAD_SPEED = enumArray;
        enumArray = new LayerFlag("DOWNLOAD_CALLBACK", 30);
        DOWNLOAD_CALLBACK = enumArray;
        enumArray = new LayerFlag("SHOW_TOAST", 31);
        SHOW_TOAST = enumArray;
        enumArray = new LayerFlag("REMOVE_TOAST", 32);
        REMOVE_TOAST = enumArray;
        enumArray = new LayerFlag("NETWORK_CHANGE", 33);
        NETWORK_CHANGE = enumArray;
        enumArray = new LayerFlag("PLAYER_TIMEOUT_TIPS", 34);
        PLAYER_TIMEOUT_TIPS = enumArray;
        enumArray = new LayerFlag("REQUEST_FORYOU", 35);
        REQUEST_FORYOU = enumArray;
        enumArray = new LayerFlag("SERIES_INIT", 36);
        SERIES_INIT = enumArray;
        enumArray = new LayerFlag("SERIES_EVENT", 37);
        SERIES_EVENT = enumArray;
        enumArray = new LayerFlag("SERIES_PLAY", 38);
        SERIES_PLAY = enumArray;
        enumArray = new LayerFlag("SERIES_LOCAL2NET", 39);
        SERIES_LOCAL2NET = enumArray;
        enumArray = new LayerFlag("UPDATE_SPEED", 40);
        UPDATE_SPEED = enumArray;
        enumArray = new LayerFlag("UPDATE_ROTATION", 41);
        UPDATE_ROTATION = enumArray;
        enumArray = new LayerFlag("RELEASE_PLAYER", 42);
        RELEASE_PLAYER = enumArray;
        enumArray = new LayerFlag("SHOW_FLOAT_2_WINDOW", 43);
        SHOW_FLOAT_2_WINDOW = enumArray;
        enumArray = new LayerFlag("INTO_PIP", 44);
        INTO_PIP = enumArray;
        enumArray = new LayerFlag("PLAYER_FOREGROUND", 45);
        PLAYER_FOREGROUND = enumArray;
        enumArray = new LayerFlag("FRAGMENT_PAUSE", 46);
        FRAGMENT_PAUSE = enumArray;
        enumArray = new LayerFlag("FRAGMENT_STOP", 47);
        FRAGMENT_STOP = enumArray;
        enumArray = new LayerFlag("FRAGMENT_RESUME", 48);
        FRAGMENT_RESUME = enumArray;
        enumArray = new LayerFlag("FRAGMENT_DESTROY", 49);
        FRAGMENT_DESTROY = enumArray;
        enumArray = LayerFlag.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LayerFlag() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LayerFlag valueOf(String string2) {
        return Enum.valueOf(LayerFlag.class, string2);
    }

    public static LayerFlag[] values() {
        return (LayerFlag[])$VALUES.clone();
    }
}

