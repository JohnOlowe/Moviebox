package com.transsion.shorttv.ui.fragment;

import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Video;
import js.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lo.f;
import qs.d;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1", f = "ShortTvDetailListFragment.kt", l = {1134}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ e $it;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ShortTvDetailListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1(e eVar, ShortTvDetailListFragment shortTvDetailListFragment, Continuation<? super ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1> continuation) {
        super(2, continuation);
        this.$it = eVar;
        this.this$0 = shortTvDetailListFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1(this.$it, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        e eVar;
        ShortTvDetailListFragment shortTvDetailListFragment;
        f x02;
        String str2;
        Media video;
        Video video2;
        String url;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            ShortTVItem d11 = this.$it.d();
            if (!(d11 == null || (video = d11.getVideo()) == null || (video2 = video.getVideo()) == null || (url = video2.getUrl()) == null)) {
                ShortTvDetailListFragment shortTvDetailListFragment2 = this.this$0;
                e eVar2 = this.$it;
                d s02 = shortTvDetailListFragment2.K0().s0();
                if (s02 != null) {
                    String e11 = eVar2.e();
                    int c11 = eVar2.c();
                    this.L$0 = shortTvDetailListFragment2;
                    this.L$1 = eVar2;
                    this.L$2 = url;
                    this.label = 1;
                    Object a11 = s02.a(e11, c11, url, this);
                    if (a11 == f11) {
                        return f11;
                    }
                    shortTvDetailListFragment = shortTvDetailListFragment2;
                    eVar = eVar2;
                    Object obj2 = a11;
                    str = url;
                    obj = obj2;
                }
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            eVar = (e) this.L$1;
            ResultKt.b(obj);
            ShortTvDetailListFragment shortTvDetailListFragment3 = (ShortTvDetailListFragment) this.L$0;
            str = (String) this.L$2;
            shortTvDetailListFragment = shortTvDetailListFragment3;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str3 = (String) obj;
        if (!(str3 == null || (x02 = shortTvDetailListFragment.f65516w) == null)) {
            ShortTVItem d12 = eVar.d();
            if (d12 != null) {
                str2 = d12.getId();
            } else {
                str2 = null;
            }
            String str4 = str2;
            ao.e eVar3 = new ao.e(str4, str, eVar.c(), (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null);
            eVar3.t(str3);
            Boxing.a(x02.b(eVar3));
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
