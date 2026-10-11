/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.R$string;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.adapter.suboperate.provider.u;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import rl.h;
import uh.b;
import uh.b$a;

final class SubFeedsSingleImageProvider$convert$2$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ OperateItem $item;
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ SubFeedsSingleImageProvider this$0;

    SubFeedsSingleImageProvider$convert$2$1$1$1(SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem, Subject subject, Continuation continuation) {
        this.this$0 = subFeedsSingleImageProvider;
        this.$item = operateItem;
        this.$subject = subject;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(Subject subject, SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem, boolean bl) {
        return SubFeedsSingleImageProvider$convert$2$1$1$1.d(subject, subFeedsSingleImageProvider, operateItem, bl);
    }

    private static final Unit d(Subject object, SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem, boolean bl) {
        if (bl) {
            h.f((Subject)object, "opt_sub_feeds");
            Object object2 = subFeedsSingleImageProvider.g();
            int n8 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(operateItem) : -1;
            bl = false;
            object2 = null;
            SubFeedsSingleImageProvider.B(subFeedsSingleImageProvider, n8, (Subject)object, false);
        } else {
            object = b.a;
            int n9 = R$string.no_network_toast;
            ((b$a)object).d(n9);
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubFeedsSingleImageProvider subFeedsSingleImageProvider = this.this$0;
        OperateItem operateItem = this.$item;
        Subject subject = this.$subject;
        object = new SubFeedsSingleImageProvider$convert$2$1$1$1(subFeedsSingleImageProvider, operateItem, subject, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubFeedsSingleImageProvider$convert$2$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubFeedsSingleImageProvider$convert$2$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.F();
            Object object2 = this.$item.getFeedsSubject();
            if (object2 != null) {
                object2 = ((Subject)object2).getSubjectId();
            } else {
                n8 = 0;
                object2 = null;
            }
            Subject subject = this.$subject;
            SubFeedsSingleImageProvider subFeedsSingleImageProvider = this.this$0;
            OperateItem operateItem = this.$item;
            u u8 = new u(subject, subFeedsSingleImageProvider, operateItem);
            ((MusicLikedFragmentViewModel)object).F((String)object2, u8);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

