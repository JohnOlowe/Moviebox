/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.bean.CreateRoomRequestEntity$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CreateRoomRequestEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String avatar;
    private String description;
    private String groupId;
    private String name;
    private String tempBucket;

    static {
        CreateRoomRequestEntity$a createRoomRequestEntity$a = new CreateRoomRequestEntity$a();
        CREATOR = createRoomRequestEntity$a;
    }

    public CreateRoomRequestEntity(String string2, String string3, String string4, String string5, String string6) {
        Intrinsics.h(string2, "groupId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(string4, "avatar");
        Intrinsics.h(string5, "description");
        this.groupId = string2;
        this.name = string3;
        this.avatar = string4;
        this.description = string5;
        this.tempBucket = string6;
    }

    public /* synthetic */ CreateRoomRequestEntity(String string2, String string3, String string4, String string5, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x10) != 0) {
            string6 = null;
        }
        this(string2, string3, string4, string5, string6);
    }

    public static /* synthetic */ CreateRoomRequestEntity copy$default(CreateRoomRequestEntity createRoomRequestEntity, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = createRoomRequestEntity.groupId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = createRoomRequestEntity.name;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = createRoomRequestEntity.avatar;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = createRoomRequestEntity.description;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = createRoomRequestEntity.tempBucket;
        }
        String string7 = string4;
        object = createRoomRequestEntity;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return createRoomRequestEntity.copy(string2, (String)object2, string5, string6, string7);
    }

    public final String component1() {
        return this.groupId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.avatar;
    }

    public final String component4() {
        return this.description;
    }

    public final String component5() {
        return this.tempBucket;
    }

    public final CreateRoomRequestEntity copy(String string2, String string3, String string4, String string5, String string6) {
        Intrinsics.h(string2, "groupId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(string4, "avatar");
        Intrinsics.h(string5, "description");
        CreateRoomRequestEntity createRoomRequestEntity = new CreateRoomRequestEntity(string2, string3, string4, string5, string6);
        return createRoomRequestEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CreateRoomRequestEntity;
        if (!bl2) {
            return false;
        }
        object = (CreateRoomRequestEntity)object;
        String string2 = this.groupId;
        String string3 = ((CreateRoomRequestEntity)object).groupId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        string3 = ((CreateRoomRequestEntity)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((CreateRoomRequestEntity)object).avatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        string3 = ((CreateRoomRequestEntity)object).description;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.tempBucket;
        object = ((CreateRoomRequestEntity)object).tempBucket;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTempBucket() {
        return this.tempBucket;
    }

    public int hashCode() {
        String string2 = this.groupId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.avatar.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.description.hashCode();
        n8 = (n8 + n9) * 31;
        String string3 = this.tempBucket;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setAvatar(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.avatar = string2;
    }

    public final void setDescription(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.description = string2;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public final void setName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.name = string2;
    }

    public final void setTempBucket(String string2) {
        this.tempBucket = string2;
    }

    public String toString() {
        String string2 = this.groupId;
        String string3 = this.name;
        String string4 = this.avatar;
        String string5 = this.description;
        String string6 = this.tempBucket;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreateRoomRequestEntity(groupId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string4);
        stringBuilder.append(", description=");
        stringBuilder.append(string5);
        stringBuilder.append(", tempBucket=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.groupId;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
        string2 = this.avatar;
        parcel.writeString(string2);
        string2 = this.description;
        parcel.writeString(string2);
        string2 = this.tempBucket;
        parcel.writeString(string2);
    }
}

