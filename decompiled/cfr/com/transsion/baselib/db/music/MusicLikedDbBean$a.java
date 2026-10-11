/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.music;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedDbBean$a
implements Parcelable.Creator {
    public final MusicLikedDbBean a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        int n8 = parcel.readInt();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        long l8 = parcel.readLong();
        MusicLikedDbBean musicLikedDbBean = new MusicLikedDbBean(string2, string3, string4, string5, string6, string7, n8, string8, string9, string10, l8);
        return musicLikedDbBean;
    }

    public final MusicLikedDbBean[] b(int n8) {
        return new MusicLikedDbBean[n8];
    }
}

