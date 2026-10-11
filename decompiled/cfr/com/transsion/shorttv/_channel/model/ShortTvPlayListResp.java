/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvPlayListResp$a;
import com.transsion.shorttv.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvPlayListResp
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String ops;
    private Pager pager;
    private Boolean showRank;
    private List staffs;
    private List subjects;
    private String title;

    static {
        ShortTvPlayListResp$a shortTvPlayListResp$a = new ShortTvPlayListResp$a();
        CREATOR = shortTvPlayListResp$a;
    }

    public ShortTvPlayListResp(Pager pager, Boolean bl, List list2, List list3, String string2, String string3) {
        this.pager = pager;
        this.showRank = bl;
        this.staffs = list2;
        this.subjects = list3;
        this.title = string2;
        this.ops = string3;
    }

    public static /* synthetic */ ShortTvPlayListResp copy$default(ShortTvPlayListResp shortTvPlayListResp, Pager pager, Boolean object, List object2, List object3, String object4, String object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = shortTvPlayListResp.pager;
        }
        if ((n9 = n8 & 2) != 0) {
            object = shortTvPlayListResp.showRank;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = shortTvPlayListResp.staffs;
        }
        List list2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = shortTvPlayListResp.subjects;
        }
        List list3 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = shortTvPlayListResp.title;
        }
        String string2 = object4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object5 = shortTvPlayListResp.ops;
        }
        String string3 = object5;
        object = shortTvPlayListResp;
        object2 = pager;
        object3 = object6;
        object4 = list2;
        object5 = list3;
        object6 = string3;
        return shortTvPlayListResp.copy(pager, (Boolean)object3, list2, list3, string2, string3);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final Boolean component2() {
        return this.showRank;
    }

    public final List component3() {
        return this.staffs;
    }

    public final List component4() {
        return this.subjects;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.ops;
    }

    public final ShortTvPlayListResp copy(Pager pager, Boolean bl, List list2, List list3, String string2, String string3) {
        ShortTvPlayListResp shortTvPlayListResp = new ShortTvPlayListResp(pager, bl, list2, list3, string2, string3);
        return shortTvPlayListResp;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvPlayListResp;
        if (!bl2) {
            return false;
        }
        object = (ShortTvPlayListResp)object;
        Object object2 = this.pager;
        Object object3 = ((ShortTvPlayListResp)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showRank;
        object3 = ((ShortTvPlayListResp)object).showRank;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staffs;
        object3 = ((ShortTvPlayListResp)object).staffs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object3 = ((ShortTvPlayListResp)object).subjects;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((ShortTvPlayListResp)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((ShortTvPlayListResp)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Boolean getShowRank() {
        return this.showRank;
    }

    public final List getStaffs() {
        return this.staffs;
    }

    public final List getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        Pager pager = this.pager;
        int n10 = 0;
        if (pager == null) {
            n9 = 0;
            pager = null;
        } else {
            n9 = pager.hashCode();
        }
        n9 *= 31;
        Object object = this.showRank;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.staffs;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setShowRank(Boolean bl) {
        this.showRank = bl;
    }

    public final void setStaffs(List list2) {
        this.staffs = list2;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        Pager pager = this.pager;
        Boolean bl = this.showRank;
        List list2 = this.staffs;
        List list3 = this.subjects;
        String string2 = this.title;
        String string3 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvPlayListResp(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", showRank=");
        stringBuilder.append(bl);
        stringBuilder.append(", staffs=");
        stringBuilder.append(list2);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list3);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.pager;
        parcel.writeSerializable((Serializable)object);
        object = this.showRank;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.staffs;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)object.next();
                parcel.writeSerializable(serializable);
            }
        }
        object = this.subjects;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)object.next();
                parcel.writeSerializable(serializable);
            }
        }
        object = this.title;
        parcel.writeString((String)object);
        object = this.ops;
        parcel.writeString((String)object);
    }
}

