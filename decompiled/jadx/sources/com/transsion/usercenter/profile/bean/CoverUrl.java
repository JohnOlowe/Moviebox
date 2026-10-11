package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/transsion/usercenter/profile/bean/CoverUrl;", "", "coverUrl", "", "type", "", "<init>", "(Ljava/lang/String;I)V", "getCoverUrl", "()Ljava/lang/String;", "setCoverUrl", "(Ljava/lang/String;)V", "getType", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CoverUrl {
    private String coverUrl;
    private final int type;

    public CoverUrl(String str, int i11) {
        this.coverUrl = str;
        this.type = i11;
    }

    public static /* synthetic */ CoverUrl copy$default(CoverUrl coverUrl2, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = coverUrl2.coverUrl;
        }
        if ((i12 & 2) != 0) {
            i11 = coverUrl2.type;
        }
        return coverUrl2.copy(str, i11);
    }

    public final String component1() {
        return this.coverUrl;
    }

    public final int component2() {
        return this.type;
    }

    public final CoverUrl copy(String str, int i11) {
        return new CoverUrl(str, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverUrl)) {
            return false;
        }
        CoverUrl coverUrl2 = (CoverUrl) obj;
        if (Intrinsics.c(this.coverUrl, coverUrl2.coverUrl) && this.type == coverUrl2.type) {
            return true;
        }
        return false;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int i11;
        String str = this.coverUrl;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return (i11 * 31) + this.type;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public String toString() {
        String str = this.coverUrl;
        int i11 = this.type;
        return "CoverUrl(coverUrl=" + str + ", type=" + i11 + ")";
    }
}
