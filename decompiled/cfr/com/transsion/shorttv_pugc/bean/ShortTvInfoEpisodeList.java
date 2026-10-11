/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.Subject;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTvInfoEpisodeList {
    private transient int endPosition;
    private Subject info;
    private List items;
    private final Pager pager;
    private transient int startPosition;

    public ShortTvInfoEpisodeList(Pager pager, List list2, Subject subject, int n8, int n9) {
        this.pager = pager;
        this.items = list2;
        this.info = subject;
        this.startPosition = n8;
        this.endPosition = n9;
    }

    public /* synthetic */ ShortTvInfoEpisodeList(Pager pager, List list2, Subject subject, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 8;
        int n12 = n11 != 0 ? 0 : n8;
        n8 = n10 & 0x10;
        int n13 = n8 != 0 ? 0 : n9;
        this(pager, list2, subject, n12, n13);
    }

    public final int getEndPosition() {
        return this.endPosition;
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

    public final int getStartPosition() {
        return this.startPosition;
    }

    public final void setEndPosition(int n8) {
        this.endPosition = n8;
    }

    public final void setInfo(Subject subject) {
        this.info = subject;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setStartPosition(int n8) {
        this.startPosition = n8;
    }
}

