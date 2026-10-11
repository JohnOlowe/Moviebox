package com.transsion.lib_web.download_render.data;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010-J\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001cR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006A"}, d2 = {"Lcom/transsion/lib_web/download_render/data/PageData;", "", "url", "", "versionCode", "priority", "", "manifestUrl", "files", "", "Lcom/transsion/lib_web/download_render/data/FileData;", "localFileMap", "", "usedTime", "upgradeTime", "downloadStatus", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getVersionCode", "setVersionCode", "getPriority", "()Ljava/lang/Long;", "setPriority", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getManifestUrl", "setManifestUrl", "getFiles", "()Ljava/util/List;", "setFiles", "(Ljava/util/List;)V", "getLocalFileMap", "()Ljava/util/Map;", "setLocalFileMap", "(Ljava/util/Map;)V", "getUsedTime", "setUsedTime", "getUpgradeTime", "setUpgradeTime", "getDownloadStatus", "()Ljava/lang/Boolean;", "setDownloadStatus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lcom/transsion/lib_web/download_render/data/PageData;", "equals", "other", "hashCode", "", "toString", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PageData {
    private Boolean downloadStatus;
    private List<FileData> files;
    private Map<String, FileData> localFileMap;
    @SerializedName("manifestUrl")
    private String manifestUrl;
    private Long priority;
    private Long upgradeTime;
    @SerializedName("h5Url")
    private String url;
    private Long usedTime;
    @SerializedName("version")
    private String versionCode;

    public PageData() {
        this((String) null, (String) null, (Long) null, (String) null, (List) null, (Map) null, (Long) null, (Long) null, (Boolean) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PageData copy$default(PageData pageData, String str, String str2, Long l11, String str3, List list, Map map, Long l12, Long l13, Boolean bool, int i11, Object obj) {
        String str4;
        String str5;
        Long l14;
        String str6;
        List list2;
        Map map2;
        Long l15;
        Long l16;
        Boolean bool2;
        PageData pageData2 = pageData;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str4 = pageData2.url;
        } else {
            str4 = str;
        }
        if ((i12 & 2) != 0) {
            str5 = pageData2.versionCode;
        } else {
            str5 = str2;
        }
        if ((i12 & 4) != 0) {
            l14 = pageData2.priority;
        } else {
            l14 = l11;
        }
        if ((i12 & 8) != 0) {
            str6 = pageData2.manifestUrl;
        } else {
            str6 = str3;
        }
        if ((i12 & 16) != 0) {
            list2 = pageData2.files;
        } else {
            list2 = list;
        }
        if ((i12 & 32) != 0) {
            map2 = pageData2.localFileMap;
        } else {
            map2 = map;
        }
        if ((i12 & 64) != 0) {
            l15 = pageData2.usedTime;
        } else {
            l15 = l12;
        }
        if ((i12 & 128) != 0) {
            l16 = pageData2.upgradeTime;
        } else {
            l16 = l13;
        }
        if ((i12 & 256) != 0) {
            bool2 = pageData2.downloadStatus;
        } else {
            bool2 = bool;
        }
        return pageData.copy(str4, str5, l14, str6, list2, map2, l15, l16, bool2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.versionCode;
    }

    public final Long component3() {
        return this.priority;
    }

    public final String component4() {
        return this.manifestUrl;
    }

    public final List<FileData> component5() {
        return this.files;
    }

    public final Map<String, FileData> component6() {
        return this.localFileMap;
    }

    public final Long component7() {
        return this.usedTime;
    }

    public final Long component8() {
        return this.upgradeTime;
    }

    public final Boolean component9() {
        return this.downloadStatus;
    }

    public final PageData copy(String str, String str2, Long l11, String str3, List<FileData> list, Map<String, FileData> map, Long l12, Long l13, Boolean bool) {
        Map<String, FileData> map2 = map;
        Intrinsics.h(map2, "localFileMap");
        return new PageData(str, str2, l11, str3, list, map2, l12, l13, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageData)) {
            return false;
        }
        PageData pageData = (PageData) obj;
        if (Intrinsics.c(this.url, pageData.url) && Intrinsics.c(this.versionCode, pageData.versionCode) && Intrinsics.c(this.priority, pageData.priority) && Intrinsics.c(this.manifestUrl, pageData.manifestUrl) && Intrinsics.c(this.files, pageData.files) && Intrinsics.c(this.localFileMap, pageData.localFileMap) && Intrinsics.c(this.usedTime, pageData.usedTime) && Intrinsics.c(this.upgradeTime, pageData.upgradeTime) && Intrinsics.c(this.downloadStatus, pageData.downloadStatus)) {
            return true;
        }
        return false;
    }

    public final Boolean getDownloadStatus() {
        return this.downloadStatus;
    }

    public final List<FileData> getFiles() {
        return this.files;
    }

    public final Map<String, FileData> getLocalFileMap() {
        return this.localFileMap;
    }

    public final String getManifestUrl() {
        return this.manifestUrl;
    }

    public final Long getPriority() {
        return this.priority;
    }

    public final Long getUpgradeTime() {
        return this.upgradeTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Long getUsedTime() {
        return this.usedTime;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.url;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.versionCode;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        Long l11 = this.priority;
        if (l11 == null) {
            i13 = 0;
        } else {
            i13 = l11.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str3 = this.manifestUrl;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        List<FileData> list = this.files;
        if (list == null) {
            i15 = 0;
        } else {
            i15 = list.hashCode();
        }
        int hashCode = (((i22 + i15) * 31) + this.localFileMap.hashCode()) * 31;
        Long l12 = this.usedTime;
        if (l12 == null) {
            i16 = 0;
        } else {
            i16 = l12.hashCode();
        }
        int i23 = (hashCode + i16) * 31;
        Long l13 = this.upgradeTime;
        if (l13 == null) {
            i17 = 0;
        } else {
            i17 = l13.hashCode();
        }
        int i24 = (i23 + i17) * 31;
        Boolean bool = this.downloadStatus;
        if (bool != null) {
            i18 = bool.hashCode();
        }
        return i24 + i18;
    }

    public final void setDownloadStatus(Boolean bool) {
        this.downloadStatus = bool;
    }

    public final void setFiles(List<FileData> list) {
        this.files = list;
    }

    public final void setLocalFileMap(Map<String, FileData> map) {
        Intrinsics.h(map, "<set-?>");
        this.localFileMap = map;
    }

    public final void setManifestUrl(String str) {
        this.manifestUrl = str;
    }

    public final void setPriority(Long l11) {
        this.priority = l11;
    }

    public final void setUpgradeTime(Long l11) {
        this.upgradeTime = l11;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUsedTime(Long l11) {
        this.usedTime = l11;
    }

    public final void setVersionCode(String str) {
        this.versionCode = str;
    }

    public String toString() {
        String str = this.url;
        String str2 = this.versionCode;
        Long l11 = this.priority;
        String str3 = this.manifestUrl;
        List<FileData> list = this.files;
        Map<String, FileData> map = this.localFileMap;
        Long l12 = this.usedTime;
        Long l13 = this.upgradeTime;
        Boolean bool = this.downloadStatus;
        return "PageData(url=" + str + ", versionCode=" + str2 + ", priority=" + l11 + ", manifestUrl=" + str3 + ", files=" + list + ", localFileMap=" + map + ", usedTime=" + l12 + ", upgradeTime=" + l13 + ", downloadStatus=" + bool + ")";
    }

    public PageData(String str, String str2, Long l11, String str3, List<FileData> list, Map<String, FileData> map, Long l12, Long l13, Boolean bool) {
        Intrinsics.h(map, "localFileMap");
        this.url = str;
        this.versionCode = str2;
        this.priority = l11;
        this.manifestUrl = str3;
        this.files = list;
        this.localFileMap = map;
        this.usedTime = l12;
        this.upgradeTime = l13;
        this.downloadStatus = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PageData(java.lang.String r11, java.lang.String r12, java.lang.Long r13, java.lang.String r14, java.util.List r15, java.util.Map r16, java.lang.Long r17, java.lang.Long r18, java.lang.Boolean r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            java.util.concurrent.ConcurrentHashMap r7 = new java.util.concurrent.ConcurrentHashMap
            r7.<init>()
            goto L_0x0032
        L_0x0030:
            r7 = r16
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = r2
            goto L_0x003a
        L_0x0038:
            r8 = r17
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = r2
            goto L_0x0042
        L_0x0040:
            r9 = r18
        L_0x0042:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0047
            goto L_0x0049
        L_0x0047:
            r2 = r19
        L_0x0049:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.data.PageData.<init>(java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.util.List, java.util.Map, java.lang.Long, java.lang.Long, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
