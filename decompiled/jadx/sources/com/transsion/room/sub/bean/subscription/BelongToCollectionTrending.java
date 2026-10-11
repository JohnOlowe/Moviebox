package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0005J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006#"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/BelongToCollectionTrending;", "Landroid/os/Parcelable;", "collectionId", "", "videoNum", "", "position", "<init>", "(Ljava/lang/String;II)V", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "getVideoNum", "()I", "setVideoNum", "(I)V", "getPosition", "setPosition", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BelongToCollectionTrending implements Parcelable {
    public static final Parcelable.Creator<BelongToCollectionTrending> CREATOR = new a();
    private String collectionId;
    private int position;
    private int videoNum;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final BelongToCollectionTrending createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new BelongToCollectionTrending(parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* renamed from: b */
        public final BelongToCollectionTrending[] newArray(int i11) {
            return new BelongToCollectionTrending[i11];
        }
    }

    public BelongToCollectionTrending() {
        this((String) null, 0, 0, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ BelongToCollectionTrending copy$default(BelongToCollectionTrending belongToCollectionTrending, String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = belongToCollectionTrending.collectionId;
        }
        if ((i13 & 2) != 0) {
            i11 = belongToCollectionTrending.videoNum;
        }
        if ((i13 & 4) != 0) {
            i12 = belongToCollectionTrending.position;
        }
        return belongToCollectionTrending.copy(str, i11, i12);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final int component2() {
        return this.videoNum;
    }

    public final int component3() {
        return this.position;
    }

    public final BelongToCollectionTrending copy(String str, int i11, int i12) {
        return new BelongToCollectionTrending(str, i11, i12);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BelongToCollectionTrending)) {
            return false;
        }
        BelongToCollectionTrending belongToCollectionTrending = (BelongToCollectionTrending) obj;
        if (Intrinsics.c(this.collectionId, belongToCollectionTrending.collectionId) && this.videoNum == belongToCollectionTrending.videoNum && this.position == belongToCollectionTrending.position) {
            return true;
        }
        return false;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int i11;
        String str = this.collectionId;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return (((i11 * 31) + this.videoNum) * 31) + this.position;
    }

    public final void setCollectionId(String str) {
        this.collectionId = str;
    }

    public final void setPosition(int i11) {
        this.position = i11;
    }

    public final void setVideoNum(int i11) {
        this.videoNum = i11;
    }

    public String toString() {
        String str = this.collectionId;
        int i11 = this.videoNum;
        int i12 = this.position;
        return "BelongToCollectionTrending(collectionId=" + str + ", videoNum=" + i11 + ", position=" + i12 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.collectionId);
        parcel.writeInt(this.videoNum);
        parcel.writeInt(this.position);
    }

    public BelongToCollectionTrending(String str, int i11, int i12) {
        this.collectionId = str;
        this.videoNum = i11;
        this.position = i12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BelongToCollectionTrending(String str, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : str, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12);
    }
}
