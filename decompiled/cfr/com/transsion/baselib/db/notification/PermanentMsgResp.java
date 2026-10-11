/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.PermanentMsgBean;
import com.transsion.baselib.db.notification.PermanentMsgResp$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentMsgResp
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Boolean enable;
    private List items;

    static {
        PermanentMsgResp$a permanentMsgResp$a = new PermanentMsgResp$a();
        CREATOR = permanentMsgResp$a;
    }

    public PermanentMsgResp(Boolean bl, List list2) {
        this.enable = bl;
        this.items = list2;
    }

    public static /* synthetic */ PermanentMsgResp copy$default(PermanentMsgResp permanentMsgResp, Boolean bl, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = permanentMsgResp.enable;
        }
        if ((n8 &= 2) != 0) {
            list2 = permanentMsgResp.items;
        }
        return permanentMsgResp.copy(bl, list2);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final List component2() {
        return this.items;
    }

    public final PermanentMsgResp copy(Boolean bl, List list2) {
        PermanentMsgResp permanentMsgResp = new PermanentMsgResp(bl, list2);
        return permanentMsgResp;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PermanentMsgResp;
        if (!bl2) {
            return false;
        }
        object = (PermanentMsgResp)object;
        Object object2 = this.enable;
        Boolean bl3 = ((PermanentMsgResp)object).enable;
        bl2 = Intrinsics.c(object2, bl3);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((PermanentMsgResp)object).items;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.enable;
        int n9 = 0;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        List list2 = this.items;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public final void setEnable(Boolean bl) {
        this.enable = bl;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public String toString() {
        Boolean bl = this.enable;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PermanentMsgResp(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.enable;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = ((Boolean)((Object)iterator)).booleanValue();
            parcel.writeInt(n10);
        }
        iterator = this.items;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n11 = iterator.size();
            parcel.writeInt(n11);
            iterator = iterator.iterator();
            while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                PermanentMsgBean permanentMsgBean = (PermanentMsgBean)iterator.next();
                if (permanentMsgBean == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n9);
                permanentMsgBean.writeToParcel(parcel, n8);
            }
        }
    }
}

