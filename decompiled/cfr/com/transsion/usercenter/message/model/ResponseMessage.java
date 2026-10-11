/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.model;

import com.transsion.usercenter.message.model.PagerEntity;
import java.io.Serializable;
import java.util.List;

public final class ResponseMessage
implements Serializable {
    private final List list;
    private final PagerEntity pager;

    public final List getList() {
        return this.list;
    }

    public final PagerEntity getPager() {
        return this.pager;
    }
}

