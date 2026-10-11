package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\"HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\"R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/transsion/home/bean/ugc/UGCFilterItem;", "Landroid/os/Parcelable;", "categoryId", "", "name", "parentId", "nameDesc", "withGrade", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCategoryId", "()Ljava/lang/String;", "setCategoryId", "(Ljava/lang/String;)V", "getName", "setName", "getParentId", "setParentId", "getNameDesc", "setNameDesc", "getWithGrade", "()Ljava/lang/Boolean;", "setWithGrade", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/transsion/home/bean/ugc/UGCFilterItem;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCFilterItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<UGCFilterItem> CREATOR = new a();
    @SerializedName("categoryId")
    private String categoryId;
    @SerializedName("name")
    private String name;
    @SerializedName("nameDesc")
    private String nameDesc;
    @SerializedName("parentId")
    private String parentId;
    @SerializedName("withGrade")
    private Boolean withGrade;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCFilterItem createFromParcel(Parcel parcel) {
            boolean z10;
            Boolean valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                valueOf = Boolean.valueOf(z10);
            }
            return new UGCFilterItem(readString, readString2, readString3, readString4, valueOf);
        }

        /* renamed from: b */
        public final UGCFilterItem[] newArray(int i11) {
            return new UGCFilterItem[i11];
        }
    }

    public UGCFilterItem() {
        this((String) null, (String) null, (String) null, (String) null, (Boolean) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCFilterItem copy$default(UGCFilterItem uGCFilterItem, String str, String str2, String str3, String str4, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = uGCFilterItem.categoryId;
        }
        if ((i11 & 2) != 0) {
            str2 = uGCFilterItem.name;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = uGCFilterItem.parentId;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            str4 = uGCFilterItem.nameDesc;
        }
        String str7 = str4;
        if ((i11 & 16) != 0) {
            bool = uGCFilterItem.withGrade;
        }
        return uGCFilterItem.copy(str, str5, str6, str7, bool);
    }

    public final String component1() {
        return this.categoryId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.parentId;
    }

    public final String component4() {
        return this.nameDesc;
    }

    public final Boolean component5() {
        return this.withGrade;
    }

    public final UGCFilterItem copy(String str, String str2, String str3, String str4, Boolean bool) {
        return new UGCFilterItem(str, str2, str3, str4, bool);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCFilterItem)) {
            return false;
        }
        UGCFilterItem uGCFilterItem = (UGCFilterItem) obj;
        if (Intrinsics.c(this.categoryId, uGCFilterItem.categoryId) && Intrinsics.c(this.name, uGCFilterItem.name) && Intrinsics.c(this.parentId, uGCFilterItem.parentId) && Intrinsics.c(this.nameDesc, uGCFilterItem.nameDesc) && Intrinsics.c(this.withGrade, uGCFilterItem.withGrade)) {
            return true;
        }
        return false;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameDesc() {
        return this.nameDesc;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final Boolean getWithGrade() {
        return this.withGrade;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.categoryId;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str3 = this.parentId;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        String str4 = this.nameDesc;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Boolean bool = this.withGrade;
        if (bool != null) {
            i15 = bool.hashCode();
        }
        return i19 + i15;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameDesc(String str) {
        this.nameDesc = str;
    }

    public final void setParentId(String str) {
        this.parentId = str;
    }

    public final void setWithGrade(Boolean bool) {
        this.withGrade = bool;
    }

    public String toString() {
        String str = this.categoryId;
        String str2 = this.name;
        String str3 = this.parentId;
        String str4 = this.nameDesc;
        Boolean bool = this.withGrade;
        return "UGCFilterItem(categoryId=" + str + ", name=" + str2 + ", parentId=" + str3 + ", nameDesc=" + str4 + ", withGrade=" + bool + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        boolean booleanValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.categoryId);
        parcel.writeString(this.name);
        parcel.writeString(this.parentId);
        parcel.writeString(this.nameDesc);
        Boolean bool = this.withGrade;
        if (bool == null) {
            booleanValue = false;
        } else {
            parcel.writeInt(1);
            booleanValue = bool.booleanValue();
        }
        parcel.writeInt(booleanValue ? 1 : 0);
    }

    public UGCFilterItem(String str, String str2, String str3, String str4, Boolean bool) {
        this.categoryId = str;
        this.name = str2;
        this.parentId = str3;
        this.nameDesc = str4;
        this.withGrade = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCFilterItem(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Boolean r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L_0x0007
            r10 = r0
            goto L_0x0008
        L_0x0007:
            r10 = r4
        L_0x0008:
            r4 = r9 & 2
            if (r4 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r5
        L_0x000f:
            r4 = r9 & 4
            if (r4 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4 = r9 & 8
            if (r4 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r0 = r7
        L_0x001c:
            r4 = r9 & 16
            if (r4 == 0) goto L_0x0022
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
        L_0x0022:
            r9 = r8
            r4 = r3
            r5 = r10
            r6 = r1
            r7 = r2
            r8 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.ugc.UGCFilterItem.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
