/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuBean;
import com.transsion.payment.lib.bean.SkuData$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SkuData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List skuList;

    static {
        SkuData$a skuData$a = new SkuData$a();
        CREATOR = skuData$a;
    }

    public SkuData(List list2) {
        this.skuList = list2;
    }

    public static /* synthetic */ SkuData copy$default(SkuData skuData, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = skuData.skuList;
        }
        return skuData.copy(list2);
    }

    public final List component1() {
        return this.skuList;
    }

    public final SkuData copy(List list2) {
        SkuData skuData = new SkuData(list2);
        return skuData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuData;
        if (!bl2) {
            return false;
        }
        object = (SkuData)object;
        List list2 = this.skuList;
        object = ((SkuData)object).skuList;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getSkuList() {
        return this.skuList;
    }

    public int hashCode() {
        int n8;
        List list2 = this.skuList;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public final void setSkuList(List list2) {
        this.skuList = list2;
    }

    public String toString() {
        List list2 = this.skuList;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuData(skuList=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.skuList;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                SkuBean skuBean = (SkuBean)object.next();
                skuBean.writeToParcel(parcel, n8);
            }
        }
    }
}

