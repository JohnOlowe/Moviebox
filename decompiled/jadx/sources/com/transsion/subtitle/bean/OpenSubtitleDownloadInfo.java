package com.transsion.subtitle.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/transsion/subtitle/bean/OpenSubtitleDownloadInfo;", "", "link", "", "fileName", "remaining", "", "resetTimeUtc", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getLink", "()Ljava/lang/String;", "getFileName", "getRemaining", "()I", "getResetTimeUtc", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OpenSubtitleDownloadInfo {
    @SerializedName("file_name")
    private final String fileName;
    private final String link;
    private final int remaining;
    @SerializedName("reset_time_utc")
    private final String resetTimeUtc;

    public OpenSubtitleDownloadInfo(String str, String str2, int i11, String str3) {
        Intrinsics.h(str, "link");
        Intrinsics.h(str2, "fileName");
        Intrinsics.h(str3, "resetTimeUtc");
        this.link = str;
        this.fileName = str2;
        this.remaining = i11;
        this.resetTimeUtc = str3;
    }

    public static /* synthetic */ OpenSubtitleDownloadInfo copy$default(OpenSubtitleDownloadInfo openSubtitleDownloadInfo, String str, String str2, int i11, String str3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = openSubtitleDownloadInfo.link;
        }
        if ((i12 & 2) != 0) {
            str2 = openSubtitleDownloadInfo.fileName;
        }
        if ((i12 & 4) != 0) {
            i11 = openSubtitleDownloadInfo.remaining;
        }
        if ((i12 & 8) != 0) {
            str3 = openSubtitleDownloadInfo.resetTimeUtc;
        }
        return openSubtitleDownloadInfo.copy(str, str2, i11, str3);
    }

    public final String component1() {
        return this.link;
    }

    public final String component2() {
        return this.fileName;
    }

    public final int component3() {
        return this.remaining;
    }

    public final String component4() {
        return this.resetTimeUtc;
    }

    public final OpenSubtitleDownloadInfo copy(String str, String str2, int i11, String str3) {
        Intrinsics.h(str, "link");
        Intrinsics.h(str2, "fileName");
        Intrinsics.h(str3, "resetTimeUtc");
        return new OpenSubtitleDownloadInfo(str, str2, i11, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenSubtitleDownloadInfo)) {
            return false;
        }
        OpenSubtitleDownloadInfo openSubtitleDownloadInfo = (OpenSubtitleDownloadInfo) obj;
        if (Intrinsics.c(this.link, openSubtitleDownloadInfo.link) && Intrinsics.c(this.fileName, openSubtitleDownloadInfo.fileName) && this.remaining == openSubtitleDownloadInfo.remaining && Intrinsics.c(this.resetTimeUtc, openSubtitleDownloadInfo.resetTimeUtc)) {
            return true;
        }
        return false;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getLink() {
        return this.link;
    }

    public final int getRemaining() {
        return this.remaining;
    }

    public final String getResetTimeUtc() {
        return this.resetTimeUtc;
    }

    public int hashCode() {
        return (((((this.link.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.remaining) * 31) + this.resetTimeUtc.hashCode();
    }

    public String toString() {
        String str = this.link;
        String str2 = this.fileName;
        int i11 = this.remaining;
        String str3 = this.resetTimeUtc;
        return "OpenSubtitleDownloadInfo(link=" + str + ", fileName=" + str2 + ", remaining=" + i11 + ", resetTimeUtc=" + str3 + ")";
    }
}
