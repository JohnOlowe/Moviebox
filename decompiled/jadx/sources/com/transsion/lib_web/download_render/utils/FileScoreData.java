package com.transsion.lib_web.download_render.utils;

import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b.\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003Jc\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0007HÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\f\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001b¨\u00067"}, d2 = {"Lcom/transsion/lib_web/download_render/utils/FileScoreData;", "", "stageFinished", "", "renderTime", "", "score", "", "fileDataNull", "fileOperateStatusAbort", "fileUnExist", "exception", "versionUnSame", "htmlFromRemote", "<init>", "(ZJIIIIIII)V", "getStageFinished", "()Z", "setStageFinished", "(Z)V", "getRenderTime", "()J", "setRenderTime", "(J)V", "getScore", "()I", "setScore", "(I)V", "getFileDataNull", "setFileDataNull", "getFileOperateStatusAbort", "setFileOperateStatusAbort", "getFileUnExist", "setFileUnExist", "getException", "setException", "getVersionUnSame", "setVersionUnSame", "getHtmlFromRemote", "setHtmlFromRemote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FileScoreData {
    private int exception;
    private int fileDataNull;
    private int fileOperateStatusAbort;
    private int fileUnExist;
    private int htmlFromRemote;
    private long renderTime;
    private int score;
    private boolean stageFinished;
    private int versionUnSame;

    public FileScoreData() {
        this(false, 0, 0, 0, 0, 0, 0, 0, 0, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ FileScoreData copy$default(FileScoreData fileScoreData, boolean z10, long j11, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Object obj) {
        boolean z11;
        long j12;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        FileScoreData fileScoreData2 = fileScoreData;
        int i26 = i18;
        if ((i26 & 1) != 0) {
            z11 = fileScoreData2.stageFinished;
        } else {
            z11 = z10;
        }
        if ((i26 & 2) != 0) {
            j12 = fileScoreData2.renderTime;
        } else {
            j12 = j11;
        }
        if ((i26 & 4) != 0) {
            i19 = fileScoreData2.score;
        } else {
            i19 = i11;
        }
        if ((i26 & 8) != 0) {
            i20 = fileScoreData2.fileDataNull;
        } else {
            i20 = i12;
        }
        if ((i26 & 16) != 0) {
            i21 = fileScoreData2.fileOperateStatusAbort;
        } else {
            i21 = i13;
        }
        if ((i26 & 32) != 0) {
            i22 = fileScoreData2.fileUnExist;
        } else {
            i22 = i14;
        }
        if ((i26 & 64) != 0) {
            i23 = fileScoreData2.exception;
        } else {
            i23 = i15;
        }
        if ((i26 & 128) != 0) {
            i24 = fileScoreData2.versionUnSame;
        } else {
            i24 = i16;
        }
        if ((i26 & 256) != 0) {
            i25 = fileScoreData2.htmlFromRemote;
        } else {
            i25 = i17;
        }
        return fileScoreData.copy(z11, j12, i19, i20, i21, i22, i23, i24, i25);
    }

    public final boolean component1() {
        return this.stageFinished;
    }

    public final long component2() {
        return this.renderTime;
    }

    public final int component3() {
        return this.score;
    }

    public final int component4() {
        return this.fileDataNull;
    }

    public final int component5() {
        return this.fileOperateStatusAbort;
    }

    public final int component6() {
        return this.fileUnExist;
    }

    public final int component7() {
        return this.exception;
    }

    public final int component8() {
        return this.versionUnSame;
    }

    public final int component9() {
        return this.htmlFromRemote;
    }

    public final FileScoreData copy(boolean z10, long j11, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return new FileScoreData(z10, j11, i11, i12, i13, i14, i15, i16, i17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileScoreData)) {
            return false;
        }
        FileScoreData fileScoreData = (FileScoreData) obj;
        if (this.stageFinished == fileScoreData.stageFinished && this.renderTime == fileScoreData.renderTime && this.score == fileScoreData.score && this.fileDataNull == fileScoreData.fileDataNull && this.fileOperateStatusAbort == fileScoreData.fileOperateStatusAbort && this.fileUnExist == fileScoreData.fileUnExist && this.exception == fileScoreData.exception && this.versionUnSame == fileScoreData.versionUnSame && this.htmlFromRemote == fileScoreData.htmlFromRemote) {
            return true;
        }
        return false;
    }

    public final int getException() {
        return this.exception;
    }

    public final int getFileDataNull() {
        return this.fileDataNull;
    }

    public final int getFileOperateStatusAbort() {
        return this.fileOperateStatusAbort;
    }

    public final int getFileUnExist() {
        return this.fileUnExist;
    }

    public final int getHtmlFromRemote() {
        return this.htmlFromRemote;
    }

    public final long getRenderTime() {
        return this.renderTime;
    }

    public final int getScore() {
        return this.score;
    }

    public final boolean getStageFinished() {
        return this.stageFinished;
    }

    public final int getVersionUnSame() {
        return this.versionUnSame;
    }

    public int hashCode() {
        return (((((((((((((((e.a(this.stageFinished) * 31) + s.a(this.renderTime)) * 31) + this.score) * 31) + this.fileDataNull) * 31) + this.fileOperateStatusAbort) * 31) + this.fileUnExist) * 31) + this.exception) * 31) + this.versionUnSame) * 31) + this.htmlFromRemote;
    }

    public final void setException(int i11) {
        this.exception = i11;
    }

    public final void setFileDataNull(int i11) {
        this.fileDataNull = i11;
    }

    public final void setFileOperateStatusAbort(int i11) {
        this.fileOperateStatusAbort = i11;
    }

    public final void setFileUnExist(int i11) {
        this.fileUnExist = i11;
    }

    public final void setHtmlFromRemote(int i11) {
        this.htmlFromRemote = i11;
    }

    public final void setRenderTime(long j11) {
        this.renderTime = j11;
    }

    public final void setScore(int i11) {
        this.score = i11;
    }

    public final void setStageFinished(boolean z10) {
        this.stageFinished = z10;
    }

    public final void setVersionUnSame(int i11) {
        this.versionUnSame = i11;
    }

    public String toString() {
        boolean z10 = this.stageFinished;
        long j11 = this.renderTime;
        int i11 = this.score;
        int i12 = this.fileDataNull;
        int i13 = this.fileOperateStatusAbort;
        int i14 = this.fileUnExist;
        int i15 = this.exception;
        int i16 = this.versionUnSame;
        int i17 = this.htmlFromRemote;
        return "FileScoreData(stageFinished=" + z10 + ", renderTime=" + j11 + ", score=" + i11 + ", fileDataNull=" + i12 + ", fileOperateStatusAbort=" + i13 + ", fileUnExist=" + i14 + ", exception=" + i15 + ", versionUnSame=" + i16 + ", htmlFromRemote=" + i17 + ")";
    }

    public FileScoreData(boolean z10, long j11, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.stageFinished = z10;
        this.renderTime = j11;
        this.score = i11;
        this.fileDataNull = i12;
        this.fileOperateStatusAbort = i13;
        this.fileUnExist = i14;
        this.exception = i15;
        this.versionUnSame = i16;
        this.htmlFromRemote = i17;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FileScoreData(boolean r12, long r13, int r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = 0
            goto L_0x0012
        L_0x0011:
            r3 = r13
        L_0x0012:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0018
            r5 = r2
            goto L_0x0019
        L_0x0018:
            r5 = r15
        L_0x0019:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x001f
            r6 = r2
            goto L_0x0021
        L_0x001f:
            r6 = r16
        L_0x0021:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0027
            r7 = r2
            goto L_0x0029
        L_0x0027:
            r7 = r17
        L_0x0029:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x002f
            r8 = r2
            goto L_0x0031
        L_0x002f:
            r8 = r18
        L_0x0031:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0037
            r9 = r2
            goto L_0x0039
        L_0x0037:
            r9 = r19
        L_0x0039:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x003f
            r10 = r2
            goto L_0x0041
        L_0x003f:
            r10 = r20
        L_0x0041:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            r2 = r21
        L_0x0048:
            r12 = r11
            r13 = r1
            r14 = r3
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r2
            r12.<init>(r13, r14, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.utils.FileScoreData.<init>(boolean, long, int, int, int, int, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
