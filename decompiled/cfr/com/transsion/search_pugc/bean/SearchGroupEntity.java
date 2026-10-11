/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import com.transsion.search_pugc.bean.PagerEntity;
import java.io.Serializable;
import java.util.List;

public final class SearchGroupEntity
implements Serializable {
    private final List items;
    private final PagerEntity pager;

    public final List getItems() {
        return this.items;
    }

    public final PagerEntity getPager() {
        return this.pager;
    }
}

