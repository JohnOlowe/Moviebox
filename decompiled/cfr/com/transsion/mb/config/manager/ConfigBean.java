/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.manager.ConfigBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigBean
implements Parcelable {
    public static final ConfigBean$a CREATOR;
    private boolean hasUpdate;
    private boolean isFirebase;
    private String key;
    private String ops;
    private String value;

    static {
        ConfigBean$a configBean$a;
        CREATOR = configBean$a = new ConfigBean$a(null);
    }

    public ConfigBean() {
    }

    public ConfigBean(Parcel object) {
        String string2;
        Intrinsics.h(object, "parcel");
        this();
        this.key = string2 = ((Parcel)object).readString();
        this.ops = string2 = ((Parcel)object).readString();
        this.value = object = ((Parcel)object).readString();
    }

    public int describeContents() {
        return 0;
    }

    public final boolean getHasUpdate() {
        return this.hasUpdate;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isFirebase() {
        return this.isFirebase;
    }

    public final void setFirebase(boolean bl) {
        this.isFirebase = bl;
    }

    public final void setHasUpdate(boolean bl) {
        this.hasUpdate = bl;
    }

    public final void setKey(String string2) {
        this.key = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setValue(String string2) {
        this.value = string2;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "parcel");
        String string2 = this.key;
        parcel.writeString(string2);
        string2 = this.ops;
        parcel.writeString(string2);
        string2 = this.value;
        parcel.writeString(string2);
    }
}

