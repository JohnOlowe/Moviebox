package com.transsion.lib_web.download_render.utils;

import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\rHÆ\u0003Jm\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0013\u00109\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\n\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001a\u0010\u000f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)¨\u0006>"}, d2 = {"Lcom/transsion/lib_web/download_render/utils/RenderStage;", "", "url", "", "source", "renderStartTime", "", "reported", "", "needReport", "renderWithDownload", "type", "stage1", "Lcom/transsion/lib_web/download_render/utils/FileScoreData;", "stage2", "stage3", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZZZLjava/lang/String;Lcom/transsion/lib_web/download_render/utils/FileScoreData;Lcom/transsion/lib_web/download_render/utils/FileScoreData;Lcom/transsion/lib_web/download_render/utils/FileScoreData;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getSource", "setSource", "getRenderStartTime", "()J", "setRenderStartTime", "(J)V", "getReported", "()Z", "setReported", "(Z)V", "getNeedReport", "setNeedReport", "getRenderWithDownload", "setRenderWithDownload", "getType", "setType", "getStage1", "()Lcom/transsion/lib_web/download_render/utils/FileScoreData;", "setStage1", "(Lcom/transsion/lib_web/download_render/utils/FileScoreData;)V", "getStage2", "setStage2", "getStage3", "setStage3", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RenderStage {
    private boolean needReport;
    private long renderStartTime;
    private boolean renderWithDownload;
    private boolean reported;
    private String source;
    private FileScoreData stage1;
    private FileScoreData stage2;
    private FileScoreData stage3;
    private String type;
    private String url;

    public RenderStage(String str, String str2, long j11, boolean z10, boolean z11, boolean z12, String str3, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, EventConstants.KEY_SOURCE);
        Intrinsics.h(str3, NativeComponentConstants.KEY_COMPONENT_TYPE);
        Intrinsics.h(fileScoreData, "stage1");
        Intrinsics.h(fileScoreData2, "stage2");
        Intrinsics.h(fileScoreData3, "stage3");
        this.url = str;
        this.source = str2;
        this.renderStartTime = j11;
        this.reported = z10;
        this.needReport = z11;
        this.renderWithDownload = z12;
        this.type = str3;
        this.stage1 = fileScoreData;
        this.stage2 = fileScoreData2;
        this.stage3 = fileScoreData3;
    }

    public static /* synthetic */ RenderStage copy$default(RenderStage renderStage, String str, String str2, long j11, boolean z10, boolean z11, boolean z12, String str3, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3, int i11, Object obj) {
        String str4;
        String str5;
        long j12;
        boolean z13;
        boolean z14;
        boolean z15;
        String str6;
        FileScoreData fileScoreData4;
        FileScoreData fileScoreData5;
        FileScoreData fileScoreData6;
        RenderStage renderStage2 = renderStage;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str4 = renderStage2.url;
        } else {
            str4 = str;
        }
        if ((i12 & 2) != 0) {
            str5 = renderStage2.source;
        } else {
            str5 = str2;
        }
        if ((i12 & 4) != 0) {
            j12 = renderStage2.renderStartTime;
        } else {
            j12 = j11;
        }
        if ((i12 & 8) != 0) {
            z13 = renderStage2.reported;
        } else {
            z13 = z10;
        }
        if ((i12 & 16) != 0) {
            z14 = renderStage2.needReport;
        } else {
            z14 = z11;
        }
        if ((i12 & 32) != 0) {
            z15 = renderStage2.renderWithDownload;
        } else {
            z15 = z12;
        }
        if ((i12 & 64) != 0) {
            str6 = renderStage2.type;
        } else {
            str6 = str3;
        }
        if ((i12 & 128) != 0) {
            fileScoreData4 = renderStage2.stage1;
        } else {
            fileScoreData4 = fileScoreData;
        }
        if ((i12 & 256) != 0) {
            fileScoreData5 = renderStage2.stage2;
        } else {
            fileScoreData5 = fileScoreData2;
        }
        if ((i12 & 512) != 0) {
            fileScoreData6 = renderStage2.stage3;
        } else {
            fileScoreData6 = fileScoreData3;
        }
        return renderStage.copy(str4, str5, j12, z13, z14, z15, str6, fileScoreData4, fileScoreData5, fileScoreData6);
    }

    public final String component1() {
        return this.url;
    }

    public final FileScoreData component10() {
        return this.stage3;
    }

    public final String component2() {
        return this.source;
    }

    public final long component3() {
        return this.renderStartTime;
    }

    public final boolean component4() {
        return this.reported;
    }

    public final boolean component5() {
        return this.needReport;
    }

    public final boolean component6() {
        return this.renderWithDownload;
    }

    public final String component7() {
        return this.type;
    }

    public final FileScoreData component8() {
        return this.stage1;
    }

    public final FileScoreData component9() {
        return this.stage2;
    }

    public final RenderStage copy(String str, String str2, long j11, boolean z10, boolean z11, boolean z12, String str3, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, EventConstants.KEY_SOURCE);
        String str4 = str3;
        Intrinsics.h(str4, NativeComponentConstants.KEY_COMPONENT_TYPE);
        FileScoreData fileScoreData4 = fileScoreData;
        Intrinsics.h(fileScoreData4, "stage1");
        FileScoreData fileScoreData5 = fileScoreData2;
        Intrinsics.h(fileScoreData5, "stage2");
        FileScoreData fileScoreData6 = fileScoreData3;
        Intrinsics.h(fileScoreData6, "stage3");
        return new RenderStage(str, str2, j11, z10, z11, z12, str4, fileScoreData4, fileScoreData5, fileScoreData6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderStage)) {
            return false;
        }
        RenderStage renderStage = (RenderStage) obj;
        if (Intrinsics.c(this.url, renderStage.url) && Intrinsics.c(this.source, renderStage.source) && this.renderStartTime == renderStage.renderStartTime && this.reported == renderStage.reported && this.needReport == renderStage.needReport && this.renderWithDownload == renderStage.renderWithDownload && Intrinsics.c(this.type, renderStage.type) && Intrinsics.c(this.stage1, renderStage.stage1) && Intrinsics.c(this.stage2, renderStage.stage2) && Intrinsics.c(this.stage3, renderStage.stage3)) {
            return true;
        }
        return false;
    }

    public final boolean getNeedReport() {
        return this.needReport;
    }

    public final long getRenderStartTime() {
        return this.renderStartTime;
    }

    public final boolean getRenderWithDownload() {
        return this.renderWithDownload;
    }

    public final boolean getReported() {
        return this.reported;
    }

    public final String getSource() {
        return this.source;
    }

    public final FileScoreData getStage1() {
        return this.stage1;
    }

    public final FileScoreData getStage2() {
        return this.stage2;
    }

    public final FileScoreData getStage3() {
        return this.stage3;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((((((((((this.url.hashCode() * 31) + this.source.hashCode()) * 31) + s.a(this.renderStartTime)) * 31) + e.a(this.reported)) * 31) + e.a(this.needReport)) * 31) + e.a(this.renderWithDownload)) * 31) + this.type.hashCode()) * 31) + this.stage1.hashCode()) * 31) + this.stage2.hashCode()) * 31) + this.stage3.hashCode();
    }

    public final void setNeedReport(boolean z10) {
        this.needReport = z10;
    }

    public final void setRenderStartTime(long j11) {
        this.renderStartTime = j11;
    }

    public final void setRenderWithDownload(boolean z10) {
        this.renderWithDownload = z10;
    }

    public final void setReported(boolean z10) {
        this.reported = z10;
    }

    public final void setSource(String str) {
        Intrinsics.h(str, "<set-?>");
        this.source = str;
    }

    public final void setStage1(FileScoreData fileScoreData) {
        Intrinsics.h(fileScoreData, "<set-?>");
        this.stage1 = fileScoreData;
    }

    public final void setStage2(FileScoreData fileScoreData) {
        Intrinsics.h(fileScoreData, "<set-?>");
        this.stage2 = fileScoreData;
    }

    public final void setStage3(FileScoreData fileScoreData) {
        Intrinsics.h(fileScoreData, "<set-?>");
        this.stage3 = fileScoreData;
    }

    public final void setType(String str) {
        Intrinsics.h(str, "<set-?>");
        this.type = str;
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        String str = this.url;
        String str2 = this.source;
        long j11 = this.renderStartTime;
        boolean z10 = this.reported;
        boolean z11 = this.needReport;
        boolean z12 = this.renderWithDownload;
        String str3 = this.type;
        FileScoreData fileScoreData = this.stage1;
        FileScoreData fileScoreData2 = this.stage2;
        FileScoreData fileScoreData3 = this.stage3;
        return "RenderStage(url=" + str + ", source=" + str2 + ", renderStartTime=" + j11 + ", reported=" + z10 + ", needReport=" + z11 + ", renderWithDownload=" + z12 + ", type=" + str3 + ", stage1=" + fileScoreData + ", stage2=" + fileScoreData2 + ", stage3=" + fileScoreData3 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RenderStage(java.lang.String r28, java.lang.String r29, long r30, boolean r32, boolean r33, boolean r34, java.lang.String r35, com.transsion.lib_web.download_render.utils.FileScoreData r36, com.transsion.lib_web.download_render.utils.FileScoreData r37, com.transsion.lib_web.download_render.utils.FileScoreData r38, int r39, kotlin.jvm.internal.DefaultConstructorMarker r40) {
        /*
            r27 = this;
            r0 = r39
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r8 = r2
            goto L_0x000b
        L_0x0009:
            r8 = r32
        L_0x000b:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0011
            r9 = r2
            goto L_0x0013
        L_0x0011:
            r9 = r33
        L_0x0013:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0019
            r10 = r2
            goto L_0x001b
        L_0x0019:
            r10 = r34
        L_0x001b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0023
            java.lang.String r1 = ""
            r11 = r1
            goto L_0x0025
        L_0x0023:
            r11 = r35
        L_0x0025:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0045
            com.transsion.lib_web.download_render.utils.FileScoreData r1 = new com.transsion.lib_web.download_render.utils.FileScoreData
            r23 = 511(0x1ff, float:7.16E-43)
            r24 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r12 = r1
            r12.<init>(r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L_0x0047
        L_0x0045:
            r12 = r36
        L_0x0047:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0067
            com.transsion.lib_web.download_render.utils.FileScoreData r1 = new com.transsion.lib_web.download_render.utils.FileScoreData
            r24 = 511(0x1ff, float:7.16E-43)
            r25 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r13 = r1
            r13.<init>(r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            goto L_0x0069
        L_0x0067:
            r13 = r37
        L_0x0069:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x0089
            com.transsion.lib_web.download_render.utils.FileScoreData r0 = new com.transsion.lib_web.download_render.utils.FileScoreData
            r25 = 511(0x1ff, float:7.16E-43)
            r26 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r14 = r0
            r14.<init>(r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L_0x008b
        L_0x0089:
            r14 = r38
        L_0x008b:
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.utils.RenderStage.<init>(java.lang.String, java.lang.String, long, boolean, boolean, boolean, java.lang.String, com.transsion.lib_web.download_render.utils.FileScoreData, com.transsion.lib_web.download_render.utils.FileScoreData, com.transsion.lib_web.download_render.utils.FileScoreData, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
