package com.transsion.search.fragment.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.VerticalRank;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J[\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020'HÖ\u0001J\t\u0010-\u001a\u00020\rHÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u00063"}, d2 = {"Lcom/transsion/search/fragment/result/ResultWrapData;", "Landroid/os/Parcelable;", "type", "Lcom/transsion/search/fragment/result/ResultType;", "subject", "Lcom/transsion/moviedetailapi/bean/Subject;", "staff", "Lcom/transsion/moviedetailapi/bean/Staff;", "groups", "Lcom/transsion/moviedetailapi/bean/Group;", "verticalRank", "Lcom/transsion/search/bean/VerticalRank;", "title", "", "moreTabId", "<init>", "(Lcom/transsion/search/fragment/result/ResultType;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/moviedetailapi/bean/Staff;Lcom/transsion/moviedetailapi/bean/Group;Lcom/transsion/search/bean/VerticalRank;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/transsion/search/fragment/result/ResultType;", "getSubject", "()Lcom/transsion/moviedetailapi/bean/Subject;", "getStaff", "()Lcom/transsion/moviedetailapi/bean/Staff;", "getGroups", "()Lcom/transsion/moviedetailapi/bean/Group;", "getVerticalRank", "()Lcom/transsion/search/bean/VerticalRank;", "getTitle", "()Ljava/lang/String;", "getMoreTabId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ResultWrapData implements Parcelable {
    public static final Parcelable.Creator<ResultWrapData> CREATOR = new a();
    private final Group groups;
    private final String moreTabId;
    private final Staff staff;
    private final Subject subject;
    private final String title;
    private final ResultType type;
    private final VerticalRank verticalRank;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ResultWrapData createFromParcel(Parcel parcel) {
            VerticalRank verticalRank;
            Intrinsics.h(parcel, "parcel");
            ResultType valueOf = ResultType.valueOf(parcel.readString());
            Subject subject = (Subject) parcel.readSerializable();
            Staff staff = (Staff) parcel.readSerializable();
            Group group = (Group) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                verticalRank = null;
            } else {
                verticalRank = VerticalRank.CREATOR.createFromParcel(parcel);
            }
            return new ResultWrapData(valueOf, subject, staff, group, verticalRank, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final ResultWrapData[] newArray(int i11) {
            return new ResultWrapData[i11];
        }
    }

    public ResultWrapData(ResultType resultType, Subject subject2, Staff staff2, Group group, VerticalRank verticalRank2, String str, String str2) {
        Intrinsics.h(resultType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.type = resultType;
        this.subject = subject2;
        this.staff = staff2;
        this.groups = group;
        this.verticalRank = verticalRank2;
        this.title = str;
        this.moreTabId = str2;
    }

    public static /* synthetic */ ResultWrapData copy$default(ResultWrapData resultWrapData, ResultType resultType, Subject subject2, Staff staff2, Group group, VerticalRank verticalRank2, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            resultType = resultWrapData.type;
        }
        if ((i11 & 2) != 0) {
            subject2 = resultWrapData.subject;
        }
        Subject subject3 = subject2;
        if ((i11 & 4) != 0) {
            staff2 = resultWrapData.staff;
        }
        Staff staff3 = staff2;
        if ((i11 & 8) != 0) {
            group = resultWrapData.groups;
        }
        Group group2 = group;
        if ((i11 & 16) != 0) {
            verticalRank2 = resultWrapData.verticalRank;
        }
        VerticalRank verticalRank3 = verticalRank2;
        if ((i11 & 32) != 0) {
            str = resultWrapData.title;
        }
        String str3 = str;
        if ((i11 & 64) != 0) {
            str2 = resultWrapData.moreTabId;
        }
        return resultWrapData.copy(resultType, subject3, staff3, group2, verticalRank3, str3, str2);
    }

    public final ResultType component1() {
        return this.type;
    }

    public final Subject component2() {
        return this.subject;
    }

    public final Staff component3() {
        return this.staff;
    }

    public final Group component4() {
        return this.groups;
    }

    public final VerticalRank component5() {
        return this.verticalRank;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.moreTabId;
    }

    public final ResultWrapData copy(ResultType resultType, Subject subject2, Staff staff2, Group group, VerticalRank verticalRank2, String str, String str2) {
        Intrinsics.h(resultType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        return new ResultWrapData(resultType, subject2, staff2, group, verticalRank2, str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultWrapData)) {
            return false;
        }
        ResultWrapData resultWrapData = (ResultWrapData) obj;
        if (this.type == resultWrapData.type && Intrinsics.c(this.subject, resultWrapData.subject) && Intrinsics.c(this.staff, resultWrapData.staff) && Intrinsics.c(this.groups, resultWrapData.groups) && Intrinsics.c(this.verticalRank, resultWrapData.verticalRank) && Intrinsics.c(this.title, resultWrapData.title) && Intrinsics.c(this.moreTabId, resultWrapData.moreTabId)) {
            return true;
        }
        return false;
    }

    public final Group getGroups() {
        return this.groups;
    }

    public final String getMoreTabId() {
        return this.moreTabId;
    }

    public final Staff getStaff() {
        return this.staff;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ResultType getType() {
        return this.type;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int hashCode = this.type.hashCode() * 31;
        Subject subject2 = this.subject;
        int i16 = 0;
        if (subject2 == null) {
            i11 = 0;
        } else {
            i11 = subject2.hashCode();
        }
        int i17 = (hashCode + i11) * 31;
        Staff staff2 = this.staff;
        if (staff2 == null) {
            i12 = 0;
        } else {
            i12 = staff2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        Group group = this.groups;
        if (group == null) {
            i13 = 0;
        } else {
            i13 = group.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        VerticalRank verticalRank2 = this.verticalRank;
        if (verticalRank2 == null) {
            i14 = 0;
        } else {
            i14 = verticalRank2.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str = this.title;
        if (str == null) {
            i15 = 0;
        } else {
            i15 = str.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str2 = this.moreTabId;
        if (str2 != null) {
            i16 = str2.hashCode();
        }
        return i21 + i16;
    }

    public String toString() {
        ResultType resultType = this.type;
        Subject subject2 = this.subject;
        Staff staff2 = this.staff;
        Group group = this.groups;
        VerticalRank verticalRank2 = this.verticalRank;
        String str = this.title;
        String str2 = this.moreTabId;
        return "ResultWrapData(type=" + resultType + ", subject=" + subject2 + ", staff=" + staff2 + ", groups=" + group + ", verticalRank=" + verticalRank2 + ", title=" + str + ", moreTabId=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.type.name());
        parcel.writeSerializable(this.subject);
        parcel.writeSerializable(this.staff);
        parcel.writeSerializable(this.groups);
        VerticalRank verticalRank2 = this.verticalRank;
        if (verticalRank2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            verticalRank2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.title);
        parcel.writeString(this.moreTabId);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ResultWrapData(com.transsion.search.fragment.result.ResultType r8, com.transsion.moviedetailapi.bean.Subject r9, com.transsion.moviedetailapi.bean.Staff r10, com.transsion.moviedetailapi.bean.Group r11, com.transsion.search.bean.VerticalRank r12, java.lang.String r13, java.lang.String r14, int r15, kotlin.jvm.internal.DefaultConstructorMarker r16) {
        /*
            r7 = this;
            r0 = r15 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r0 = r1
            goto L_0x0008
        L_0x0007:
            r0 = r9
        L_0x0008:
            r2 = r15 & 4
            if (r2 == 0) goto L_0x000e
            r2 = r1
            goto L_0x000f
        L_0x000e:
            r2 = r10
        L_0x000f:
            r3 = r15 & 8
            if (r3 == 0) goto L_0x0015
            r3 = r1
            goto L_0x0016
        L_0x0015:
            r3 = r11
        L_0x0016:
            r4 = r15 & 16
            if (r4 == 0) goto L_0x001c
            r4 = r1
            goto L_0x001d
        L_0x001c:
            r4 = r12
        L_0x001d:
            r5 = r15 & 32
            if (r5 == 0) goto L_0x0023
            r5 = r1
            goto L_0x0024
        L_0x0023:
            r5 = r13
        L_0x0024:
            r6 = r15 & 64
            if (r6 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r1 = r14
        L_0x002a:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r2
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.result.ResultWrapData.<init>(com.transsion.search.fragment.result.ResultType, com.transsion.moviedetailapi.bean.Subject, com.transsion.moviedetailapi.bean.Staff, com.transsion.moviedetailapi.bean.Group, com.transsion.search.bean.VerticalRank, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
