/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import com.transsion.home.tv.TVChannelHomeViewModel;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import lg.a$a;
import sg.a;

public final class TVChannelHomeViewModel$d
extends a {
    final /* synthetic */ TVChannelHomeViewModel d;
    final /* synthetic */ long e;

    TVChannelHomeViewModel$d(TVChannelHomeViewModel tVChannelHomeViewModel, long l8) {
        this.d = tVChannelHomeViewModel;
        this.e = l8;
    }

    public void a(String object, String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("requestFirstPageChannels failed code=");
        stringBuilder.append((String)object);
        stringBuilder.append(" msg=");
        stringBuilder.append(string2);
        object = stringBuilder.toString();
        a$a.i("TVChannelHomeViewModel", (String)object, true);
        object = this.d;
        long l8 = this.e;
        TVChannelHomeViewModel.f((TVChannelHomeViewModel)object, l8, null);
    }

    public void e(TvChannelListDataBean tvChannelListDataBean) {
        TVChannelHomeViewModel tVChannelHomeViewModel = this.d;
        long l8 = this.e;
        TVChannelHomeViewModel.f(tVChannelHomeViewModel, l8, tvChannelListDataBean);
    }
}

