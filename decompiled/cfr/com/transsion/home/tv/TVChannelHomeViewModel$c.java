/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import androidx.lifecycle.b0;
import com.transsion.home.tv.TVChannelHomeViewModel;
import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.bean.TvChannelLoadMoreResult;
import java.util.List;
import kotlin.collections.CollectionsKt;
import lg.a$a;
import sg.a;

public final class TVChannelHomeViewModel$c
extends a {
    final /* synthetic */ TVChannelHomeViewModel d;
    final /* synthetic */ String e;

    TVChannelHomeViewModel$c(TVChannelHomeViewModel tVChannelHomeViewModel, String string2) {
        this.d = tVChannelHomeViewModel;
        this.e = string2;
    }

    public void a(String string2, String string3) {
        TVChannelHomeViewModel.i(this.d, false);
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadMore failed code=");
        stringBuilder.append(string2);
        stringBuilder.append(" msg=");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a$a.i("TVChannelHomeViewModel", string2, true);
        this.d.o().q(null);
    }

    public void e(TvChannelListDataBean object) {
        Object object2 = this.d;
        TvChannelLoadMoreResult tvChannelLoadMoreResult = null;
        TVChannelHomeViewModel.i((TVChannelHomeViewModel)object2, false);
        object2 = this.d;
        boolean bl = false;
        Object object3 = null;
        Object object4 = object != null ? ((TvChannelListDataBean)object).getPager() : null;
        TVChannelHomeViewModel.j((TVChannelHomeViewModel)object2, (Pager)object4);
        object2 = this.d;
        if (object == null || (object = ((TvChannelListDataBean)object).getItems()) == null) {
            object = CollectionsKt.l();
        }
        object = TVChannelHomeViewModel.d((TVChannelHomeViewModel)object2, (List)object, false);
        object2 = lg.a.a;
        object4 = this.e;
        int n8 = object.size();
        Object object5 = TVChannelHomeViewModel.e(this.d);
        if (object5 != null) {
            object3 = ((Pager)object5).getHasMore();
        }
        object5 = new StringBuilder();
        ((StringBuilder)object5).append("loadMore success page=");
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append(" size=");
        ((StringBuilder)object5).append(n8);
        ((StringBuilder)object5).append(" hasMore=");
        ((StringBuilder)object5).append(object3);
        object3 = ((StringBuilder)object5).toString();
        ((a$a)object2).c("TVChannelHomeViewModel", (String)object3, false);
        object2 = this.d.o();
        bl = this.d.s();
        tvChannelLoadMoreResult = new TvChannelLoadMoreResult((List)object, bl);
        ((b0)object2).q(tvChannelLoadMoreResult);
    }
}

