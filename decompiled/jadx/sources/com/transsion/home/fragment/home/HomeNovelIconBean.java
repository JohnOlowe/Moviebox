package com.transsion.home.fragment.home;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/transsion/home/fragment/home/HomeNovelIconBean;", "", "icUrl", "", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIcUrl", "()Ljava/lang/String;", "getDeeplink", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomeNovelIconBean {
    public static final int $stable = 0;
    private final String deeplink;
    private final String icUrl;

    public HomeNovelIconBean() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ HomeNovelIconBean copy$default(HomeNovelIconBean homeNovelIconBean, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = homeNovelIconBean.icUrl;
        }
        if ((i11 & 2) != 0) {
            str2 = homeNovelIconBean.deeplink;
        }
        return homeNovelIconBean.copy(str, str2);
    }

    public final String component1() {
        return this.icUrl;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final HomeNovelIconBean copy(String str, String str2) {
        return new HomeNovelIconBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNovelIconBean)) {
            return false;
        }
        HomeNovelIconBean homeNovelIconBean = (HomeNovelIconBean) obj;
        if (Intrinsics.c(this.icUrl, homeNovelIconBean.icUrl) && Intrinsics.c(this.deeplink, homeNovelIconBean.deeplink)) {
            return true;
        }
        return false;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcUrl() {
        return this.icUrl;
    }

    public int hashCode() {
        int i11;
        String str = this.icUrl;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.deeplink;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.icUrl;
        String str2 = this.deeplink;
        return "HomeNovelIconBean(icUrl=" + str + ", deeplink=" + str2 + ")";
    }

    public HomeNovelIconBean(String str, String str2) {
        this.icUrl = str;
        this.deeplink = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HomeNovelIconBean(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2);
    }
}
