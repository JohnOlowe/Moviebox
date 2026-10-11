/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider$convert$2$1$1$1;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function1;

public final class u
implements Function1 {
    public final /* synthetic */ Subject a;
    public final /* synthetic */ SubFeedsSingleImageProvider b;
    public final /* synthetic */ OperateItem c;

    public /* synthetic */ u(Subject subject, SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem) {
        this.a = subject;
        this.b = subFeedsSingleImageProvider;
        this.c = operateItem;
    }

    public final Object invoke(Object object) {
        Subject subject = this.a;
        SubFeedsSingleImageProvider subFeedsSingleImageProvider = this.b;
        OperateItem operateItem = this.c;
        boolean bl = (Boolean)object;
        return SubFeedsSingleImageProvider$convert$2$1$1$1.a(subject, subFeedsSingleImageProvider, operateItem, bl);
    }
}

