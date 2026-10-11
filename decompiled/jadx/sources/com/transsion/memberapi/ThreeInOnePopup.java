package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u0000 B2\u00020\u0001:\u0001CBS\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b(\u0010)Jj\u0010*\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b.\u0010\u001bJ\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b7\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\b?\u0010'R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bA\u0010)¨\u0006D"}, d2 = {"Lcom/transsion/memberapi/ThreeInOnePopup;", "Landroid/os/Parcelable;", "", "", "moduleOrder", "Lcom/transsion/memberapi/LotteryModule;", "lotteryModule", "Lcom/transsion/memberapi/PayModule;", "payModule", "Lcom/transsion/memberapi/MemberModule;", "memberModule", "Lcom/transsion/memberapi/AdModule;", "adModule", "Lcom/transsion/memberapi/LotteryDisableModule;", "lotteryDisableModule", "Lcom/transsion/memberapi/OrModule;", "orModule", "<init>", "(Ljava/util/List;Lcom/transsion/memberapi/LotteryModule;Lcom/transsion/memberapi/PayModule;Lcom/transsion/memberapi/MemberModule;Lcom/transsion/memberapi/AdModule;Lcom/transsion/memberapi/LotteryDisableModule;Lcom/transsion/memberapi/OrModule;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/transsion/memberapi/LotteryModule;", "component3", "()Lcom/transsion/memberapi/PayModule;", "component4", "()Lcom/transsion/memberapi/MemberModule;", "component5", "()Lcom/transsion/memberapi/AdModule;", "component6", "()Lcom/transsion/memberapi/LotteryDisableModule;", "component7", "()Lcom/transsion/memberapi/OrModule;", "copy", "(Ljava/util/List;Lcom/transsion/memberapi/LotteryModule;Lcom/transsion/memberapi/PayModule;Lcom/transsion/memberapi/MemberModule;Lcom/transsion/memberapi/AdModule;Lcom/transsion/memberapi/LotteryDisableModule;Lcom/transsion/memberapi/OrModule;)Lcom/transsion/memberapi/ThreeInOnePopup;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getModuleOrder", "Lcom/transsion/memberapi/LotteryModule;", "getLotteryModule", "Lcom/transsion/memberapi/PayModule;", "getPayModule", "Lcom/transsion/memberapi/MemberModule;", "getMemberModule", "Lcom/transsion/memberapi/AdModule;", "getAdModule", "Lcom/transsion/memberapi/LotteryDisableModule;", "getLotteryDisableModule", "Lcom/transsion/memberapi/OrModule;", "getOrModule", "Companion", "a", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ThreeInOnePopup implements Parcelable {
    public static final Parcelable.Creator<ThreeInOnePopup> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String THREE_IN_ONE_MODULE_TYPE_AD = "THREE_IN_ONE_MODULE_TYPE_AD";
    public static final String THREE_IN_ONE_MODULE_TYPE_LOTTERY = "THREE_IN_ONE_MODULE_TYPE_LOTTERY";
    public static final String THREE_IN_ONE_MODULE_TYPE_LOTTERY_DISABLE = "THREE_IN_ONE_MODULE_TYPE_LOTTERY_DISABLE";
    public static final String THREE_IN_ONE_MODULE_TYPE_MEMBER = "THREE_IN_ONE_MODULE_TYPE_MEMBER";
    public static final String THREE_IN_ONE_MODULE_TYPE_OR = "THREE_IN_ONE_MODULE_TYPE_OR";
    public static final String THREE_IN_ONE_MODULE_TYPE_PAY = "THREE_IN_ONE_MODULE_TYPE_PAY";
    public static final String THREE_IN_ONE_MODULE_TYPE_UNSPECIFIED = "THREE_IN_ONE_MODULE_TYPE_UNSPECIFIED";
    private final AdModule adModule;
    private final LotteryDisableModule lotteryDisableModule;
    private final LotteryModule lotteryModule;
    private final MemberModule memberModule;
    private final List<String> moduleOrder;
    private final OrModule orModule;
    private final PayModule payModule;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final ThreeInOnePopup createFromParcel(Parcel parcel) {
            LotteryModule lotteryModule;
            PayModule payModule;
            MemberModule memberModule;
            AdModule adModule;
            LotteryDisableModule lotteryDisableModule;
            Intrinsics.h(parcel, "parcel");
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            OrModule orModule = null;
            if (parcel.readInt() == 0) {
                lotteryModule = null;
            } else {
                lotteryModule = LotteryModule.CREATOR.createFromParcel(parcel);
            }
            LotteryModule lotteryModule2 = lotteryModule;
            if (parcel.readInt() == 0) {
                payModule = null;
            } else {
                payModule = PayModule.CREATOR.createFromParcel(parcel);
            }
            PayModule payModule2 = payModule;
            if (parcel.readInt() == 0) {
                memberModule = null;
            } else {
                memberModule = MemberModule.CREATOR.createFromParcel(parcel);
            }
            MemberModule memberModule2 = memberModule;
            if (parcel.readInt() == 0) {
                adModule = null;
            } else {
                adModule = AdModule.CREATOR.createFromParcel(parcel);
            }
            AdModule adModule2 = adModule;
            if (parcel.readInt() == 0) {
                lotteryDisableModule = null;
            } else {
                lotteryDisableModule = LotteryDisableModule.CREATOR.createFromParcel(parcel);
            }
            LotteryDisableModule lotteryDisableModule2 = lotteryDisableModule;
            if (parcel.readInt() != 0) {
                orModule = OrModule.CREATOR.createFromParcel(parcel);
            }
            return new ThreeInOnePopup(createStringArrayList, lotteryModule2, payModule2, memberModule2, adModule2, lotteryDisableModule2, orModule);
        }

        /* renamed from: b */
        public final ThreeInOnePopup[] newArray(int i11) {
            return new ThreeInOnePopup[i11];
        }
    }

    public ThreeInOnePopup(List<String> list, LotteryModule lotteryModule2, PayModule payModule2, MemberModule memberModule2, AdModule adModule2, LotteryDisableModule lotteryDisableModule2, OrModule orModule2) {
        this.moduleOrder = list;
        this.lotteryModule = lotteryModule2;
        this.payModule = payModule2;
        this.memberModule = memberModule2;
        this.adModule = adModule2;
        this.lotteryDisableModule = lotteryDisableModule2;
        this.orModule = orModule2;
    }

    public static /* synthetic */ ThreeInOnePopup copy$default(ThreeInOnePopup threeInOnePopup, List<String> list, LotteryModule lotteryModule2, PayModule payModule2, MemberModule memberModule2, AdModule adModule2, LotteryDisableModule lotteryDisableModule2, OrModule orModule2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = threeInOnePopup.moduleOrder;
        }
        if ((i11 & 2) != 0) {
            lotteryModule2 = threeInOnePopup.lotteryModule;
        }
        LotteryModule lotteryModule3 = lotteryModule2;
        if ((i11 & 4) != 0) {
            payModule2 = threeInOnePopup.payModule;
        }
        PayModule payModule3 = payModule2;
        if ((i11 & 8) != 0) {
            memberModule2 = threeInOnePopup.memberModule;
        }
        MemberModule memberModule3 = memberModule2;
        if ((i11 & 16) != 0) {
            adModule2 = threeInOnePopup.adModule;
        }
        AdModule adModule3 = adModule2;
        if ((i11 & 32) != 0) {
            lotteryDisableModule2 = threeInOnePopup.lotteryDisableModule;
        }
        LotteryDisableModule lotteryDisableModule3 = lotteryDisableModule2;
        if ((i11 & 64) != 0) {
            orModule2 = threeInOnePopup.orModule;
        }
        return threeInOnePopup.copy(list, lotteryModule3, payModule3, memberModule3, adModule3, lotteryDisableModule3, orModule2);
    }

    public final List<String> component1() {
        return this.moduleOrder;
    }

    public final LotteryModule component2() {
        return this.lotteryModule;
    }

    public final PayModule component3() {
        return this.payModule;
    }

    public final MemberModule component4() {
        return this.memberModule;
    }

    public final AdModule component5() {
        return this.adModule;
    }

    public final LotteryDisableModule component6() {
        return this.lotteryDisableModule;
    }

    public final OrModule component7() {
        return this.orModule;
    }

    public final ThreeInOnePopup copy(List<String> list, LotteryModule lotteryModule2, PayModule payModule2, MemberModule memberModule2, AdModule adModule2, LotteryDisableModule lotteryDisableModule2, OrModule orModule2) {
        return new ThreeInOnePopup(list, lotteryModule2, payModule2, memberModule2, adModule2, lotteryDisableModule2, orModule2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreeInOnePopup)) {
            return false;
        }
        ThreeInOnePopup threeInOnePopup = (ThreeInOnePopup) obj;
        if (Intrinsics.c(this.moduleOrder, threeInOnePopup.moduleOrder) && Intrinsics.c(this.lotteryModule, threeInOnePopup.lotteryModule) && Intrinsics.c(this.payModule, threeInOnePopup.payModule) && Intrinsics.c(this.memberModule, threeInOnePopup.memberModule) && Intrinsics.c(this.adModule, threeInOnePopup.adModule) && Intrinsics.c(this.lotteryDisableModule, threeInOnePopup.lotteryDisableModule) && Intrinsics.c(this.orModule, threeInOnePopup.orModule)) {
            return true;
        }
        return false;
    }

    public final AdModule getAdModule() {
        return this.adModule;
    }

    public final LotteryDisableModule getLotteryDisableModule() {
        return this.lotteryDisableModule;
    }

    public final LotteryModule getLotteryModule() {
        return this.lotteryModule;
    }

    public final MemberModule getMemberModule() {
        return this.memberModule;
    }

    public final List<String> getModuleOrder() {
        return this.moduleOrder;
    }

    public final OrModule getOrModule() {
        return this.orModule;
    }

    public final PayModule getPayModule() {
        return this.payModule;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        List<String> list = this.moduleOrder;
        int i17 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i18 = i11 * 31;
        LotteryModule lotteryModule2 = this.lotteryModule;
        if (lotteryModule2 == null) {
            i12 = 0;
        } else {
            i12 = lotteryModule2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        PayModule payModule2 = this.payModule;
        if (payModule2 == null) {
            i13 = 0;
        } else {
            i13 = payModule2.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        MemberModule memberModule2 = this.memberModule;
        if (memberModule2 == null) {
            i14 = 0;
        } else {
            i14 = memberModule2.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        AdModule adModule2 = this.adModule;
        if (adModule2 == null) {
            i15 = 0;
        } else {
            i15 = adModule2.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        LotteryDisableModule lotteryDisableModule2 = this.lotteryDisableModule;
        if (lotteryDisableModule2 == null) {
            i16 = 0;
        } else {
            i16 = lotteryDisableModule2.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        OrModule orModule2 = this.orModule;
        if (orModule2 != null) {
            i17 = orModule2.hashCode();
        }
        return i23 + i17;
    }

    public String toString() {
        List<String> list = this.moduleOrder;
        LotteryModule lotteryModule2 = this.lotteryModule;
        PayModule payModule2 = this.payModule;
        MemberModule memberModule2 = this.memberModule;
        AdModule adModule2 = this.adModule;
        LotteryDisableModule lotteryDisableModule2 = this.lotteryDisableModule;
        OrModule orModule2 = this.orModule;
        return "ThreeInOnePopup(moduleOrder=" + list + ", lotteryModule=" + lotteryModule2 + ", payModule=" + payModule2 + ", memberModule=" + memberModule2 + ", adModule=" + adModule2 + ", lotteryDisableModule=" + lotteryDisableModule2 + ", orModule=" + orModule2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeStringList(this.moduleOrder);
        LotteryModule lotteryModule2 = this.lotteryModule;
        if (lotteryModule2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lotteryModule2.writeToParcel(parcel, i11);
        }
        PayModule payModule2 = this.payModule;
        if (payModule2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            payModule2.writeToParcel(parcel, i11);
        }
        MemberModule memberModule2 = this.memberModule;
        if (memberModule2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            memberModule2.writeToParcel(parcel, i11);
        }
        AdModule adModule2 = this.adModule;
        if (adModule2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            adModule2.writeToParcel(parcel, i11);
        }
        LotteryDisableModule lotteryDisableModule2 = this.lotteryDisableModule;
        if (lotteryDisableModule2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lotteryDisableModule2.writeToParcel(parcel, i11);
        }
        OrModule orModule2 = this.orModule;
        if (orModule2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        orModule2.writeToParcel(parcel, i11);
    }
}
