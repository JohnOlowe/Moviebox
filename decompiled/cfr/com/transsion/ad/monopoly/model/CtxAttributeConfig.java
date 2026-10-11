/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.CtxAttributeConfig$a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CtxAttributeConfig
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List attrs;

    static {
        CtxAttributeConfig$a ctxAttributeConfig$a = new CtxAttributeConfig$a();
        CREATOR = ctxAttributeConfig$a;
    }

    public CtxAttributeConfig() {
        this(null, 1, null);
    }

    public CtxAttributeConfig(List list2) {
        this.attrs = list2;
    }

    public /* synthetic */ CtxAttributeConfig(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ CtxAttributeConfig copy$default(CtxAttributeConfig ctxAttributeConfig, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = ctxAttributeConfig.attrs;
        }
        return ctxAttributeConfig.copy(list2);
    }

    public final List component1() {
        return this.attrs;
    }

    public final CtxAttributeConfig copy(List list2) {
        CtxAttributeConfig ctxAttributeConfig = new CtxAttributeConfig(list2);
        return ctxAttributeConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CtxAttributeConfig;
        if (!bl2) {
            return false;
        }
        object = (CtxAttributeConfig)object;
        List list2 = this.attrs;
        object = ((CtxAttributeConfig)object).attrs;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getAttrs() {
        return this.attrs;
    }

    public int hashCode() {
        int n8;
        List list2 = this.attrs;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.attrs;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CtxAttributeConfig(attrs=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        List list2 = this.attrs;
        parcel.writeStringList(list2);
    }
}

