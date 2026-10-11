/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SpeechRecognizerVolumeCircleView$MicState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpeechRecognizerVolumeCircleView$MicState[] $VALUES;
    public static final /* enum */ SpeechRecognizerVolumeCircleView$MicState ACTIVE;
    public static final /* enum */ SpeechRecognizerVolumeCircleView$MicState LOADING;
    public static final /* enum */ SpeechRecognizerVolumeCircleView$MicState NORMAL;

    private static final /* synthetic */ SpeechRecognizerVolumeCircleView$MicState[] $values() {
        SpeechRecognizerVolumeCircleView$MicState speechRecognizerVolumeCircleView$MicState = NORMAL;
        speechRecognizerVolumeCircleView$MicState = ACTIVE;
        speechRecognizerVolumeCircleView$MicState = LOADING;
        SpeechRecognizerVolumeCircleView$MicState[] speechRecognizerVolumeCircleView$MicStateArray = new SpeechRecognizerVolumeCircleView$MicState[]{speechRecognizerVolumeCircleView$MicState, speechRecognizerVolumeCircleView$MicState, speechRecognizerVolumeCircleView$MicState};
        return speechRecognizerVolumeCircleView$MicStateArray;
    }

    static {
        Enum[] enumArray = new SpeechRecognizerVolumeCircleView$MicState("NORMAL", 0);
        NORMAL = enumArray;
        enumArray = new SpeechRecognizerVolumeCircleView$MicState("ACTIVE", 1);
        ACTIVE = enumArray;
        enumArray = new SpeechRecognizerVolumeCircleView$MicState("LOADING", 2);
        LOADING = enumArray;
        enumArray = SpeechRecognizerVolumeCircleView$MicState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SpeechRecognizerVolumeCircleView$MicState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SpeechRecognizerVolumeCircleView$MicState valueOf(String string2) {
        return Enum.valueOf(SpeechRecognizerVolumeCircleView$MicState.class, string2);
    }

    public static SpeechRecognizerVolumeCircleView$MicState[] values() {
        return (SpeechRecognizerVolumeCircleView$MicState[])$VALUES.clone();
    }
}

