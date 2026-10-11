package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u0007J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006)"}, d2 = {"Lcom/transsion/mpush/core/config/PermanentConfig;", "Landroid/os/Parcelable;", "enable", "", "startTime", "", "interval", "", "title", "<init>", "(ZLjava/lang/String;ILjava/lang/String;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getStartTime", "()Ljava/lang/String;", "setStartTime", "(Ljava/lang/String;)V", "getInterval", "()I", "setInterval", "(I)V", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PermanentConfig implements Parcelable {
    public static final Parcelable.Creator<PermanentConfig> CREATOR = new Creator();
    private boolean enable;
    private int interval;
    private String startTime;
    private String title;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class Creator implements Parcelable.Creator<PermanentConfig> {
        public final PermanentConfig createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new PermanentConfig(parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readString());
        }

        public final PermanentConfig[] newArray(int i11) {
            return new PermanentConfig[i11];
        }
    }

    public PermanentConfig(boolean z10, String str, int i11, String str2) {
        this.enable = z10;
        this.startTime = str;
        this.interval = i11;
        this.title = str2;
    }

    public static /* synthetic */ PermanentConfig copy$default(PermanentConfig permanentConfig, boolean z10, String str, int i11, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = permanentConfig.enable;
        }
        if ((i12 & 2) != 0) {
            str = permanentConfig.startTime;
        }
        if ((i12 & 4) != 0) {
            i11 = permanentConfig.interval;
        }
        if ((i12 & 8) != 0) {
            str2 = permanentConfig.title;
        }
        return permanentConfig.copy(z10, str, i11, str2);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.startTime;
    }

    public final int component3() {
        return this.interval;
    }

    public final String component4() {
        return this.title;
    }

    public final PermanentConfig copy(boolean z10, String str, int i11, String str2) {
        return new PermanentConfig(z10, str, i11, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermanentConfig)) {
            return false;
        }
        PermanentConfig permanentConfig = (PermanentConfig) obj;
        if (this.enable == permanentConfig.enable && Intrinsics.c(this.startTime, permanentConfig.startTime) && this.interval == permanentConfig.interval && Intrinsics.c(this.title, permanentConfig.title)) {
            return true;
        }
        return false;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int a11 = e.a(this.enable) * 31;
        String str = this.startTime;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = (((a11 + i11) * 31) + this.interval) * 31;
        String str2 = this.title;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 + i12;
    }

    public final void setEnable(boolean z10) {
        this.enable = z10;
    }

    public final void setInterval(int i11) {
        this.interval = i11;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        boolean z10 = this.enable;
        String str = this.startTime;
        int i11 = this.interval;
        String str2 = this.title;
        return "PermanentConfig(enable=" + z10 + ", startTime=" + str + ", interval=" + i11 + ", title=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.enable ? 1 : 0);
        parcel.writeString(this.startTime);
        parcel.writeInt(this.interval);
        parcel.writeString(this.title);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PermanentConfig(boolean z10, String str, int i11, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? true : z10, str, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : str2);
    }
}
