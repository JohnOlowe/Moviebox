/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList$a;
import com.transsion.shorttv_pugc.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoList
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String corner;
    private boolean isLoadDown;
    private List items;
    private String ops;
    private Pager pager;

    static {
        ShorttvModel$UGCVideoList$a shorttvModel$UGCVideoList$a = new ShorttvModel$UGCVideoList$a();
        CREATOR = shorttvModel$UGCVideoList$a;
    }

    public ShorttvModel$UGCVideoList(List list2, Pager pager, String string2, String string3) {
        this.items = list2;
        this.pager = pager;
        this.ops = string2;
        this.corner = string3;
    }

    public static /* synthetic */ ShorttvModel$UGCVideoList copy$default(ShorttvModel$UGCVideoList shorttvModel$UGCVideoList, List list2, Pager pager, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = shorttvModel$UGCVideoList.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = shorttvModel$UGCVideoList.pager;
        }
        if ((n9 = n8 & 4) != 0) {
            string2 = shorttvModel$UGCVideoList.ops;
        }
        if ((n8 &= 8) != 0) {
            string3 = shorttvModel$UGCVideoList.corner;
        }
        return shorttvModel$UGCVideoList.copy(list2, pager, string2, string3);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final String component3() {
        return this.ops;
    }

    public final String component4() {
        return this.corner;
    }

    public final ShorttvModel$UGCVideoList copy(List list2, Pager pager, String string2, String string3) {
        ShorttvModel$UGCVideoList shorttvModel$UGCVideoList = new ShorttvModel$UGCVideoList(list2, pager, string2, string3);
        return shorttvModel$UGCVideoList;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$UGCVideoList;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$UGCVideoList)object;
        Object object2 = this.items;
        Object object3 = ((ShorttvModel$UGCVideoList)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((ShorttvModel$UGCVideoList)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((ShorttvModel$UGCVideoList)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.corner;
        object = ((ShorttvModel$UGCVideoList)object).corner;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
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
        Object object = this.pager;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Pager)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.corner;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isLoadDown() {
        return this.isLoadDown;
    }

    public final void setCorner(String string2) {
        this.corner = string2;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setLoadDown(boolean bl) {
        this.isLoadDown = bl;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        String string2 = this.ops;
        String string3 = this.corner;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoList(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", ops=");
        stringBuilder.append(string2);
        stringBuilder.append(", corner=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Object object;
        Intrinsics.h(parcel, "dest");
        Object object2 = this.items;
        if (object2 == null) {
            n8 = 0;
            object = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object2.next();
                shorttvModel$UGCVideo.writeToParcel(parcel, n8);
            }
        }
        object = this.pager;
        parcel.writeSerializable((Serializable)object);
        object = this.ops;
        parcel.writeString((String)object);
        object = this.corner;
        parcel.writeString((String)object);
    }
}

