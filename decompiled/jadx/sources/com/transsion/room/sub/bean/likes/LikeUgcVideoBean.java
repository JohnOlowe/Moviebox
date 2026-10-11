package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u0005J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/transsion/room/sub/bean/likes/LikeUgcVideoBean;", "Landroid/os/Parcelable;", "isAffected", "", "likes", "", "<init>", "(ZI)V", "()Z", "getLikes", "()I", "component1", "component2", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LikeUgcVideoBean implements Parcelable {
    public static final Parcelable.Creator<LikeUgcVideoBean> CREATOR = new a();
    private final boolean isAffected;
    private final int likes;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LikeUgcVideoBean createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new LikeUgcVideoBean(z10, parcel.readInt());
        }

        /* renamed from: b */
        public final LikeUgcVideoBean[] newArray(int i11) {
            return new LikeUgcVideoBean[i11];
        }
    }

    public LikeUgcVideoBean() {
        this(false, 0, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LikeUgcVideoBean copy$default(LikeUgcVideoBean likeUgcVideoBean, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = likeUgcVideoBean.isAffected;
        }
        if ((i12 & 2) != 0) {
            i11 = likeUgcVideoBean.likes;
        }
        return likeUgcVideoBean.copy(z10, i11);
    }

    public final boolean component1() {
        return this.isAffected;
    }

    public final int component2() {
        return this.likes;
    }

    public final LikeUgcVideoBean copy(boolean z10, int i11) {
        return new LikeUgcVideoBean(z10, i11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LikeUgcVideoBean)) {
            return false;
        }
        LikeUgcVideoBean likeUgcVideoBean = (LikeUgcVideoBean) obj;
        if (this.isAffected == likeUgcVideoBean.isAffected && this.likes == likeUgcVideoBean.likes) {
            return true;
        }
        return false;
    }

    public final int getLikes() {
        return this.likes;
    }

    public int hashCode() {
        return (e.a(this.isAffected) * 31) + this.likes;
    }

    public final boolean isAffected() {
        return this.isAffected;
    }

    public String toString() {
        boolean z10 = this.isAffected;
        int i11 = this.likes;
        return "LikeUgcVideoBean(isAffected=" + z10 + ", likes=" + i11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.isAffected ? 1 : 0);
        parcel.writeInt(this.likes);
    }

    public LikeUgcVideoBean(boolean z10, int i11) {
        this.isAffected = z10;
        this.likes = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LikeUgcVideoBean(boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z10, (i12 & 2) != 0 ? 0 : i11);
    }
}
