/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.upload.bean.TstTokenEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class TstTokenEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String accessKeyId;
    private final String accessKeySecret;
    private final String bucket;
    private final String endPoint;
    private final Long expireTime;
    private final String regionId;
    private final String securityToken;
    private final String storage;

    static {
        TstTokenEntity$a tstTokenEntity$a = new TstTokenEntity$a();
        CREATOR = tstTokenEntity$a;
    }

    public TstTokenEntity(String string2, String string3, String string4, Long l8, String string5, String string6, String string7, String string8) {
        this.accessKeyId = string2;
        this.accessKeySecret = string3;
        this.securityToken = string4;
        this.expireTime = l8;
        this.regionId = string5;
        this.endPoint = string6;
        this.bucket = string7;
        this.storage = string8;
    }

    public static /* synthetic */ TstTokenEntity copy$default(TstTokenEntity tstTokenEntity, String string2, String string3, String string4, Long l8, String string5, String string6, String string7, String string8, int n8, Object object) {
        TstTokenEntity tstTokenEntity2 = tstTokenEntity;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? tstTokenEntity.accessKeyId : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? tstTokenEntity2.accessKeySecret : string3;
        int n12 = n9 & 4;
        String string11 = n12 != 0 ? tstTokenEntity2.securityToken : string4;
        int n13 = n9 & 8;
        Long l9 = n13 != 0 ? tstTokenEntity2.expireTime : l8;
        int n14 = n9 & 0x10;
        String string12 = n14 != 0 ? tstTokenEntity2.regionId : string5;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? tstTokenEntity2.endPoint : string6;
        int n16 = n9 & 0x40;
        String string14 = n16 != 0 ? tstTokenEntity2.bucket : string7;
        String string15 = (n9 &= 0x80) != 0 ? tstTokenEntity2.storage : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        l8 = l9;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return tstTokenEntity.copy(string9, string10, string11, l9, string12, string13, string14, string15);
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

    public final TstTokenEntity copy(String string2, String string3, String string4, Long l8, String string5, String string6, String string7, String string8) {
        TstTokenEntity tstTokenEntity = new TstTokenEntity(string2, string3, string4, l8, string5, string6, string7, string8);
        return tstTokenEntity;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TstTokenEntity;
        if (!bl2) {
            return false;
        }
        object = (TstTokenEntity)object;
        Object object2 = this.accessKeyId;
        Object object3 = ((TstTokenEntity)object).accessKeyId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.accessKeySecret;
        object3 = ((TstTokenEntity)object).accessKeySecret;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.securityToken;
        object3 = ((TstTokenEntity)object).securityToken;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.expireTime;
        object3 = ((TstTokenEntity)object).expireTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.regionId;
        object3 = ((TstTokenEntity)object).regionId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endPoint;
        object3 = ((TstTokenEntity)object).endPoint;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bucket;
        object3 = ((TstTokenEntity)object).bucket;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.storage;
        object = ((TstTokenEntity)object).storage;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.accessKeyId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.accessKeySecret;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.securityToken;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.expireTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.regionId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endPoint;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bucket;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.storage;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.accessKeyId;
        String string3 = this.accessKeySecret;
        String string4 = this.securityToken;
        Long l8 = this.expireTime;
        String string5 = this.regionId;
        String string6 = this.endPoint;
        String string7 = this.bucket;
        String string8 = this.storage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TstTokenEntity(accessKeyId=");
        stringBuilder.append(string2);
        stringBuilder.append(", accessKeySecret=");
        stringBuilder.append(string3);
        stringBuilder.append(", securityToken=");
        stringBuilder.append(string4);
        stringBuilder.append(", expireTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", regionId=");
        stringBuilder.append(string5);
        stringBuilder.append(", endPoint=");
        stringBuilder.append(string6);
        stringBuilder.append(", bucket=");
        stringBuilder.append(string7);
        stringBuilder.append(", storage=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "out");
        Object object = this.accessKeyId;
        parcel.writeString((String)object);
        object = this.accessKeySecret;
        parcel.writeString((String)object);
        object = this.securityToken;
        parcel.writeString((String)object);
        object = this.expireTime;
        if (object == null) {
            object = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.regionId;
        parcel.writeString((String)object);
        object = this.endPoint;
        parcel.writeString((String)object);
        object = this.bucket;
        parcel.writeString((String)object);
        object = this.storage;
        parcel.writeString((String)object);
    }
}

