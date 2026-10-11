/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.fission.WebViewCacheConfigData;
import kotlin.jvm.internal.Intrinsics;

public final class WebViewCacheConfigData$a
implements Parcelable.Creator {
    public final WebViewCacheConfigData a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        WebViewCacheConfigData webViewCacheConfigData = new WebViewCacheConfigData(string2, string3, (String)object);
        return webViewCacheConfigData;
    }

    public final WebViewCacheConfigData[] b(int n8) {
        return new WebViewCacheConfigData[n8];
    }
}

