package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B[\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J]\u0010'\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010(\u001a\u00020)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020)HÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016¨\u00065"}, d2 = {"Lcom/transsion/home/bean/RankAllData;", "Landroid/os/Parcelable;", "categoryList", "", "Lcom/transsion/home/bean/CategoryType;", "currentCategoryType", "", "subjects", "Lcom/transsion/moviedetailapi/bean/Subject;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "title", "ops", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryList", "()Ljava/util/List;", "setCategoryList", "(Ljava/util/List;)V", "getCurrentCategoryType", "()Ljava/lang/String;", "setCurrentCategoryType", "(Ljava/lang/String;)V", "getSubjects", "setSubjects", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "getTitle", "setTitle", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RankAllData implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<RankAllData> CREATOR = new a();
    private List<CategoryType> categoryList;
    private String currentCategoryType;
    private String ops;
    private Pager pager;
    private List<? extends Subject> subjects;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RankAllData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList3.add(CategoryType.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList3;
            }
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(parcel.readSerializable());
                }
            }
            return new RankAllData(arrayList, readString, arrayList2, (Pager) parcel.readSerializable(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final RankAllData[] newArray(int i11) {
            return new RankAllData[i11];
        }
    }

    public RankAllData() {
        this((List) null, (String) null, (List) null, (Pager) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ RankAllData copy$default(RankAllData rankAllData, List<CategoryType> list, String str, List<? extends Subject> list2, Pager pager2, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = rankAllData.categoryList;
        }
        if ((i11 & 2) != 0) {
            str = rankAllData.currentCategoryType;
        }
        String str4 = str;
        if ((i11 & 4) != 0) {
            list2 = rankAllData.subjects;
        }
        List<? extends Subject> list3 = list2;
        if ((i11 & 8) != 0) {
            pager2 = rankAllData.pager;
        }
        Pager pager3 = pager2;
        if ((i11 & 16) != 0) {
            str2 = rankAllData.title;
        }
        String str5 = str2;
        if ((i11 & 32) != 0) {
            str3 = rankAllData.ops;
        }
        return rankAllData.copy(list, str4, list3, pager3, str5, str3);
    }

    public final List<CategoryType> component1() {
        return this.categoryList;
    }

    public final String component2() {
        return this.currentCategoryType;
    }

    public final List<Subject> component3() {
        return this.subjects;
    }

    public final Pager component4() {
        return this.pager;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.ops;
    }

    public final RankAllData copy(List<CategoryType> list, String str, List<? extends Subject> list2, Pager pager2, String str2, String str3) {
        return new RankAllData(list, str, list2, pager2, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankAllData)) {
            return false;
        }
        RankAllData rankAllData = (RankAllData) obj;
        if (Intrinsics.c(this.categoryList, rankAllData.categoryList) && Intrinsics.c(this.currentCategoryType, rankAllData.currentCategoryType) && Intrinsics.c(this.subjects, rankAllData.subjects) && Intrinsics.c(this.pager, rankAllData.pager) && Intrinsics.c(this.title, rankAllData.title) && Intrinsics.c(this.ops, rankAllData.ops)) {
            return true;
        }
        return false;
    }

    public final List<CategoryType> getCategoryList() {
        return this.categoryList;
    }

    public final String getCurrentCategoryType() {
        return this.currentCategoryType;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List<Subject> getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        List<CategoryType> list = this.categoryList;
        int i16 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i17 = i11 * 31;
        String str = this.currentCategoryType;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        List<? extends Subject> list2 = this.subjects;
        if (list2 == null) {
            i13 = 0;
        } else {
            i13 = list2.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        Pager pager2 = this.pager;
        if (pager2 == null) {
            i14 = 0;
        } else {
            i14 = pager2.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str2 = this.title;
        if (str2 == null) {
            i15 = 0;
        } else {
            i15 = str2.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str3 = this.ops;
        if (str3 != null) {
            i16 = str3.hashCode();
        }
        return i21 + i16;
    }

    public final void setCategoryList(List<CategoryType> list) {
        this.categoryList = list;
    }

    public final void setCurrentCategoryType(String str) {
        this.currentCategoryType = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setSubjects(List<? extends Subject> list) {
        this.subjects = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        List<CategoryType> list = this.categoryList;
        String str = this.currentCategoryType;
        List<? extends Subject> list2 = this.subjects;
        Pager pager2 = this.pager;
        String str2 = this.title;
        String str3 = this.ops;
        return "RankAllData(categoryList=" + list + ", currentCategoryType=" + str + ", subjects=" + list2 + ", pager=" + pager2 + ", title=" + str2 + ", ops=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<CategoryType> list = this.categoryList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (CategoryType writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeString(this.currentCategoryType);
        List<? extends Subject> list2 = this.subjects;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (Serializable writeSerializable : list2) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeSerializable(this.pager);
        parcel.writeString(this.title);
        parcel.writeString(this.ops);
    }

    public RankAllData(List<CategoryType> list, String str, List<? extends Subject> list2, Pager pager2, String str2, String str3) {
        this.categoryList = list;
        this.currentCategoryType = str;
        this.subjects = list2;
        this.pager = pager2;
        this.title = str2;
        this.ops = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RankAllData(java.util.List r6, java.lang.String r7, java.util.List r8, com.transsion.moviedetailapi.bean.Pager r9, java.lang.String r10, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.RankAllData.<init>(java.util.List, java.lang.String, java.util.List, com.transsion.moviedetailapi.bean.Pager, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
