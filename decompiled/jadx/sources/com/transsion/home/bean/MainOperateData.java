package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BS\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003JZ\u0010'\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020\tJ\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\tR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015¨\u00065"}, d2 = {"Lcom/transsion/home/bean/MainOperateData;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/home/bean/OperateItem;", "version", "", "ops", "groupPos", "", "trendingTitle", "sourceFrom", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "getOps", "setOps", "getGroupPos", "()Ljava/lang/Integer;", "setGroupPos", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTrendingTitle", "setTrendingTitle", "getSourceFrom", "setSourceFrom", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/home/bean/MainOperateData;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MainOperateData implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<MainOperateData> CREATOR = new a();
    private Integer groupPos;
    private List<OperateItem> items;
    private String ops;
    private transient String sourceFrom;
    private String trendingTitle;
    private String version;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MainOperateData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            Integer num = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(OperateItem.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() != 0) {
                num = Integer.valueOf(parcel.readInt());
            }
            return new MainOperateData(arrayList, readString, readString2, num, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final MainOperateData[] newArray(int i11) {
            return new MainOperateData[i11];
        }
    }

    public MainOperateData() {
        this((List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MainOperateData copy$default(MainOperateData mainOperateData, List<OperateItem> list, String str, String str2, Integer num, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = mainOperateData.items;
        }
        if ((i11 & 2) != 0) {
            str = mainOperateData.version;
        }
        String str5 = str;
        if ((i11 & 4) != 0) {
            str2 = mainOperateData.ops;
        }
        String str6 = str2;
        if ((i11 & 8) != 0) {
            num = mainOperateData.groupPos;
        }
        Integer num2 = num;
        if ((i11 & 16) != 0) {
            str3 = mainOperateData.trendingTitle;
        }
        String str7 = str3;
        if ((i11 & 32) != 0) {
            str4 = mainOperateData.sourceFrom;
        }
        return mainOperateData.copy(list, str5, str6, num2, str7, str4);
    }

    public final List<OperateItem> component1() {
        return this.items;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.ops;
    }

    public final Integer component4() {
        return this.groupPos;
    }

    public final String component5() {
        return this.trendingTitle;
    }

    public final String component6() {
        return this.sourceFrom;
    }

    public final MainOperateData copy(List<OperateItem> list, String str, String str2, Integer num, String str3, String str4) {
        Intrinsics.h(str4, "sourceFrom");
        return new MainOperateData(list, str, str2, num, str3, str4);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MainOperateData)) {
            return false;
        }
        MainOperateData mainOperateData = (MainOperateData) obj;
        if (Intrinsics.c(this.items, mainOperateData.items) && Intrinsics.c(this.version, mainOperateData.version) && Intrinsics.c(this.ops, mainOperateData.ops) && Intrinsics.c(this.groupPos, mainOperateData.groupPos) && Intrinsics.c(this.trendingTitle, mainOperateData.trendingTitle) && Intrinsics.c(this.sourceFrom, mainOperateData.sourceFrom)) {
            return true;
        }
        return false;
    }

    public final Integer getGroupPos() {
        return this.groupPos;
    }

    public final List<OperateItem> getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
    }

    public final String getTrendingTitle() {
        return this.trendingTitle;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        List<OperateItem> list = this.items;
        int i15 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i16 = i11 * 31;
        String str = this.version;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str2 = this.ops;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Integer num = this.groupPos;
        if (num == null) {
            i14 = 0;
        } else {
            i14 = num.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        String str3 = this.trendingTitle;
        if (str3 != null) {
            i15 = str3.hashCode();
        }
        return ((i19 + i15) * 31) + this.sourceFrom.hashCode();
    }

    public final void setGroupPos(Integer num) {
        this.groupPos = num;
    }

    public final void setItems(List<OperateItem> list) {
        this.items = list;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setSourceFrom(String str) {
        Intrinsics.h(str, "<set-?>");
        this.sourceFrom = str;
    }

    public final void setTrendingTitle(String str) {
        this.trendingTitle = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        List<OperateItem> list = this.items;
        String str = this.version;
        String str2 = this.ops;
        Integer num = this.groupPos;
        String str3 = this.trendingTitle;
        String str4 = this.sourceFrom;
        return "MainOperateData(items=" + list + ", version=" + str + ", ops=" + str2 + ", groupPos=" + num + ", trendingTitle=" + str3 + ", sourceFrom=" + str4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<OperateItem> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (OperateItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeString(this.version);
        parcel.writeString(this.ops);
        Integer num = this.groupPos;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.trendingTitle);
        parcel.writeString(this.sourceFrom);
    }

    public MainOperateData(List<OperateItem> list, String str, String str2, Integer num, String str3, String str4) {
        Intrinsics.h(str4, "sourceFrom");
        this.items = list;
        this.version = str;
        this.ops = str2;
        this.groupPos = num;
        this.trendingTitle = str3;
        this.sourceFrom = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MainOperateData(java.util.List r5, java.lang.String r6, java.lang.String r7, java.lang.Integer r8, java.lang.String r9, java.lang.String r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L_0x0007
            r12 = r0
            goto L_0x0008
        L_0x0007:
            r12 = r5
        L_0x0008:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r0 = r9
        L_0x0023:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x0029
            java.lang.String r10 = ""
        L_0x0029:
            r11 = r10
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r2
            r9 = r3
            r10 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.MainOperateData.<init>(java.util.List, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
