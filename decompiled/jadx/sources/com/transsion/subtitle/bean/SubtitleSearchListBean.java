package com.transsion.subtitle.bean;

import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J;\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/transsion/subtitle/bean/SubtitleSearchListBean;", "Ljava/io/Serializable;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "items", "", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "searchType", "", "isRefresh", "", "<init>", "(Lcom/transsion/moviedetailapi/bean/Pager;Ljava/util/List;IZ)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getSearchType", "()I", "setSearchType", "(I)V", "()Z", "setRefresh", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleSearchListBean implements Serializable {
    private transient boolean isRefresh;
    private List<SubtitleItem> items;
    private Pager pager;
    private transient int searchType;

    public SubtitleSearchListBean(Pager pager2, List<SubtitleItem> list, int i11, boolean z10) {
        this.pager = pager2;
        this.items = list;
        this.searchType = i11;
        this.isRefresh = z10;
    }

    public static /* synthetic */ SubtitleSearchListBean copy$default(SubtitleSearchListBean subtitleSearchListBean, Pager pager2, List<SubtitleItem> list, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            pager2 = subtitleSearchListBean.pager;
        }
        if ((i12 & 2) != 0) {
            list = subtitleSearchListBean.items;
        }
        if ((i12 & 4) != 0) {
            i11 = subtitleSearchListBean.searchType;
        }
        if ((i12 & 8) != 0) {
            z10 = subtitleSearchListBean.isRefresh;
        }
        return subtitleSearchListBean.copy(pager2, list, i11, z10);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List<SubtitleItem> component2() {
        return this.items;
    }

    public final int component3() {
        return this.searchType;
    }

    public final boolean component4() {
        return this.isRefresh;
    }

    public final SubtitleSearchListBean copy(Pager pager2, List<SubtitleItem> list, int i11, boolean z10) {
        return new SubtitleSearchListBean(pager2, list, i11, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubtitleSearchListBean)) {
            return false;
        }
        SubtitleSearchListBean subtitleSearchListBean = (SubtitleSearchListBean) obj;
        if (Intrinsics.c(this.pager, subtitleSearchListBean.pager) && Intrinsics.c(this.items, subtitleSearchListBean.items) && this.searchType == subtitleSearchListBean.searchType && this.isRefresh == subtitleSearchListBean.isRefresh) {
            return true;
        }
        return false;
    }

    public final List<SubtitleItem> getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    public int hashCode() {
        int i11;
        Pager pager2 = this.pager;
        int i12 = 0;
        if (pager2 == null) {
            i11 = 0;
        } else {
            i11 = pager2.hashCode();
        }
        int i13 = i11 * 31;
        List<SubtitleItem> list = this.items;
        if (list != null) {
            i12 = list.hashCode();
        }
        return ((((i13 + i12) * 31) + this.searchType) * 31) + e.a(this.isRefresh);
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setItems(List<SubtitleItem> list) {
        this.items = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setRefresh(boolean z10) {
        this.isRefresh = z10;
    }

    public final void setSearchType(int i11) {
        this.searchType = i11;
    }

    public String toString() {
        Pager pager2 = this.pager;
        List<SubtitleItem> list = this.items;
        int i11 = this.searchType;
        boolean z10 = this.isRefresh;
        return "SubtitleSearchListBean(pager=" + pager2 + ", items=" + list + ", searchType=" + i11 + ", isRefresh=" + z10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubtitleSearchListBean(Pager pager2, List list, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(pager2, list, (i12 & 4) != 0 ? -1 : i11, (i12 & 8) != 0 ? false : z10);
    }
}
