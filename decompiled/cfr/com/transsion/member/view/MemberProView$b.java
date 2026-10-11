/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.memberapi.MemberSource;

public abstract class MemberProView$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        MemberSource memberSource;
        int n10 = MemberSource.values().length;
        int[] nArray = new int[n10];
        try {
            memberSource = MemberSource.SOURCE_LANDSCAPE_PLAY;
            n9 = memberSource.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            memberSource = MemberSource.SOURCE_HDDL;
            n9 = memberSource.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            memberSource = MemberSource.SOURCE_AD_DIALOG;
            n9 = memberSource.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            memberSource = MemberSource.SOURCE_DOWNLOAD_DIALOG;
            n9 = memberSource.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            memberSource = MemberSource.SOURCE_OTHER_DOWNLOAD_DIALOG;
            n9 = memberSource.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            memberSource = MemberSource.SOURCE_MULTI_DL;
            n9 = memberSource.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

