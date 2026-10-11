/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.g;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import sg.a;

public final class g$b
extends a {
    final /* synthetic */ g d;
    final /* synthetic */ String e;

    g$b(g g9, String string2) {
        this.d = g9;
        this.e = string2;
    }

    public void a(String string2, String string3) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchChannelList failed code=");
        stringBuilder.append(string2);
        stringBuilder.append(" msg=");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a$a.i("TvLiveDetailViewModel", string2, true);
        this.d.f().q(null);
    }

    public void e(TvChannelListDataBean tvChannelListDataBean) {
        Object object;
        Object object2;
        boolean bl;
        Boolean bl2;
        Object object3;
        Object object4 = this.d;
        if (tvChannelListDataBean != null && (object3 = tvChannelListDataBean.getPager()) != null) {
            object3 = ((Pager)object3).getHasMore();
            bl2 = Boolean.TRUE;
            bl = Intrinsics.c(object3, bl2);
        } else {
            bl = false;
            object3 = null;
        }
        bl2 = null;
        if (bl && (object3 = tvChannelListDataBean.getPager()) != null) {
            object3 = ((Pager)object3).getNextPage();
        } else {
            bl = false;
            object3 = null;
        }
        g.c((g)object4, (String)object3);
        object4 = lg.a.a;
        object3 = this.e;
        if (tvChannelListDataBean != null && (object2 = tvChannelListDataBean.getItems()) != null) {
            int n8 = object2.size();
            object2 = n8;
        } else {
            boolean bl3 = false;
            object2 = null;
        }
        if (tvChannelListDataBean != null && (object = tvChannelListDataBean.getPager()) != null) {
            bl2 = ((Pager)object).getHasMore();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("fetchChannelList success page=");
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(" size=");
        ((StringBuilder)object).append(object2);
        ((StringBuilder)object).append(" hasMore=");
        ((StringBuilder)object).append(bl2);
        object3 = ((StringBuilder)object).toString();
        ((a$a)object4).c("TvLiveDetailViewModel", (String)object3, false);
        this.d.f().q(tvChannelListDataBean);
    }
}

