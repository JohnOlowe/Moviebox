package com.transsion.member.bean.request;

import androidx.annotation.Keep;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/transsion/member/bean/request/MemberInviteUserShareInfo;", "Ljava/io/Serializable;", "url", "", "title", "desc", "coverUrl", "downUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getDesc", "getCoverUrl", "getDownUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberInviteUserShareInfo implements Serializable {
    public static final int $stable = 0;
    private final String coverUrl;
    private final String desc;
    private final String downUrl;
    private final String title;
    private final String url;

    public MemberInviteUserShareInfo(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str3, CampaignEx.JSON_KEY_DESC);
        Intrinsics.h(str4, "coverUrl");
        Intrinsics.h(str5, "downUrl");
        this.url = str;
        this.title = str2;
        this.desc = str3;
        this.coverUrl = str4;
        this.downUrl = str5;
    }

    public static /* synthetic */ MemberInviteUserShareInfo copy$default(MemberInviteUserShareInfo memberInviteUserShareInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = memberInviteUserShareInfo.url;
        }
        if ((i11 & 2) != 0) {
            str2 = memberInviteUserShareInfo.title;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = memberInviteUserShareInfo.desc;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = memberInviteUserShareInfo.coverUrl;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = memberInviteUserShareInfo.downUrl;
        }
        return memberInviteUserShareInfo.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.coverUrl;
    }

    public final String component5() {
        return this.downUrl;
    }

    public final MemberInviteUserShareInfo copy(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str3, CampaignEx.JSON_KEY_DESC);
        Intrinsics.h(str4, "coverUrl");
        Intrinsics.h(str5, "downUrl");
        return new MemberInviteUserShareInfo(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberInviteUserShareInfo)) {
            return false;
        }
        MemberInviteUserShareInfo memberInviteUserShareInfo = (MemberInviteUserShareInfo) obj;
        if (Intrinsics.c(this.url, memberInviteUserShareInfo.url) && Intrinsics.c(this.title, memberInviteUserShareInfo.title) && Intrinsics.c(this.desc, memberInviteUserShareInfo.desc) && Intrinsics.c(this.coverUrl, memberInviteUserShareInfo.coverUrl) && Intrinsics.c(this.downUrl, memberInviteUserShareInfo.downUrl)) {
            return true;
        }
        return false;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDownUrl() {
        return this.downUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.coverUrl.hashCode()) * 31) + this.downUrl.hashCode();
    }

    public String toString() {
        String str = this.url;
        String str2 = this.title;
        String str3 = this.desc;
        String str4 = this.coverUrl;
        String str5 = this.downUrl;
        return "MemberInviteUserShareInfo(url=" + str + ", title=" + str2 + ", desc=" + str3 + ", coverUrl=" + str4 + ", downUrl=" + str5 + ")";
    }
}
