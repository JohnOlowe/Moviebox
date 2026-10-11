/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.bean.StartRequestBean;
import com.transsnet.downloader.bean.StartlDownloadBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class StartRequestBean$a
implements Parcelable.Creator {
    public final StartRequestBean a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = StartlDownloadBean.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        object2 = new StartRequestBean((List)object);
        return object2;
    }

    public final StartRequestBean[] b(int n8) {
        return new StartRequestBean[n8];
    }
}

