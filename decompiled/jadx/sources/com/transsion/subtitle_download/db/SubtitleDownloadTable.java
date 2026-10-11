package com.transsion.subtitle_download.db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.cloud.tmc.kernel.utils.UrlUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\bS\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B§\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010!J\u0006\u0010s\u001a\u00020\u0004J\b\u0010t\u001a\u00020\u0006H\u0016J\u0018\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020\u0006H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010#\"\u0004\b,\u0010%R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010#\"\u0004\b0\u0010%R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u0010\r\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\u000f\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010#\"\u0004\b@\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010#\"\u0004\bB\u0010%R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010#\"\u0004\bD\u0010%R\u001a\u0010\u0013\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010'\"\u0004\bF\u0010)R\u001a\u0010\u0014\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010'\"\u0004\bH\u0010)R\u001a\u0010\u0015\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010'\"\u0004\bJ\u0010)R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010#\"\u0004\bL\u0010%R\u001a\u0010\u0017\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010'\"\u0004\bN\u0010)R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010#\"\u0004\bP\u0010%R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010#\"\u0004\bR\u0010%R\u001a\u0010\u001a\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010#\"\u0004\bT\u0010%R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010#\"\u0004\bV\u0010%R\u001a\u0010\u001c\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010'\"\u0004\bX\u0010)R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010#\"\u0004\bZ\u0010%R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010%R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010#\"\u0004\b^\u0010%R$\u0010_\u001a\u00020`8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\ba\u0010b\u001a\u0004\b_\u0010c\"\u0004\bd\u0010eR$\u0010f\u001a\u00020`8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bg\u0010b\u001a\u0004\bf\u0010c\"\u0004\bh\u0010eR\u0011\u0010i\u001a\u00020`8F¢\u0006\u0006\u001a\u0004\bi\u0010cR\u0011\u0010j\u001a\u00020`8F¢\u0006\u0006\u001a\u0004\bj\u0010cR\u0011\u0010k\u001a\u00020`8F¢\u0006\u0006\u001a\u0004\bk\u0010cR\u0011\u0010l\u001a\u00020`8F¢\u0006\u0006\u001a\u0004\bl\u0010cR\u0011\u0010m\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bn\u0010#R\u0011\u0010o\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bp\u0010#R\u0013\u0010q\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\br\u0010#¨\u0006z"}, d2 = {"Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "id", "", "resourceStreamType", "", "resourceId", "lan", "lanName", "url", "size", "", "delay", "downloads", "type", "postId", "subtitleName", "subjectId", "ep", "se", "resolution", "subjectName", "status", "fileCharsetName", "path", "zipPath", "taskId", "failCount", "ugcVideoId", "ugcVideoCollectionId", "ops", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getResourceStreamType", "()I", "setResourceStreamType", "(I)V", "getResourceId", "getLan", "setLan", "getLanName", "setLanName", "getUrl", "setUrl", "getSize", "()Ljava/lang/Long;", "setSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getDelay", "setDelay", "getDownloads", "()Ljava/lang/Integer;", "setDownloads", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "setType", "getPostId", "setPostId", "getSubtitleName", "setSubtitleName", "getSubjectId", "setSubjectId", "getEp", "setEp", "getSe", "setSe", "getResolution", "setResolution", "getSubjectName", "setSubjectName", "getStatus", "setStatus", "getFileCharsetName", "setFileCharsetName", "getPath", "setPath", "getZipPath", "setZipPath", "getTaskId", "setTaskId", "getFailCount", "setFailCount", "getUgcVideoId", "setUgcVideoId", "getUgcVideoCollectionId", "setUgcVideoCollectionId", "getOps", "setOps", "isSetImmediately", "", "isSetImmediately$annotations", "()V", "()Z", "setSetImmediately", "(Z)V", "isAutoDownload", "isAutoDownload$annotations", "setAutoDownload", "isInner", "isDownloaded", "isSearch", "isOpenSbNewApi", "subjectFileName", "getSubjectFileName", "name", "getName", "lanAbbr", "getLanAbbr", "getSubtitleInfo", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "SubtitleDownload_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public class SubtitleDownloadTable implements Parcelable, Serializable {
    public static final Parcelable.Creator<SubtitleDownloadTable> CREATOR = new a();
    private Long delay;
    private Integer downloads;

    /* renamed from: ep  reason: collision with root package name */
    private int f67146ep;
    private int failCount;
    private String fileCharsetName;

    /* renamed from: id  reason: collision with root package name */
    private String f67147id;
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

    /* renamed from: se  reason: collision with root package name */
    private int f67148se;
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

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SubtitleDownloadTable createFromParcel(Parcel parcel) {
            Long l11;
            Long l12;
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                l12 = null;
            } else {
                l12 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new SubtitleDownloadTable(readString, readInt, readString2, readString3, readString4, readString5, l11, l12, num, parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final SubtitleDownloadTable[] newArray(int i11) {
            return new SubtitleDownloadTable[i11];
        }
    }

    public SubtitleDownloadTable(String str, int i11, String str2, String str3, String str4, String str5, Long l11, Long l12, Integer num, int i12, String str6, String str7, String str8, int i13, int i14, int i15, String str9, int i16, String str10, String str11, String str12, String str13, int i17, String str14, String str15, String str16) {
        String str17 = str12;
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "resourceId");
        Intrinsics.h(str17, "zipPath");
        this.f67147id = str;
        this.resourceStreamType = i11;
        this.resourceId = str2;
        this.lan = str3;
        this.lanName = str4;
        this.url = str5;
        this.size = l11;
        this.delay = l12;
        this.downloads = num;
        this.type = i12;
        this.postId = str6;
        this.subtitleName = str7;
        this.subjectId = str8;
        this.f67146ep = i13;
        this.f67148se = i14;
        this.resolution = i15;
        this.subjectName = str9;
        this.status = i16;
        this.fileCharsetName = str10;
        this.path = str11;
        this.zipPath = str17;
        this.taskId = str13;
        this.failCount = i17;
        this.ugcVideoId = str14;
        this.ugcVideoCollectionId = str15;
        this.ops = str16;
        this.isAutoDownload = true;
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
        return this.f67146ep;
    }

    public final int getFailCount() {
        return this.failCount;
    }

    public final String getFileCharsetName() {
        return this.fileCharsetName;
    }

    public final String getId() {
        return this.f67147id;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanAbbr() {
        if (Intrinsics.c(this.lan, "in_id")) {
            return "in";
        }
        return this.lan;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getName() {
        String str;
        if (this.type == 1) {
            str = this.lanName;
            if (str == null) {
                return "";
            }
        } else {
            str = this.subtitleName;
            if (str == null) {
                return "";
            }
        }
        return str;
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
        return this.f67148se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubjectFileName() {
        String str;
        String str2 = this.subjectName;
        if (str2 == null || (str = new Regex("[\\\\!/:#*?\"<>|&,]").replace((CharSequence) str2, "")) == null) {
            str = this.resourceId;
        }
        return StringsKt.Q(str, " ", "_", false, 4, (Object) null);
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectName() {
        return this.subjectName;
    }

    public final String getSubtitleInfo() {
        String h12;
        String str = this.url;
        String str2 = null;
        if (!(str == null || (h12 = StringsKt.h1(str, UrlUtils.QUESTION_MARK, (String) null, 2, (Object) null)) == null)) {
            str2 = StringsKt.f1(h12, ".", (String) null, 2, (Object) null);
        }
        String valueOf = String.valueOf(str2);
        if (this.f67146ep > 0) {
            String subjectFileName = getSubjectFileName();
            int i11 = this.f67148se;
            int i12 = this.f67146ep;
            String str3 = this.lanName;
            return subjectFileName + "_S" + i11 + "_E" + i12 + "_" + str3 + "." + valueOf;
        }
        String subjectFileName2 = getSubjectFileName();
        String str4 = this.lanName;
        return subjectFileName2 + "_" + str4 + "." + valueOf;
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
        if (this.status == 5) {
            return true;
        }
        return false;
    }

    public final boolean isInner() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public final boolean isOpenSbNewApi() {
        if (this.type == 5) {
            return true;
        }
        return false;
    }

    public final boolean isSearch() {
        int i11 = this.type;
        if (i11 == 2 || i11 == 4 || i11 == 5) {
            return true;
        }
        return false;
    }

    public final boolean isSetImmediately() {
        return this.isSetImmediately;
    }

    public final void setAutoDownload(boolean z10) {
        this.isAutoDownload = z10;
    }

    public final void setDelay(Long l11) {
        this.delay = l11;
    }

    public final void setDownloads(Integer num) {
        this.downloads = num;
    }

    public final void setEp(int i11) {
        this.f67146ep = i11;
    }

    public final void setFailCount(int i11) {
        this.failCount = i11;
    }

    public final void setFileCharsetName(String str) {
        this.fileCharsetName = str;
    }

    public final void setId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f67147id = str;
    }

    public final void setLan(String str) {
        this.lan = str;
    }

    public final void setLanName(String str) {
        this.lanName = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setResolution(int i11) {
        this.resolution = i11;
    }

    public final void setResourceStreamType(int i11) {
        this.resourceStreamType = i11;
    }

    public final void setSe(int i11) {
        this.f67148se = i11;
    }

    public final void setSetImmediately(boolean z10) {
        this.isSetImmediately = z10;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectName(String str) {
        this.subjectName = str;
    }

    public final void setSubtitleName(String str) {
        this.subtitleName = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public final void setUgcVideoCollectionId(String str) {
        this.ugcVideoCollectionId = str;
    }

    public final void setUgcVideoId(String str) {
        this.ugcVideoId = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setZipPath(String str) {
        Intrinsics.h(str, "<set-?>");
        this.zipPath = str;
    }

    public void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f67147id);
        parcel.writeInt(this.resourceStreamType);
        parcel.writeString(this.resourceId);
        parcel.writeString(this.lan);
        parcel.writeString(this.lanName);
        parcel.writeString(this.url);
        Long l11 = this.size;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Long l12 = this.delay;
        if (l12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l12.longValue());
        }
        Integer num = this.downloads;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeInt(this.type);
        parcel.writeString(this.postId);
        parcel.writeString(this.subtitleName);
        parcel.writeString(this.subjectId);
        parcel.writeInt(this.f67146ep);
        parcel.writeInt(this.f67148se);
        parcel.writeInt(this.resolution);
        parcel.writeString(this.subjectName);
        parcel.writeInt(this.status);
        parcel.writeString(this.fileCharsetName);
        parcel.writeString(this.path);
        parcel.writeString(this.zipPath);
        parcel.writeString(this.taskId);
        parcel.writeInt(this.failCount);
        parcel.writeString(this.ugcVideoId);
        parcel.writeString(this.ugcVideoCollectionId);
        parcel.writeString(this.ops);
    }

    public static /* synthetic */ void isAutoDownload$annotations() {
    }

    public static /* synthetic */ void isSetImmediately$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SubtitleDownloadTable(java.lang.String r31, int r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.Long r37, java.lang.Long r38, java.lang.Integer r39, int r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, int r44, int r45, int r46, java.lang.String r47, int r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.String r52, int r53, java.lang.String r54, java.lang.String r55, java.lang.String r56, int r57, kotlin.jvm.internal.DefaultConstructorMarker r58) {
        /*
            r30 = this;
            r0 = r57
            r1 = r0 & 2
            r2 = 1
            if (r1 == 0) goto L_0x0009
            r5 = r2
            goto L_0x000b
        L_0x0009:
            r5 = r32
        L_0x000b:
            r1 = r0 & 8
            r3 = 0
            if (r1 == 0) goto L_0x0012
            r7 = r3
            goto L_0x0014
        L_0x0012:
            r7 = r34
        L_0x0014:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001a
            r8 = r3
            goto L_0x001c
        L_0x001a:
            r8 = r35
        L_0x001c:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0022
            r9 = r3
            goto L_0x0024
        L_0x0022:
            r9 = r36
        L_0x0024:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x002a
            r10 = r3
            goto L_0x002c
        L_0x002a:
            r10 = r37
        L_0x002c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0032
            r11 = r3
            goto L_0x0034
        L_0x0032:
            r11 = r38
        L_0x0034:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x003a
            r12 = r3
            goto L_0x003c
        L_0x003a:
            r12 = r39
        L_0x003c:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0042
            r13 = r2
            goto L_0x0044
        L_0x0042:
            r13 = r40
        L_0x0044:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x004a
            r14 = r3
            goto L_0x004c
        L_0x004a:
            r14 = r41
        L_0x004c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0052
            r15 = r3
            goto L_0x0054
        L_0x0052:
            r15 = r42
        L_0x0054:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x005b
            r16 = r3
            goto L_0x005d
        L_0x005b:
            r16 = r43
        L_0x005d:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            r2 = 0
            if (r1 == 0) goto L_0x0065
            r17 = r2
            goto L_0x0067
        L_0x0065:
            r17 = r44
        L_0x0067:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x006e
            r18 = r2
            goto L_0x0070
        L_0x006e:
            r18 = r45
        L_0x0070:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0079
            r19 = r2
            goto L_0x007b
        L_0x0079:
            r19 = r46
        L_0x007b:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0083
            r20 = r3
            goto L_0x0085
        L_0x0083:
            r20 = r47
        L_0x0085:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008d
            r21 = r2
            goto L_0x008f
        L_0x008d:
            r21 = r48
        L_0x008f:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x009d
            java.nio.charset.Charset r1 = kotlin.text.Charsets.f74831b
            java.lang.String r1 = r1.name()
            r22 = r1
            goto L_0x009f
        L_0x009d:
            r22 = r49
        L_0x009f:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            java.lang.String r4 = ""
            if (r1 == 0) goto L_0x00a9
            r23 = r4
            goto L_0x00ab
        L_0x00a9:
            r23 = r50
        L_0x00ab:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00b3
            r24 = r4
            goto L_0x00b5
        L_0x00b3:
            r24 = r51
        L_0x00b5:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00bd
            r25 = r4
            goto L_0x00bf
        L_0x00bd:
            r25 = r52
        L_0x00bf:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00c7
            r26 = r2
            goto L_0x00c9
        L_0x00c7:
            r26 = r53
        L_0x00c9:
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00d1
            r27 = r3
            goto L_0x00d3
        L_0x00d1:
            r27 = r54
        L_0x00d3:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00db
            r28 = r3
            goto L_0x00dd
        L_0x00db:
            r28 = r55
        L_0x00dd:
            r1 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00e5
            r29 = r3
            goto L_0x00e7
        L_0x00e5:
            r29 = r56
        L_0x00e7:
            r3 = r30
            r4 = r31
            r6 = r33
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.db.SubtitleDownloadTable.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Integer, int, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
