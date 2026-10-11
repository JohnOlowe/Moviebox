/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayListBean$a;
import com.transsion.moviedetailapi.bean.PlayListItem;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;
    private String version;

    static {
        PlayListBean$a playListBean$a = new PlayListBean$a();
        CREATOR = playListBean$a;
    }

    public PlayListBean(List list2, Pager pager, String string2) {
        this.items = list2;
        this.pager = pager;
        this.version = string2;
    }

    public static /* synthetic */ PlayListBean copy$default(PlayListBean playListBean, List list2, Pager pager, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = playListBean.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = playListBean.pager;
        }
        if ((n8 &= 4) != 0) {
            string2 = playListBean.version;
        }
        return playListBean.copy(list2, pager, string2);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final String component3() {
        return this.version;
    }

    public final PlayListBean copy(List list2, Pager pager, String string2) {
        PlayListBean playListBean = new PlayListBean(list2, pager, string2);
        return playListBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayListBean;
        if (!bl2) {
            return false;
        }
        object = (PlayListBean)object;
        Object object2 = this.items;
        Object object3 = ((PlayListBean)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((PlayListBean)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object = ((PlayListBean)object).version;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final String getVersion() {
        return this.version;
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
        object = this.version;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        String string2 = this.version;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayListBean(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", version=");
        stringBuilder.append(string2);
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
                PlayListItem playListItem = (PlayListItem)object2.next();
                playListItem.writeToParcel(parcel, n8);
            }
        }
        object = this.pager;
        parcel.writeSerializable((Serializable)object);
        object = this.version;
        parcel.writeString((String)object);
    }
}

