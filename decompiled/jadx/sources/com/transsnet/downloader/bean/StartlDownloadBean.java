package com.transsnet.downloader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u0006J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/transsnet/downloader/bean/StartlDownloadBean;", "Landroid/os/Parcelable;", "subjectId", "", "resourceId", "episode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "getResourceId", "setResourceId", "getEpisode", "()Ljava/lang/Integer;", "setEpisode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsnet/downloader/bean/StartlDownloadBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class StartlDownloadBean implements Parcelable {
    public static final Parcelable.Creator<StartlDownloadBean> CREATOR = new a();
    private Integer episode;
    private String resourceId;
    private String subjectId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final StartlDownloadBean createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new StartlDownloadBean(readString, readString2, num);
        }

        /* renamed from: b */
        public final StartlDownloadBean[] newArray(int i11) {
            return new StartlDownloadBean[i11];
        }
    }

    public StartlDownloadBean(String str, String str2, Integer num) {
        this.subjectId = str;
        this.resourceId = str2;
        this.episode = num;
    }

    public static /* synthetic */ StartlDownloadBean copy$default(StartlDownloadBean startlDownloadBean, String str, String str2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = startlDownloadBean.subjectId;
        }
        if ((i11 & 2) != 0) {
            str2 = startlDownloadBean.resourceId;
        }
        if ((i11 & 4) != 0) {
            num = startlDownloadBean.episode;
        }
        return startlDownloadBean.copy(str, str2, num);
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

    public final StartlDownloadBean copy(String str, String str2, Integer num) {
        return new StartlDownloadBean(str, str2, num);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartlDownloadBean)) {
            return false;
        }
        StartlDownloadBean startlDownloadBean = (StartlDownloadBean) obj;
        if (Intrinsics.c(this.subjectId, startlDownloadBean.subjectId) && Intrinsics.c(this.resourceId, startlDownloadBean.resourceId) && Intrinsics.c(this.episode, startlDownloadBean.episode)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        String str = this.subjectId;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        String str2 = this.resourceId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        Integer num = this.episode;
        if (num != null) {
            i13 = num.hashCode();
        }
        return i15 + i13;
    }

    public final void setEpisode(Integer num) {
        this.episode = num;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public String toString() {
        String str = this.subjectId;
        String str2 = this.resourceId;
        Integer num = this.episode;
        return "StartlDownloadBean(subjectId=" + str + ", resourceId=" + str2 + ", episode=" + num + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.subjectId);
        parcel.writeString(this.resourceId);
        Integer num = this.episode;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StartlDownloadBean(String str, String str2, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? 0 : num);
    }
}
