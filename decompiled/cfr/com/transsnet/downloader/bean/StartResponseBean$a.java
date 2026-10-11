/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.bean.StartResponseBean;
import kotlin.jvm.internal.Intrinsics;

public final class StartResponseBean$a
implements Parcelable.Creator {
    public final StartResponseBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        StartResponseBean startResponseBean = new StartResponseBean((Integer)object);
        return startResponseBean;
    }

    public final StartResponseBean[] b(int n8) {
        return new StartResponseBean[n8];
    }
}

