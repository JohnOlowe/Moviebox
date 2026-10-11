/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.callback;

import java.io.Serializable;

public final class DownloadTaskStat
implements Serializable {
    private int doneCount;
    private int errorCount;
    private int loadingCount;
    private int waitCount;

    public DownloadTaskStat(int n8, int n9, int n10, int n11) {
        this.waitCount = n8;
        this.loadingCount = n9;
        this.errorCount = n10;
        this.doneCount = n11;
    }

    public static /* synthetic */ DownloadTaskStat copy$default(DownloadTaskStat downloadTaskStat, int n8, int n9, int n10, int n11, int n12, Object object) {
        int n13 = n12 & 1;
        if (n13 != 0) {
            n8 = downloadTaskStat.waitCount;
        }
        if ((n13 = n12 & 2) != 0) {
            n9 = downloadTaskStat.loadingCount;
        }
        if ((n13 = n12 & 4) != 0) {
            n10 = downloadTaskStat.errorCount;
        }
        if ((n12 &= 8) != 0) {
            n11 = downloadTaskStat.doneCount;
        }
        return downloadTaskStat.copy(n8, n9, n10, n11);
    }

    public final int component1() {
        return this.waitCount;
    }

    public final int component2() {
        return this.loadingCount;
    }

    public final int component3() {
        return this.errorCount;
    }

    public final int component4() {
        return this.doneCount;
    }

    public final DownloadTaskStat copy(int n8, int n9, int n10, int n11) {
        DownloadTaskStat downloadTaskStat = new DownloadTaskStat(n8, n9, n10, n11);
        return downloadTaskStat;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof DownloadTaskStat;
        if (n8 == 0) {
            return false;
        }
        object = (DownloadTaskStat)object;
        n8 = this.waitCount;
        int n9 = ((DownloadTaskStat)object).waitCount;
        if (n8 != n9) {
            return false;
        }
        n8 = this.loadingCount;
        n9 = ((DownloadTaskStat)object).loadingCount;
        if (n8 != n9) {
            return false;
        }
        n8 = this.errorCount;
        n9 = ((DownloadTaskStat)object).errorCount;
        if (n8 != n9) {
            return false;
        }
        n8 = this.doneCount;
        int n10 = ((DownloadTaskStat)object).doneCount;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getDoneCount() {
        return this.doneCount;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final int getLoadingCount() {
        return this.loadingCount;
    }

    public final int getWaitCount() {
        return this.waitCount;
    }

    public int hashCode() {
        int n8 = this.waitCount * 31;
        int n9 = this.loadingCount;
        n8 = (n8 + n9) * 31;
        n9 = this.errorCount;
        n8 = (n8 + n9) * 31;
        n9 = this.doneCount;
        return n8 + n9;
    }

    public final void setDoneCount(int n8) {
        this.doneCount = n8;
    }

    public final void setErrorCount(int n8) {
        this.errorCount = n8;
    }

    public final void setLoadingCount(int n8) {
        this.loadingCount = n8;
    }

    public final void setWaitCount(int n8) {
        this.waitCount = n8;
    }

    public String toString() {
        int n8 = this.waitCount;
        int n9 = this.loadingCount;
        int n10 = this.errorCount;
        int n11 = this.doneCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadTaskStat(waitCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", loadingCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", errorCount=");
        stringBuilder.append(n10);
        stringBuilder.append(", doneCount=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

