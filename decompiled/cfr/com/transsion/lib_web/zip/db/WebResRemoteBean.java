/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.lib_web.zip.db.WebResRemoteBean$a;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class WebResRemoteBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String lastUpdateTime;
    private final List list;

    static {
        WebResRemoteBean$a webResRemoteBean$a = new WebResRemoteBean$a();
        CREATOR = webResRemoteBean$a;
    }

    public WebResRemoteBean() {
        this(null, null, 3, null);
    }

    public WebResRemoteBean(List list2, String string2) {
        this.list = list2;
        this.lastUpdateTime = string2;
    }

    public /* synthetic */ WebResRemoteBean(List list2, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        this(list2, string2);
    }

    public static /* synthetic */ WebResRemoteBean copy$default(WebResRemoteBean webResRemoteBean, List list2, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = webResRemoteBean.list;
        }
        if ((n8 &= 2) != 0) {
            string2 = webResRemoteBean.lastUpdateTime;
        }
        return webResRemoteBean.copy(list2, string2);
    }

    public final List component1() {
        return this.list;
    }

    public final String component2() {
        return this.lastUpdateTime;
    }

    public final WebResRemoteBean copy(List list2, String string2) {
        WebResRemoteBean webResRemoteBean = new WebResRemoteBean(list2, string2);
        return webResRemoteBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof WebResRemoteBean;
        if (!bl2) {
            return false;
        }
        object = (WebResRemoteBean)object;
        Object object2 = this.list;
        List list2 = ((WebResRemoteBean)object).list;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.lastUpdateTime;
        object = ((WebResRemoteBean)object).lastUpdateTime;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final List getList() {
        return this.list;
    }

    public int hashCode() {
        int n8;
        List list2 = this.list;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        String string2 = this.lastUpdateTime;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.list;
        String string2 = this.lastUpdateTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebResRemoteBean(list=");
        stringBuilder.append(list2);
        stringBuilder.append(", lastUpdateTime=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.list;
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
                WebViewCacheConfigData webViewCacheConfigData = (WebViewCacheConfigData)object.next();
                webViewCacheConfigData.writeToParcel(parcel, n8);
            }
        }
        string2 = this.lastUpdateTime;
        parcel.writeString(string2);
    }
}

