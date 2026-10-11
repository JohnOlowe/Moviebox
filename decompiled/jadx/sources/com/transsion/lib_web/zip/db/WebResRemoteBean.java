package com.transsion.lib_web.zip.db;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/transsion/lib_web/zip/db/WebResRemoteBean;", "Landroid/os/Parcelable;", "list", "", "Lcom/transsion/lib_web/zip/db/WebViewCacheConfigData;", "lastUpdateTime", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "getLastUpdateTime", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
public final class WebResRemoteBean implements Parcelable {
    public static final Parcelable.Creator<WebResRemoteBean> CREATOR = new a();
    private final String lastUpdateTime;
    private final List<WebViewCacheConfigData> list;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final WebResRemoteBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(WebViewCacheConfigData.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new WebResRemoteBean(arrayList, parcel.readString());
        }

        /* renamed from: b */
        public final WebResRemoteBean[] newArray(int i11) {
            return new WebResRemoteBean[i11];
        }
    }

    public WebResRemoteBean() {
        this((List) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WebResRemoteBean copy$default(WebResRemoteBean webResRemoteBean, List<WebViewCacheConfigData> list2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list2 = webResRemoteBean.list;
        }
        if ((i11 & 2) != 0) {
            str = webResRemoteBean.lastUpdateTime;
        }
        return webResRemoteBean.copy(list2, str);
    }

    public final List<WebViewCacheConfigData> component1() {
        return this.list;
    }

    public final String component2() {
        return this.lastUpdateTime;
    }

    public final WebResRemoteBean copy(List<WebViewCacheConfigData> list2, String str) {
        return new WebResRemoteBean(list2, str);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebResRemoteBean)) {
            return false;
        }
        WebResRemoteBean webResRemoteBean = (WebResRemoteBean) obj;
        if (Intrinsics.c(this.list, webResRemoteBean.list) && Intrinsics.c(this.lastUpdateTime, webResRemoteBean.lastUpdateTime)) {
            return true;
        }
        return false;
    }

    public final String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final List<WebViewCacheConfigData> getList() {
        return this.list;
    }

    public int hashCode() {
        int i11;
        List<WebViewCacheConfigData> list2 = this.list;
        int i12 = 0;
        if (list2 == null) {
            i11 = 0;
        } else {
            i11 = list2.hashCode();
        }
        int i13 = i11 * 31;
        String str = this.lastUpdateTime;
        if (str != null) {
            i12 = str.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        List<WebViewCacheConfigData> list2 = this.list;
        String str = this.lastUpdateTime;
        return "WebResRemoteBean(list=" + list2 + ", lastUpdateTime=" + str + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<WebViewCacheConfigData> list2 = this.list;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (WebViewCacheConfigData writeToParcel : list2) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeString(this.lastUpdateTime);
    }

    public WebResRemoteBean(List<WebViewCacheConfigData> list2, String str) {
        this.list = list2;
        this.lastUpdateTime = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WebResRemoteBean(List list2, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list2, (i11 & 2) != 0 ? null : str);
    }
}
