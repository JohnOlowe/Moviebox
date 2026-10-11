package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006 "}, d2 = {"Lcom/transsion/search/bean/HotSubjectEntity;", "Landroid/os/Parcelable;", "hot", "", "Lcom/transsion/search/bean/HotRankItem;", "everyoneSearch", "Lcom/transsion/search/bean/HotSearchKeyWord;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getHot", "()Ljava/util/List;", "setHot", "(Ljava/util/List;)V", "getEveryoneSearch", "setEveryoneSearch", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HotSubjectEntity implements Parcelable {
    public static final Parcelable.Creator<HotSubjectEntity> CREATOR = new a();
    private List<HotSearchKeyWord> everyoneSearch;
    private List<HotRankItem> hot;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HotSubjectEntity createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(HotRankItem.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(HotSearchKeyWord.CREATOR.createFromParcel(parcel));
                }
            }
            return new HotSubjectEntity(arrayList, arrayList2);
        }

        /* renamed from: b */
        public final HotSubjectEntity[] newArray(int i11) {
            return new HotSubjectEntity[i11];
        }
    }

    public HotSubjectEntity(List<HotRankItem> list, List<HotSearchKeyWord> list2) {
        this.hot = list;
        this.everyoneSearch = list2;
    }

    public static /* synthetic */ HotSubjectEntity copy$default(HotSubjectEntity hotSubjectEntity, List<HotRankItem> list, List<HotSearchKeyWord> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = hotSubjectEntity.hot;
        }
        if ((i11 & 2) != 0) {
            list2 = hotSubjectEntity.everyoneSearch;
        }
        return hotSubjectEntity.copy(list, list2);
    }

    public final List<HotRankItem> component1() {
        return this.hot;
    }

    public final List<HotSearchKeyWord> component2() {
        return this.everyoneSearch;
    }

    public final HotSubjectEntity copy(List<HotRankItem> list, List<HotSearchKeyWord> list2) {
        return new HotSubjectEntity(list, list2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSubjectEntity)) {
            return false;
        }
        HotSubjectEntity hotSubjectEntity = (HotSubjectEntity) obj;
        if (Intrinsics.c(this.hot, hotSubjectEntity.hot) && Intrinsics.c(this.everyoneSearch, hotSubjectEntity.everyoneSearch)) {
            return true;
        }
        return false;
    }

    public final List<HotSearchKeyWord> getEveryoneSearch() {
        return this.everyoneSearch;
    }

    public final List<HotRankItem> getHot() {
        return this.hot;
    }

    public int hashCode() {
        int i11;
        List<HotRankItem> list = this.hot;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = i11 * 31;
        List<HotSearchKeyWord> list2 = this.everyoneSearch;
        if (list2 != null) {
            i12 = list2.hashCode();
        }
        return i13 + i12;
    }

    public final void setEveryoneSearch(List<HotSearchKeyWord> list) {
        this.everyoneSearch = list;
    }

    public final void setHot(List<HotRankItem> list) {
        this.hot = list;
    }

    public String toString() {
        List<HotRankItem> list = this.hot;
        List<HotSearchKeyWord> list2 = this.everyoneSearch;
        return "HotSubjectEntity(hot=" + list + ", everyoneSearch=" + list2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<HotRankItem> list = this.hot;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (HotRankItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        List<HotSearchKeyWord> list2 = this.everyoneSearch;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        for (HotSearchKeyWord writeToParcel2 : list2) {
            writeToParcel2.writeToParcel(parcel, i11);
        }
    }
}
