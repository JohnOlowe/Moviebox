/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean$a;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HttpErrorBodyBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final HttpErrorBodyBean$a Companion;
    private String code;
    private String message;
    private String reason;

    static {
        Object object = new HttpErrorBodyBean$a(null);
        Companion = object;
        CREATOR = object = new HttpErrorBodyBean$b();
    }

    public HttpErrorBodyBean() {
        this(null, null, null, 7, null);
    }

    public HttpErrorBodyBean(String string2, String string3, String string4) {
        Intrinsics.h(string2, "message");
        Intrinsics.h(string3, "code");
        Intrinsics.h(string4, "reason");
        this.message = string2;
        this.code = string3;
        this.reason = string4;
    }

    public /* synthetic */ HttpErrorBodyBean(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string5 = "";
        if (n9 != 0) {
            string2 = string5;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = string5;
        }
        if ((n8 &= 4) != 0) {
            string4 = string5;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ HttpErrorBodyBean copy$default(HttpErrorBodyBean httpErrorBodyBean, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = httpErrorBodyBean.message;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = httpErrorBodyBean.code;
        }
        if ((n8 &= 4) != 0) {
            string4 = httpErrorBodyBean.reason;
        }
        return httpErrorBodyBean.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.message;
    }

    public final String component2() {
        return this.code;
    }

    public final String component3() {
        return this.reason;
    }

    public final HttpErrorBodyBean copy(String string2, String string3, String string4) {
        Intrinsics.h(string2, "message");
        Intrinsics.h(string3, "code");
        Intrinsics.h(string4, "reason");
        HttpErrorBodyBean httpErrorBodyBean = new HttpErrorBodyBean(string2, string3, string4);
        return httpErrorBodyBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HttpErrorBodyBean;
        if (!bl2) {
            return false;
        }
        object = (HttpErrorBodyBean)object;
        String string2 = this.message;
        String string3 = ((HttpErrorBodyBean)object).message;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.code;
        string3 = ((HttpErrorBodyBean)object).code;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.reason;
        object = ((HttpErrorBodyBean)object).reason;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int n8 = this.message.hashCode() * 31;
        int n9 = this.code.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.reason.hashCode();
        return n8 + n9;
    }

    public final void setCode(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.code = string2;
    }

    public final void setMessage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.message = string2;
    }

    public final void setReason(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.reason = string2;
    }

    public String toString() {
        String string2 = this.message;
        String string3 = this.code;
        String string4 = this.reason;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HttpErrorBodyBean(message=");
        stringBuilder.append(string2);
        stringBuilder.append(", code=");
        stringBuilder.append(string3);
        stringBuilder.append(", reason=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.message;
        parcel.writeString(string2);
        string2 = this.code;
        parcel.writeString(string2);
        string2 = this.reason;
        parcel.writeString(string2);
    }
}

