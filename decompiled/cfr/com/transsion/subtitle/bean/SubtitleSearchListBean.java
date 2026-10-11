/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleSearchListBean
implements Serializable {
    private transient boolean isRefresh;
    private List items;
    private Pager pager;
    private transient int searchType;

    public SubtitleSearchListBean(Pager pager, List list2, int n8, boolean bl) {
        this.pager = pager;
        this.items = list2;
        this.searchType = n8;
        this.isRefresh = bl;
    }

    public /* synthetic */ SubtitleSearchListBean(Pager pager, List list2, int n8, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 4;
        if (n10 != 0) {
            n8 = -1;
        }
        if ((n9 &= 8) != 0) {
            bl = false;
        }
        this(pager, list2, n8, bl);
    }

    public static /* synthetic */ SubtitleSearchListBean copy$default(SubtitleSearchListBean subtitleSearchListBean, Pager pager, List list2, int n8, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            pager = subtitleSearchListBean.pager;
        }
        if ((n10 = n9 & 2) != 0) {
            list2 = subtitleSearchListBean.items;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = subtitleSearchListBean.searchType;
        }
        if ((n9 &= 8) != 0) {
            bl = subtitleSearchListBean.isRefresh;
        }
        return subtitleSearchListBean.copy(pager, list2, n8, bl);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final int component3() {
        return this.searchType;
    }

    public final boolean component4() {
        return this.isRefresh;
    }

    public final SubtitleSearchListBean copy(Pager pager, List list2, int n8, boolean bl) {
        SubtitleSearchListBean subtitleSearchListBean = new SubtitleSearchListBean(pager, list2, n8, bl);
        return subtitleSearchListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SubtitleSearchListBean;
        if (n8 == 0) {
            return false;
        }
        object = (SubtitleSearchListBean)object;
        Object object2 = this.pager;
        Object object3 = ((SubtitleSearchListBean)object).pager;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.items;
        object3 = ((SubtitleSearchListBean)object).items;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.searchType;
        int n9 = ((SubtitleSearchListBean)object).searchType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.isRefresh ? 1 : 0;
        int n10 = ((SubtitleSearchListBean)object).isRefresh;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    public int hashCode() {
        int n8;
        Pager pager = this.pager;
        int n9 = 0;
        if (pager == null) {
            n8 = 0;
            pager = null;
        } else {
            n8 = pager.hashCode();
        }
        n8 *= 31;
        List list2 = this.items;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.searchType;
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isRefresh);
        return n8 + n9;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public final void setSearchType(int n8) {
        this.searchType = n8;
    }

    public String toString() {
        Pager pager = this.pager;
        List list2 = this.items;
        int n8 = this.searchType;
        boolean bl = this.isRefresh;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubtitleSearchListBean(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(", searchType=");
        stringBuilder.append(n8);
        stringBuilder.append(", isRefresh=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

