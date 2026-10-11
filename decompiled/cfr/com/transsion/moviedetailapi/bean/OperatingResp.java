/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.OperatingResp$a;
import com.transsion.moviedetailapi.bean.PlayListItemBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingResp
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List playList;
    private transient String sourceFrom;
    private String version;

    static {
        OperatingResp$a operatingResp$a = new OperatingResp$a();
        CREATOR = operatingResp$a;
    }

    public OperatingResp() {
        this(null, null, null, 7, null);
    }

    public OperatingResp(String string2, List list2, String string3) {
        Intrinsics.h(string3, "sourceFrom");
        this.version = string2;
        this.playList = list2;
        this.sourceFrom = string3;
    }

    public /* synthetic */ OperatingResp(String string2, List list2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = null;
        }
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        this(string2, list2, string3);
    }

    public static /* synthetic */ OperatingResp copy$default(OperatingResp operatingResp, String string2, List list2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = operatingResp.version;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = operatingResp.playList;
        }
        if ((n8 &= 4) != 0) {
            string3 = operatingResp.sourceFrom;
        }
        return operatingResp.copy(string2, list2, string3);
    }

    public final String component1() {
        return this.version;
    }

    public final List component2() {
        return this.playList;
    }

    public final String component3() {
        return this.sourceFrom;
    }

    public final OperatingResp copy(String string2, List list2, String string3) {
        Intrinsics.h(string3, "sourceFrom");
        OperatingResp operatingResp = new OperatingResp(string2, list2, string3);
        return operatingResp;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof OperatingResp;
        if (!bl2) {
            return false;
        }
        object = (OperatingResp)object;
        Object object2 = this.version;
        Object object3 = ((OperatingResp)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.playList;
        object3 = ((OperatingResp)object).playList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sourceFrom;
        object = ((OperatingResp)object).sourceFrom;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getPlayList() {
        return this.playList;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        String string2 = this.version;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.playList;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.sourceFrom.hashCode();
        return n8 + n9;
    }

    public final void setPlayList(List list2) {
        this.playList = list2;
    }

    public final void setSourceFrom(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.sourceFrom = string2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        String string2 = this.version;
        List list2 = this.playList;
        String string3 = this.sourceFrom;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OperatingResp(version=");
        stringBuilder.append(string2);
        stringBuilder.append(", playList=");
        stringBuilder.append(list2);
        stringBuilder.append(", sourceFrom=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.version;
        parcel.writeString((String)((Object)iterator));
        iterator = this.playList;
        if (iterator == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                PlayListItemBean playListItemBean = (PlayListItemBean)iterator.next();
                playListItemBean.writeToParcel(parcel, n8);
            }
        }
        string2 = this.sourceFrom;
        parcel.writeString(string2);
    }
}

