package com.transsion.push.feature.toolbar;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.push.feature.toolbar.ToolbarNotificationUtils$loadImages$1", f = "ToolbarNotificationUtils.kt", l = {297, 298}, m = "invokeSuspend")
/* compiled from: source */
final class ToolbarNotificationUtils$loadImages$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Bitmap, Bitmap, Unit> $callback;
    final /* synthetic */ Pair<ToolbarNoticeItem, ToolbarNoticeItem> $pair;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ToolbarNotificationUtils$loadImages$1(Function2<? super Bitmap, ? super Bitmap, Unit> function2, Pair<ToolbarNoticeItem, ToolbarNoticeItem> pair, Continuation<? super ToolbarNotificationUtils$loadImages$1> continuation) {
        super(2, continuation);
        this.$callback = function2;
        this.$pair = pair;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ToolbarNotificationUtils$loadImages$1 toolbarNotificationUtils$loadImages$1 = new ToolbarNotificationUtils$loadImages$1(this.$callback, this.$pair, continuation);
        toolbarNotificationUtils$loadImages$1.L$0 = obj;
        return toolbarNotificationUtils$loadImages$1;
    }

    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        r0 r0Var;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            r0 b11 = k.b(n0Var, y0.b(), (CoroutineStart) null, new ToolbarNotificationUtils$loadImages$1$image1Deferred$1(this.$pair, (Continuation<? super ToolbarNotificationUtils$loadImages$1$image1Deferred$1>) null), 2, (Object) null);
            r0 b12 = k.b(n0Var, y0.b(), (CoroutineStart) null, new ToolbarNotificationUtils$loadImages$1$image2Deferred$1(this.$pair, (Continuation<? super ToolbarNotificationUtils$loadImages$1$image2Deferred$1>) null), 2, (Object) null);
            this.L$0 = b12;
            this.label = 1;
            Object i12 = b11.i(this);
            if (i12 == f11) {
                return f11;
            }
            Object obj2 = i12;
            r0Var = b12;
            obj = obj2;
        } else if (i11 == 1) {
            r0Var = (r0) this.L$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            bitmap = (Bitmap) this.L$0;
            try {
                ResultKt.b(obj);
                this.$callback.invoke(bitmap, (Bitmap) obj);
            } catch (TimeoutCancellationException unused) {
                this.$callback.invoke((Object) null, (Object) null);
            }
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap2 = (Bitmap) obj;
        this.L$0 = bitmap2;
        this.label = 2;
        Object i13 = r0Var.i(this);
        if (i13 == f11) {
            return f11;
        }
        bitmap = bitmap2;
        obj = i13;
        this.$callback.invoke(bitmap, (Bitmap) obj);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ToolbarNotificationUtils$loadImages$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
