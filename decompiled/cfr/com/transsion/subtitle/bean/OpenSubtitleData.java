/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsion.subtitle.bean.OpenSubtitleDataAttributes;
import com.transsion.subtitle.bean.OpenSubtitleDataFile;
import com.transsion.subtitle.bean.OpenSubtitleFeatureDetails;
import com.transsion.subtitle.helper.d;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class OpenSubtitleData {
    private final OpenSubtitleDataAttributes attributes;
    private final String id;
    private final String type;

    public OpenSubtitleData(OpenSubtitleDataAttributes openSubtitleDataAttributes, String string2, String string3) {
        Intrinsics.h(openSubtitleDataAttributes, "attributes");
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "type");
        this.attributes = openSubtitleDataAttributes;
        this.id = string2;
        this.type = string3;
    }

    public static /* synthetic */ OpenSubtitleData copy$default(OpenSubtitleData openSubtitleData, OpenSubtitleDataAttributes openSubtitleDataAttributes, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            openSubtitleDataAttributes = openSubtitleData.attributes;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = openSubtitleData.id;
        }
        if ((n8 &= 4) != 0) {
            string3 = openSubtitleData.type;
        }
        return openSubtitleData.copy(openSubtitleDataAttributes, string2, string3);
    }

    public final OpenSubtitleDataAttributes component1() {
        return this.attributes;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.type;
    }

    public final OpenSubtitleData copy(OpenSubtitleDataAttributes openSubtitleDataAttributes, String string2, String string3) {
        Intrinsics.h(openSubtitleDataAttributes, "attributes");
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "type");
        OpenSubtitleData openSubtitleData = new OpenSubtitleData(openSubtitleDataAttributes, string2, string3);
        return openSubtitleData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof OpenSubtitleData;
        if (!bl2) {
            return false;
        }
        object = (OpenSubtitleData)object;
        Object object2 = this.attributes;
        Object object3 = ((OpenSubtitleData)object).attributes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.id;
        object3 = ((OpenSubtitleData)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object = ((OpenSubtitleData)object).type;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final OpenSubtitleDataAttributes getAttributes() {
        return this.attributes;
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8 = this.attributes.hashCode() * 31;
        int n9 = this.id.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.type.hashCode();
        return n8 + n9;
    }

    public String toString() {
        OpenSubtitleDataAttributes openSubtitleDataAttributes = this.attributes;
        String string2 = this.id;
        String string3 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleData(attributes=");
        stringBuilder.append(openSubtitleDataAttributes);
        stringBuilder.append(", id=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final SubtitleItem toSubtitleBean() {
        Object object = this.attributes.getFiles();
        int n8 = 0;
        Integer n9 = null;
        if (object != null && (object = (OpenSubtitleDataFile)CollectionsKt.k0((List)object)) != null) {
            SubtitleItem subtitleItem;
            Object object2;
            String string2 = this.id;
            String string3 = this.attributes.getLanguage();
            Object object3 = d.a;
            String string4 = this.attributes.getLanguage();
            string4 = ((d)object3).d(string4);
            String string5 = ((OpenSubtitleDataFile)object).getFileName();
            long l8 = 0L;
            Long l9 = l8;
            Object object4 = l8;
            object3 = this.attributes.getFeatureDetails();
            if (object3 != null) {
                int n10 = ((OpenSubtitleFeatureDetails)object3).getSe();
                object2 = object3 = Integer.valueOf(n10);
            } else {
                object2 = null;
            }
            object3 = this.attributes.getFeatureDetails();
            if (object3 != null) {
                n8 = ((OpenSubtitleFeatureDetails)object3).getEp();
                n9 = n8;
            }
            Integer n11 = this.attributes.getDownloadCount();
            Integer n12 = 5;
            object3 = subtitleItem;
            Long l10 = l9;
            l9 = object4;
            object4 = object2;
            object2 = n9;
            subtitleItem = new SubtitleItem(string2, string3, string4, string5, null, l10, l9, (Integer)object4, n9, n11, n12);
            object = ((OpenSubtitleDataFile)object).getFileId();
            subtitleItem.setFileId((String)object);
            subtitleItem.setOpenSubNewApi(true);
            return subtitleItem;
        }
        return null;
    }
}

