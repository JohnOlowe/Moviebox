package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.loginapi.bean.Country;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001cHÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006'"}, d2 = {"Lcom/transsion/usercenter/setting/labelsfeedback/model/FBContact;", "Landroid/os/Parcelable;", "country", "Lcom/transsnet/loginapi/bean/Country;", "phone", "", "<init>", "(Lcom/transsnet/loginapi/bean/Country;Ljava/lang/String;)V", "getCountry", "()Lcom/transsnet/loginapi/bean/Country;", "setCountry", "(Lcom/transsnet/loginapi/bean/Country;)V", "getPhone", "()Ljava/lang/String;", "setPhone", "(Ljava/lang/String;)V", "whole", "getWhole", "needCountry", "", "getNeedCountry", "()Z", "needPhone", "getNeedPhone", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FBContact implements Parcelable {
    public static final Parcelable.Creator<FBContact> CREATOR = new a();
    private Country country;
    private String phone;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final FBContact createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new FBContact((Country) parcel.readSerializable(), parcel.readString());
        }

        /* renamed from: b */
        public final FBContact[] newArray(int i11) {
            return new FBContact[i11];
        }
    }

    public FBContact(Country country2, String str) {
        Intrinsics.h(str, "phone");
        this.country = country2;
        this.phone = str;
    }

    public static /* synthetic */ FBContact copy$default(FBContact fBContact, Country country2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            country2 = fBContact.country;
        }
        if ((i11 & 2) != 0) {
            str = fBContact.phone;
        }
        return fBContact.copy(country2, str);
    }

    public final Country component1() {
        return this.country;
    }

    public final String component2() {
        return this.phone;
    }

    public final FBContact copy(Country country2, String str) {
        Intrinsics.h(str, "phone");
        return new FBContact(country2, str);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FBContact)) {
            return false;
        }
        FBContact fBContact = (FBContact) obj;
        if (Intrinsics.c(this.country, fBContact.country) && Intrinsics.c(this.phone, fBContact.phone)) {
            return true;
        }
        return false;
    }

    public final Country getCountry() {
        return this.country;
    }

    public final boolean getNeedCountry() {
        if (this.phone.length() <= 0 || this.country != null) {
            return false;
        }
        return true;
    }

    public final boolean getNeedPhone() {
        if (this.country == null || this.phone.length() != 0) {
            return false;
        }
        return true;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getWhole() {
        Country country2 = this.country;
        if (country2 == null || this.phone.length() <= 0) {
            return null;
        }
        String country_s = country2.getCountry_s();
        String code = country2.getCode();
        String str = this.phone;
        return country_s + " +" + code + " " + str;
    }

    public int hashCode() {
        int i11;
        Country country2 = this.country;
        if (country2 == null) {
            i11 = 0;
        } else {
            i11 = country2.hashCode();
        }
        return (i11 * 31) + this.phone.hashCode();
    }

    public final void setCountry(Country country2) {
        this.country = country2;
    }

    public final void setPhone(String str) {
        Intrinsics.h(str, "<set-?>");
        this.phone = str;
    }

    public String toString() {
        Country country2 = this.country;
        String str = this.phone;
        return "FBContact(country=" + country2 + ", phone=" + str + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeSerializable(this.country);
        parcel.writeString(this.phone);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FBContact(Country country2, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(country2, (i11 & 2) != 0 ? "" : str);
    }
}
