/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.share;

import com.transsion.share.bean.PostType;
import com.transsion.share.bean.ShareType;

public abstract class ShareDialogFragment$b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        PostType postType;
        int n8;
        Enum enum_;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14 = ShareType.values().length;
        int[] nArray = new int[n14];
        int n15 = 1;
        try {
            ShareType shareType = ShareType.DELETE;
            n13 = shareType.ordinal();
            nArray[n13] = n15;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n13 = 2;
        try {
            ShareType shareType = ShareType.DOWNLOAD;
            n12 = shareType.ordinal();
            nArray[n12] = n13;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n12 = 3;
        try {
            ShareType shareType = ShareType.COPY_LINK;
            n11 = shareType.ordinal();
            nArray[n11] = n12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n11 = 4;
        try {
            ShareType shareType = ShareType.WHATSAPP;
            n10 = shareType.ordinal();
            nArray[n10] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n10 = 5;
        try {
            ShareType shareType = ShareType.TELEGRAM;
            n9 = shareType.ordinal();
            nArray[n9] = n10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n9 = 6;
        try {
            enum_ = ShareType.CHECKOUT;
            n8 = enum_.ordinal();
            nArray[n8] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        n14 = PostType.values().length;
        nArray = new int[n14];
        try {
            enum_ = PostType.POST_TYPE;
            n8 = enum_.ordinal();
            nArray[n8] = n15;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.SUBJECT_TYPE;
            n15 = postType.ordinal();
            nArray[n15] = n13;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.GROUP_TYPE;
            n15 = postType.ordinal();
            nArray[n15] = n12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.STAFF_TYPE;
            n15 = postType.ordinal();
            nArray[n15] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.SHORT_TV_TYPE;
            n15 = postType.ordinal();
            nArray[n15] = n10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.LIVE_TYPE;
            n15 = postType.ordinal();
            nArray[n15] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.UGC_VIDEO;
            n15 = postType.ordinal();
            nArray[n15] = n13 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            postType = PostType.UGC_SHORT_TV;
            n15 = postType.ordinal();
            nArray[n15] = n13 = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        b = nArray;
    }
}

