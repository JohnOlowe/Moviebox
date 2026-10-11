package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class u implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subject f53764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubFeedsSingleImageProvider f53765b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53766c;

    public /* synthetic */ u(Subject subject, SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem) {
        this.f53764a = subject;
        this.f53765b = subFeedsSingleImageProvider;
        this.f53766c = operateItem;
    }

    public final Object invoke(Object obj) {
        return SubFeedsSingleImageProvider$convert$2$1$1$1.d(this.f53764a, this.f53765b, this.f53766c, ((Boolean) obj).booleanValue());
    }
}
