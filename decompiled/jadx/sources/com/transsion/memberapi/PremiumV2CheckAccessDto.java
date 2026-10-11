package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.cloud.tmc.integration.event.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\f\b\b\u0018\u0000 '2\u00020\u0001:\u0001(B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J0\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0018¨\u0006)"}, d2 = {"Lcom/transsion/memberapi/PremiumV2CheckAccessDto;", "Landroid/os/Parcelable;", "", "hasAccess", "", "action", "Lcom/transsion/memberapi/ThreeInOnePopup;", "popup", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopup;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/transsion/memberapi/ThreeInOnePopup;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopup;)Lcom/transsion/memberapi/PremiumV2CheckAccessDto;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getHasAccess", "Ljava/lang/String;", "getAction", "Lcom/transsion/memberapi/ThreeInOnePopup;", "getPopup", "Companion", "a", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PremiumV2CheckAccessDto implements Parcelable {
    public static final String ACTION_ACCESS_ACTION_LOTTERY = "ACCESS_ACTION_LOTTERY";
    public static final String ACTION_ACCESS_ACTION_VIP = "ACCESS_ACTION_VIP";
    public static final Parcelable.Creator<PremiumV2CheckAccessDto> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private final String action;
    private final Boolean hasAccess;
    private final ThreeInOnePopup popup;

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
        public final PremiumV2CheckAccessDto createFromParcel(Parcel parcel) {
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            return new PremiumV2CheckAccessDto(bool, parcel.readString(), ThreeInOnePopup.CREATOR.createFromParcel(parcel));
        }

        /* renamed from: b */
        public final PremiumV2CheckAccessDto[] newArray(int i11) {
            return new PremiumV2CheckAccessDto[i11];
        }
    }

    public PremiumV2CheckAccessDto(Boolean bool, String str, ThreeInOnePopup threeInOnePopup) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        Intrinsics.h(threeInOnePopup, "popup");
        this.hasAccess = bool;
        this.action = str;
        this.popup = threeInOnePopup;
    }

    public static /* synthetic */ PremiumV2CheckAccessDto copy$default(PremiumV2CheckAccessDto premiumV2CheckAccessDto, Boolean bool, String str, ThreeInOnePopup threeInOnePopup, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = premiumV2CheckAccessDto.hasAccess;
        }
        if ((i11 & 2) != 0) {
            str = premiumV2CheckAccessDto.action;
        }
        if ((i11 & 4) != 0) {
            threeInOnePopup = premiumV2CheckAccessDto.popup;
        }
        return premiumV2CheckAccessDto.copy(bool, str, threeInOnePopup);
    }

    public final Boolean component1() {
        return this.hasAccess;
    }

    public final String component2() {
        return this.action;
    }

    public final ThreeInOnePopup component3() {
        return this.popup;
    }

    public final PremiumV2CheckAccessDto copy(Boolean bool, String str, ThreeInOnePopup threeInOnePopup) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        Intrinsics.h(threeInOnePopup, "popup");
        return new PremiumV2CheckAccessDto(bool, str, threeInOnePopup);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PremiumV2CheckAccessDto)) {
            return false;
        }
        PremiumV2CheckAccessDto premiumV2CheckAccessDto = (PremiumV2CheckAccessDto) obj;
        if (Intrinsics.c(this.hasAccess, premiumV2CheckAccessDto.hasAccess) && Intrinsics.c(this.action, premiumV2CheckAccessDto.action) && Intrinsics.c(this.popup, premiumV2CheckAccessDto.popup)) {
            return true;
        }
        return false;
    }

    public final String getAction() {
        return this.action;
    }

    public final Boolean getHasAccess() {
        return this.hasAccess;
    }

    public final ThreeInOnePopup getPopup() {
        return this.popup;
    }

    public int hashCode() {
        int i11;
        Boolean bool = this.hasAccess;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        return (((i11 * 31) + this.action.hashCode()) * 31) + this.popup.hashCode();
    }

    public String toString() {
        Boolean bool = this.hasAccess;
        String str = this.action;
        ThreeInOnePopup threeInOnePopup = this.popup;
        return "PremiumV2CheckAccessDto(hasAccess=" + bool + ", action=" + str + ", popup=" + threeInOnePopup + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        boolean booleanValue;
        Intrinsics.h(parcel, "dest");
        Boolean bool = this.hasAccess;
        if (bool == null) {
            booleanValue = false;
        } else {
            parcel.writeInt(1);
            booleanValue = bool.booleanValue();
        }
        parcel.writeInt(booleanValue ? 1 : 0);
        parcel.writeString(this.action);
        this.popup.writeToParcel(parcel, i11);
    }
}
