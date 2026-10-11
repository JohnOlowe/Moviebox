/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;

public abstract class UGCVideoDialogPlayListTabFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        UGCVideoPlayFrom uGCVideoPlayFrom;
        int n10 = UGCVideoPlayFrom.values().length;
        int[] nArray = new int[n10];
        try {
            uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
            n9 = uGCVideoPlayFrom.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO;
            n9 = uGCVideoPlayFrom.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

