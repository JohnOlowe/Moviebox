package com.transsnet.downloader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/transsnet/downloader/bean/StartRequestBean;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsnet/downloader/bean/StartlDownloadBean;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "setItems", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class StartRequestBean implements Parcelable {
    public static final Parcelable.Creator<StartRequestBean> CREATOR = new a();
    private List<StartlDownloadBean> items;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final StartRequestBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(StartlDownloadBean.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new StartRequestBean(arrayList);
        }

        /* renamed from: b */
        public final StartRequestBean[] newArray(int i11) {
            return new StartRequestBean[i11];
        }
    }

    public StartRequestBean(List<StartlDownloadBean> list) {
        this.items = list;
    }

    public static /* synthetic */ StartRequestBean copy$default(StartRequestBean startRequestBean, List<StartlDownloadBean> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = startRequestBean.items;
        }
        return startRequestBean.copy(list);
    }

    public final List<StartlDownloadBean> component1() {
        return this.items;
    }

    public final StartRequestBean copy(List<StartlDownloadBean> list) {
        return new StartRequestBean(list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StartRequestBean) && Intrinsics.c(this.items, ((StartRequestBean) obj).items)) {
            return true;
        }
        return false;
    }

    public final List<StartlDownloadBean> getItems() {
        return this.items;
    }

    public int hashCode() {
        List<StartlDownloadBean> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setItems(List<StartlDownloadBean> list) {
        this.items = list;
    }

    public String toString() {
        List<StartlDownloadBean> list = this.items;
        return "StartRequestBean(items=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<StartlDownloadBean> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (StartlDownloadBean writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }
}
