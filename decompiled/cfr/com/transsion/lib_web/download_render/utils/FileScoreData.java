/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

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
        this(false, 0L, 0, 0, 0, 0, 0, 0, 0, 511, null);
    }

    public FileScoreData(boolean bl, long l8, int n8, int n9, int n10, int n11, int n12, int n13, int n14) {
        this.stageFinished = bl;
        this.renderTime = l8;
        this.score = n8;
        this.fileDataNull = n9;
        this.fileOperateStatusAbort = n10;
        this.fileUnExist = n11;
        this.exception = n12;
        this.versionUnSame = n13;
        this.htmlFromRemote = n14;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ FileScoreData(boolean bl, long l8, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15, DefaultConstructorMarker defaultConstructorMarker) {
        void var14_16;
        int n16 = n15;
        int bl2 = n15 & 1;
        int n17 = 0;
        if (bl2 != 0) {
            boolean bl3 = false;
        } else {
            boolean bl4 = bl;
        }
        int n18 = n16 & 2;
        long l9 = n18 != 0 ? 0L : l8;
        int n19 = n16 & 4;
        n19 = n19 != 0 ? 0 : n8;
        int n20 = n16 & 8;
        n20 = n20 != 0 ? 0 : n9;
        int n21 = n16 & 0x10;
        n21 = n21 != 0 ? 0 : n10;
        int n22 = n16 & 0x20;
        n22 = n22 != 0 ? 0 : n11;
        int n23 = n16 & 0x40;
        n23 = n23 != 0 ? 0 : n12;
        int n24 = n16 & 0x80;
        n24 = n24 != 0 ? 0 : n13;
        if ((n16 &= 0x100) == 0) {
            n17 = n14;
        }
        n9 = n19;
        n10 = n20;
        n11 = n21;
        n12 = n22;
        n13 = n23;
        n14 = n24;
        n15 = n17;
        this((boolean)var14_16, l9, n19, n20, n21, n22, n23, n24, n17);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ FileScoreData copy$default(FileScoreData fileScoreData, boolean bl, long l8, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15, Object object) {
        int n16;
        int n17;
        int n18;
        int n19;
        int n20;
        int n21;
        int n22;
        long l9;
        void var11_11;
        FileScoreData fileScoreData2 = fileScoreData;
        int n23 = var11_11;
        int n24 = var11_11 & 1;
        n24 = n24 != 0 ? (int)(fileScoreData.stageFinished ? 1 : 0) : (int)(bl ? 1 : 0);
        int n25 = n23 & 2;
        long l10 = n25 != 0 ? fileScoreData2.renderTime : l9;
        int n26 = n23 & 4;
        n26 = n26 != 0 ? fileScoreData2.score : n22;
        int n27 = n23 & 8;
        n27 = n27 != 0 ? fileScoreData2.fileDataNull : n21;
        int n28 = n23 & 0x10;
        n28 = n28 != 0 ? fileScoreData2.fileOperateStatusAbort : n20;
        int n29 = n23 & 0x20;
        n29 = n29 != 0 ? fileScoreData2.fileUnExist : n19;
        int n30 = n23 & 0x40;
        n30 = n30 != 0 ? fileScoreData2.exception : n18;
        int n31 = n23 & 0x80;
        n31 = n31 != 0 ? fileScoreData2.versionUnSame : n17;
        n23 = (n23 &= 0x100) != 0 ? fileScoreData2.htmlFromRemote : n16;
        int n32 = n24;
        l9 = l10;
        n22 = n26;
        n21 = n27;
        n20 = n28;
        n19 = n29;
        n18 = n30;
        n17 = n31;
        n16 = n23;
        return fileScoreData.copy(n24 != 0, l10, n26, n27, n28, n29, n30, n31, n23);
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

    public final FileScoreData copy(boolean bl, long l8, int n8, int n9, int n10, int n11, int n12, int n13, int n14) {
        FileScoreData fileScoreData = new FileScoreData(bl, l8, n8, n9, n10, n11, n12, n13, n14);
        return fileScoreData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FileScoreData;
        if (n8 == 0) {
            return false;
        }
        object = (FileScoreData)object;
        n8 = this.stageFinished;
        int n9 = ((FileScoreData)object).stageFinished;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.renderTime;
        long l9 = ((FileScoreData)object).renderTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.score;
        n9 = ((FileScoreData)object).score;
        if (n8 != n9) {
            return false;
        }
        n8 = this.fileDataNull;
        n9 = ((FileScoreData)object).fileDataNull;
        if (n8 != n9) {
            return false;
        }
        n8 = this.fileOperateStatusAbort;
        n9 = ((FileScoreData)object).fileOperateStatusAbort;
        if (n8 != n9) {
            return false;
        }
        n8 = this.fileUnExist;
        n9 = ((FileScoreData)object).fileUnExist;
        if (n8 != n9) {
            return false;
        }
        n8 = this.exception;
        n9 = ((FileScoreData)object).exception;
        if (n8 != n9) {
            return false;
        }
        n8 = this.versionUnSame;
        n9 = ((FileScoreData)object).versionUnSame;
        if (n8 != n9) {
            return false;
        }
        n8 = this.htmlFromRemote;
        int n10 = ((FileScoreData)object).htmlFromRemote;
        if (n8 != n10) {
            return false;
        }
        return bl;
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
        int n8 = e.a(this.stageFinished) * 31;
        int n9 = s.a(this.renderTime);
        n8 = (n8 + n9) * 31;
        n9 = this.score;
        n8 = (n8 + n9) * 31;
        n9 = this.fileDataNull;
        n8 = (n8 + n9) * 31;
        n9 = this.fileOperateStatusAbort;
        n8 = (n8 + n9) * 31;
        n9 = this.fileUnExist;
        n8 = (n8 + n9) * 31;
        n9 = this.exception;
        n8 = (n8 + n9) * 31;
        n9 = this.versionUnSame;
        n8 = (n8 + n9) * 31;
        n9 = this.htmlFromRemote;
        return n8 + n9;
    }

    public final void setException(int n8) {
        this.exception = n8;
    }

    public final void setFileDataNull(int n8) {
        this.fileDataNull = n8;
    }

    public final void setFileOperateStatusAbort(int n8) {
        this.fileOperateStatusAbort = n8;
    }

    public final void setFileUnExist(int n8) {
        this.fileUnExist = n8;
    }

    public final void setHtmlFromRemote(int n8) {
        this.htmlFromRemote = n8;
    }

    public final void setRenderTime(long l8) {
        this.renderTime = l8;
    }

    public final void setScore(int n8) {
        this.score = n8;
    }

    public final void setStageFinished(boolean bl) {
        this.stageFinished = bl;
    }

    public final void setVersionUnSame(int n8) {
        this.versionUnSame = n8;
    }

    public String toString() {
        boolean bl = this.stageFinished;
        long l8 = this.renderTime;
        int n8 = this.score;
        int n9 = this.fileDataNull;
        int n10 = this.fileOperateStatusAbort;
        int n11 = this.fileUnExist;
        int n12 = this.exception;
        int n13 = this.versionUnSame;
        int n14 = this.htmlFromRemote;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FileScoreData(stageFinished=");
        stringBuilder.append(bl);
        stringBuilder.append(", renderTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", score=");
        stringBuilder.append(n8);
        stringBuilder.append(", fileDataNull=");
        stringBuilder.append(n9);
        stringBuilder.append(", fileOperateStatusAbort=");
        stringBuilder.append(n10);
        stringBuilder.append(", fileUnExist=");
        stringBuilder.append(n11);
        stringBuilder.append(", exception=");
        stringBuilder.append(n12);
        stringBuilder.append(", versionUnSame=");
        stringBuilder.append(n13);
        stringBuilder.append(", htmlFromRemote=");
        stringBuilder.append(n14);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

