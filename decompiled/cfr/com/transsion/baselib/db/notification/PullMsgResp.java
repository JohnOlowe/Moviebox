/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.MsgBean;
import com.transsion.baselib.db.notification.MsgConfig;
import com.transsion.baselib.db.notification.PullMsgResp$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PullMsgResp
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private MsgConfig config;
    private List items;
    private List seekingItems;

    static {
        PullMsgResp$a pullMsgResp$a = new PullMsgResp$a();
        CREATOR = pullMsgResp$a;
    }

    public PullMsgResp(List list2, MsgConfig msgConfig, List list3) {
        this.items = list2;
        this.config = msgConfig;
        this.seekingItems = list3;
    }

    public /* synthetic */ PullMsgResp(List list2, MsgConfig msgConfig, List list3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            list3 = null;
        }
        this(list2, msgConfig, list3);
    }

    public static /* synthetic */ PullMsgResp copy$default(PullMsgResp pullMsgResp, List list2, MsgConfig msgConfig, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = pullMsgResp.items;
        }
        if ((n9 = n8 & 2) != 0) {
            msgConfig = pullMsgResp.config;
        }
        if ((n8 &= 4) != 0) {
            list3 = pullMsgResp.seekingItems;
        }
        return pullMsgResp.copy(list2, msgConfig, list3);
    }

    public final List component1() {
        return this.items;
    }

    public final MsgConfig component2() {
        return this.config;
    }

    public final List component3() {
        return this.seekingItems;
    }

    public final PullMsgResp copy(List list2, MsgConfig msgConfig, List list3) {
        PullMsgResp pullMsgResp = new PullMsgResp(list2, msgConfig, list3);
        return pullMsgResp;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PullMsgResp;
        if (!bl2) {
            return false;
        }
        object = (PullMsgResp)object;
        Object object2 = this.items;
        Object object3 = ((PullMsgResp)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.config;
        object3 = ((PullMsgResp)object).config;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.seekingItems;
        object = ((PullMsgResp)object).seekingItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final MsgConfig getConfig() {
        return this.config;
    }

    public final List getItems() {
        return this.items;
    }

    public final List getSeekingItems() {
        return this.seekingItems;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.config;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MsgConfig)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.seekingItems;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setConfig(MsgConfig msgConfig) {
        this.config = msgConfig;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setSeekingItems(List list2) {
        this.seekingItems = list2;
    }

    public String toString() {
        List list2 = this.items;
        MsgConfig msgConfig = this.config;
        List list3 = this.seekingItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PullMsgResp(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", config=");
        stringBuilder.append(msgConfig);
        stringBuilder.append(", seekingItems=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        MsgBean msgBean;
        int n9;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.items;
        int n10 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                msgBean = (MsgBean)iterator.next();
                if (msgBean == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n10);
                msgBean.writeToParcel(parcel, n8);
            }
        }
        iterator = this.config;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((MsgConfig)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.seekingItems;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                msgBean = (MsgBean)iterator.next();
                if (msgBean == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n10);
                msgBean.writeToParcel(parcel, n8);
            }
        }
    }
}

