package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/transsion/usercenter/profile/bean/MineNovelItem;", "Ljava/io/Serializable;", "title", "", "deeplink", "icUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDeeplink", "setDeeplink", "getIcUrl", "setIcUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MineNovelItem implements Serializable {
    @SerializedName("url")
    private String deeplink;
    @SerializedName("icon")
    private String icUrl;
    private String title;

    public MineNovelItem(String str, String str2, String str3) {
        this.title = str;
        this.deeplink = str2;
        this.icUrl = str3;
    }

    public static /* synthetic */ MineNovelItem copy$default(MineNovelItem mineNovelItem, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mineNovelItem.title;
        }
        if ((i11 & 2) != 0) {
            str2 = mineNovelItem.deeplink;
        }
        if ((i11 & 4) != 0) {
            str3 = mineNovelItem.icUrl;
        }
        return mineNovelItem.copy(str, str2, str3);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final String component3() {
        return this.icUrl;
    }

    public final MineNovelItem copy(String str, String str2, String str3) {
        return new MineNovelItem(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MineNovelItem)) {
            return false;
        }
        MineNovelItem mineNovelItem = (MineNovelItem) obj;
        if (Intrinsics.c(this.title, mineNovelItem.title) && Intrinsics.c(this.deeplink, mineNovelItem.deeplink) && Intrinsics.c(this.icUrl, mineNovelItem.icUrl)) {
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

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.title;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        String str2 = this.deeplink;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str3 = this.icUrl;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return i15 + i13;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setIcUrl(String str) {
        this.icUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.deeplink;
        String str3 = this.icUrl;
        return "MineNovelItem(title=" + str + ", deeplink=" + str2 + ", icUrl=" + str3 + ")";
    }
}
