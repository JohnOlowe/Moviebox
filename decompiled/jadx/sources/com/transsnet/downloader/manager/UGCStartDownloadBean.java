package com.transsnet.downloader.manager;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/transsnet/downloader/manager/UGCStartDownloadBean;", "Landroid/os/Parcelable;", "ugcVideoId", "", "id", "idType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUgcVideoId", "()Ljava/lang/String;", "setUgcVideoId", "(Ljava/lang/String;)V", "getId", "setId", "getIdType", "setIdType", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCStartDownloadBean implements Parcelable {
    public static final Parcelable.Creator<UGCStartDownloadBean> CREATOR = new a();

    /* renamed from: id  reason: collision with root package name */
    private String f71489id;
    private String idType;
    private String ugcVideoId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCStartDownloadBean createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new UGCStartDownloadBean(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final UGCStartDownloadBean[] newArray(int i11) {
            return new UGCStartDownloadBean[i11];
        }
    }

    public UGCStartDownloadBean(String str, String str2, String str3) {
        this.ugcVideoId = str;
        this.f71489id = str2;
        this.idType = str3;
    }

    public static /* synthetic */ UGCStartDownloadBean copy$default(UGCStartDownloadBean uGCStartDownloadBean, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = uGCStartDownloadBean.ugcVideoId;
        }
        if ((i11 & 2) != 0) {
            str2 = uGCStartDownloadBean.f71489id;
        }
        if ((i11 & 4) != 0) {
            str3 = uGCStartDownloadBean.idType;
        }
        return uGCStartDownloadBean.copy(str, str2, str3);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final String component2() {
        return this.f71489id;
    }

    public final String component3() {
        return this.idType;
    }

    public final UGCStartDownloadBean copy(String str, String str2, String str3) {
        return new UGCStartDownloadBean(str, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCStartDownloadBean)) {
            return false;
        }
        UGCStartDownloadBean uGCStartDownloadBean = (UGCStartDownloadBean) obj;
        if (Intrinsics.c(this.ugcVideoId, uGCStartDownloadBean.ugcVideoId) && Intrinsics.c(this.f71489id, uGCStartDownloadBean.f71489id) && Intrinsics.c(this.idType, uGCStartDownloadBean.idType)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f71489id;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.ugcVideoId;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        String str2 = this.f71489id;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str3 = this.idType;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return i15 + i13;
    }

    public final void setId(String str) {
        this.f71489id = str;
    }

    public final void setIdType(String str) {
        this.idType = str;
    }

    public final void setUgcVideoId(String str) {
        this.ugcVideoId = str;
    }

    public String toString() {
        String str = this.ugcVideoId;
        String str2 = this.f71489id;
        String str3 = this.idType;
        return "UGCStartDownloadBean(ugcVideoId=" + str + ", id=" + str2 + ", idType=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.ugcVideoId);
        parcel.writeString(this.f71489id);
        parcel.writeString(this.idType);
    }
}
