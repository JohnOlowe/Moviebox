/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.subtitle_download.db.SubtitleDownloadTable$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public class SubtitleDownloadTable
implements Parcelable,
Serializable {
    public static final Parcelable.Creator CREATOR;
    private Long delay;
    private Integer downloads;
    private int ep;
    private int failCount;
    private String fileCharsetName;
    private String id;
    private boolean isAutoDownload;
    private boolean isSetImmediately;
    private String lan;
    private String lanName;
    private String ops;
    private String path;
    private String postId;
    private int resolution;
    private final String resourceId;
    private int resourceStreamType;
    private int se;
    private Long size;
    private int status;
    private String subjectId;
    private String subjectName;
    private String subtitleName;
    private String taskId;
    private int type;
    private String ugcVideoCollectionId;
    private String ugcVideoId;
    private String url;
    private String zipPath;

    static {
        SubtitleDownloadTable$a subtitleDownloadTable$a = new SubtitleDownloadTable$a();
        CREATOR = subtitleDownloadTable$a;
    }

    public SubtitleDownloadTable(String string2, int n8, String string3, String string4, String string5, String string6, Long l8, Long l9, Integer n9, int n10, String string7, String string8, String string9, int n11, int n12, int n13, String string10, int n14, String string11, String string12, String string13, String string14, int n15, String string15, String string16, String string17) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "resourceId");
        Intrinsics.h(string13, "zipPath");
        this.id = string2;
        this.resourceStreamType = n8;
        this.resourceId = string3;
        this.lan = string4;
        this.lanName = string5;
        this.url = string6;
        this.size = l8;
        this.delay = l9;
        this.downloads = n9;
        this.type = n10;
        this.postId = string7;
        this.subtitleName = string8;
        this.subjectId = string9;
        this.ep = n11;
        this.se = n12;
        this.resolution = n13;
        this.subjectName = string10;
        this.status = n14;
        this.fileCharsetName = string11;
        this.path = string12;
        this.zipPath = string13;
        this.taskId = string14;
        this.failCount = n15;
        this.ugcVideoId = string15;
        this.ugcVideoCollectionId = string16;
        this.ops = string17;
        this.isAutoDownload = true;
    }

    public /* synthetic */ SubtitleDownloadTable(String string2, int n8, String string3, String string4, String string5, String string6, Long l8, Long l9, Integer n9, int n10, String string7, String string8, String string9, int n11, int n12, int n13, String string10, int n14, String string11, String string12, String string13, String string14, int n15, String string15, String string16, String string17, int n16, DefaultConstructorMarker defaultConstructorMarker) {
        String string18;
        int n17 = n16;
        int n18 = n16 & 2;
        int n19 = 1;
        int n20 = n18 != 0 ? n19 : n8;
        n18 = n17 & 8;
        String string19 = n18 != 0 ? null : string4;
        n18 = n17 & 0x10;
        String string20 = n18 != 0 ? null : string5;
        n18 = n17 & 0x20;
        String string21 = n18 != 0 ? null : string6;
        n18 = n17 & 0x40;
        Long l10 = n18 != 0 ? null : l8;
        n18 = n17 & 0x80;
        Long l11 = n18 != 0 ? null : l9;
        n18 = n17 & 0x100;
        Integer n21 = n18 != 0 ? null : n9;
        n18 = n17 & 0x200;
        int n22 = n18 != 0 ? n19 : n10;
        n18 = n17 & 0x400;
        String string22 = n18 != 0 ? null : string7;
        n18 = n17 & 0x800;
        String string23 = n18 != 0 ? null : string8;
        n18 = n17 & 0x1000;
        String string24 = n18 != 0 ? null : string9;
        n18 = n17 & 0x2000;
        n19 = 0;
        int n23 = n18 != 0 ? 0 : n11;
        n18 = n17 & 0x4000;
        int n24 = n18 != 0 ? 0 : n12;
        n18 = 0x8000 & n17;
        int n25 = n18 != 0 ? 0 : n13;
        n18 = 0x10000 & n17;
        String string25 = n18 != 0 ? null : string10;
        n18 = 0x20000 & n17;
        int n26 = n18 != 0 ? 0 : n14;
        n18 = 0x40000 & n17;
        String string26 = n18 != 0 ? (string18 = Charsets.b.name()) : string11;
        n18 = 0x80000 & n17;
        String string27 = "";
        String string28 = n18 != 0 ? string27 : string12;
        n18 = 0x100000 & n17;
        String string29 = n18 != 0 ? string27 : string13;
        n18 = 0x200000 & n17;
        String string30 = n18 != 0 ? string27 : string14;
        n18 = 0x400000 & n17;
        int n27 = n18 != 0 ? 0 : n15;
        n18 = 0x800000 & n17;
        String string31 = n18 != 0 ? null : string15;
        n18 = 0x1000000 & n17;
        String string32 = n18 != 0 ? null : string16;
        n18 = 0x2000000;
        String string33 = (n17 &= n18) != 0 ? null : string17;
        string27 = string2;
        this(string2, n20, string3, string19, string20, string21, l10, l11, n21, n22, string22, string23, string24, n23, n24, n25, string25, n26, string26, string28, string29, string30, n27, string31, string32, string33);
    }

    public static /* synthetic */ void isAutoDownload$annotations() {
    }

    public static /* synthetic */ void isSetImmediately$annotations() {
    }

    public int describeContents() {
        return 0;
    }

    public final Long getDelay() {
        return this.delay;
    }

    public final Integer getDownloads() {
        return this.downloads;
    }

    public final int getEp() {
        return this.ep;
    }

    public final int getFailCount() {
        return this.failCount;
    }

    public final String getFileCharsetName() {
        return this.fileCharsetName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanAbbr() {
        String string2 = this.lan;
        String string3 = "in_id";
        boolean bl = Intrinsics.c(string2, string3);
        string2 = bl ? "in" : this.lan;
        return string2;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getName() {
        String string2;
        block0: {
            String string3;
            int n8 = this.type;
            int n9 = 1;
            string2 = "";
            if (n8 == n9 ? (string3 = this.lanName) == null : (string3 = this.subtitleName) == null) break block0;
            string2 = string3;
        }
        return string2;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getResourceStreamType() {
        return this.resourceStreamType;
    }

    public final int getSe() {
        return this.se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final String getSubjectFileName() {
        String string2;
        Object object;
        String string3 = this.subjectName;
        if (string3 == null || (string3 = ((Regex)(object = new Regex("[\\\\!/:#*?\"<>|&,]"))).replace((CharSequence)string3, string2 = "")) == null) {
            string3 = this.resourceId;
        }
        object = string3;
        return StringsKt.Q(string3, " ", "_", false, 4, null);
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectName() {
        return this.subjectName;
    }

    public final String getSubtitleInfo() {
        int n8;
        String string2;
        String string3 = this.url;
        String string4 = ".";
        int n9 = 0;
        String string5 = null;
        if (string3 != null && (string3 = StringsKt.h1(string3, string2 = "?", null, n8 = 2, null)) != null) {
            string5 = StringsKt.f1(string3, string4, null, n8, null);
        }
        string3 = String.valueOf(string5);
        n9 = this.ep;
        string2 = "_";
        if (n9 > 0) {
            string5 = this.getSubjectFileName();
            n8 = this.se;
            int n10 = this.ep;
            String string6 = this.lanName;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append("_S");
            stringBuilder.append(n8);
            string5 = "_E";
            stringBuilder.append(string5);
            stringBuilder.append(n10);
            stringBuilder.append(string2);
            stringBuilder.append(string6);
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
        } else {
            string5 = this.getSubjectFileName();
            String string7 = this.lanName;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append(string2);
            stringBuilder.append(string7);
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
        }
        return string3;
    }

    public final String getSubtitleName() {
        return this.subtitleName;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUgcVideoCollectionId() {
        return this.ugcVideoCollectionId;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getZipPath() {
        return this.zipPath;
    }

    public final boolean isAutoDownload() {
        return this.isAutoDownload;
    }

    public final boolean isDownloaded() {
        int n8 = this.status;
        int n9 = 5;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isInner() {
        int n8 = this.type;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public final boolean isOpenSbNewApi() {
        int n8 = this.type;
        int n9 = 5;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isSearch() {
        int n8 = this.type;
        int n9 = 2;
        n8 = n8 != n9 && n8 != (n9 = 4) && n8 != (n9 = 5) ? 0 : 1;
        return n8 != 0;
    }

    public final boolean isSetImmediately() {
        return this.isSetImmediately;
    }

    public final void setAutoDownload(boolean bl) {
        this.isAutoDownload = bl;
    }

    public final void setDelay(Long l8) {
        this.delay = l8;
    }

    public final void setDownloads(Integer n8) {
        this.downloads = n8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setFailCount(int n8) {
        this.failCount = n8;
    }

    public final void setFileCharsetName(String string2) {
        this.fileCharsetName = string2;
    }

    public final void setId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.id = string2;
    }

    public final void setLan(String string2) {
        this.lan = string2;
    }

    public final void setLanName(String string2) {
        this.lanName = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPath(String string2) {
        this.path = string2;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setResolution(int n8) {
        this.resolution = n8;
    }

    public final void setResourceStreamType(int n8) {
        this.resourceStreamType = n8;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setSetImmediately(boolean bl) {
        this.isSetImmediately = bl;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectName(String string2) {
        this.subjectName = string2;
    }

    public final void setSubtitleName(String string2) {
        this.subtitleName = string2;
    }

    public final void setTaskId(String string2) {
        this.taskId = string2;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public final void setUgcVideoCollectionId(String string2) {
        this.ugcVideoCollectionId = string2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setZipPath(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.zipPath = string2;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        long l8;
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        n8 = this.resourceStreamType;
        parcel.writeInt(n8);
        object = this.resourceId;
        parcel.writeString((String)object);
        object = this.lan;
        parcel.writeString((String)object);
        object = this.lanName;
        parcel.writeString((String)object);
        object = this.url;
        parcel.writeString((String)object);
        object = this.size;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.delay;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.downloads;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        n8 = this.type;
        parcel.writeInt(n8);
        object = this.postId;
        parcel.writeString((String)object);
        object = this.subtitleName;
        parcel.writeString((String)object);
        object = this.subjectId;
        parcel.writeString((String)object);
        n8 = this.ep;
        parcel.writeInt(n8);
        n8 = this.se;
        parcel.writeInt(n8);
        n8 = this.resolution;
        parcel.writeInt(n8);
        object = this.subjectName;
        parcel.writeString((String)object);
        n8 = this.status;
        parcel.writeInt(n8);
        object = this.fileCharsetName;
        parcel.writeString((String)object);
        object = this.path;
        parcel.writeString((String)object);
        object = this.zipPath;
        parcel.writeString((String)object);
        object = this.taskId;
        parcel.writeString((String)object);
        n8 = this.failCount;
        parcel.writeInt(n8);
        object = this.ugcVideoId;
        parcel.writeString((String)object);
        object = this.ugcVideoCollectionId;
        parcel.writeString((String)object);
        object = this.ops;
        parcel.writeString((String)object);
    }
}

