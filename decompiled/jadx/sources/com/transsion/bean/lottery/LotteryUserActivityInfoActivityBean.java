package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0006J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006/"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserActivityInfoActivityBean;", "Landroid/os/Parcelable;", "id", "", "name", "status", "", "startTime", "endTime", "attendUserNum", "link", "attendRule", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartTime", "getEndTime", "getAttendUserNum", "getLink", "getAttendRule", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/bean/lottery/LotteryUserActivityInfoActivityBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserActivityInfoActivityBean implements Parcelable {
    public static final Parcelable.Creator<LotteryUserActivityInfoActivityBean> CREATOR = new a();
    private final String attendRule;
    private final String attendUserNum;
    private final String endTime;

    /* renamed from: id  reason: collision with root package name */
    private final String f52921id;
    private final String link;
    private final String name;
    private final String startTime;
    private final Integer status;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserActivityInfoActivityBean createFromParcel(Parcel parcel) {
            Integer valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(parcel.readInt());
            }
            return new LotteryUserActivityInfoActivityBean(readString, readString2, valueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final LotteryUserActivityInfoActivityBean[] newArray(int i11) {
            return new LotteryUserActivityInfoActivityBean[i11];
        }
    }

    public LotteryUserActivityInfoActivityBean() {
        this((String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, 255, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryUserActivityInfoActivityBean copy$default(LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, int i11, Object obj) {
        String str8;
        String str9;
        Integer num2;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean2 = lotteryUserActivityInfoActivityBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = lotteryUserActivityInfoActivityBean2.f52921id;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = lotteryUserActivityInfoActivityBean2.name;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            num2 = lotteryUserActivityInfoActivityBean2.status;
        } else {
            num2 = num;
        }
        if ((i12 & 8) != 0) {
            str10 = lotteryUserActivityInfoActivityBean2.startTime;
        } else {
            str10 = str3;
        }
        if ((i12 & 16) != 0) {
            str11 = lotteryUserActivityInfoActivityBean2.endTime;
        } else {
            str11 = str4;
        }
        if ((i12 & 32) != 0) {
            str12 = lotteryUserActivityInfoActivityBean2.attendUserNum;
        } else {
            str12 = str5;
        }
        if ((i12 & 64) != 0) {
            str13 = lotteryUserActivityInfoActivityBean2.link;
        } else {
            str13 = str6;
        }
        if ((i12 & 128) != 0) {
            str14 = lotteryUserActivityInfoActivityBean2.attendRule;
        } else {
            str14 = str7;
        }
        return lotteryUserActivityInfoActivityBean.copy(str8, str9, num2, str10, str11, str12, str13, str14);
    }

    public final String component1() {
        return this.f52921id;
    }

    public final String component2() {
        return this.name;
    }

    public final Integer component3() {
        return this.status;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component5() {
        return this.endTime;
    }

    public final String component6() {
        return this.attendUserNum;
    }

    public final String component7() {
        return this.link;
    }

    public final String component8() {
        return this.attendRule;
    }

    public final LotteryUserActivityInfoActivityBean copy(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7) {
        return new LotteryUserActivityInfoActivityBean(str, str2, num, str3, str4, str5, str6, str7);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserActivityInfoActivityBean)) {
            return false;
        }
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = (LotteryUserActivityInfoActivityBean) obj;
        if (Intrinsics.c(this.f52921id, lotteryUserActivityInfoActivityBean.f52921id) && Intrinsics.c(this.name, lotteryUserActivityInfoActivityBean.name) && Intrinsics.c(this.status, lotteryUserActivityInfoActivityBean.status) && Intrinsics.c(this.startTime, lotteryUserActivityInfoActivityBean.startTime) && Intrinsics.c(this.endTime, lotteryUserActivityInfoActivityBean.endTime) && Intrinsics.c(this.attendUserNum, lotteryUserActivityInfoActivityBean.attendUserNum) && Intrinsics.c(this.link, lotteryUserActivityInfoActivityBean.link) && Intrinsics.c(this.attendRule, lotteryUserActivityInfoActivityBean.attendRule)) {
            return true;
        }
        return false;
    }

    public final String getAttendRule() {
        return this.attendRule;
    }

    public final String getAttendUserNum() {
        return this.attendUserNum;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.f52921id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.f52921id;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        Integer num = this.status;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str3 = this.startTime;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str4 = this.endTime;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str5 = this.attendUserNum;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str6 = this.link;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str7 = this.attendRule;
        if (str7 != null) {
            i18 = str7.hashCode();
        }
        return i25 + i18;
    }

    public String toString() {
        String str = this.f52921id;
        String str2 = this.name;
        Integer num = this.status;
        String str3 = this.startTime;
        String str4 = this.endTime;
        String str5 = this.attendUserNum;
        String str6 = this.link;
        String str7 = this.attendRule;
        return "LotteryUserActivityInfoActivityBean(id=" + str + ", name=" + str2 + ", status=" + num + ", startTime=" + str3 + ", endTime=" + str4 + ", attendUserNum=" + str5 + ", link=" + str6 + ", attendRule=" + str7 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f52921id);
        parcel.writeString(this.name);
        Integer num = this.status;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.attendUserNum);
        parcel.writeString(this.link);
        parcel.writeString(this.attendRule);
    }

    public LotteryUserActivityInfoActivityBean(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7) {
        this.f52921id = str;
        this.name = str2;
        this.status = num;
        this.startTime = str3;
        this.endTime = str4;
        this.attendUserNum = str5;
        this.link = str6;
        this.attendRule = str7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LotteryUserActivityInfoActivityBean(java.lang.String r10, java.lang.String r11, java.lang.Integer r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
