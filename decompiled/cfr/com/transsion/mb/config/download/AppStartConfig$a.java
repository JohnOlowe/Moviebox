/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.AppStartConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AppStartConfig$a
implements Parcelable.Creator {
    private AppStartConfig$a() {
    }

    public /* synthetic */ AppStartConfig$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AppStartConfig a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        AppStartConfig appStartConfig = new AppStartConfig(parcel);
        return appStartConfig;
    }

    public AppStartConfig[] b(int n8) {
        return new AppStartConfig[n8];
    }
}

