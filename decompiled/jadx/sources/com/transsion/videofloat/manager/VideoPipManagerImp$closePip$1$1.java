package com.transsion.videofloat.manager;

import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import ox.e;
import px.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.videofloat.manager.VideoPipManagerImp$closePip$1$1", f = "VideoPipManagerImp.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class VideoPipManagerImp$closePip$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $addCache;
    int label;
    final /* synthetic */ VideoPipManagerImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoPipManagerImp$closePip$1$1(VideoPipManagerImp videoPipManagerImp, boolean z10, Continuation<? super VideoPipManagerImp$closePip$1$1> continuation) {
        super(2, continuation);
        this.this$0 = videoPipManagerImp;
        this.$addCache = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoPipManagerImp$closePip$1$1(this.this$0, this.$addCache, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a s11 = this.this$0.f70017d;
            if (s11 != null) {
                VideoPipManagerImp videoPipManagerImp = this.this$0;
                boolean z10 = this.$addCache;
                a.C0299a aVar = lg.a.f27369a;
                String t11 = videoPipManagerImp.f70015b;
                String k11 = s11.k();
                FragmentActivity u11 = videoPipManagerImp.f70016c;
                aVar.u("VideoFloat-pip", t11 + " 手动打开播放页，closePip--- " + k11 + "， activity:" + u11, true);
                if (z10) {
                    a0.f70040a.a(s11.k(), s11.f());
                }
            }
            e.b.b(this.this$0, (FragmentActivity) null, 1, (Object) null);
            this.this$0.G();
            this.this$0.f70027n = false;
            this.this$0.f70019f = null;
            this.this$0.f70020g = null;
            this.this$0.f70021h = null;
            this.this$0.f70022i = null;
            this.this$0.f70023j = null;
            this.this$0.f70017d = null;
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoPipManagerImp$closePip$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
