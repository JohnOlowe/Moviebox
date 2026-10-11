package com.transsion.search.bean;

import androidx.compose.foundation.e;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J)\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/transsion/search/bean/SearchSubject;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Ljava/io/Serializable;", "viewType", "", "verticalRank", "Lcom/transsion/search/bean/VerticalRank;", "showDivider", "", "<init>", "(ILcom/transsion/search/bean/VerticalRank;Z)V", "getViewType", "()I", "setViewType", "(I)V", "getVerticalRank", "()Lcom/transsion/search/bean/VerticalRank;", "setVerticalRank", "(Lcom/transsion/search/bean/VerticalRank;)V", "getShowDivider", "()Z", "setShowDivider", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchSubject extends Subject implements Serializable {
    private boolean showDivider;
    private VerticalRank verticalRank;
    private int viewType;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchSubject(int i11, VerticalRank verticalRank2, boolean z10) {
        super((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
        this.viewType = i11;
        this.verticalRank = verticalRank2;
        this.showDivider = z10;
    }

    public static /* synthetic */ SearchSubject copy$default(SearchSubject searchSubject, int i11, VerticalRank verticalRank2, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = searchSubject.viewType;
        }
        if ((i12 & 2) != 0) {
            verticalRank2 = searchSubject.verticalRank;
        }
        if ((i12 & 4) != 0) {
            z10 = searchSubject.showDivider;
        }
        return searchSubject.copy(i11, verticalRank2, z10);
    }

    public final int component1() {
        return this.viewType;
    }

    public final VerticalRank component2() {
        return this.verticalRank;
    }

    public final boolean component3() {
        return this.showDivider;
    }

    public final SearchSubject copy(int i11, VerticalRank verticalRank2, boolean z10) {
        return new SearchSubject(i11, verticalRank2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSubject)) {
            return false;
        }
        SearchSubject searchSubject = (SearchSubject) obj;
        if (this.viewType == searchSubject.viewType && Intrinsics.c(this.verticalRank, searchSubject.verticalRank) && this.showDivider == searchSubject.showDivider) {
            return true;
        }
        return false;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int i11;
        int i12 = this.viewType * 31;
        VerticalRank verticalRank2 = this.verticalRank;
        if (verticalRank2 == null) {
            i11 = 0;
        } else {
            i11 = verticalRank2.hashCode();
        }
        return ((i12 + i11) * 31) + e.a(this.showDivider);
    }

    public final void setShowDivider(boolean z10) {
        this.showDivider = z10;
    }

    public final void setVerticalRank(VerticalRank verticalRank2) {
        this.verticalRank = verticalRank2;
    }

    public final void setViewType(int i11) {
        this.viewType = i11;
    }

    public String toString() {
        int i11 = this.viewType;
        VerticalRank verticalRank2 = this.verticalRank;
        boolean z10 = this.showDivider;
        return "SearchSubject(viewType=" + i11 + ", verticalRank=" + verticalRank2 + ", showDivider=" + z10 + ")";
    }
}
