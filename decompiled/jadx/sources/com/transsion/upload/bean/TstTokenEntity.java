package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0019\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006/"}, d2 = {"Lcom/transsion/upload/bean/TstTokenEntity;", "Landroid/os/Parcelable;", "accessKeyId", "", "accessKeySecret", "securityToken", "expireTime", "", "regionId", "endPoint", "bucket", "storage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessKeyId", "()Ljava/lang/String;", "getAccessKeySecret", "getBucket", "getEndPoint", "getExpireTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRegionId", "getSecurityToken", "getStorage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/upload/bean/TstTokenEntity;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Upload_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TstTokenEntity implements Parcelable {
    public static final Parcelable.Creator<TstTokenEntity> CREATOR = new a();
    private final String accessKeyId;
    private final String accessKeySecret;
    private final String bucket;
    private final String endPoint;
    private final Long expireTime;
    private final String regionId;
    private final String securityToken;
    private final String storage;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TstTokenEntity createFromParcel(Parcel parcel) {
            Long valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(parcel.readLong());
            }
            return new TstTokenEntity(readString, readString2, readString3, valueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final TstTokenEntity[] newArray(int i11) {
            return new TstTokenEntity[i11];
        }
    }

    public TstTokenEntity(String str, String str2, String str3, Long l11, String str4, String str5, String str6, String str7) {
        this.accessKeyId = str;
        this.accessKeySecret = str2;
        this.securityToken = str3;
        this.expireTime = l11;
        this.regionId = str4;
        this.endPoint = str5;
        this.bucket = str6;
        this.storage = str7;
    }

    public static /* synthetic */ TstTokenEntity copy$default(TstTokenEntity tstTokenEntity, String str, String str2, String str3, Long l11, String str4, String str5, String str6, String str7, int i11, Object obj) {
        String str8;
        String str9;
        String str10;
        Long l12;
        String str11;
        String str12;
        String str13;
        String str14;
        TstTokenEntity tstTokenEntity2 = tstTokenEntity;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = tstTokenEntity2.accessKeyId;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = tstTokenEntity2.accessKeySecret;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            str10 = tstTokenEntity2.securityToken;
        } else {
            str10 = str3;
        }
        if ((i12 & 8) != 0) {
            l12 = tstTokenEntity2.expireTime;
        } else {
            l12 = l11;
        }
        if ((i12 & 16) != 0) {
            str11 = tstTokenEntity2.regionId;
        } else {
            str11 = str4;
        }
        if ((i12 & 32) != 0) {
            str12 = tstTokenEntity2.endPoint;
        } else {
            str12 = str5;
        }
        if ((i12 & 64) != 0) {
            str13 = tstTokenEntity2.bucket;
        } else {
            str13 = str6;
        }
        if ((i12 & 128) != 0) {
            str14 = tstTokenEntity2.storage;
        } else {
            str14 = str7;
        }
        return tstTokenEntity.copy(str8, str9, str10, l12, str11, str12, str13, str14);
    }

    public final String component1() {
        return this.accessKeyId;
    }

    public final String component2() {
        return this.accessKeySecret;
    }

    public final String component3() {
        return this.securityToken;
    }

    public final Long component4() {
        return this.expireTime;
    }

    public final String component5() {
        return this.regionId;
    }

    public final String component6() {
        return this.endPoint;
    }

    public final String component7() {
        return this.bucket;
    }

    public final String component8() {
        return this.storage;
    }

    public final TstTokenEntity copy(String str, String str2, String str3, Long l11, String str4, String str5, String str6, String str7) {
        return new TstTokenEntity(str, str2, str3, l11, str4, str5, str6, str7);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TstTokenEntity)) {
            return false;
        }
        TstTokenEntity tstTokenEntity = (TstTokenEntity) obj;
        if (Intrinsics.c(this.accessKeyId, tstTokenEntity.accessKeyId) && Intrinsics.c(this.accessKeySecret, tstTokenEntity.accessKeySecret) && Intrinsics.c(this.securityToken, tstTokenEntity.securityToken) && Intrinsics.c(this.expireTime, tstTokenEntity.expireTime) && Intrinsics.c(this.regionId, tstTokenEntity.regionId) && Intrinsics.c(this.endPoint, tstTokenEntity.endPoint) && Intrinsics.c(this.bucket, tstTokenEntity.bucket) && Intrinsics.c(this.storage, tstTokenEntity.storage)) {
            return true;
        }
        return false;
    }

    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    public final String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final String getEndPoint() {
        return this.endPoint;
    }

    public final Long getExpireTime() {
        return this.expireTime;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getSecurityToken() {
        return this.securityToken;
    }

    public final String getStorage() {
        return this.storage;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.accessKeyId;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.accessKeySecret;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.securityToken;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        Long l11 = this.expireTime;
        if (l11 == null) {
            i14 = 0;
        } else {
            i14 = l11.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str4 = this.regionId;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str5 = this.endPoint;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str6 = this.bucket;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str7 = this.storage;
        if (str7 != null) {
            i18 = str7.hashCode();
        }
        return i25 + i18;
    }

    public String toString() {
        String str = this.accessKeyId;
        String str2 = this.accessKeySecret;
        String str3 = this.securityToken;
        Long l11 = this.expireTime;
        String str4 = this.regionId;
        String str5 = this.endPoint;
        String str6 = this.bucket;
        String str7 = this.storage;
        return "TstTokenEntity(accessKeyId=" + str + ", accessKeySecret=" + str2 + ", securityToken=" + str3 + ", expireTime=" + l11 + ", regionId=" + str4 + ", endPoint=" + str5 + ", bucket=" + str6 + ", storage=" + str7 + ")";
    }

    public void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "out");
        parcel.writeString(this.accessKeyId);
        parcel.writeString(this.accessKeySecret);
        parcel.writeString(this.securityToken);
        Long l11 = this.expireTime;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeString(this.regionId);
        parcel.writeString(this.endPoint);
        parcel.writeString(this.bucket);
        parcel.writeString(this.storage);
    }
}
