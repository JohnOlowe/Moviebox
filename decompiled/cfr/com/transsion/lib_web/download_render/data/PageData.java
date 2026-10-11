/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.data;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PageData {
    private Boolean downloadStatus;
    private List files;
    private Map localFileMap;
    private String manifestUrl;
    private Long priority;
    private Long upgradeTime;
    private String url;
    private Long usedTime;
    private String versionCode;

    public PageData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public PageData(String string2, String string3, Long l8, String string4, List list2, Map map2, Long l9, Long l10, Boolean bl) {
        Intrinsics.h(map2, "localFileMap");
        this.url = string2;
        this.versionCode = string3;
        this.priority = l8;
        this.manifestUrl = string4;
        this.files = list2;
        this.localFileMap = map2;
        this.usedTime = l9;
        this.upgradeTime = l10;
        this.downloadStatus = bl;
    }

    public /* synthetic */ PageData(String object, String string2, Long object2, String object3, List object4, Map object5, Long object6, Long l8, Boolean comparable, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Long l9;
        Long l10;
        List list2;
        String string3;
        Long l11;
        String string4;
        String string5;
        int n9 = n8;
        int n10 = n8 & 1;
        Boolean bl = null;
        if (n10 != 0) {
            n10 = 0;
            string5 = null;
        } else {
            string5 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string4 = null;
        } else {
            string4 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            l11 = null;
        } else {
            l11 = object2;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string3 = null;
        } else {
            string3 = object3;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            list2 = null;
        } else {
            list2 = object4;
        }
        int n15 = n9 & 0x20;
        Object object7 = n15 != 0 ? new ConcurrentHashMap() : object5;
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            l10 = null;
        } else {
            l10 = object6;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            l9 = null;
        } else {
            l9 = l8;
        }
        if ((n9 &= 0x100) == 0) {
            bl = comparable;
        }
        object = this;
        string2 = string5;
        object2 = string4;
        object3 = l11;
        object4 = string3;
        object5 = list2;
        object6 = object7;
        l8 = l10;
        comparable = l9;
        this(string5, string4, l11, string3, list2, (Map)object7, l10, l9, bl);
    }

    public static /* synthetic */ PageData copy$default(PageData pageData, String string2, String string3, Long l8, String string4, List list2, Map map2, Long l9, Long l10, Boolean bl, int n8, Object object) {
        PageData pageData2 = pageData;
        int n9 = n8;
        int n10 = n8 & 1;
        String string5 = n10 != 0 ? pageData.url : string2;
        int n11 = n9 & 2;
        String string6 = n11 != 0 ? pageData2.versionCode : string3;
        int n12 = n9 & 4;
        Long l11 = n12 != 0 ? pageData2.priority : l8;
        int n13 = n9 & 8;
        String string7 = n13 != 0 ? pageData2.manifestUrl : string4;
        int n14 = n9 & 0x10;
        List list3 = n14 != 0 ? pageData2.files : list2;
        int n15 = n9 & 0x20;
        Map map3 = n15 != 0 ? pageData2.localFileMap : map2;
        int n16 = n9 & 0x40;
        Long l12 = n16 != 0 ? pageData2.usedTime : l9;
        int n17 = n9 & 0x80;
        Long l13 = n17 != 0 ? pageData2.upgradeTime : l10;
        Boolean bl2 = (n9 &= 0x100) != 0 ? pageData2.downloadStatus : bl;
        string2 = string5;
        string3 = string6;
        l8 = l11;
        string4 = string7;
        list2 = list3;
        map2 = map3;
        l9 = l12;
        l10 = l13;
        bl = bl2;
        return pageData.copy(string5, string6, l11, string7, list3, map3, l12, l13, bl2);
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

    public final List component5() {
        return this.files;
    }

    public final Map component6() {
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

    public final PageData copy(String string2, String string3, Long l8, String string4, List list2, Map map2, Long l9, Long l10, Boolean bl) {
        Intrinsics.h(map2, "localFileMap");
        PageData pageData = new PageData(string2, string3, l8, string4, list2, map2, l9, l10, bl);
        return pageData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PageData;
        if (!bl2) {
            return false;
        }
        object = (PageData)object;
        Object object2 = this.url;
        Object object3 = ((PageData)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionCode;
        object3 = ((PageData)object).versionCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.priority;
        object3 = ((PageData)object).priority;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.manifestUrl;
        object3 = ((PageData)object).manifestUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.files;
        object3 = ((PageData)object).files;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.localFileMap;
        object3 = ((PageData)object).localFileMap;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.usedTime;
        object3 = ((PageData)object).usedTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.upgradeTime;
        object3 = ((PageData)object).upgradeTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.downloadStatus;
        object = ((PageData)object).downloadStatus;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getDownloadStatus() {
        return this.downloadStatus;
    }

    public final List getFiles() {
        return this.files;
    }

    public final Map getLocalFileMap() {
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
        int n8;
        int n9;
        String string2 = this.url;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.versionCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.priority;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.manifestUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.files;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = ((Object)this.localFileMap).hashCode();
        n9 = (n9 + n8) * 31;
        object = this.usedTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.upgradeTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.downloadStatus;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setDownloadStatus(Boolean bl) {
        this.downloadStatus = bl;
    }

    public final void setFiles(List list2) {
        this.files = list2;
    }

    public final void setLocalFileMap(Map map2) {
        Intrinsics.h(map2, "<set-?>");
        this.localFileMap = map2;
    }

    public final void setManifestUrl(String string2) {
        this.manifestUrl = string2;
    }

    public final void setPriority(Long l8) {
        this.priority = l8;
    }

    public final void setUpgradeTime(Long l8) {
        this.upgradeTime = l8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setUsedTime(Long l8) {
        this.usedTime = l8;
    }

    public final void setVersionCode(String string2) {
        this.versionCode = string2;
    }

    public String toString() {
        String string2 = this.url;
        String string3 = this.versionCode;
        Long l8 = this.priority;
        String string4 = this.manifestUrl;
        List list2 = this.files;
        Map map2 = this.localFileMap;
        Long l9 = this.usedTime;
        Long l10 = this.upgradeTime;
        Boolean bl = this.downloadStatus;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PageData(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", versionCode=");
        stringBuilder.append(string3);
        stringBuilder.append(", priority=");
        stringBuilder.append(l8);
        stringBuilder.append(", manifestUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", files=");
        stringBuilder.append(list2);
        stringBuilder.append(", localFileMap=");
        stringBuilder.append(map2);
        stringBuilder.append(", usedTime=");
        stringBuilder.append(l9);
        stringBuilder.append(", upgradeTime=");
        stringBuilder.append(l10);
        stringBuilder.append(", downloadStatus=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

