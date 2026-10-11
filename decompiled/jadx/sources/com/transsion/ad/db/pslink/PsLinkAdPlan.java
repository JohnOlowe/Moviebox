package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\bF\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B­\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J¾\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010QJ\u0006\u0010R\u001a\u00020\u0003J\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VHÖ\u0003J\t\u0010W\u001a\u00020\u0003HÖ\u0001J\t\u0010X\u001a\u00020\u0005HÖ\u0001J\u0016\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0018\"\u0004\b:\u0010\u001aR\u001a\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0018\"\u0004\b<\u0010\u001aR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010\u001eR\u001a\u0010\u0014\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0018\"\u0004\b?\u0010\u001a¨\u0006^"}, d2 = {"Lcom/transsion/ad/db/pslink/PsLinkAdPlan;", "Landroid/os/Parcelable;", "id", "", "nonId", "", "adSource", "extAdSlot", "rank", "psPlanId", "psLinkAdInfoStr", "psInfoJson", "updateTimestamp", "", "showMax", "clickMax", "showHours", "showedTimes", "clickedTimes", "showDate", "isOffer", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;IILjava/lang/String;I)V", "getId", "()I", "setId", "(I)V", "getNonId", "()Ljava/lang/String;", "setNonId", "(Ljava/lang/String;)V", "getAdSource", "setAdSource", "getExtAdSlot", "setExtAdSlot", "getRank", "setRank", "getPsPlanId", "setPsPlanId", "getPsLinkAdInfoStr", "setPsLinkAdInfoStr", "getPsInfoJson", "setPsInfoJson", "getUpdateTimestamp", "()Ljava/lang/Long;", "setUpdateTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getShowMax", "()Ljava/lang/Integer;", "setShowMax", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getClickMax", "setClickMax", "getShowHours", "setShowHours", "getShowedTimes", "setShowedTimes", "getClickedTimes", "setClickedTimes", "getShowDate", "setShowDate", "setOffer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;IILjava/lang/String;I)Lcom/transsion/ad/db/pslink/PsLinkAdPlan;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PsLinkAdPlan implements Parcelable {
    public static final Parcelable.Creator<PsLinkAdPlan> CREATOR = new a();
    private String adSource;
    private Integer clickMax;
    private int clickedTimes;
    private String extAdSlot;

    /* renamed from: id  reason: collision with root package name */
    private int f51443id;
    private int isOffer;
    private String nonId;
    private String psInfoJson;
    private String psLinkAdInfoStr;
    private String psPlanId;
    private int rank;
    private String showDate;
    private String showHours;
    private Integer showMax;
    private int showedTimes;
    private Long updateTimestamp;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PsLinkAdPlan createFromParcel(Parcel parcel) {
            Long l11;
            Integer num;
            Integer num2;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            int readInt2 = parcel.readInt();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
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
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            return new PsLinkAdPlan(readInt, readString, readString2, readString3, readInt2, readString4, readString5, readString6, l11, num, num2, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
        }

        /* renamed from: b */
        public final PsLinkAdPlan[] newArray(int i11) {
            return new PsLinkAdPlan[i11];
        }
    }

    public PsLinkAdPlan(int i11, String str, String str2, String str3, int i12, String str4, String str5, String str6, Long l11, Integer num, Integer num2, String str7, int i13, int i14, String str8, int i15) {
        Intrinsics.h(str, "nonId");
        Intrinsics.h(str2, "adSource");
        Intrinsics.h(str3, "extAdSlot");
        this.f51443id = i11;
        this.nonId = str;
        this.adSource = str2;
        this.extAdSlot = str3;
        this.rank = i12;
        this.psPlanId = str4;
        this.psLinkAdInfoStr = str5;
        this.psInfoJson = str6;
        this.updateTimestamp = l11;
        this.showMax = num;
        this.clickMax = num2;
        this.showHours = str7;
        this.showedTimes = i13;
        this.clickedTimes = i14;
        this.showDate = str8;
        this.isOffer = i15;
    }

    public static /* synthetic */ PsLinkAdPlan copy$default(PsLinkAdPlan psLinkAdPlan, int i11, String str, String str2, String str3, int i12, String str4, String str5, String str6, Long l11, Integer num, Integer num2, String str7, int i13, int i14, String str8, int i15, int i16, Object obj) {
        int i17;
        String str9;
        String str10;
        String str11;
        int i18;
        String str12;
        String str13;
        String str14;
        Long l12;
        Integer num3;
        Integer num4;
        String str15;
        int i19;
        int i20;
        String str16;
        int i21;
        PsLinkAdPlan psLinkAdPlan2 = psLinkAdPlan;
        int i22 = i16;
        if ((i22 & 1) != 0) {
            i17 = psLinkAdPlan2.f51443id;
        } else {
            i17 = i11;
        }
        if ((i22 & 2) != 0) {
            str9 = psLinkAdPlan2.nonId;
        } else {
            str9 = str;
        }
        if ((i22 & 4) != 0) {
            str10 = psLinkAdPlan2.adSource;
        } else {
            str10 = str2;
        }
        if ((i22 & 8) != 0) {
            str11 = psLinkAdPlan2.extAdSlot;
        } else {
            str11 = str3;
        }
        if ((i22 & 16) != 0) {
            i18 = psLinkAdPlan2.rank;
        } else {
            i18 = i12;
        }
        if ((i22 & 32) != 0) {
            str12 = psLinkAdPlan2.psPlanId;
        } else {
            str12 = str4;
        }
        if ((i22 & 64) != 0) {
            str13 = psLinkAdPlan2.psLinkAdInfoStr;
        } else {
            str13 = str5;
        }
        if ((i22 & 128) != 0) {
            str14 = psLinkAdPlan2.psInfoJson;
        } else {
            str14 = str6;
        }
        if ((i22 & 256) != 0) {
            l12 = psLinkAdPlan2.updateTimestamp;
        } else {
            l12 = l11;
        }
        if ((i22 & 512) != 0) {
            num3 = psLinkAdPlan2.showMax;
        } else {
            num3 = num;
        }
        if ((i22 & 1024) != 0) {
            num4 = psLinkAdPlan2.clickMax;
        } else {
            num4 = num2;
        }
        if ((i22 & 2048) != 0) {
            str15 = psLinkAdPlan2.showHours;
        } else {
            str15 = str7;
        }
        if ((i22 & 4096) != 0) {
            i19 = psLinkAdPlan2.showedTimes;
        } else {
            i19 = i13;
        }
        if ((i22 & 8192) != 0) {
            i20 = psLinkAdPlan2.clickedTimes;
        } else {
            i20 = i14;
        }
        int i23 = i20;
        if ((i22 & 16384) != 0) {
            str16 = psLinkAdPlan2.showDate;
        } else {
            str16 = str8;
        }
        if ((i22 & 32768) != 0) {
            i21 = psLinkAdPlan2.isOffer;
        } else {
            i21 = i15;
        }
        return psLinkAdPlan.copy(i17, str9, str10, str11, i18, str12, str13, str14, l12, num3, num4, str15, i19, i23, str16, i21);
    }

    public final int component1() {
        return this.f51443id;
    }

    public final Integer component10() {
        return this.showMax;
    }

    public final Integer component11() {
        return this.clickMax;
    }

    public final String component12() {
        return this.showHours;
    }

    public final int component13() {
        return this.showedTimes;
    }

    public final int component14() {
        return this.clickedTimes;
    }

    public final String component15() {
        return this.showDate;
    }

    public final int component16() {
        return this.isOffer;
    }

    public final String component2() {
        return this.nonId;
    }

    public final String component3() {
        return this.adSource;
    }

    public final String component4() {
        return this.extAdSlot;
    }

    public final int component5() {
        return this.rank;
    }

    public final String component6() {
        return this.psPlanId;
    }

    public final String component7() {
        return this.psLinkAdInfoStr;
    }

    public final String component8() {
        return this.psInfoJson;
    }

    public final Long component9() {
        return this.updateTimestamp;
    }

    public final PsLinkAdPlan copy(int i11, String str, String str2, String str3, int i12, String str4, String str5, String str6, Long l11, Integer num, Integer num2, String str7, int i13, int i14, String str8, int i15) {
        int i16 = i11;
        Intrinsics.h(str, "nonId");
        Intrinsics.h(str2, "adSource");
        Intrinsics.h(str3, "extAdSlot");
        return new PsLinkAdPlan(i11, str, str2, str3, i12, str4, str5, str6, l11, num, num2, str7, i13, i14, str8, i15);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PsLinkAdPlan)) {
            return false;
        }
        PsLinkAdPlan psLinkAdPlan = (PsLinkAdPlan) obj;
        if (this.f51443id == psLinkAdPlan.f51443id && Intrinsics.c(this.nonId, psLinkAdPlan.nonId) && Intrinsics.c(this.adSource, psLinkAdPlan.adSource) && Intrinsics.c(this.extAdSlot, psLinkAdPlan.extAdSlot) && this.rank == psLinkAdPlan.rank && Intrinsics.c(this.psPlanId, psLinkAdPlan.psPlanId) && Intrinsics.c(this.psLinkAdInfoStr, psLinkAdPlan.psLinkAdInfoStr) && Intrinsics.c(this.psInfoJson, psLinkAdPlan.psInfoJson) && Intrinsics.c(this.updateTimestamp, psLinkAdPlan.updateTimestamp) && Intrinsics.c(this.showMax, psLinkAdPlan.showMax) && Intrinsics.c(this.clickMax, psLinkAdPlan.clickMax) && Intrinsics.c(this.showHours, psLinkAdPlan.showHours) && this.showedTimes == psLinkAdPlan.showedTimes && this.clickedTimes == psLinkAdPlan.clickedTimes && Intrinsics.c(this.showDate, psLinkAdPlan.showDate) && this.isOffer == psLinkAdPlan.isOffer) {
            return true;
        }
        return false;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final Integer getClickMax() {
        return this.clickMax;
    }

    public final int getClickedTimes() {
        return this.clickedTimes;
    }

    public final String getExtAdSlot() {
        return this.extAdSlot;
    }

    public final int getId() {
        return this.f51443id;
    }

    public final String getNonId() {
        return this.nonId;
    }

    public final String getPsInfoJson() {
        return this.psInfoJson;
    }

    public final String getPsLinkAdInfoStr() {
        return this.psLinkAdInfoStr;
    }

    public final String getPsPlanId() {
        return this.psPlanId;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getShowDate() {
        return this.showDate;
    }

    public final String getShowHours() {
        return this.showHours;
    }

    public final Integer getShowMax() {
        return this.showMax;
    }

    public final int getShowedTimes() {
        return this.showedTimes;
    }

    public final Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int hashCode = ((((((((this.f51443id * 31) + this.nonId.hashCode()) * 31) + this.adSource.hashCode()) * 31) + this.extAdSlot.hashCode()) * 31) + this.rank) * 31;
        String str = this.psPlanId;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = (hashCode + i11) * 31;
        String str2 = this.psLinkAdInfoStr;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.psInfoJson;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        Long l11 = this.updateTimestamp;
        if (l11 == null) {
            i14 = 0;
        } else {
            i14 = l11.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        Integer num = this.showMax;
        if (num == null) {
            i15 = 0;
        } else {
            i15 = num.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Integer num2 = this.clickMax;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str4 = this.showHours;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i25 = (((((i24 + i17) * 31) + this.showedTimes) * 31) + this.clickedTimes) * 31;
        String str5 = this.showDate;
        if (str5 != null) {
            i18 = str5.hashCode();
        }
        return ((i25 + i18) * 31) + this.isOffer;
    }

    public final int isOffer() {
        return this.isOffer;
    }

    public final void setAdSource(String str) {
        Intrinsics.h(str, "<set-?>");
        this.adSource = str;
    }

    public final void setClickMax(Integer num) {
        this.clickMax = num;
    }

    public final void setClickedTimes(int i11) {
        this.clickedTimes = i11;
    }

    public final void setExtAdSlot(String str) {
        Intrinsics.h(str, "<set-?>");
        this.extAdSlot = str;
    }

    public final void setId(int i11) {
        this.f51443id = i11;
    }

    public final void setNonId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.nonId = str;
    }

    public final void setOffer(int i11) {
        this.isOffer = i11;
    }

    public final void setPsInfoJson(String str) {
        this.psInfoJson = str;
    }

    public final void setPsLinkAdInfoStr(String str) {
        this.psLinkAdInfoStr = str;
    }

    public final void setPsPlanId(String str) {
        this.psPlanId = str;
    }

    public final void setRank(int i11) {
        this.rank = i11;
    }

    public final void setShowDate(String str) {
        this.showDate = str;
    }

    public final void setShowHours(String str) {
        this.showHours = str;
    }

    public final void setShowMax(Integer num) {
        this.showMax = num;
    }

    public final void setShowedTimes(int i11) {
        this.showedTimes = i11;
    }

    public final void setUpdateTimestamp(Long l11) {
        this.updateTimestamp = l11;
    }

    public String toString() {
        int i11 = this.f51443id;
        String str = this.nonId;
        String str2 = this.adSource;
        String str3 = this.extAdSlot;
        int i12 = this.rank;
        String str4 = this.psPlanId;
        String str5 = this.psLinkAdInfoStr;
        String str6 = this.psInfoJson;
        Long l11 = this.updateTimestamp;
        Integer num = this.showMax;
        Integer num2 = this.clickMax;
        String str7 = this.showHours;
        int i13 = this.showedTimes;
        int i14 = this.clickedTimes;
        String str8 = this.showDate;
        int i15 = this.isOffer;
        return "PsLinkAdPlan(id=" + i11 + ", nonId=" + str + ", adSource=" + str2 + ", extAdSlot=" + str3 + ", rank=" + i12 + ", psPlanId=" + str4 + ", psLinkAdInfoStr=" + str5 + ", psInfoJson=" + str6 + ", updateTimestamp=" + l11 + ", showMax=" + num + ", clickMax=" + num2 + ", showHours=" + str7 + ", showedTimes=" + i13 + ", clickedTimes=" + i14 + ", showDate=" + str8 + ", isOffer=" + i15 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.f51443id);
        parcel.writeString(this.nonId);
        parcel.writeString(this.adSource);
        parcel.writeString(this.extAdSlot);
        parcel.writeInt(this.rank);
        parcel.writeString(this.psPlanId);
        parcel.writeString(this.psLinkAdInfoStr);
        parcel.writeString(this.psInfoJson);
        Long l11 = this.updateTimestamp;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Integer num = this.showMax;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.clickMax;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.showHours);
        parcel.writeInt(this.showedTimes);
        parcel.writeInt(this.clickedTimes);
        parcel.writeString(this.showDate);
        parcel.writeInt(this.isOffer);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PsLinkAdPlan(int r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, int r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.Long r29, java.lang.Integer r30, java.lang.Integer r31, java.lang.String r32, int r33, int r34, java.lang.String r35, int r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r20 = this;
            r0 = r37
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r8 = r2
            goto L_0x000b
        L_0x0009:
            r8 = r25
        L_0x000b:
            r1 = r0 & 32
            r3 = 0
            if (r1 == 0) goto L_0x0012
            r9 = r3
            goto L_0x0014
        L_0x0012:
            r9 = r26
        L_0x0014:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x001a
            r10 = r3
            goto L_0x001c
        L_0x001a:
            r10 = r27
        L_0x001c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0022
            r11 = r3
            goto L_0x0024
        L_0x0022:
            r11 = r28
        L_0x0024:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x002a
            r12 = r3
            goto L_0x002c
        L_0x002a:
            r12 = r29
        L_0x002c:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0032
            r13 = r3
            goto L_0x0034
        L_0x0032:
            r13 = r30
        L_0x0034:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x003a
            r14 = r3
            goto L_0x003c
        L_0x003a:
            r14 = r31
        L_0x003c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0042
            r15 = r3
            goto L_0x0044
        L_0x0042:
            r15 = r32
        L_0x0044:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x004b
            r16 = r2
            goto L_0x004d
        L_0x004b:
            r16 = r33
        L_0x004d:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0054
            r17 = r2
            goto L_0x0056
        L_0x0054:
            r17 = r34
        L_0x0056:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x005d
            r18 = r3
            goto L_0x005f
        L_0x005d:
            r18 = r35
        L_0x005f:
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r19 = r36
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.pslink.PsLinkAdPlan.<init>(int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.String, int, int, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
