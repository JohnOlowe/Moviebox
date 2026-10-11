package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0005J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/transsion/usercenter/setting/labelsfeedback/model/FbTvData;", "Landroid/os/Parcelable;", "id", "", "season", "", "episode", "<init>", "(Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getSeason", "()I", "getEpisode", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FbTvData implements Parcelable {
    public static final Parcelable.Creator<FbTvData> CREATOR = new a();
    private final int episode;

    /* renamed from: id  reason: collision with root package name */
    private final String f69564id;
    private final int season;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final FbTvData createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new FbTvData(parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* renamed from: b */
        public final FbTvData[] newArray(int i11) {
            return new FbTvData[i11];
        }
    }

    public FbTvData(String str, int i11, int i12) {
        Intrinsics.h(str, "id");
        this.f69564id = str;
        this.season = i11;
        this.episode = i12;
    }

    public static /* synthetic */ FbTvData copy$default(FbTvData fbTvData, String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = fbTvData.f69564id;
        }
        if ((i13 & 2) != 0) {
            i11 = fbTvData.season;
        }
        if ((i13 & 4) != 0) {
            i12 = fbTvData.episode;
        }
        return fbTvData.copy(str, i11, i12);
    }

    public final String component1() {
        return this.f69564id;
    }

    public final int component2() {
        return this.season;
    }

    public final int component3() {
        return this.episode;
    }

    public final FbTvData copy(String str, int i11, int i12) {
        Intrinsics.h(str, "id");
        return new FbTvData(str, i11, i12);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FbTvData)) {
            return false;
        }
        FbTvData fbTvData = (FbTvData) obj;
        if (Intrinsics.c(this.f69564id, fbTvData.f69564id) && this.season == fbTvData.season && this.episode == fbTvData.episode) {
            return true;
        }
        return false;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final String getId() {
        return this.f69564id;
    }

    public final int getSeason() {
        return this.season;
    }

    public int hashCode() {
        return (((this.f69564id.hashCode() * 31) + this.season) * 31) + this.episode;
    }

    public String toString() {
        String str = this.f69564id;
        int i11 = this.season;
        int i12 = this.episode;
        return "FbTvData(id=" + str + ", season=" + i11 + ", episode=" + i12 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f69564id);
        parcel.writeInt(this.season);
        parcel.writeInt(this.episode);
    }
}
