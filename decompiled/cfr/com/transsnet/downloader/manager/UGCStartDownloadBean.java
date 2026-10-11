/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.manager.UGCStartDownloadBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class UGCStartDownloadBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String id;
    private String idType;
    private String ugcVideoId;

    static {
        UGCStartDownloadBean$a uGCStartDownloadBean$a = new UGCStartDownloadBean$a();
        CREATOR = uGCStartDownloadBean$a;
    }

    public UGCStartDownloadBean(String string2, String string3, String string4) {
        this.ugcVideoId = string2;
        this.id = string3;
        this.idType = string4;
    }

    public static /* synthetic */ UGCStartDownloadBean copy$default(UGCStartDownloadBean uGCStartDownloadBean, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCStartDownloadBean.ugcVideoId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = uGCStartDownloadBean.id;
        }
        if ((n8 &= 4) != 0) {
            string4 = uGCStartDownloadBean.idType;
        }
        return uGCStartDownloadBean.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.idType;
    }

    public final UGCStartDownloadBean copy(String string2, String string3, String string4) {
        UGCStartDownloadBean uGCStartDownloadBean = new UGCStartDownloadBean(string2, string3, string4);
        return uGCStartDownloadBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCStartDownloadBean;
        if (!bl2) {
            return false;
        }
        object = (UGCStartDownloadBean)object;
        String string2 = this.ugcVideoId;
        String string3 = ((UGCStartDownloadBean)object).ugcVideoId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.id;
        string3 = ((UGCStartDownloadBean)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.idType;
        object = ((UGCStartDownloadBean)object).idType;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.ugcVideoId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.id;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.idType;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setIdType(String string2) {
        this.idType = string2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public String toString() {
        String string2 = this.ugcVideoId;
        String string3 = this.id;
        String string4 = this.idType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCStartDownloadBean(ugcVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(string3);
        stringBuilder.append(", idType=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.ugcVideoId;
        parcel.writeString(string2);
        string2 = this.id;
        parcel.writeString(string2);
        string2 = this.idType;
        parcel.writeString(string2);
    }
}

