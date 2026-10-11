package com.transsion.shorttv.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J2\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010 ¨\u0006'"}, d2 = {"Lcom/transsion/shorttv/bean/ShortTVFavInfo;", "Ljava/io/Serializable;", "", "favoriteNum", "", "hasFavorite", "favoriteTime", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Luy/c;", "favoriteEvent", "", "update", "(Luy/c;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/String;)Lcom/transsion/shorttv/bean/ShortTVFavInfo;", "toString", "Ljava/lang/String;", "getFavoriteNum", "setFavoriteNum", "(Ljava/lang/String;)V", "Z", "getHasFavorite", "setHasFavorite", "(Z)V", "getFavoriteTime", "setFavoriteTime", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTVFavInfo implements Serializable {
    private String favoriteNum;
    private String favoriteTime;
    private boolean hasFavorite;

    public ShortTVFavInfo() {
        this((String) null, false, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ShortTVFavInfo copy$default(ShortTVFavInfo shortTVFavInfo, String str, boolean z10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = shortTVFavInfo.favoriteNum;
        }
        if ((i11 & 2) != 0) {
            z10 = shortTVFavInfo.hasFavorite;
        }
        if ((i11 & 4) != 0) {
            str2 = shortTVFavInfo.favoriteTime;
        }
        return shortTVFavInfo.copy(str, z10, str2);
    }

    public final String component1() {
        return this.favoriteNum;
    }

    public final boolean component2() {
        return this.hasFavorite;
    }

    public final String component3() {
        return this.favoriteTime;
    }

    public final ShortTVFavInfo copy(String str, boolean z10, String str2) {
        return new ShortTVFavInfo(str, z10, str2);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.c(ShortTVFavInfo.class, cls)) {
            return false;
        }
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.shorttv.bean.ShortTVFavInfo");
        ShortTVFavInfo shortTVFavInfo = (ShortTVFavInfo) obj;
        if (Intrinsics.c(this.favoriteNum, shortTVFavInfo.favoriteNum) && this.hasFavorite == shortTVFavInfo.hasFavorite && Intrinsics.c(this.favoriteTime, shortTVFavInfo.favoriteTime)) {
            return true;
        }
        return false;
    }

    public final String getFavoriteNum() {
        return this.favoriteNum;
    }

    public final String getFavoriteTime() {
        return this.favoriteTime;
    }

    public final boolean getHasFavorite() {
        return this.hasFavorite;
    }

    public int hashCode() {
        int i11;
        String str = this.favoriteNum;
        int i12 = 0;
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        int a11 = ((i11 * 31) + e.a(this.hasFavorite)) * 31;
        String str2 = this.favoriteTime;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return a11 + i12;
    }

    public final void setFavoriteNum(String str) {
        this.favoriteNum = str;
    }

    public final void setFavoriteTime(String str) {
        this.favoriteTime = str;
    }

    public final void setHasFavorite(boolean z10) {
        this.hasFavorite = z10;
    }

    public String toString() {
        String str = this.favoriteNum;
        boolean z10 = this.hasFavorite;
        String str2 = this.favoriteTime;
        return "ShortTVFavInfo(favoriteNum=" + str + ", hasFavorite=" + z10 + ", favoriteTime=" + str2 + ")";
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0014  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void update(uy.c r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = r4.b()
            r1 = 0
            java.lang.String r2 = r3.favoriteNum     // Catch:{ Exception -> 0x0011 }
            if (r2 == 0) goto L_0x0011
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x0011 }
            goto L_0x0012
        L_0x0011:
            r2 = r1
        L_0x0012:
            if (r0 != 0) goto L_0x003c
            boolean r0 = r4.a()
            if (r0 == 0) goto L_0x0025
            boolean r0 = r3.hasFavorite
            if (r0 != 0) goto L_0x0025
            int r2 = r2 + 1
            java.lang.String r0 = java.lang.String.valueOf(r2)
            goto L_0x003c
        L_0x0025:
            boolean r0 = r4.a()
            if (r0 != 0) goto L_0x003a
            boolean r0 = r3.hasFavorite
            if (r0 == 0) goto L_0x003a
            int r2 = r2 + -1
            int r0 = java.lang.Math.max(r1, r2)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L_0x003c
        L_0x003a:
            java.lang.String r0 = r3.favoriteNum
        L_0x003c:
            r3.favoriteNum = r0
            boolean r4 = r4.a()
            r3.hasFavorite = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.bean.ShortTVFavInfo.update(uy.c):void");
    }

    public ShortTVFavInfo(String str, boolean z10, String str2) {
        this.favoriteNum = str;
        this.hasFavorite = z10;
        this.favoriteTime = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShortTVFavInfo(String str, boolean z10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : str2);
    }
}
