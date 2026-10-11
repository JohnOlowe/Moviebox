/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.g;
import java.util.List;
import kotlin.collections.CollectionsKt;
import lg.a$a;
import sg.a;

public final class g$c
extends a {
    final /* synthetic */ String d;
    final /* synthetic */ g e;

    g$c(String string2, g g9) {
        this.d = string2;
        this.e = g9;
    }

    public void a(String string2, String string3) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadChannelDetail failed code=");
        stringBuilder.append(string2);
        stringBuilder.append(" msg=");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a$a.i("TvLiveDetailViewModel", string2, true);
        this.e.e().q(null);
    }

    public void e(TvChannelItem tvChannelItem) {
        Object object;
        a$a a$a = lg.a.a;
        String string2 = this.d;
        object = tvChannelItem != null && (object = tvChannelItem.getStreams()) != null && (object = (StreamItem)CollectionsKt.k0((List)object)) != null ? ((StreamItem)object).getUrl() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadChannelDetail success channelId=");
        stringBuilder.append(string2);
        stringBuilder.append(" url=");
        stringBuilder.append((String)object);
        string2 = stringBuilder.toString();
        a$a.c("TvLiveDetailViewModel", string2, false);
        this.e.e().q(tvChannelItem);
    }
}

