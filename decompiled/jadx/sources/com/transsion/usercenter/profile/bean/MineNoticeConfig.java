package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lcom/transsion/usercenter/profile/bean/MineNoticeConfig;", "Ljava/io/Serializable;", "noticeEnable", "", "noticeContent", "", "bottomContent", "noticeDeepLink", "link", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNoticeEnable", "()Z", "setNoticeEnable", "(Z)V", "getNoticeContent", "()Ljava/lang/String;", "setNoticeContent", "(Ljava/lang/String;)V", "getBottomContent", "setBottomContent", "getNoticeDeepLink", "setNoticeDeepLink", "getLink", "setLink", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MineNoticeConfig implements Serializable {
    private String bottomContent;
    private String link;
    private String noticeContent;
    private String noticeDeepLink;
    private boolean noticeEnable;

    public MineNoticeConfig(boolean z10, String str, String str2, String str3, String str4) {
        this.noticeEnable = z10;
        this.noticeContent = str;
        this.bottomContent = str2;
        this.noticeDeepLink = str3;
        this.link = str4;
    }

    public static /* synthetic */ MineNoticeConfig copy$default(MineNoticeConfig mineNoticeConfig, boolean z10, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = mineNoticeConfig.noticeEnable;
        }
        if ((i11 & 2) != 0) {
            str = mineNoticeConfig.noticeContent;
        }
        String str5 = str;
        if ((i11 & 4) != 0) {
            str2 = mineNoticeConfig.bottomContent;
        }
        String str6 = str2;
        if ((i11 & 8) != 0) {
            str3 = mineNoticeConfig.noticeDeepLink;
        }
        String str7 = str3;
        if ((i11 & 16) != 0) {
            str4 = mineNoticeConfig.link;
        }
        return mineNoticeConfig.copy(z10, str5, str6, str7, str4);
    }

    public final boolean component1() {
        return this.noticeEnable;
    }

    public final String component2() {
        return this.noticeContent;
    }

    public final String component3() {
        return this.bottomContent;
    }

    public final String component4() {
        return this.noticeDeepLink;
    }

    public final String component5() {
        return this.link;
    }

    public final MineNoticeConfig copy(boolean z10, String str, String str2, String str3, String str4) {
        return new MineNoticeConfig(z10, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MineNoticeConfig)) {
            return false;
        }
        MineNoticeConfig mineNoticeConfig = (MineNoticeConfig) obj;
        if (this.noticeEnable == mineNoticeConfig.noticeEnable && Intrinsics.c(this.noticeContent, mineNoticeConfig.noticeContent) && Intrinsics.c(this.bottomContent, mineNoticeConfig.bottomContent) && Intrinsics.c(this.noticeDeepLink, mineNoticeConfig.noticeDeepLink) && Intrinsics.c(this.link, mineNoticeConfig.link)) {
            return true;
        }
        return false;
    }

    public final String getBottomContent() {
        return this.bottomContent;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getNoticeContent() {
        return this.noticeContent;
    }

    public final String getNoticeDeepLink() {
        return this.noticeDeepLink;
    }

    public final boolean getNoticeEnable() {
        return this.noticeEnable;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int a11 = e.a(this.noticeEnable) * 31;
        String str = this.noticeContent;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = (a11 + i11) * 31;
        String str2 = this.bottomContent;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.noticeDeepLink;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str4 = this.link;
        if (str4 != null) {
            i14 = str4.hashCode();
        }
        return i17 + i14;
    }

    public final void setBottomContent(String str) {
        this.bottomContent = str;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setNoticeContent(String str) {
        this.noticeContent = str;
    }

    public final void setNoticeDeepLink(String str) {
        this.noticeDeepLink = str;
    }

    public final void setNoticeEnable(boolean z10) {
        this.noticeEnable = z10;
    }

    public String toString() {
        boolean z10 = this.noticeEnable;
        String str = this.noticeContent;
        String str2 = this.bottomContent;
        String str3 = this.noticeDeepLink;
        String str4 = this.link;
        return "MineNoticeConfig(noticeEnable=" + z10 + ", noticeContent=" + str + ", bottomContent=" + str2 + ", noticeDeepLink=" + str3 + ", link=" + str4 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MineNoticeConfig(boolean z10, String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, str, str2, str3, str4);
    }
}
