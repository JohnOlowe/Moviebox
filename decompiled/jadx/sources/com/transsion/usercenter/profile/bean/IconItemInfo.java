package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003Ju\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\u0013\u00106\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u0007HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\f\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"¨\u0006;"}, d2 = {"Lcom/transsion/usercenter/profile/bean/IconItemInfo;", "Ljava/io/Serializable;", "title", "", "des", "deepLink", "iconRes", "", "bgRes", "divider", "", "top", "checkLogin", "moduleName", "showNewBadge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIZLjava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDes", "setDes", "getDeepLink", "setDeepLink", "getIconRes", "()I", "setIconRes", "(I)V", "getBgRes", "setBgRes", "getDivider", "()Z", "setDivider", "(Z)V", "getTop", "setTop", "getCheckLogin", "setCheckLogin", "getModuleName", "setModuleName", "getShowNewBadge", "setShowNewBadge", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class IconItemInfo implements Serializable {
    private int bgRes;
    private boolean checkLogin;
    private String deepLink;
    private String des;
    private boolean divider;
    private int iconRes;
    private String moduleName;
    private boolean showNewBadge;
    private String title;
    private int top;

    public IconItemInfo(String str, String str2, String str3, int i11, int i12, boolean z10, int i13, boolean z11, String str4, boolean z12) {
        this.title = str;
        this.des = str2;
        this.deepLink = str3;
        this.iconRes = i11;
        this.bgRes = i12;
        this.divider = z10;
        this.top = i13;
        this.checkLogin = z11;
        this.moduleName = str4;
        this.showNewBadge = z12;
    }

    public static /* synthetic */ IconItemInfo copy$default(IconItemInfo iconItemInfo, String str, String str2, String str3, int i11, int i12, boolean z10, int i13, boolean z11, String str4, boolean z12, int i14, Object obj) {
        String str5;
        String str6;
        String str7;
        int i15;
        int i16;
        boolean z13;
        int i17;
        boolean z14;
        String str8;
        boolean z15;
        IconItemInfo iconItemInfo2 = iconItemInfo;
        int i18 = i14;
        if ((i18 & 1) != 0) {
            str5 = iconItemInfo2.title;
        } else {
            str5 = str;
        }
        if ((i18 & 2) != 0) {
            str6 = iconItemInfo2.des;
        } else {
            str6 = str2;
        }
        if ((i18 & 4) != 0) {
            str7 = iconItemInfo2.deepLink;
        } else {
            str7 = str3;
        }
        if ((i18 & 8) != 0) {
            i15 = iconItemInfo2.iconRes;
        } else {
            i15 = i11;
        }
        if ((i18 & 16) != 0) {
            i16 = iconItemInfo2.bgRes;
        } else {
            i16 = i12;
        }
        if ((i18 & 32) != 0) {
            z13 = iconItemInfo2.divider;
        } else {
            z13 = z10;
        }
        if ((i18 & 64) != 0) {
            i17 = iconItemInfo2.top;
        } else {
            i17 = i13;
        }
        if ((i18 & 128) != 0) {
            z14 = iconItemInfo2.checkLogin;
        } else {
            z14 = z11;
        }
        if ((i18 & 256) != 0) {
            str8 = iconItemInfo2.moduleName;
        } else {
            str8 = str4;
        }
        if ((i18 & 512) != 0) {
            z15 = iconItemInfo2.showNewBadge;
        } else {
            z15 = z12;
        }
        return iconItemInfo.copy(str5, str6, str7, i15, i16, z13, i17, z14, str8, z15);
    }

    public final String component1() {
        return this.title;
    }

    public final boolean component10() {
        return this.showNewBadge;
    }

    public final String component2() {
        return this.des;
    }

    public final String component3() {
        return this.deepLink;
    }

    public final int component4() {
        return this.iconRes;
    }

    public final int component5() {
        return this.bgRes;
    }

    public final boolean component6() {
        return this.divider;
    }

    public final int component7() {
        return this.top;
    }

    public final boolean component8() {
        return this.checkLogin;
    }

    public final String component9() {
        return this.moduleName;
    }

    public final IconItemInfo copy(String str, String str2, String str3, int i11, int i12, boolean z10, int i13, boolean z11, String str4, boolean z12) {
        return new IconItemInfo(str, str2, str3, i11, i12, z10, i13, z11, str4, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconItemInfo)) {
            return false;
        }
        IconItemInfo iconItemInfo = (IconItemInfo) obj;
        if (Intrinsics.c(this.title, iconItemInfo.title) && Intrinsics.c(this.des, iconItemInfo.des) && Intrinsics.c(this.deepLink, iconItemInfo.deepLink) && this.iconRes == iconItemInfo.iconRes && this.bgRes == iconItemInfo.bgRes && this.divider == iconItemInfo.divider && this.top == iconItemInfo.top && this.checkLogin == iconItemInfo.checkLogin && Intrinsics.c(this.moduleName, iconItemInfo.moduleName) && this.showNewBadge == iconItemInfo.showNewBadge) {
            return true;
        }
        return false;
    }

    public final int getBgRes() {
        return this.bgRes;
    }

    public final boolean getCheckLogin() {
        return this.checkLogin;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getDes() {
        return this.des;
    }

    public final boolean getDivider() {
        return this.divider;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final boolean getShowNewBadge() {
        return this.showNewBadge;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTop() {
        return this.top;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.title;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.des;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.deepLink;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int a11 = (((((((((((i16 + i13) * 31) + this.iconRes) * 31) + this.bgRes) * 31) + e.a(this.divider)) * 31) + this.top) * 31) + e.a(this.checkLogin)) * 31;
        String str4 = this.moduleName;
        if (str4 != null) {
            i14 = str4.hashCode();
        }
        return ((a11 + i14) * 31) + e.a(this.showNewBadge);
    }

    public final void setBgRes(int i11) {
        this.bgRes = i11;
    }

    public final void setCheckLogin(boolean z10) {
        this.checkLogin = z10;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setDes(String str) {
        this.des = str;
    }

    public final void setDivider(boolean z10) {
        this.divider = z10;
    }

    public final void setIconRes(int i11) {
        this.iconRes = i11;
    }

    public final void setModuleName(String str) {
        this.moduleName = str;
    }

    public final void setShowNewBadge(boolean z10) {
        this.showNewBadge = z10;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTop(int i11) {
        this.top = i11;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.des;
        String str3 = this.deepLink;
        int i11 = this.iconRes;
        int i12 = this.bgRes;
        boolean z10 = this.divider;
        int i13 = this.top;
        boolean z11 = this.checkLogin;
        String str4 = this.moduleName;
        boolean z12 = this.showNewBadge;
        return "IconItemInfo(title=" + str + ", des=" + str2 + ", deepLink=" + str3 + ", iconRes=" + i11 + ", bgRes=" + i12 + ", divider=" + z10 + ", top=" + i13 + ", checkLogin=" + z11 + ", moduleName=" + str4 + ", showNewBadge=" + z12 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IconItemInfo(java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, int r19, boolean r20, int r21, boolean r22, java.lang.String r23, boolean r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r14 = this;
            r0 = r25
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r18
        L_0x000b:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0011
            r8 = r2
            goto L_0x0013
        L_0x0011:
            r8 = r19
        L_0x0013:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0019
            r9 = r2
            goto L_0x001b
        L_0x0019:
            r9 = r20
        L_0x001b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0021
            r10 = r2
            goto L_0x0023
        L_0x0021:
            r10 = r21
        L_0x0023:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0029
            r11 = r2
            goto L_0x002b
        L_0x0029:
            r11 = r22
        L_0x002b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0032
            r1 = 0
            r12 = r1
            goto L_0x0034
        L_0x0032:
            r12 = r23
        L_0x0034:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x003a
            r13 = r2
            goto L_0x003c
        L_0x003a:
            r13 = r24
        L_0x003c:
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.bean.IconItemInfo.<init>(java.lang.String, java.lang.String, java.lang.String, int, int, boolean, int, boolean, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
