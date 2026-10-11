/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.OperatingResp$a;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingResp
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private transient boolean isCache;
    private List items;
    private String ops;
    private transient String sourceFrom;
    private String version;

    static {
        OperatingResp$a operatingResp$a = new OperatingResp$a();
        CREATOR = operatingResp$a;
    }

    public OperatingResp() {
        this(null, null, null, null, 15, null);
    }

    public OperatingResp(List list2, String string2, String string3, String string4) {
        Intrinsics.h(string4, "sourceFrom");
        this.items = list2;
        this.version = string2;
        this.ops = string3;
        this.sourceFrom = string4;
    }

    public /* synthetic */ OperatingResp(List list2, String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = "";
        }
        this(list2, string2, string3, string4);
    }

    public static /* synthetic */ OperatingResp copy$default(OperatingResp operatingResp, List list2, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = operatingResp.items;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = operatingResp.version;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = operatingResp.ops;
        }
        if ((n8 &= 8) != 0) {
            string4 = operatingResp.sourceFrom;
        }
        return operatingResp.copy(list2, string2, string3, string4);
    }

    public final List component1() {
        return this.items;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.ops;
    }

    public final String component4() {
        return this.sourceFrom;
    }

    public final OperatingResp copy(List list2, String string2, String string3, String string4) {
        Intrinsics.h(string4, "sourceFrom");
        OperatingResp operatingResp = new OperatingResp(list2, string2, string3, string4);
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
        Object object2 = this.items;
        Object object3 = ((OperatingResp)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((OperatingResp)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((OperatingResp)object).ops;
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List getBanners() {
        boolean bl;
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object2 = null;
                        try {
                            object = Result.Companion;
                            object = this.items;
                            if (object == null) break block3;
                            bl = false;
                            object = object.get(0);
                            if ((object = (OperateItem)object) == null || (object = ((OperateItem)object).getBanner()) == null) break block3;
                            object = ((BannerBean)object).getBanners();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        bl = Result.isFailure-impl(object);
        if (bl) {
            return (List)object2;
        }
        object2 = object;
        return (List)object2;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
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
        String string2 = this.version;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.ops;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.sourceFrom.hashCode();
        return n9 + n10;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final void setCache(boolean bl) {
        this.isCache = bl;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSourceFrom(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.sourceFrom = string2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.version;
        String string3 = this.ops;
        String string4 = this.sourceFrom;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OperatingResp(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", version=");
        stringBuilder.append(string2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(", sourceFrom=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                OperateItem operateItem = (OperateItem)object.next();
                operateItem.writeToParcel(parcel, n8);
            }
        }
        string2 = this.version;
        parcel.writeString(string2);
        string2 = this.ops;
        parcel.writeString(string2);
        string2 = this.sourceFrom;
        parcel.writeString(string2);
    }
}

