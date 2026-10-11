/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.manager.UGCStartDownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class UGCStartDownloadBean$a
implements Parcelable.Creator {
    public final UGCStartDownloadBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        UGCStartDownloadBean uGCStartDownloadBean = new UGCStartDownloadBean(string2, string3, (String)object);
        return uGCStartDownloadBean;
    }

    public final UGCStartDownloadBean[] b(int n8) {
        return new UGCStartDownloadBean[n8];
    }
}

