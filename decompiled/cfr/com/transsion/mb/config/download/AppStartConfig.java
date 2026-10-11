/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonArray;
import com.transsion.mb.config.download.AppStartConfig$a;
import kotlin.jvm.internal.Intrinsics;

public final class AppStartConfig
implements Parcelable {
    public static final AppStartConfig$a CREATOR;
    private JsonArray items;
    private String version;

    static {
        AppStartConfig$a appStartConfig$a;
        CREATOR = appStartConfig$a = new AppStartConfig$a(null);
    }

    public AppStartConfig() {
    }

    public AppStartConfig(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        this();
    }

    public int describeContents() {
        return 0;
    }

    public final JsonArray getItems() {
        return this.items;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setItems(JsonArray jsonArray) {
        this.items = jsonArray;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "parcel");
    }
}

