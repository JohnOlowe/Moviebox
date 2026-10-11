/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.AdModule;
import com.transsion.memberapi.LotteryDisableModule;
import com.transsion.memberapi.LotteryModule;
import com.transsion.memberapi.MemberModule;
import com.transsion.memberapi.OrModule;
import com.transsion.memberapi.PayModule;
import com.transsion.memberapi.ThreeInOnePopup$a;
import com.transsion.memberapi.ThreeInOnePopup$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ThreeInOnePopup
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final ThreeInOnePopup$a Companion;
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
    private final List moduleOrder;
    private final OrModule orModule;
    private final PayModule payModule;

    static {
        Object object = new ThreeInOnePopup$a(null);
        Companion = object;
        CREATOR = object = new ThreeInOnePopup$b();
    }

    public ThreeInOnePopup(List list2, LotteryModule lotteryModule, PayModule payModule, MemberModule memberModule, AdModule adModule, LotteryDisableModule lotteryDisableModule, OrModule orModule) {
        this.moduleOrder = list2;
        this.lotteryModule = lotteryModule;
        this.payModule = payModule;
        this.memberModule = memberModule;
        this.adModule = adModule;
        this.lotteryDisableModule = lotteryDisableModule;
        this.orModule = orModule;
    }

    public static /* synthetic */ ThreeInOnePopup copy$default(ThreeInOnePopup threeInOnePopup, List list2, LotteryModule parcelable, PayModule object, MemberModule object2, AdModule parcelable2, LotteryDisableModule parcelable3, OrModule parcelable4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = threeInOnePopup.moduleOrder;
        }
        if ((n9 = n8 & 2) != 0) {
            parcelable = threeInOnePopup.lotteryModule;
        }
        object3 = parcelable;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object = threeInOnePopup.payModule;
        }
        PayModule payModule = object;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = threeInOnePopup.memberModule;
        }
        MemberModule memberModule = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            parcelable2 = threeInOnePopup.adModule;
        }
        AdModule adModule = parcelable2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            parcelable3 = threeInOnePopup.lotteryDisableModule;
        }
        LotteryDisableModule lotteryDisableModule = parcelable3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            parcelable4 = threeInOnePopup.orModule;
        }
        OrModule orModule = parcelable4;
        parcelable = threeInOnePopup;
        object = list2;
        object2 = object3;
        parcelable2 = payModule;
        parcelable3 = memberModule;
        parcelable4 = adModule;
        object3 = orModule;
        return threeInOnePopup.copy(list2, (LotteryModule)object2, payModule, memberModule, adModule, lotteryDisableModule, orModule);
    }

    public final List component1() {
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

    public final ThreeInOnePopup copy(List list2, LotteryModule lotteryModule, PayModule payModule, MemberModule memberModule, AdModule adModule, LotteryDisableModule lotteryDisableModule, OrModule orModule) {
        ThreeInOnePopup threeInOnePopup = new ThreeInOnePopup(list2, lotteryModule, payModule, memberModule, adModule, lotteryDisableModule, orModule);
        return threeInOnePopup;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ThreeInOnePopup;
        if (!bl2) {
            return false;
        }
        object = (ThreeInOnePopup)object;
        Object object2 = this.moduleOrder;
        Object object3 = ((ThreeInOnePopup)object).moduleOrder;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lotteryModule;
        object3 = ((ThreeInOnePopup)object).lotteryModule;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.payModule;
        object3 = ((ThreeInOnePopup)object).payModule;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberModule;
        object3 = ((ThreeInOnePopup)object).memberModule;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adModule;
        object3 = ((ThreeInOnePopup)object).adModule;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lotteryDisableModule;
        object3 = ((ThreeInOnePopup)object).lotteryDisableModule;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.orModule;
        object = ((ThreeInOnePopup)object).orModule;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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

    public final List getModuleOrder() {
        return this.moduleOrder;
    }

    public final OrModule getOrModule() {
        return this.orModule;
    }

    public final PayModule getPayModule() {
        return this.payModule;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.moduleOrder;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Parcelable parcelable = this.lotteryModule;
        if (parcelable == null) {
            n8 = 0;
            parcelable = null;
        } else {
            n8 = ((LotteryModule)parcelable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        parcelable = this.payModule;
        if (parcelable == null) {
            n8 = 0;
            parcelable = null;
        } else {
            n8 = ((PayModule)parcelable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        parcelable = this.memberModule;
        if (parcelable == null) {
            n8 = 0;
            parcelable = null;
        } else {
            n8 = ((MemberModule)parcelable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        parcelable = this.adModule;
        if (parcelable == null) {
            n8 = 0;
            parcelable = null;
        } else {
            n8 = ((AdModule)parcelable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        parcelable = this.lotteryDisableModule;
        if (parcelable == null) {
            n8 = 0;
            parcelable = null;
        } else {
            n8 = ((LotteryDisableModule)parcelable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        parcelable = this.orModule;
        if (parcelable != null) {
            n10 = ((OrModule)parcelable).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        List list2 = this.moduleOrder;
        LotteryModule lotteryModule = this.lotteryModule;
        PayModule payModule = this.payModule;
        MemberModule memberModule = this.memberModule;
        AdModule adModule = this.adModule;
        LotteryDisableModule lotteryDisableModule = this.lotteryDisableModule;
        OrModule orModule = this.orModule;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ThreeInOnePopup(moduleOrder=");
        stringBuilder.append(list2);
        stringBuilder.append(", lotteryModule=");
        stringBuilder.append(lotteryModule);
        stringBuilder.append(", payModule=");
        stringBuilder.append(payModule);
        stringBuilder.append(", memberModule=");
        stringBuilder.append(memberModule);
        stringBuilder.append(", adModule=");
        stringBuilder.append(adModule);
        stringBuilder.append(", lotteryDisableModule=");
        stringBuilder.append(lotteryDisableModule);
        stringBuilder.append(", orModule=");
        stringBuilder.append(orModule);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.moduleOrder;
        parcel.writeStringList((List<String>)object);
        object = this.lotteryModule;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((LotteryModule)object).writeToParcel(parcel, n8);
        }
        object = this.payModule;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((PayModule)object).writeToParcel(parcel, n8);
        }
        object = this.memberModule;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((MemberModule)object).writeToParcel(parcel, n8);
        }
        object = this.adModule;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((AdModule)object).writeToParcel(parcel, n8);
        }
        object = this.lotteryDisableModule;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((LotteryDisableModule)object).writeToParcel(parcel, n8);
        }
        object = this.orModule;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((OrModule)object).writeToParcel(parcel, n8);
        }
    }
}

