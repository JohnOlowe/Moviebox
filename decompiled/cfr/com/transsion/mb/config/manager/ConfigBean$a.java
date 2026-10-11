/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigBean$a
implements Parcelable.Creator {
    private ConfigBean$a() {
    }

    public /* synthetic */ ConfigBean$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ConfigBean a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        ConfigBean configBean = new ConfigBean(parcel);
        return configBean;
    }

    public ConfigBean[] b(int n8) {
        return new ConfigBean[n8];
    }
}

