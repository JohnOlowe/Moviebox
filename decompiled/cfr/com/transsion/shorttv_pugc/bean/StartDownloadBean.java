/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.StartDownloadBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class StartDownloadBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer episode;
    private String resourceId;
    private String subjectId;

    static {
        StartDownloadBean$a startDownloadBean$a = new StartDownloadBean$a();
        CREATOR = startDownloadBean$a;
    }

    public StartDownloadBean(String string2, String string3, Integer n8) {
        this.subjectId = string2;
        this.resourceId = string3;
        this.episode = n8;
    }

    public /* synthetic */ StartDownloadBean(String string2, String string3, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(string2, string3, n8);
    }

    public static /* synthetic */ StartDownloadBean copy$default(StartDownloadBean startDownloadBean, String string2, String string3, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = startDownloadBean.subjectId;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = startDownloadBean.resourceId;
        }
        if ((n9 &= 4) != 0) {
            n8 = startDownloadBean.episode;
        }
        return startDownloadBean.copy(string2, string3, n8);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.resourceId;
    }

    public final Integer component3() {
        return this.episode;
    }

    public final StartDownloadBean copy(String string2, String string3, Integer n8) {
        StartDownloadBean startDownloadBean = new StartDownloadBean(string2, string3, n8);
        return startDownloadBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof StartDownloadBean;
        if (!bl2) {
            return false;
        }
        object = (StartDownloadBean)object;
        Object object2 = this.subjectId;
        String string2 = ((StartDownloadBean)object).subjectId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.resourceId;
        string2 = ((StartDownloadBean)object).resourceId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.episode;
        object = ((StartDownloadBean)object).episode;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.subjectId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.resourceId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.episode;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setEpisode(Integer n8) {
        this.episode = n8;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.resourceId;
        Integer n8 = this.episode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StartDownloadBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", resourceId=");
        stringBuilder.append(string3);
        stringBuilder.append(", episode=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.subjectId;
        parcel.writeString((String)object);
        object = this.resourceId;
        parcel.writeString((String)object);
        object = this.episode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
    }
}

