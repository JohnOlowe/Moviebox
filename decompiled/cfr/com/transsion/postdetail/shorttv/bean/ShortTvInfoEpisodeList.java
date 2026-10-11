/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.bean;

import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.bean.Pager;
import java.util.List;

public final class ShortTvInfoEpisodeList {
    private final Subject info;
    private List items;
    private final Pager pager;

    public ShortTvInfoEpisodeList(Pager pager, List list2, Subject subject) {
        this.pager = pager;
        this.items = list2;
        this.info = subject;
    }

    public final Subject getInfo() {
        return this.info;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }
}

