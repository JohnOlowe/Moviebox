/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView$MicState;

public abstract class SpeechRecognizerVolumeCircleView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        SpeechRecognizerVolumeCircleView$MicState speechRecognizerVolumeCircleView$MicState;
        int n10 = SpeechRecognizerVolumeCircleView$MicState.values().length;
        int[] nArray = new int[n10];
        try {
            speechRecognizerVolumeCircleView$MicState = SpeechRecognizerVolumeCircleView$MicState.LOADING;
            n9 = speechRecognizerVolumeCircleView$MicState.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            speechRecognizerVolumeCircleView$MicState = SpeechRecognizerVolumeCircleView$MicState.ACTIVE;
            n9 = speechRecognizerVolumeCircleView$MicState.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

