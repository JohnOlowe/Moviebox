package com.transsion.room.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003JR\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020\u0005J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u0010¨\u00066"}, d2 = {"Lcom/transsion/room/api/bean/RoomRequestEntity;", "Landroid/os/Parcelable;", "page", "", "perPage", "", "userAvatarNum", "cid", "geo", "Lcom/transsion/room/api/bean/RoomGeo;", "subjectId", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;Lcom/transsion/room/api/bean/RoomGeo;Ljava/lang/String;)V", "getPage", "()Ljava/lang/String;", "setPage", "(Ljava/lang/String;)V", "getPerPage", "()I", "setPerPage", "(I)V", "getUserAvatarNum", "setUserAvatarNum", "getCid", "()Ljava/lang/Integer;", "setCid", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGeo", "()Lcom/transsion/room/api/bean/RoomGeo;", "setGeo", "(Lcom/transsion/room/api/bean/RoomGeo;)V", "getSubjectId", "setSubjectId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;IILjava/lang/Integer;Lcom/transsion/room/api/bean/RoomGeo;Ljava/lang/String;)Lcom/transsion/room/api/bean/RoomRequestEntity;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RoomApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RoomRequestEntity implements Parcelable {
    public static final Parcelable.Creator<RoomRequestEntity> CREATOR = new a();
    private Integer cid;
    private RoomGeo geo;
    private String page;
    private int perPage;
    private String subjectId;
    private int userAvatarNum;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RoomRequestEntity createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            RoomGeo roomGeo = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                roomGeo = RoomGeo.CREATOR.createFromParcel(parcel);
            }
            return new RoomRequestEntity(readString, readInt, readInt2, num, roomGeo, parcel.readString());
        }

        /* renamed from: b */
        public final RoomRequestEntity[] newArray(int i11) {
            return new RoomRequestEntity[i11];
        }
    }

    public RoomRequestEntity(String str, int i11, int i12, Integer num, RoomGeo roomGeo, String str2) {
        this.page = str;
        this.perPage = i11;
        this.userAvatarNum = i12;
        this.cid = num;
        this.geo = roomGeo;
        this.subjectId = str2;
    }

    public static /* synthetic */ RoomRequestEntity copy$default(RoomRequestEntity roomRequestEntity, String str, int i11, int i12, Integer num, RoomGeo roomGeo, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = roomRequestEntity.page;
        }
        if ((i13 & 2) != 0) {
            i11 = roomRequestEntity.perPage;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            i12 = roomRequestEntity.userAvatarNum;
        }
        int i15 = i12;
        if ((i13 & 8) != 0) {
            num = roomRequestEntity.cid;
        }
        Integer num2 = num;
        if ((i13 & 16) != 0) {
            roomGeo = roomRequestEntity.geo;
        }
        RoomGeo roomGeo2 = roomGeo;
        if ((i13 & 32) != 0) {
            str2 = roomRequestEntity.subjectId;
        }
        return roomRequestEntity.copy(str, i14, i15, num2, roomGeo2, str2);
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

    public final RoomRequestEntity copy(String str, int i11, int i12, Integer num, RoomGeo roomGeo, String str2) {
        return new RoomRequestEntity(str, i11, i12, num, roomGeo, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomRequestEntity)) {
            return false;
        }
        RoomRequestEntity roomRequestEntity = (RoomRequestEntity) obj;
        if (Intrinsics.c(this.page, roomRequestEntity.page) && this.perPage == roomRequestEntity.perPage && this.userAvatarNum == roomRequestEntity.userAvatarNum && Intrinsics.c(this.cid, roomRequestEntity.cid) && Intrinsics.c(this.geo, roomRequestEntity.geo) && Intrinsics.c(this.subjectId, roomRequestEntity.subjectId)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        String str = this.page;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = ((((i11 * 31) + this.perPage) * 31) + this.userAvatarNum) * 31;
        Integer num = this.cid;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        RoomGeo roomGeo = this.geo;
        if (roomGeo == null) {
            i13 = 0;
        } else {
            i13 = roomGeo.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str2 = this.subjectId;
        if (str2 != null) {
            i14 = str2.hashCode();
        }
        return i17 + i14;
    }

    public final void setCid(Integer num) {
        this.cid = num;
    }

    public final void setGeo(RoomGeo roomGeo) {
        this.geo = roomGeo;
    }

    public final void setPage(String str) {
        this.page = str;
    }

    public final void setPerPage(int i11) {
        this.perPage = i11;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setUserAvatarNum(int i11) {
        this.userAvatarNum = i11;
    }

    public String toString() {
        String str = this.page;
        int i11 = this.perPage;
        int i12 = this.userAvatarNum;
        Integer num = this.cid;
        RoomGeo roomGeo = this.geo;
        String str2 = this.subjectId;
        return "RoomRequestEntity(page=" + str + ", perPage=" + i11 + ", userAvatarNum=" + i12 + ", cid=" + num + ", geo=" + roomGeo + ", subjectId=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.page);
        parcel.writeInt(this.perPage);
        parcel.writeInt(this.userAvatarNum);
        Integer num = this.cid;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        RoomGeo roomGeo = this.geo;
        if (roomGeo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            roomGeo.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.subjectId);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RoomRequestEntity(String str, int i11, int i12, Integer num, RoomGeo roomGeo, String str2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : str, i11, i12, (i13 & 8) != 0 ? null : num, (i13 & 16) != 0 ? null : roomGeo, (i13 & 32) != 0 ? null : str2);
    }
}
