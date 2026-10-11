package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/transsion/bean/lottery/LotteryDrawResultEntity;", "Landroid/os/Parcelable;", "result", "Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;", "<init>", "(Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;)V", "getResult", "()Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LotteryResultBean", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryDrawResultEntity implements Parcelable {
    public static final Parcelable.Creator<LotteryDrawResultEntity> CREATOR = new a();
    private final LotteryResultBean result;

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006."}, d2 = {"Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;", "Landroid/os/Parcelable;", "id", "", "activityId", "price", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceBean;", "needClaim", "claimStatus", "needFill", "fillStatus", "fulfillStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getActivityId", "getPrice", "()Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceBean;", "getNeedClaim", "getClaimStatus", "getNeedFill", "getFillStatus", "getFulfillStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class LotteryResultBean implements Parcelable {
        public static final Parcelable.Creator<LotteryResultBean> CREATOR = new a();
        private final String activityId;
        private final String claimStatus;
        private final String fillStatus;
        private final String fulfillStatus;

        /* renamed from: id  reason: collision with root package name */
        private final String f52920id;
        private final String needClaim;
        private final String needFill;
        private final LotteryUserActivityInfoPriceBean price;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final LotteryResultBean createFromParcel(Parcel parcel) {
                LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean;
                Intrinsics.h(parcel, "parcel");
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                if (parcel.readInt() == 0) {
                    lotteryUserActivityInfoPriceBean = null;
                } else {
                    lotteryUserActivityInfoPriceBean = LotteryUserActivityInfoPriceBean.CREATOR.createFromParcel(parcel);
                }
                return new LotteryResultBean(readString, readString2, lotteryUserActivityInfoPriceBean, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* renamed from: b */
            public final LotteryResultBean[] newArray(int i11) {
                return new LotteryResultBean[i11];
            }
        }

        public LotteryResultBean() {
            this((String) null, (String) null, (LotteryUserActivityInfoPriceBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 255, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ LotteryResultBean copy$default(LotteryResultBean lotteryResultBean, String str, String str2, LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean, String str3, String str4, String str5, String str6, String str7, int i11, Object obj) {
            String str8;
            String str9;
            LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean2;
            String str10;
            String str11;
            String str12;
            String str13;
            String str14;
            LotteryResultBean lotteryResultBean2 = lotteryResultBean;
            int i12 = i11;
            if ((i12 & 1) != 0) {
                str8 = lotteryResultBean2.f52920id;
            } else {
                str8 = str;
            }
            if ((i12 & 2) != 0) {
                str9 = lotteryResultBean2.activityId;
            } else {
                str9 = str2;
            }
            if ((i12 & 4) != 0) {
                lotteryUserActivityInfoPriceBean2 = lotteryResultBean2.price;
            } else {
                lotteryUserActivityInfoPriceBean2 = lotteryUserActivityInfoPriceBean;
            }
            if ((i12 & 8) != 0) {
                str10 = lotteryResultBean2.needClaim;
            } else {
                str10 = str3;
            }
            if ((i12 & 16) != 0) {
                str11 = lotteryResultBean2.claimStatus;
            } else {
                str11 = str4;
            }
            if ((i12 & 32) != 0) {
                str12 = lotteryResultBean2.needFill;
            } else {
                str12 = str5;
            }
            if ((i12 & 64) != 0) {
                str13 = lotteryResultBean2.fillStatus;
            } else {
                str13 = str6;
            }
            if ((i12 & 128) != 0) {
                str14 = lotteryResultBean2.fulfillStatus;
            } else {
                str14 = str7;
            }
            return lotteryResultBean.copy(str8, str9, lotteryUserActivityInfoPriceBean2, str10, str11, str12, str13, str14);
        }

        public final String component1() {
            return this.f52920id;
        }

        public final String component2() {
            return this.activityId;
        }

        public final LotteryUserActivityInfoPriceBean component3() {
            return this.price;
        }

        public final String component4() {
            return this.needClaim;
        }

        public final String component5() {
            return this.claimStatus;
        }

        public final String component6() {
            return this.needFill;
        }

        public final String component7() {
            return this.fillStatus;
        }

        public final String component8() {
            return this.fulfillStatus;
        }

        public final LotteryResultBean copy(String str, String str2, LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean, String str3, String str4, String str5, String str6, String str7) {
            return new LotteryResultBean(str, str2, lotteryUserActivityInfoPriceBean, str3, str4, str5, str6, str7);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LotteryResultBean)) {
                return false;
            }
            LotteryResultBean lotteryResultBean = (LotteryResultBean) obj;
            if (Intrinsics.c(this.f52920id, lotteryResultBean.f52920id) && Intrinsics.c(this.activityId, lotteryResultBean.activityId) && Intrinsics.c(this.price, lotteryResultBean.price) && Intrinsics.c(this.needClaim, lotteryResultBean.needClaim) && Intrinsics.c(this.claimStatus, lotteryResultBean.claimStatus) && Intrinsics.c(this.needFill, lotteryResultBean.needFill) && Intrinsics.c(this.fillStatus, lotteryResultBean.fillStatus) && Intrinsics.c(this.fulfillStatus, lotteryResultBean.fulfillStatus)) {
                return true;
            }
            return false;
        }

        public final String getActivityId() {
            return this.activityId;
        }

        public final String getClaimStatus() {
            return this.claimStatus;
        }

        public final String getFillStatus() {
            return this.fillStatus;
        }

        public final String getFulfillStatus() {
            return this.fulfillStatus;
        }

        public final String getId() {
            return this.f52920id;
        }

        public final String getNeedClaim() {
            return this.needClaim;
        }

        public final String getNeedFill() {
            return this.needFill;
        }

        public final LotteryUserActivityInfoPriceBean getPrice() {
            return this.price;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            String str = this.f52920id;
            int i18 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i19 = i11 * 31;
            String str2 = this.activityId;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i20 = (i19 + i12) * 31;
            LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean = this.price;
            if (lotteryUserActivityInfoPriceBean == null) {
                i13 = 0;
            } else {
                i13 = lotteryUserActivityInfoPriceBean.hashCode();
            }
            int i21 = (i20 + i13) * 31;
            String str3 = this.needClaim;
            if (str3 == null) {
                i14 = 0;
            } else {
                i14 = str3.hashCode();
            }
            int i22 = (i21 + i14) * 31;
            String str4 = this.claimStatus;
            if (str4 == null) {
                i15 = 0;
            } else {
                i15 = str4.hashCode();
            }
            int i23 = (i22 + i15) * 31;
            String str5 = this.needFill;
            if (str5 == null) {
                i16 = 0;
            } else {
                i16 = str5.hashCode();
            }
            int i24 = (i23 + i16) * 31;
            String str6 = this.fillStatus;
            if (str6 == null) {
                i17 = 0;
            } else {
                i17 = str6.hashCode();
            }
            int i25 = (i24 + i17) * 31;
            String str7 = this.fulfillStatus;
            if (str7 != null) {
                i18 = str7.hashCode();
            }
            return i25 + i18;
        }

        public String toString() {
            String str = this.f52920id;
            String str2 = this.activityId;
            LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean = this.price;
            String str3 = this.needClaim;
            String str4 = this.claimStatus;
            String str5 = this.needFill;
            String str6 = this.fillStatus;
            String str7 = this.fulfillStatus;
            return "LotteryResultBean(id=" + str + ", activityId=" + str2 + ", price=" + lotteryUserActivityInfoPriceBean + ", needClaim=" + str3 + ", claimStatus=" + str4 + ", needFill=" + str5 + ", fillStatus=" + str6 + ", fulfillStatus=" + str7 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.f52920id);
            parcel.writeString(this.activityId);
            LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean = this.price;
            if (lotteryUserActivityInfoPriceBean == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                lotteryUserActivityInfoPriceBean.writeToParcel(parcel, i11);
            }
            parcel.writeString(this.needClaim);
            parcel.writeString(this.claimStatus);
            parcel.writeString(this.needFill);
            parcel.writeString(this.fillStatus);
            parcel.writeString(this.fulfillStatus);
        }

        public LotteryResultBean(String str, String str2, LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean, String str3, String str4, String str5, String str6, String str7) {
            this.f52920id = str;
            this.activityId = str2;
            this.price = lotteryUserActivityInfoPriceBean;
            this.needClaim = str3;
            this.claimStatus = str4;
            this.needFill = str5;
            this.fillStatus = str6;
            this.fulfillStatus = str7;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ LotteryResultBean(java.lang.String r10, java.lang.String r11, com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.bean.lottery.LotteryDrawResultEntity.LotteryResultBean.<init>(java.lang.String, java.lang.String, com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryDrawResultEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new LotteryDrawResultEntity(LotteryResultBean.CREATOR.createFromParcel(parcel));
        }

        /* renamed from: b */
        public final LotteryDrawResultEntity[] newArray(int i11) {
            return new LotteryDrawResultEntity[i11];
        }
    }

    public LotteryDrawResultEntity(LotteryResultBean lotteryResultBean) {
        Intrinsics.h(lotteryResultBean, "result");
        this.result = lotteryResultBean;
    }

    public static /* synthetic */ LotteryDrawResultEntity copy$default(LotteryDrawResultEntity lotteryDrawResultEntity, LotteryResultBean lotteryResultBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lotteryResultBean = lotteryDrawResultEntity.result;
        }
        return lotteryDrawResultEntity.copy(lotteryResultBean);
    }

    public final LotteryResultBean component1() {
        return this.result;
    }

    public final LotteryDrawResultEntity copy(LotteryResultBean lotteryResultBean) {
        Intrinsics.h(lotteryResultBean, "result");
        return new LotteryDrawResultEntity(lotteryResultBean);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof LotteryDrawResultEntity) && Intrinsics.c(this.result, ((LotteryDrawResultEntity) obj).result)) {
            return true;
        }
        return false;
    }

    public final LotteryResultBean getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    public String toString() {
        LotteryResultBean lotteryResultBean = this.result;
        return "LotteryDrawResultEntity(result=" + lotteryResultBean + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        this.result.writeToParcel(parcel, i11);
    }
}
