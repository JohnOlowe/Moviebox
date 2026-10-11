package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/transsion/bean/HomePopupRequestDisplayedEntity;", "Landroid/os/Parcelable;", "popup", "", "Lcom/transsion/bean/HomePopupRequestEntity;", "widget", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPopup", "()Ljava/util/List;", "getWidget", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePopupRequestDisplayedEntity implements Parcelable {
    public static final Parcelable.Creator<HomePopupRequestDisplayedEntity> CREATOR = new a();
    private final List<HomePopupRequestEntity> popup;
    private final List<HomePopupRequestEntity> widget;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HomePopupRequestDisplayedEntity createFromParcel(Parcel parcel) {
            Object obj;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            int i11 = 0;
            while (true) {
                HomePopupRequestEntity homePopupRequestEntity = null;
                if (i11 == readInt) {
                    break;
                }
                if (parcel.readInt() != 0) {
                    homePopupRequestEntity = HomePopupRequestEntity.CREATOR.createFromParcel(parcel);
                }
                arrayList.add(homePopupRequestEntity);
                i11++;
            }
            int readInt2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt2);
            for (int i12 = 0; i12 != readInt2; i12++) {
                if (parcel.readInt() == 0) {
                    obj = null;
                } else {
                    obj = HomePopupRequestEntity.CREATOR.createFromParcel(parcel);
                }
                arrayList2.add(obj);
            }
            return new HomePopupRequestDisplayedEntity(arrayList, arrayList2);
        }

        /* renamed from: b */
        public final HomePopupRequestDisplayedEntity[] newArray(int i11) {
            return new HomePopupRequestDisplayedEntity[i11];
        }
    }

    public HomePopupRequestDisplayedEntity(List<HomePopupRequestEntity> list, List<HomePopupRequestEntity> list2) {
        Intrinsics.h(list, "popup");
        Intrinsics.h(list2, "widget");
        this.popup = list;
        this.widget = list2;
    }

    public static /* synthetic */ HomePopupRequestDisplayedEntity copy$default(HomePopupRequestDisplayedEntity homePopupRequestDisplayedEntity, List<HomePopupRequestEntity> list, List<HomePopupRequestEntity> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = homePopupRequestDisplayedEntity.popup;
        }
        if ((i11 & 2) != 0) {
            list2 = homePopupRequestDisplayedEntity.widget;
        }
        return homePopupRequestDisplayedEntity.copy(list, list2);
    }

    public final List<HomePopupRequestEntity> component1() {
        return this.popup;
    }

    public final List<HomePopupRequestEntity> component2() {
        return this.widget;
    }

    public final HomePopupRequestDisplayedEntity copy(List<HomePopupRequestEntity> list, List<HomePopupRequestEntity> list2) {
        Intrinsics.h(list, "popup");
        Intrinsics.h(list2, "widget");
        return new HomePopupRequestDisplayedEntity(list, list2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePopupRequestDisplayedEntity)) {
            return false;
        }
        HomePopupRequestDisplayedEntity homePopupRequestDisplayedEntity = (HomePopupRequestDisplayedEntity) obj;
        if (Intrinsics.c(this.popup, homePopupRequestDisplayedEntity.popup) && Intrinsics.c(this.widget, homePopupRequestDisplayedEntity.widget)) {
            return true;
        }
        return false;
    }

    public final List<HomePopupRequestEntity> getPopup() {
        return this.popup;
    }

    public final List<HomePopupRequestEntity> getWidget() {
        return this.widget;
    }

    public int hashCode() {
        return (this.popup.hashCode() * 31) + this.widget.hashCode();
    }

    public String toString() {
        List<HomePopupRequestEntity> list = this.popup;
        List<HomePopupRequestEntity> list2 = this.widget;
        return "HomePopupRequestDisplayedEntity(popup=" + list + ", widget=" + list2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<HomePopupRequestEntity> list = this.popup;
        parcel.writeInt(list.size());
        for (HomePopupRequestEntity next : list) {
            if (next == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                next.writeToParcel(parcel, i11);
            }
        }
        List<HomePopupRequestEntity> list2 = this.widget;
        parcel.writeInt(list2.size());
        for (HomePopupRequestEntity next2 : list2) {
            if (next2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                next2.writeToParcel(parcel, i11);
            }
        }
    }
}
