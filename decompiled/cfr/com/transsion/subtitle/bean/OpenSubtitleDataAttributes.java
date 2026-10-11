/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import com.transsion.subtitle.bean.OpenSubtitleFeatureDetails;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class OpenSubtitleDataAttributes {
    private final int downloadCount;
    private final OpenSubtitleFeatureDetails featureDetails;
    private final List files;
    private final String language;
    private final String subtitleId;
    private final String uploadDate;

    public OpenSubtitleDataAttributes(List list2, String string2, String string3, String string4, OpenSubtitleFeatureDetails openSubtitleFeatureDetails, int n8) {
        Intrinsics.h(string2, "subtitleId");
        Intrinsics.h(string3, "language");
        Intrinsics.h(string4, "uploadDate");
        this.files = list2;
        this.subtitleId = string2;
        this.language = string3;
        this.uploadDate = string4;
        this.featureDetails = openSubtitleFeatureDetails;
        this.downloadCount = n8;
    }

    public static /* synthetic */ OpenSubtitleDataAttributes copy$default(OpenSubtitleDataAttributes openSubtitleDataAttributes, List list2, String object, String object2, String object3, OpenSubtitleFeatureDetails object4, int n8, int n9, Object object5) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            list2 = openSubtitleDataAttributes.files;
        }
        if ((n10 = n9 & 2) != 0) {
            object = openSubtitleDataAttributes.subtitleId;
        }
        object5 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            object2 = openSubtitleDataAttributes.language;
        }
        String string2 = object2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object3 = openSubtitleDataAttributes.uploadDate;
        }
        String string3 = object3;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            object4 = openSubtitleDataAttributes.featureDetails;
        }
        OpenSubtitleFeatureDetails openSubtitleFeatureDetails = object4;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            n8 = openSubtitleDataAttributes.downloadCount;
        }
        object = openSubtitleDataAttributes;
        object2 = list2;
        object3 = object5;
        object4 = string2;
        n10 = n8;
        return openSubtitleDataAttributes.copy(list2, (String)object5, string2, string3, openSubtitleFeatureDetails, n8);
    }

    public final List component1() {
        return this.files;
    }

    public final String component2() {
        return this.subtitleId;
    }

    public final String component3() {
        return this.language;
    }

    public final String component4() {
        return this.uploadDate;
    }

    public final OpenSubtitleFeatureDetails component5() {
        return this.featureDetails;
    }

    public final int component6() {
        return this.downloadCount;
    }

    public final OpenSubtitleDataAttributes copy(List list2, String string2, String string3, String string4, OpenSubtitleFeatureDetails openSubtitleFeatureDetails, int n8) {
        Intrinsics.h(string2, "subtitleId");
        Intrinsics.h(string3, "language");
        Intrinsics.h(string4, "uploadDate");
        OpenSubtitleDataAttributes openSubtitleDataAttributes = new OpenSubtitleDataAttributes(list2, string2, string3, string4, openSubtitleFeatureDetails, n8);
        return openSubtitleDataAttributes;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OpenSubtitleDataAttributes;
        if (n8 == 0) {
            return false;
        }
        object = (OpenSubtitleDataAttributes)object;
        Object object2 = this.files;
        Object object3 = ((OpenSubtitleDataAttributes)object).files;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subtitleId;
        object3 = ((OpenSubtitleDataAttributes)object).subtitleId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.language;
        object3 = ((OpenSubtitleDataAttributes)object).language;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.uploadDate;
        object3 = ((OpenSubtitleDataAttributes)object).uploadDate;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.featureDetails;
        object3 = ((OpenSubtitleDataAttributes)object).featureDetails;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.downloadCount;
        int n9 = ((OpenSubtitleDataAttributes)object).downloadCount;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getDownloadCount() {
        return this.downloadCount;
    }

    public final OpenSubtitleFeatureDetails getFeatureDetails() {
        return this.featureDetails;
    }

    public final List getFiles() {
        return this.files;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getSubtitleId() {
        return this.subtitleId;
    }

    public final String getUploadDate() {
        return this.uploadDate;
    }

    public int hashCode() {
        int n8;
        List list2 = this.files;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        int n10 = this.subtitleId.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.language.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.uploadDate.hashCode();
        n8 = (n8 + n10) * 31;
        OpenSubtitleFeatureDetails openSubtitleFeatureDetails = this.featureDetails;
        if (openSubtitleFeatureDetails != null) {
            n9 = openSubtitleFeatureDetails.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.downloadCount;
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.files;
        String string2 = this.subtitleId;
        String string3 = this.language;
        String string4 = this.uploadDate;
        OpenSubtitleFeatureDetails openSubtitleFeatureDetails = this.featureDetails;
        int n8 = this.downloadCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleDataAttributes(files=");
        stringBuilder.append(list2);
        stringBuilder.append(", subtitleId=");
        stringBuilder.append(string2);
        stringBuilder.append(", language=");
        stringBuilder.append(string3);
        stringBuilder.append(", uploadDate=");
        stringBuilder.append(string4);
        stringBuilder.append(", featureDetails=");
        stringBuilder.append(openSubtitleFeatureDetails);
        stringBuilder.append(", downloadCount=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

