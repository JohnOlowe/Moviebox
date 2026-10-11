package com.transsion.baselib.db.download;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\bT\b\b\u0018\u0000 j2\u00020\u0001:\u0001kBµ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b(\u0010\u001cJ\u0010\u0010)\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001eJ\u0010\u0010,\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b,\u0010\u001cJ\u0010\u0010-\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0010\u0010.\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b.\u0010\u001cJÂ\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u00105R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u00102\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u00105R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u00102\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u00105R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u00102\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u00105R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b<\u0010\u001e\"\u0004\b=\u00105R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u00105R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u00102\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u00105R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010B\u001a\u0004\bC\u0010&\"\u0004\bD\u0010ER$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010B\u001a\u0004\bF\u0010&\"\u0004\bG\u0010ER\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010H\u001a\u0004\bI\u0010\u001c\"\u0004\bJ\u0010KR\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010H\u001a\u0004\bL\u0010\u001c\"\u0004\bM\u0010KR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u00102\u001a\u0004\bN\u0010\u001e\"\u0004\bO\u00105R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u00102\u001a\u0004\bP\u0010\u001e\"\u0004\bQ\u00105R\"\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010H\u001a\u0004\bR\u0010\u001c\"\u0004\bS\u0010KR\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bT\u0010\u001c\"\u0004\bU\u0010KR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010H\u001a\u0004\bV\u0010\u001c\"\u0004\bW\u0010KR\"\u0010X\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bX\u0010H\u001a\u0004\bY\u0010\u001c\"\u0004\bZ\u0010KR\"\u0010[\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b[\u0010]\"\u0004\b^\u0010_R\"\u0010`\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b`\u00102\u001a\u0004\ba\u0010\u001e\"\u0004\bb\u00105R\u0011\u0010c\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bc\u0010]R\u0011\u0010e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bd\u0010\u001eR\u0011\u0010g\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bf\u0010\u001eR\u0011\u0010h\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bh\u0010]R\u0011\u0010i\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bi\u0010]¨\u0006l"}, d2 = {"Lcom/transsion/baselib/db/download/SubtitleBean;", "", "", "resourceId", "postId", "url", "path", "lan", "lanName", "subtitleName", "", "size", "delayDuration", "", "status", "type", "fileCharsetName", "subjectId", "ep", "se", "resolution", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;IILjava/lang/String;Ljava/lang/String;III)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Long;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;IILjava/lang/String;Ljava/lang/String;III)Lcom/transsion/baselib/db/download/SubtitleBean;", "toString", "Ljava/lang/String;", "getResourceId", "setResourceId", "(Ljava/lang/String;)V", "getPostId", "setPostId", "getUrl", "setUrl", "getPath", "setPath", "getLan", "setLan", "getLanName", "setLanName", "getSubtitleName", "setSubtitleName", "Ljava/lang/Long;", "getSize", "setSize", "(Ljava/lang/Long;)V", "getDelayDuration", "setDelayDuration", "I", "getStatus", "setStatus", "(I)V", "getType", "setType", "getFileCharsetName", "setFileCharsetName", "getSubjectId", "setSubjectId", "getEp", "setEp", "getSe", "setSe", "getResolution", "setResolution", "errorCount", "getErrorCount", "setErrorCount", "isSelect", "Z", "()Z", "setSelect", "(Z)V", "pageName", "getPageName", "setPageName", "isDownloaded", "getName", "name", "getDiffId", "diffId", "isInner", "isOpensub", "Companion", "a", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubtitleBean {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int STATUS_COMPLETED = 2;
    public static final int STATUS_ERROR = 1;
    public static final int STATUS_LOADING = 3;
    public static final int STATUS_NONE = 0;
    public static final int TYPE_INNER = 1;
    public static final int TYPE_LOCAL = 3;
    public static final int TYPE_OPEN_SUBTITLES = 4;
    public static final int TYPE_OPEN_SUBTITLES_NEW = 5;
    public static final int TYPE_SEARCH_DOWNLOAD = 2;
    private Long delayDuration;

    /* renamed from: ep  reason: collision with root package name */
    private int f52321ep;
    private int errorCount;
    private String fileCharsetName;
    private boolean isSelect;
    private String lan;
    private String lanName;
    private String pageName;
    private String path;
    private String postId;
    private int resolution;
    private String resourceId;

    /* renamed from: se  reason: collision with root package name */
    private int f52322se;
    private Long size;
    private int status;
    private String subjectId;
    private String subtitleName;
    private int type;
    private String url;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public SubtitleBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l11, Long l12, int i11, int i12, String str8, String str9, int i13, int i14, int i15) {
        Intrinsics.h(str, "resourceId");
        Intrinsics.h(str6, "lanName");
        this.resourceId = str;
        this.postId = str2;
        this.url = str3;
        this.path = str4;
        this.lan = str5;
        this.lanName = str6;
        this.subtitleName = str7;
        this.size = l11;
        this.delayDuration = l12;
        this.status = i11;
        this.type = i12;
        this.fileCharsetName = str8;
        this.subjectId = str9;
        this.f52321ep = i13;
        this.f52322se = i14;
        this.resolution = i15;
        this.pageName = "";
    }

    public static /* synthetic */ SubtitleBean copy$default(SubtitleBean subtitleBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l11, Long l12, int i11, int i12, String str8, String str9, int i13, int i14, int i15, int i16, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Long l13;
        Long l14;
        int i17;
        int i18;
        String str17;
        String str18;
        int i19;
        int i20;
        int i21;
        SubtitleBean subtitleBean2 = subtitleBean;
        int i22 = i16;
        if ((i22 & 1) != 0) {
            str10 = subtitleBean2.resourceId;
        } else {
            str10 = str;
        }
        if ((i22 & 2) != 0) {
            str11 = subtitleBean2.postId;
        } else {
            str11 = str2;
        }
        if ((i22 & 4) != 0) {
            str12 = subtitleBean2.url;
        } else {
            str12 = str3;
        }
        if ((i22 & 8) != 0) {
            str13 = subtitleBean2.path;
        } else {
            str13 = str4;
        }
        if ((i22 & 16) != 0) {
            str14 = subtitleBean2.lan;
        } else {
            str14 = str5;
        }
        if ((i22 & 32) != 0) {
            str15 = subtitleBean2.lanName;
        } else {
            str15 = str6;
        }
        if ((i22 & 64) != 0) {
            str16 = subtitleBean2.subtitleName;
        } else {
            str16 = str7;
        }
        if ((i22 & 128) != 0) {
            l13 = subtitleBean2.size;
        } else {
            l13 = l11;
        }
        if ((i22 & 256) != 0) {
            l14 = subtitleBean2.delayDuration;
        } else {
            l14 = l12;
        }
        if ((i22 & 512) != 0) {
            i17 = subtitleBean2.status;
        } else {
            i17 = i11;
        }
        if ((i22 & 1024) != 0) {
            i18 = subtitleBean2.type;
        } else {
            i18 = i12;
        }
        if ((i22 & 2048) != 0) {
            str17 = subtitleBean2.fileCharsetName;
        } else {
            str17 = str8;
        }
        if ((i22 & 4096) != 0) {
            str18 = subtitleBean2.subjectId;
        } else {
            str18 = str9;
        }
        if ((i22 & 8192) != 0) {
            i19 = subtitleBean2.f52321ep;
        } else {
            i19 = i13;
        }
        int i23 = i19;
        if ((i22 & 16384) != 0) {
            i20 = subtitleBean2.f52322se;
        } else {
            i20 = i14;
        }
        if ((i22 & 32768) != 0) {
            i21 = subtitleBean2.resolution;
        } else {
            i21 = i15;
        }
        return subtitleBean.copy(str10, str11, str12, str13, str14, str15, str16, l13, l14, i17, i18, str17, str18, i23, i20, i21);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component10() {
        return this.status;
    }

    public final int component11() {
        return this.type;
    }

    public final String component12() {
        return this.fileCharsetName;
    }

    public final String component13() {
        return this.subjectId;
    }

    public final int component14() {
        return this.f52321ep;
    }

    public final int component15() {
        return this.f52322se;
    }

    public final int component16() {
        return this.resolution;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.path;
    }

    public final String component5() {
        return this.lan;
    }

    public final String component6() {
        return this.lanName;
    }

    public final String component7() {
        return this.subtitleName;
    }

    public final Long component8() {
        return this.size;
    }

    public final Long component9() {
        return this.delayDuration;
    }

    public final SubtitleBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l11, Long l12, int i11, int i12, String str8, String str9, int i13, int i14, int i15) {
        String str10 = str;
        Intrinsics.h(str10, "resourceId");
        Intrinsics.h(str6, "lanName");
        return new SubtitleBean(str10, str2, str3, str4, str5, str6, str7, l11, l12, i11, i12, str8, str9, i13, i14, i15);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.c(SubtitleBean.class, cls)) {
            return false;
        }
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.baselib.db.download.SubtitleBean");
        if (!Intrinsics.c(this.resourceId, ((SubtitleBean) obj).resourceId)) {
            return false;
        }
        return true;
    }

    public final Long getDelayDuration() {
        return this.delayDuration;
    }

    public final String getDiffId() {
        return this.resourceId;
    }

    public final int getEp() {
        return this.f52321ep;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final String getFileCharsetName() {
        return this.fileCharsetName;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getName() {
        if (this.type == 1) {
            return this.lanName;
        }
        String str = this.subtitleName;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getPageName() {
        return this.pageName;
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

    public final int getSe() {
        return this.f52322se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubtitleName() {
        return this.subtitleName;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.resourceId.hashCode();
    }

    public final boolean isDownloaded() {
        if (this.status == 2) {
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

    public final boolean isOpensub() {
        int i11 = this.type;
        if (i11 == 4 || i11 == 5) {
            return true;
        }
        return false;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setDelayDuration(Long l11) {
        this.delayDuration = l11;
    }

    public final void setEp(int i11) {
        this.f52321ep = i11;
    }

    public final void setErrorCount(int i11) {
        this.errorCount = i11;
    }

    public final void setFileCharsetName(String str) {
        this.fileCharsetName = str;
    }

    public final void setLan(String str) {
        this.lan = str;
    }

    public final void setLanName(String str) {
        Intrinsics.h(str, "<set-?>");
        this.lanName = str;
    }

    public final void setPageName(String str) {
        Intrinsics.h(str, "<set-?>");
        this.pageName = str;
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

    public final void setResourceId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.resourceId = str;
    }

    public final void setSe(int i11) {
        this.f52322se = i11;
    }

    public final void setSelect(boolean z10) {
        this.isSelect = z10;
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

    public final void setSubtitleName(String str) {
        this.subtitleName = str;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.resourceId;
        String str2 = this.postId;
        String str3 = this.url;
        String str4 = this.path;
        String str5 = this.lan;
        String str6 = this.lanName;
        String str7 = this.subtitleName;
        Long l11 = this.size;
        Long l12 = this.delayDuration;
        int i11 = this.status;
        int i12 = this.type;
        String str8 = this.fileCharsetName;
        String str9 = this.subjectId;
        int i13 = this.f52321ep;
        int i14 = this.f52322se;
        int i15 = this.resolution;
        return "SubtitleBean(resourceId=" + str + ", postId=" + str2 + ", url=" + str3 + ", path=" + str4 + ", lan=" + str5 + ", lanName=" + str6 + ", subtitleName=" + str7 + ", size=" + l11 + ", delayDuration=" + l12 + ", status=" + i11 + ", type=" + i12 + ", fileCharsetName=" + str8 + ", subjectId=" + str9 + ", ep=" + i13 + ", se=" + i14 + ", resolution=" + i15 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SubtitleBean(java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Long r28, java.lang.Long r29, int r30, int r31, java.lang.String r32, java.lang.String r33, int r34, int r35, int r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r20 = this;
            r0 = r37
            r1 = r0 & 2
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r5 = r2
            goto L_0x000c
        L_0x000a:
            r5 = r22
        L_0x000c:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0012
            r6 = r2
            goto L_0x0014
        L_0x0012:
            r6 = r23
        L_0x0014:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x001a
            r7 = r2
            goto L_0x001c
        L_0x001a:
            r7 = r24
        L_0x001c:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0022
            r8 = r2
            goto L_0x0024
        L_0x0022:
            r8 = r25
        L_0x0024:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x002a
            r10 = r2
            goto L_0x002c
        L_0x002a:
            r10 = r27
        L_0x002c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r3 = 0
            if (r1 == 0) goto L_0x0038
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r11 = r1
            goto L_0x003a
        L_0x0038:
            r11 = r28
        L_0x003a:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0044
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r12 = r1
            goto L_0x0046
        L_0x0044:
            r12 = r29
        L_0x0046:
            r1 = r0 & 512(0x200, float:7.17E-43)
            r3 = 0
            if (r1 == 0) goto L_0x004d
            r13 = r3
            goto L_0x004f
        L_0x004d:
            r13 = r30
        L_0x004f:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0056
            r1 = 1
            r14 = r1
            goto L_0x0058
        L_0x0056:
            r14 = r31
        L_0x0058:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0064
            java.nio.charset.Charset r1 = kotlin.text.Charsets.f74831b
            java.lang.String r1 = r1.name()
            r15 = r1
            goto L_0x0066
        L_0x0064:
            r15 = r32
        L_0x0066:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x006d
            r16 = r2
            goto L_0x006f
        L_0x006d:
            r16 = r33
        L_0x006f:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0076
            r17 = r3
            goto L_0x0078
        L_0x0076:
            r17 = r34
        L_0x0078:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x007f
            r18 = r3
            goto L_0x0081
        L_0x007f:
            r18 = r35
        L_0x0081:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x008a
            r19 = r3
            goto L_0x008c
        L_0x008a:
            r19 = r36
        L_0x008c:
            r3 = r20
            r4 = r21
            r9 = r26
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.download.SubtitleBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, int, int, java.lang.String, java.lang.String, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
