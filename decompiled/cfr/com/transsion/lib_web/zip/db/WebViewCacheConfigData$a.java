/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData;
import kotlin.jvm.internal.Intrinsics;

public final class WebViewCacheConfigData$a
implements Parcelable.Creator {
    public final WebViewCacheConfigData a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        int n8 = parcel.readInt();
        String string6 = parcel.readString();
        WebViewCacheConfigData webViewCacheConfigData = new WebViewCacheConfigData(string2, string3, string4, string5, n8, string6);
        return webViewCacheConfigData;
    }

    public final WebViewCacheConfigData[] b(int n8) {
        return new WebViewCacheConfigData[n8];
    }
}

