/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.StartDownloadBean;
import com.transsion.shorttv_pugc.bean.StartRequestBean$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class StartRequestBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;

    static {
        StartRequestBean$a startRequestBean$a = new StartRequestBean$a();
        CREATOR = startRequestBean$a;
    }

    public StartRequestBean(List list2) {
        this.items = list2;
    }

    public static /* synthetic */ StartRequestBean copy$default(StartRequestBean startRequestBean, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = startRequestBean.items;
        }
        return startRequestBean.copy(list2);
    }

    public final List component1() {
        return this.items;
    }

    public final StartRequestBean copy(List list2) {
        StartRequestBean startRequestBean = new StartRequestBean(list2);
        return startRequestBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof StartRequestBean;
        if (!bl2) {
            return false;
        }
        object = (StartRequestBean)object;
        List list2 = this.items;
        object = ((StartRequestBean)object).items;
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
        stringBuilder.append("StartRequestBean(items=");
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
                StartDownloadBean startDownloadBean = (StartDownloadBean)object.next();
                startDownloadBean.writeToParcel(parcel, n8);
            }
        }
    }
}

