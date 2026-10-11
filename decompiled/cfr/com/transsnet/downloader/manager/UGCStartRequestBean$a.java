/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.manager.UGCStartDownloadBean;
import com.transsnet.downloader.manager.UGCStartRequestBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCStartRequestBean$a
implements Parcelable.Creator {
    public final UGCStartRequestBean a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = UGCStartDownloadBean.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        object2 = new UGCStartRequestBean((List)object);
        return object2;
    }

    public final UGCStartRequestBean[] b(int n8) {
        return new UGCStartRequestBean[n8];
    }
}

