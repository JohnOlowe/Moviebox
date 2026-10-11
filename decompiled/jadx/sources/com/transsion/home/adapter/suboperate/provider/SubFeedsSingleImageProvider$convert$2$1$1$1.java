package com.transsion.home.adapter.suboperate.provider;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.tn.lib.widget.R$string;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import rl.h;
import uh.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider$convert$2$1$1$1", f = "SubFeedsSingleImageProvider.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class SubFeedsSingleImageProvider$convert$2$1$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OperateItem $item;
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ SubFeedsSingleImageProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubFeedsSingleImageProvider$convert$2$1$1$1(SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem, Subject subject, Continuation<? super SubFeedsSingleImageProvider$convert$2$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = subFeedsSingleImageProvider;
        this.$item = operateItem;
        this.$subject = subject;
    }

    /* access modifiers changed from: private */
    public static final Unit d(Subject subject, SubFeedsSingleImageProvider subFeedsSingleImageProvider, OperateItem operateItem, boolean z10) {
        int i11;
        List<Object> data;
        if (z10) {
            h.f(subject, "opt_sub_feeds");
            BaseProviderMultiAdapter g11 = subFeedsSingleImageProvider.g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            subFeedsSingleImageProvider.H(i11, subject, false);
        } else {
            b.f35468a.d(R$string.no_network_toast);
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubFeedsSingleImageProvider$convert$2$1$1$1(this.this$0, this.$item, this.$subject, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            MusicLikedFragmentViewModel F = this.this$0.F();
            Subject feedsSubject = this.$item.getFeedsSubject();
            if (feedsSubject != null) {
                str = feedsSubject.getSubjectId();
            } else {
                str = null;
            }
            F.F(str, new u(this.$subject, this.this$0, this.$item));
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubFeedsSingleImageProvider$convert$2$1$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
