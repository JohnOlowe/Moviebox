/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.version.update.NoticeConfig;
import kotlin.jvm.internal.Intrinsics;

public final class NoticeConfig$a
implements Parcelable.Creator {
    public final NoticeConfig a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        float f9 = parcel.readFloat();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n9 = parcel.readInt();
        String string5 = parcel.readString();
        NoticeConfig noticeConfig = new NoticeConfig(n8, f9, string2, string3, string4, n9, string5);
        return noticeConfig;
    }

    public final NoticeConfig[] b(int n8) {
        return new NoticeConfig[n8];
    }
}

