/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.hashtag;

import com.transsion.home.hashtag.model.HashTagItemType;

public abstract class a$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        HashTagItemType hashTagItemType;
        int n10 = HashTagItemType.values().length;
        int[] nArray = new int[n10];
        try {
            hashTagItemType = HashTagItemType.TAGS;
            n9 = hashTagItemType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            hashTagItemType = HashTagItemType.HASHTAG_CARD;
            n9 = hashTagItemType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

