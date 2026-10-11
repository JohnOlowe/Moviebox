/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoHashTag$a
implements Parcelable.Creator {
    public final UGCVideoHashTag a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        UGCVideoHashTag uGCVideoHashTag = new UGCVideoHashTag(string2, string3, string4, string5, string6);
        return uGCVideoHashTag;
    }

    public final UGCVideoHashTag[] b(int n8) {
        return new UGCVideoHashTag[n8];
    }
}

