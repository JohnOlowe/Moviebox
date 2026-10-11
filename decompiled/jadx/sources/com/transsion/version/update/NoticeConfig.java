package com.transsion.version.update;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0006\u0010 \u001a\u00020\u0003J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006,"}, d2 = {"Lcom/transsion/version/update/NoticeConfig;", "Landroid/os/Parcelable;", "notifyTimes", "", "notifyInterval", "", "silentPolicy", "", "updateDesc", "updateTitle", "updateVersionCode", "updateVersionName", "<init>", "(IFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getNotifyTimes", "()I", "getNotifyInterval", "()F", "getSilentPolicy", "()Ljava/lang/String;", "getUpdateDesc", "getUpdateTitle", "getUpdateVersionCode", "getUpdateVersionName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Update_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class NoticeConfig implements Parcelable {
    public static final Parcelable.Creator<NoticeConfig> CREATOR = new a();
    private final float notifyInterval;
    private final int notifyTimes;
    private final String silentPolicy;
    private final String updateDesc;
    private final String updateTitle;
    private final int updateVersionCode;
    private final String updateVersionName;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final NoticeConfig createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new NoticeConfig(parcel.readInt(), parcel.readFloat(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }

        /* renamed from: b */
        public final NoticeConfig[] newArray(int i11) {
            return new NoticeConfig[i11];
        }
    }

    public NoticeConfig(int i11, float f11, String str, String str2, String str3, int i12, String str4) {
        Intrinsics.h(str, "silentPolicy");
        Intrinsics.h(str2, "updateDesc");
        Intrinsics.h(str3, "updateTitle");
        Intrinsics.h(str4, "updateVersionName");
        this.notifyTimes = i11;
        this.notifyInterval = f11;
        this.silentPolicy = str;
        this.updateDesc = str2;
        this.updateTitle = str3;
        this.updateVersionCode = i12;
        this.updateVersionName = str4;
    }

    public static /* synthetic */ NoticeConfig copy$default(NoticeConfig noticeConfig, int i11, float f11, String str, String str2, String str3, int i12, String str4, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = noticeConfig.notifyTimes;
        }
        if ((i13 & 2) != 0) {
            f11 = noticeConfig.notifyInterval;
        }
        float f12 = f11;
        if ((i13 & 4) != 0) {
            str = noticeConfig.silentPolicy;
        }
        String str5 = str;
        if ((i13 & 8) != 0) {
            str2 = noticeConfig.updateDesc;
        }
        String str6 = str2;
        if ((i13 & 16) != 0) {
            str3 = noticeConfig.updateTitle;
        }
        String str7 = str3;
        if ((i13 & 32) != 0) {
            i12 = noticeConfig.updateVersionCode;
        }
        int i14 = i12;
        if ((i13 & 64) != 0) {
            str4 = noticeConfig.updateVersionName;
        }
        return noticeConfig.copy(i11, f12, str5, str6, str7, i14, str4);
    }

    public final int component1() {
        return this.notifyTimes;
    }

    public final float component2() {
        return this.notifyInterval;
    }

    public final String component3() {
        return this.silentPolicy;
    }

    public final String component4() {
        return this.updateDesc;
    }

    public final String component5() {
        return this.updateTitle;
    }

    public final int component6() {
        return this.updateVersionCode;
    }

    public final String component7() {
        return this.updateVersionName;
    }

    public final NoticeConfig copy(int i11, float f11, String str, String str2, String str3, int i12, String str4) {
        Intrinsics.h(str, "silentPolicy");
        Intrinsics.h(str2, "updateDesc");
        Intrinsics.h(str3, "updateTitle");
        String str5 = str4;
        Intrinsics.h(str5, "updateVersionName");
        return new NoticeConfig(i11, f11, str, str2, str3, i12, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticeConfig)) {
            return false;
        }
        NoticeConfig noticeConfig = (NoticeConfig) obj;
        if (this.notifyTimes == noticeConfig.notifyTimes && Float.compare(this.notifyInterval, noticeConfig.notifyInterval) == 0 && Intrinsics.c(this.silentPolicy, noticeConfig.silentPolicy) && Intrinsics.c(this.updateDesc, noticeConfig.updateDesc) && Intrinsics.c(this.updateTitle, noticeConfig.updateTitle) && this.updateVersionCode == noticeConfig.updateVersionCode && Intrinsics.c(this.updateVersionName, noticeConfig.updateVersionName)) {
            return true;
        }
        return false;
    }

    public final float getNotifyInterval() {
        return this.notifyInterval;
    }

    public final int getNotifyTimes() {
        return this.notifyTimes;
    }

    public final String getSilentPolicy() {
        return this.silentPolicy;
    }

    public final String getUpdateDesc() {
        return this.updateDesc;
    }

    public final String getUpdateTitle() {
        return this.updateTitle;
    }

    public final int getUpdateVersionCode() {
        return this.updateVersionCode;
    }

    public final String getUpdateVersionName() {
        return this.updateVersionName;
    }

    public int hashCode() {
        return (((((((((((this.notifyTimes * 31) + Float.floatToIntBits(this.notifyInterval)) * 31) + this.silentPolicy.hashCode()) * 31) + this.updateDesc.hashCode()) * 31) + this.updateTitle.hashCode()) * 31) + this.updateVersionCode) * 31) + this.updateVersionName.hashCode();
    }

    public String toString() {
        int i11 = this.notifyTimes;
        float f11 = this.notifyInterval;
        String str = this.silentPolicy;
        String str2 = this.updateDesc;
        String str3 = this.updateTitle;
        int i12 = this.updateVersionCode;
        String str4 = this.updateVersionName;
        return "NoticeConfig(notifyTimes=" + i11 + ", notifyInterval=" + f11 + ", silentPolicy=" + str + ", updateDesc=" + str2 + ", updateTitle=" + str3 + ", updateVersionCode=" + i12 + ", updateVersionName=" + str4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.notifyTimes);
        parcel.writeFloat(this.notifyInterval);
        parcel.writeString(this.silentPolicy);
        parcel.writeString(this.updateDesc);
        parcel.writeString(this.updateTitle);
        parcel.writeInt(this.updateVersionCode);
        parcel.writeString(this.updateVersionName);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NoticeConfig(int i11, float f11, String str, String str2, String str3, int i12, String str4, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 3 : i11, f11, str, str2, str3, i12, str4);
    }
}
