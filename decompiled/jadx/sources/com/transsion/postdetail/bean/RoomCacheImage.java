package com.transsion.postdetail.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J.\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0005J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/transsion/postdetail/bean/RoomCacheImage;", "Landroid/os/Parcelable;", "url", "", "type", "", "width", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getType", "()I", "setType", "(I)V", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/Integer;)Lcom/transsion/postdetail/bean/RoomCacheImage;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RoomCacheImage implements Parcelable {
    public static final Parcelable.Creator<RoomCacheImage> CREATOR = new a();
    private int type;
    private String url;
    private Integer width;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RoomCacheImage createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new RoomCacheImage(readString, readInt, num);
        }

        /* renamed from: b */
        public final RoomCacheImage[] newArray(int i11) {
            return new RoomCacheImage[i11];
        }
    }

    public RoomCacheImage(String str, int i11, Integer num) {
        Intrinsics.h(str, "url");
        this.url = str;
        this.type = i11;
        this.width = num;
    }

    public static /* synthetic */ RoomCacheImage copy$default(RoomCacheImage roomCacheImage, String str, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = roomCacheImage.url;
        }
        if ((i12 & 2) != 0) {
            i11 = roomCacheImage.type;
        }
        if ((i12 & 4) != 0) {
            num = roomCacheImage.width;
        }
        return roomCacheImage.copy(str, i11, num);
    }

    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.type;
    }

    public final Integer component3() {
        return this.width;
    }

    public final RoomCacheImage copy(String str, int i11, Integer num) {
        Intrinsics.h(str, "url");
        return new RoomCacheImage(str, i11, num);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomCacheImage)) {
            return false;
        }
        RoomCacheImage roomCacheImage = (RoomCacheImage) obj;
        if (Intrinsics.c(this.url, roomCacheImage.url) && this.type == roomCacheImage.type && Intrinsics.c(this.width, roomCacheImage.width)) {
            return true;
        }
        return false;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((this.url.hashCode() * 31) + this.type) * 31;
        Integer num = this.width;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        return hashCode + i11;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        String str = this.url;
        int i11 = this.type;
        Integer num = this.width;
        return "RoomCacheImage(url=" + str + ", type=" + i11 + ", width=" + num + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.url);
        parcel.writeInt(this.type);
        Integer num = this.width;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
    }
}
