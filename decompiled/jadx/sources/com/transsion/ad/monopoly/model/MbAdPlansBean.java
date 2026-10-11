package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\t\u0010/\u001a\u00020\u0003HÆ\u0003J~\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00101J\u0006\u00102\u001a\u00020\u000fJ\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u000fHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014¨\u0006>"}, d2 = {"Lcom/transsion/ad/monopoly/model/MbAdPlansBean;", "Landroid/os/Parcelable;", "version", "", "adPlans", "", "Lcom/transsion/ad/monopoly/model/AdPlans;", "ctxAttributeConfig", "Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;", "genre", "versionAdScene", "adSceneConfigData", "userCreateTime", "", "newUserAdShieldHour", "", "countryCode", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getAdPlans", "()Ljava/util/List;", "getCtxAttributeConfig", "()Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;", "setCtxAttributeConfig", "(Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;)V", "getGenre", "setGenre", "(Ljava/lang/String;)V", "getVersionAdScene", "getAdSceneConfigData", "getUserCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNewUserAdShieldHour", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/ad/monopoly/model/MbAdPlansBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MbAdPlansBean implements Parcelable {
    public static final Parcelable.Creator<MbAdPlansBean> CREATOR = new a();
    private final List<AdPlans> adPlans;
    private final String adSceneConfigData;
    private final String countryCode;
    private CtxAttributeConfig ctxAttributeConfig;
    private String genre;
    private final Integer newUserAdShieldHour;
    private final Long userCreateTime;
    private final String version;
    private final String versionAdScene;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MbAdPlansBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            CtxAttributeConfig ctxAttributeConfig;
            Long l11;
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(AdPlans.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                ctxAttributeConfig = null;
            } else {
                ctxAttributeConfig = CtxAttributeConfig.CREATOR.createFromParcel(parcel);
            }
            CtxAttributeConfig ctxAttributeConfig2 = ctxAttributeConfig;
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new MbAdPlansBean(readString, arrayList, ctxAttributeConfig2, readString2, readString3, readString4, l11, num, parcel.readString());
        }

        /* renamed from: b */
        public final MbAdPlansBean[] newArray(int i11) {
            return new MbAdPlansBean[i11];
        }
    }

    public MbAdPlansBean(String str, List<AdPlans> list, CtxAttributeConfig ctxAttributeConfig2, String str2, String str3, String str4, Long l11, Integer num, String str5) {
        Intrinsics.h(str5, "countryCode");
        this.version = str;
        this.adPlans = list;
        this.ctxAttributeConfig = ctxAttributeConfig2;
        this.genre = str2;
        this.versionAdScene = str3;
        this.adSceneConfigData = str4;
        this.userCreateTime = l11;
        this.newUserAdShieldHour = num;
        this.countryCode = str5;
    }

    public static /* synthetic */ MbAdPlansBean copy$default(MbAdPlansBean mbAdPlansBean, String str, List list, CtxAttributeConfig ctxAttributeConfig2, String str2, String str3, String str4, Long l11, Integer num, String str5, int i11, Object obj) {
        String str6;
        List list2;
        CtxAttributeConfig ctxAttributeConfig3;
        String str7;
        String str8;
        String str9;
        Long l12;
        Integer num2;
        String str10;
        MbAdPlansBean mbAdPlansBean2 = mbAdPlansBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str6 = mbAdPlansBean2.version;
        } else {
            str6 = str;
        }
        if ((i12 & 2) != 0) {
            list2 = mbAdPlansBean2.adPlans;
        } else {
            list2 = list;
        }
        if ((i12 & 4) != 0) {
            ctxAttributeConfig3 = mbAdPlansBean2.ctxAttributeConfig;
        } else {
            ctxAttributeConfig3 = ctxAttributeConfig2;
        }
        if ((i12 & 8) != 0) {
            str7 = mbAdPlansBean2.genre;
        } else {
            str7 = str2;
        }
        if ((i12 & 16) != 0) {
            str8 = mbAdPlansBean2.versionAdScene;
        } else {
            str8 = str3;
        }
        if ((i12 & 32) != 0) {
            str9 = mbAdPlansBean2.adSceneConfigData;
        } else {
            str9 = str4;
        }
        if ((i12 & 64) != 0) {
            l12 = mbAdPlansBean2.userCreateTime;
        } else {
            l12 = l11;
        }
        if ((i12 & 128) != 0) {
            num2 = mbAdPlansBean2.newUserAdShieldHour;
        } else {
            num2 = num;
        }
        if ((i12 & 256) != 0) {
            str10 = mbAdPlansBean2.countryCode;
        } else {
            str10 = str5;
        }
        return mbAdPlansBean.copy(str6, list2, ctxAttributeConfig3, str7, str8, str9, l12, num2, str10);
    }

    public final String component1() {
        return this.version;
    }

    public final List<AdPlans> component2() {
        return this.adPlans;
    }

    public final CtxAttributeConfig component3() {
        return this.ctxAttributeConfig;
    }

    public final String component4() {
        return this.genre;
    }

    public final String component5() {
        return this.versionAdScene;
    }

    public final String component6() {
        return this.adSceneConfigData;
    }

    public final Long component7() {
        return this.userCreateTime;
    }

    public final Integer component8() {
        return this.newUserAdShieldHour;
    }

    public final String component9() {
        return this.countryCode;
    }

    public final MbAdPlansBean copy(String str, List<AdPlans> list, CtxAttributeConfig ctxAttributeConfig2, String str2, String str3, String str4, Long l11, Integer num, String str5) {
        String str6 = str5;
        Intrinsics.h(str6, "countryCode");
        return new MbAdPlansBean(str, list, ctxAttributeConfig2, str2, str3, str4, l11, num, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MbAdPlansBean)) {
            return false;
        }
        MbAdPlansBean mbAdPlansBean = (MbAdPlansBean) obj;
        if (Intrinsics.c(this.version, mbAdPlansBean.version) && Intrinsics.c(this.adPlans, mbAdPlansBean.adPlans) && Intrinsics.c(this.ctxAttributeConfig, mbAdPlansBean.ctxAttributeConfig) && Intrinsics.c(this.genre, mbAdPlansBean.genre) && Intrinsics.c(this.versionAdScene, mbAdPlansBean.versionAdScene) && Intrinsics.c(this.adSceneConfigData, mbAdPlansBean.adSceneConfigData) && Intrinsics.c(this.userCreateTime, mbAdPlansBean.userCreateTime) && Intrinsics.c(this.newUserAdShieldHour, mbAdPlansBean.newUserAdShieldHour) && Intrinsics.c(this.countryCode, mbAdPlansBean.countryCode)) {
            return true;
        }
        return false;
    }

    public final List<AdPlans> getAdPlans() {
        return this.adPlans;
    }

    public final String getAdSceneConfigData() {
        return this.adSceneConfigData;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final CtxAttributeConfig getCtxAttributeConfig() {
        return this.ctxAttributeConfig;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Integer getNewUserAdShieldHour() {
        return this.newUserAdShieldHour;
    }

    public final Long getUserCreateTime() {
        return this.userCreateTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVersionAdScene() {
        return this.versionAdScene;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.version;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        List<AdPlans> list = this.adPlans;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        CtxAttributeConfig ctxAttributeConfig2 = this.ctxAttributeConfig;
        if (ctxAttributeConfig2 == null) {
            i13 = 0;
        } else {
            i13 = ctxAttributeConfig2.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str2 = this.genre;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str3 = this.versionAdScene;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str4 = this.adSceneConfigData;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        Long l11 = this.userCreateTime;
        if (l11 == null) {
            i17 = 0;
        } else {
            i17 = l11.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        Integer num = this.newUserAdShieldHour;
        if (num != null) {
            i18 = num.hashCode();
        }
        return ((i25 + i18) * 31) + this.countryCode.hashCode();
    }

    public final void setCtxAttributeConfig(CtxAttributeConfig ctxAttributeConfig2) {
        this.ctxAttributeConfig = ctxAttributeConfig2;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public String toString() {
        String str = this.version;
        List<AdPlans> list = this.adPlans;
        CtxAttributeConfig ctxAttributeConfig2 = this.ctxAttributeConfig;
        String str2 = this.genre;
        String str3 = this.versionAdScene;
        String str4 = this.adSceneConfigData;
        Long l11 = this.userCreateTime;
        Integer num = this.newUserAdShieldHour;
        String str5 = this.countryCode;
        return "MbAdPlansBean(version=" + str + ", adPlans=" + list + ", ctxAttributeConfig=" + ctxAttributeConfig2 + ", genre=" + str2 + ", versionAdScene=" + str3 + ", adSceneConfigData=" + str4 + ", userCreateTime=" + l11 + ", newUserAdShieldHour=" + num + ", countryCode=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.version);
        List<AdPlans> list = this.adPlans;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (AdPlans writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        CtxAttributeConfig ctxAttributeConfig2 = this.ctxAttributeConfig;
        if (ctxAttributeConfig2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ctxAttributeConfig2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.genre);
        parcel.writeString(this.versionAdScene);
        parcel.writeString(this.adSceneConfigData);
        Long l11 = this.userCreateTime;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Integer num = this.newUserAdShieldHour;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.countryCode);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MbAdPlansBean(java.lang.String r14, java.util.List r15, com.transsion.ad.monopoly.model.CtxAttributeConfig r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.Long r20, java.lang.Integer r21, java.lang.String r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000a
        L_0x0009:
            r4 = r14
        L_0x000a:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0010
            r5 = r2
            goto L_0x0011
        L_0x0010:
            r5 = r15
        L_0x0011:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0017
            r6 = r2
            goto L_0x0019
        L_0x0017:
            r6 = r16
        L_0x0019:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x001f
            r7 = r2
            goto L_0x0021
        L_0x001f:
            r7 = r17
        L_0x0021:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0027
            r8 = r2
            goto L_0x0029
        L_0x0027:
            r8 = r18
        L_0x0029:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x002f
            r9 = r2
            goto L_0x0031
        L_0x002f:
            r9 = r19
        L_0x0031:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0037
            r10 = r2
            goto L_0x0039
        L_0x0037:
            r10 = r20
        L_0x0039:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x003f
            r11 = r2
            goto L_0x0041
        L_0x003f:
            r11 = r21
        L_0x0041:
            r3 = r13
            r12 = r22
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.model.MbAdPlansBean.<init>(java.lang.String, java.util.List, com.transsion.ad.monopoly.model.CtxAttributeConfig, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
