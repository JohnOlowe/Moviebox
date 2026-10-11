package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u00063"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/InteractiveInfoTrending;", "Landroid/os/Parcelable;", "likeNum", "", "hasLike", "", "favoriteNum", "hasFavorite", "shareNum", "viewNum", "commentNum", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLikeNum", "()Ljava/lang/String;", "setLikeNum", "(Ljava/lang/String;)V", "getHasLike", "()Z", "setHasLike", "(Z)V", "getFavoriteNum", "setFavoriteNum", "getHasFavorite", "setHasFavorite", "getShareNum", "setShareNum", "getViewNum", "setViewNum", "getCommentNum", "setCommentNum", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class InteractiveInfoTrending implements Parcelable {
    public static final Parcelable.Creator<InteractiveInfoTrending> CREATOR = new a();
    private String commentNum;
    private String favoriteNum;
    private boolean hasFavorite;
    private boolean hasLike;
    private String likeNum;
    private String shareNum;
    private String viewNum;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final InteractiveInfoTrending createFromParcel(Parcel parcel) {
            boolean z10;
            boolean z11;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String readString2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            return new InteractiveInfoTrending(readString, z10, readString2, z11, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final InteractiveInfoTrending[] newArray(int i11) {
            return new InteractiveInfoTrending[i11];
        }
    }

    public InteractiveInfoTrending() {
        this((String) null, false, (String) null, false, (String) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ InteractiveInfoTrending copy$default(InteractiveInfoTrending interactiveInfoTrending, String str, boolean z10, String str2, boolean z11, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = interactiveInfoTrending.likeNum;
        }
        if ((i11 & 2) != 0) {
            z10 = interactiveInfoTrending.hasLike;
        }
        boolean z12 = z10;
        if ((i11 & 4) != 0) {
            str2 = interactiveInfoTrending.favoriteNum;
        }
        String str6 = str2;
        if ((i11 & 8) != 0) {
            z11 = interactiveInfoTrending.hasFavorite;
        }
        boolean z13 = z11;
        if ((i11 & 16) != 0) {
            str3 = interactiveInfoTrending.shareNum;
        }
        String str7 = str3;
        if ((i11 & 32) != 0) {
            str4 = interactiveInfoTrending.viewNum;
        }
        String str8 = str4;
        if ((i11 & 64) != 0) {
            str5 = interactiveInfoTrending.commentNum;
        }
        return interactiveInfoTrending.copy(str, z12, str6, z13, str7, str8, str5);
    }

    public final String component1() {
        return this.likeNum;
    }

    public final boolean component2() {
        return this.hasLike;
    }

    public final String component3() {
        return this.favoriteNum;
    }

    public final boolean component4() {
        return this.hasFavorite;
    }

    public final String component5() {
        return this.shareNum;
    }

    public final String component6() {
        return this.viewNum;
    }

    public final String component7() {
        return this.commentNum;
    }

    public final InteractiveInfoTrending copy(String str, boolean z10, String str2, boolean z11, String str3, String str4, String str5) {
        return new InteractiveInfoTrending(str, z10, str2, z11, str3, str4, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractiveInfoTrending)) {
            return false;
        }
        InteractiveInfoTrending interactiveInfoTrending = (InteractiveInfoTrending) obj;
        if (Intrinsics.c(this.likeNum, interactiveInfoTrending.likeNum) && this.hasLike == interactiveInfoTrending.hasLike && Intrinsics.c(this.favoriteNum, interactiveInfoTrending.favoriteNum) && this.hasFavorite == interactiveInfoTrending.hasFavorite && Intrinsics.c(this.shareNum, interactiveInfoTrending.shareNum) && Intrinsics.c(this.viewNum, interactiveInfoTrending.viewNum) && Intrinsics.c(this.commentNum, interactiveInfoTrending.commentNum)) {
            return true;
        }
        return false;
    }

    public final String getCommentNum() {
        return this.commentNum;
    }

    public final String getFavoriteNum() {
        return this.favoriteNum;
    }

    public final boolean getHasFavorite() {
        return this.hasFavorite;
    }

    public final boolean getHasLike() {
        return this.hasLike;
    }

    public final String getLikeNum() {
        return this.likeNum;
    }

    public final String getShareNum() {
        return this.shareNum;
    }

    public final String getViewNum() {
        return this.viewNum;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.likeNum;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int a11 = ((i11 * 31) + e.a(this.hasLike)) * 31;
        String str2 = this.favoriteNum;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int a12 = (((a11 + i12) * 31) + e.a(this.hasFavorite)) * 31;
        String str3 = this.shareNum;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i16 = (a12 + i13) * 31;
        String str4 = this.viewNum;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i17 = (i16 + i14) * 31;
        String str5 = this.commentNum;
        if (str5 != null) {
            i15 = str5.hashCode();
        }
        return i17 + i15;
    }

    public final void setCommentNum(String str) {
        this.commentNum = str;
    }

    public final void setFavoriteNum(String str) {
        this.favoriteNum = str;
    }

    public final void setHasFavorite(boolean z10) {
        this.hasFavorite = z10;
    }

    public final void setHasLike(boolean z10) {
        this.hasLike = z10;
    }

    public final void setLikeNum(String str) {
        this.likeNum = str;
    }

    public final void setShareNum(String str) {
        this.shareNum = str;
    }

    public final void setViewNum(String str) {
        this.viewNum = str;
    }

    public String toString() {
        String str = this.likeNum;
        boolean z10 = this.hasLike;
        String str2 = this.favoriteNum;
        boolean z11 = this.hasFavorite;
        String str3 = this.shareNum;
        String str4 = this.viewNum;
        String str5 = this.commentNum;
        return "InteractiveInfoTrending(likeNum=" + str + ", hasLike=" + z10 + ", favoriteNum=" + str2 + ", hasFavorite=" + z11 + ", shareNum=" + str3 + ", viewNum=" + str4 + ", commentNum=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.likeNum);
        parcel.writeInt(this.hasLike ? 1 : 0);
        parcel.writeString(this.favoriteNum);
        parcel.writeInt(this.hasFavorite ? 1 : 0);
        parcel.writeString(this.shareNum);
        parcel.writeString(this.viewNum);
        parcel.writeString(this.commentNum);
    }

    public InteractiveInfoTrending(String str, boolean z10, String str2, boolean z11, String str3, String str4, String str5) {
        this.likeNum = str;
        this.hasLike = z10;
        this.favoriteNum = str2;
        this.hasFavorite = z11;
        this.shareNum = str3;
        this.viewNum = str4;
        this.commentNum = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ InteractiveInfoTrending(java.lang.String r7, boolean r8, java.lang.String r9, boolean r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            r1 = 0
            if (r7 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r8
        L_0x0010:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0016
            r3 = r0
            goto L_0x0017
        L_0x0016:
            r3 = r9
        L_0x0017:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r1 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r2
            r10 = r3
            r11 = r1
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.bean.subscription.InteractiveInfoTrending.<init>(java.lang.String, boolean, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
