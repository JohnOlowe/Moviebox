package com.transsnet.downloader.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/transsnet/downloader/bean/SeasonListBean;", "Ljava/io/Serializable;", "season", "", "isSelected", "", "<init>", "(IZ)V", "getSeason", "()I", "setSeason", "(I)V", "()Z", "setSelected", "(Z)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SeasonListBean implements Serializable {
    private boolean isSelected;
    private int season;

    public SeasonListBean(int i11, boolean z10) {
        this.season = i11;
        this.isSelected = z10;
    }

    public static /* synthetic */ SeasonListBean copy$default(SeasonListBean seasonListBean, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = seasonListBean.season;
        }
        if ((i12 & 2) != 0) {
            z10 = seasonListBean.isSelected;
        }
        return seasonListBean.copy(i11, z10);
    }

    public final int component1() {
        return this.season;
    }

    public final boolean component2() {
        return this.isSelected;
    }

    public final SeasonListBean copy(int i11, boolean z10) {
        return new SeasonListBean(i11, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeasonListBean)) {
            return false;
        }
        SeasonListBean seasonListBean = (SeasonListBean) obj;
        if (this.season == seasonListBean.season && this.isSelected == seasonListBean.isSelected) {
            return true;
        }
        return false;
    }

    public final int getSeason() {
        return this.season;
    }

    public int hashCode() {
        return (this.season * 31) + e.a(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSeason(int i11) {
        this.season = i11;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public String toString() {
        int i11 = this.season;
        boolean z10 = this.isSelected;
        return "SeasonListBean(season=" + i11 + ", isSelected=" + z10 + ")";
    }
}
