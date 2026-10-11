/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.manager.UGCStartDownloadBean;
import com.transsnet.downloader.manager.UGCStartRequestBean$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCStartRequestBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;

    static {
        UGCStartRequestBean$a uGCStartRequestBean$a = new UGCStartRequestBean$a();
        CREATOR = uGCStartRequestBean$a;
    }

    public UGCStartRequestBean(List list2) {
        this.items = list2;
    }

    public static /* synthetic */ UGCStartRequestBean copy$default(UGCStartRequestBean uGCStartRequestBean, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = uGCStartRequestBean.items;
        }
        return uGCStartRequestBean.copy(list2);
    }

    public final List component1() {
        return this.items;
    }

    public final UGCStartRequestBean copy(List list2) {
        UGCStartRequestBean uGCStartRequestBean = new UGCStartRequestBean(list2);
        return uGCStartRequestBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCStartRequestBean;
        if (!bl2) {
            return false;
        }
        object = (UGCStartRequestBean)object;
        List list2 = this.items;
        object = ((UGCStartRequestBean)object).items;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public String toString() {
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCStartRequestBean(items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                UGCStartDownloadBean uGCStartDownloadBean = (UGCStartDownloadBean)object.next();
                uGCStartDownloadBean.writeToParcel(parcel, n8);
            }
        }
    }
}

