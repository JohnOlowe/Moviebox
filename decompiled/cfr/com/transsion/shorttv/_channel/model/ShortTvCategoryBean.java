/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean$a;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv.bean.Pager;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvCategoryBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String desc;
    private List list;
    private String ops;
    private Pager pager;

    static {
        ShortTvCategoryBean$a shortTvCategoryBean$a = new ShortTvCategoryBean$a();
        CREATOR = shortTvCategoryBean$a;
    }

    public ShortTvCategoryBean(String string2, List list2, Pager pager, String string3) {
        Intrinsics.h(string3, "ops");
        this.desc = string2;
        this.list = list2;
        this.pager = pager;
        this.ops = string3;
    }

    public static /* synthetic */ ShortTvCategoryBean copy$default(ShortTvCategoryBean shortTvCategoryBean, String string2, List list2, Pager pager, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shortTvCategoryBean.desc;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = shortTvCategoryBean.list;
        }
        if ((n9 = n8 & 4) != 0) {
            pager = shortTvCategoryBean.pager;
        }
        if ((n8 &= 8) != 0) {
            string3 = shortTvCategoryBean.ops;
        }
        return shortTvCategoryBean.copy(string2, list2, pager, string3);
    }

    public final String component1() {
        return this.desc;
    }

    public final List component2() {
        return this.list;
    }

    public final Pager component3() {
        return this.pager;
    }

    public final String component4() {
        return this.ops;
    }

    public final ShortTvCategoryBean copy(String string2, List list2, Pager pager, String string3) {
        Intrinsics.h(string3, "ops");
        ShortTvCategoryBean shortTvCategoryBean = new ShortTvCategoryBean(string2, list2, pager, string3);
        return shortTvCategoryBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvCategoryBean;
        if (!bl2) {
            return false;
        }
        object = (ShortTvCategoryBean)object;
        Object object2 = this.desc;
        Object object3 = ((ShortTvCategoryBean)object).desc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.list;
        object3 = ((ShortTvCategoryBean)object).list;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((ShortTvCategoryBean)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((ShortTvCategoryBean)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List getList() {
        return this.list;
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
        String string2 = this.desc;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.list;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pager;
        if (object != null) {
            n10 = ((Pager)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.ops.hashCode();
        return n9 + n10;
    }

    public final void setDesc(String string2) {
        this.desc = string2;
    }

    public final void setList(List list2) {
        this.list = list2;
    }

    public final void setOps(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.ops = string2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        String string2 = this.desc;
        List list2 = this.list;
        Pager pager = this.pager;
        String string3 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvCategoryBean(desc=");
        stringBuilder.append(string2);
        stringBuilder.append(", list=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Object object;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.desc;
        parcel.writeString((String)((Object)iterator));
        iterator = this.list;
        if (iterator == null) {
            n8 = 0;
            object = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                ShortTvCategoryItemBean shortTvCategoryItemBean = (ShortTvCategoryItemBean)iterator.next();
                shortTvCategoryItemBean.writeToParcel(parcel, n8);
            }
        }
        object = this.pager;
        parcel.writeSerializable((Serializable)object);
        object = this.ops;
        parcel.writeString((String)object);
    }
}

