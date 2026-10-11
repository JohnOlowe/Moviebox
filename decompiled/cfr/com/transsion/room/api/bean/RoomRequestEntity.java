/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.api.bean.RoomGeo;
import com.transsion.room.api.bean.RoomRequestEntity$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomRequestEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer cid;
    private RoomGeo geo;
    private String page;
    private int perPage;
    private String subjectId;
    private int userAvatarNum;

    static {
        RoomRequestEntity$a roomRequestEntity$a = new RoomRequestEntity$a();
        CREATOR = roomRequestEntity$a;
    }

    public RoomRequestEntity(String string2, int n8, int n9, Integer n10, RoomGeo roomGeo, String string3) {
        this.page = string2;
        this.perPage = n8;
        this.userAvatarNum = n9;
        this.cid = n10;
        this.geo = roomGeo;
        this.subjectId = string3;
    }

    public /* synthetic */ RoomRequestEntity(String string2, int n8, int n9, Integer n10, RoomGeo roomGeo, String string3, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11 & 1;
        String string4 = n12 != 0 ? null : string2;
        n12 = n11 & 8;
        Integer n13 = n12 != 0 ? null : n10;
        n12 = n11 & 0x10;
        RoomGeo roomGeo2 = n12 != 0 ? null : roomGeo;
        n12 = n11 & 0x20;
        String string5 = n12 != 0 ? null : string3;
        this(string4, n8, n9, n13, roomGeo2, string5);
    }

    public static /* synthetic */ RoomRequestEntity copy$default(RoomRequestEntity roomRequestEntity, String string2, int n8, int n9, Integer n10, RoomGeo roomGeo, String object, int n11, Object object2) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            string2 = roomRequestEntity.page;
        }
        if ((n12 = n11 & 2) != 0) {
            n8 = roomRequestEntity.perPage;
        }
        n12 = n8;
        n8 = n11 & 4;
        if (n8 != 0) {
            n9 = roomRequestEntity.userAvatarNum;
        }
        int n13 = n9;
        n8 = n11 & 8;
        if (n8 != 0) {
            n10 = roomRequestEntity.cid;
        }
        Integer n14 = n10;
        n8 = n11 & 0x10;
        if (n8 != 0) {
            roomGeo = roomRequestEntity.geo;
        }
        RoomGeo roomGeo2 = roomGeo;
        n8 = n11 & 0x20;
        if (n8 != 0) {
            object = roomRequestEntity.subjectId;
        }
        String string3 = object;
        object = n14;
        return roomRequestEntity.copy(string2, n12, n13, n14, roomGeo2, string3);
    }

    public final String component1() {
        return this.page;
    }

    public final int component2() {
        return this.perPage;
    }

    public final int component3() {
        return this.userAvatarNum;
    }

    public final Integer component4() {
        return this.cid;
    }

    public final RoomGeo component5() {
        return this.geo;
    }

    public final String component6() {
        return this.subjectId;
    }

    public final RoomRequestEntity copy(String string2, int n8, int n9, Integer n10, RoomGeo roomGeo, String string3) {
        RoomRequestEntity roomRequestEntity = new RoomRequestEntity(string2, n8, n9, n10, roomGeo, string3);
        return roomRequestEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RoomRequestEntity;
        if (n8 == 0) {
            return false;
        }
        object = (RoomRequestEntity)object;
        Object object2 = this.page;
        Object object3 = ((RoomRequestEntity)object).page;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.perPage;
        int n9 = ((RoomRequestEntity)object).perPage;
        if (n8 != n9) {
            return false;
        }
        n8 = this.userAvatarNum;
        n9 = ((RoomRequestEntity)object).userAvatarNum;
        if (n8 != n9) {
            return false;
        }
        object2 = this.cid;
        object3 = ((RoomRequestEntity)object).cid;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.geo;
        object3 = ((RoomRequestEntity)object).geo;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object = ((RoomRequestEntity)object).subjectId;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final Integer getCid() {
        return this.cid;
    }

    public final RoomGeo getGeo() {
        return this.geo;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final int getUserAvatarNum() {
        return this.userAvatarNum;
    }

    public int hashCode() {
        int n8;
        String string2 = this.page;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n10 = this.perPage;
        n8 = (n8 + n10) * 31;
        n10 = this.userAvatarNum;
        n8 = (n8 + n10) * 31;
        Object object = this.cid;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = object.hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.geo;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((RoomGeo)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.subjectId;
        if (object != null) {
            n9 = ((String)object).hashCode();
        }
        return n8 + n9;
    }

    public final void setCid(Integer n8) {
        this.cid = n8;
    }

    public final void setGeo(RoomGeo roomGeo) {
        this.geo = roomGeo;
    }

    public final void setPage(String string2) {
        this.page = string2;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setUserAvatarNum(int n8) {
        this.userAvatarNum = n8;
    }

    public String toString() {
        String string2 = this.page;
        int n8 = this.perPage;
        int n9 = this.userAvatarNum;
        Integer n10 = this.cid;
        RoomGeo roomGeo = this.geo;
        String string3 = this.subjectId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomRequestEntity(page=");
        stringBuilder.append(string2);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n8);
        stringBuilder.append(", userAvatarNum=");
        stringBuilder.append(n9);
        stringBuilder.append(", cid=");
        stringBuilder.append(n10);
        stringBuilder.append(", geo=");
        stringBuilder.append(roomGeo);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.page;
        parcel.writeString((String)object);
        int n9 = this.perPage;
        parcel.writeInt(n9);
        n9 = this.userAvatarNum;
        parcel.writeInt(n9);
        object = this.cid;
        int n10 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)object;
            parcel.writeInt(n9);
        }
        object = this.geo;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((RoomGeo)object).writeToParcel(parcel, n8);
        }
        String string2 = this.subjectId;
        parcel.writeString(string2);
    }
}

