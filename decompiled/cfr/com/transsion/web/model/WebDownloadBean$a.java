/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.web.model.WebDownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class WebDownloadBean$a
implements Parcelable.Creator {
    public final WebDownloadBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        WebDownloadBean webDownloadBean = new WebDownloadBean(string2, string3, string4, (String)object);
        return webDownloadBean;
    }

    public final WebDownloadBean[] b(int n8) {
        return new WebDownloadBean[n8];
    }
}

