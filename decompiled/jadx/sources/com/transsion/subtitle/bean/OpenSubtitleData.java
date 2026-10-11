package com.transsion.subtitle.bean;

import androidx.annotation.Keep;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsion.subtitle.helper.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/transsion/subtitle/bean/OpenSubtitleData;", "", "attributes", "Lcom/transsion/subtitle/bean/OpenSubtitleDataAttributes;", "id", "", "type", "<init>", "(Lcom/transsion/subtitle/bean/OpenSubtitleDataAttributes;Ljava/lang/String;Ljava/lang/String;)V", "getAttributes", "()Lcom/transsion/subtitle/bean/OpenSubtitleDataAttributes;", "getId", "()Ljava/lang/String;", "getType", "toSubtitleBean", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OpenSubtitleData {
    private final OpenSubtitleDataAttributes attributes;

    /* renamed from: id  reason: collision with root package name */
    private final String f66887id;
    private final String type;

    public OpenSubtitleData(OpenSubtitleDataAttributes openSubtitleDataAttributes, String str, String str2) {
        Intrinsics.h(openSubtitleDataAttributes, "attributes");
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.attributes = openSubtitleDataAttributes;
        this.f66887id = str;
        this.type = str2;
    }

    public static /* synthetic */ OpenSubtitleData copy$default(OpenSubtitleData openSubtitleData, OpenSubtitleDataAttributes openSubtitleDataAttributes, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            openSubtitleDataAttributes = openSubtitleData.attributes;
        }
        if ((i11 & 2) != 0) {
            str = openSubtitleData.f66887id;
        }
        if ((i11 & 4) != 0) {
            str2 = openSubtitleData.type;
        }
        return openSubtitleData.copy(openSubtitleDataAttributes, str, str2);
    }

    public final OpenSubtitleDataAttributes component1() {
        return this.attributes;
    }

    public final String component2() {
        return this.f66887id;
    }

    public final String component3() {
        return this.type;
    }

    public final OpenSubtitleData copy(OpenSubtitleDataAttributes openSubtitleDataAttributes, String str, String str2) {
        Intrinsics.h(openSubtitleDataAttributes, "attributes");
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, NativeComponentConstants.KEY_COMPONENT_TYPE);
        return new OpenSubtitleData(openSubtitleDataAttributes, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenSubtitleData)) {
            return false;
        }
        OpenSubtitleData openSubtitleData = (OpenSubtitleData) obj;
        if (Intrinsics.c(this.attributes, openSubtitleData.attributes) && Intrinsics.c(this.f66887id, openSubtitleData.f66887id) && Intrinsics.c(this.type, openSubtitleData.type)) {
            return true;
        }
        return false;
    }

    public final OpenSubtitleDataAttributes getAttributes() {
        return this.attributes;
    }

    public final String getId() {
        return this.f66887id;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.attributes.hashCode() * 31) + this.f66887id.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        OpenSubtitleDataAttributes openSubtitleDataAttributes = this.attributes;
        String str = this.f66887id;
        String str2 = this.type;
        return "OpenSubtitleData(attributes=" + openSubtitleDataAttributes + ", id=" + str + ", type=" + str2 + ")";
    }

    public final SubtitleItem toSubtitleBean() {
        OpenSubtitleDataFile openSubtitleDataFile;
        Integer num;
        List<OpenSubtitleDataFile> files = this.attributes.getFiles();
        Integer num2 = null;
        if (files == null || (openSubtitleDataFile = (OpenSubtitleDataFile) CollectionsKt.k0(files)) == null) {
            return null;
        }
        String str = this.f66887id;
        String language = this.attributes.getLanguage();
        String d11 = d.f67038a.d(this.attributes.getLanguage());
        String fileName = openSubtitleDataFile.getFileName();
        OpenSubtitleFeatureDetails featureDetails = this.attributes.getFeatureDetails();
        if (featureDetails != null) {
            num = Integer.valueOf(featureDetails.getSe());
        } else {
            num = null;
        }
        OpenSubtitleFeatureDetails featureDetails2 = this.attributes.getFeatureDetails();
        if (featureDetails2 != null) {
            num2 = Integer.valueOf(featureDetails2.getEp());
        }
        SubtitleItem subtitleItem = new SubtitleItem(str, language, d11, fileName, (String) null, (Long) null, (Long) null, num, num2, Integer.valueOf(this.attributes.getDownloadCount()), 5);
        subtitleItem.setFileId(openSubtitleDataFile.getFileId());
        subtitleItem.setOpenSubNewApi(true);
        return subtitleItem;
    }
}
