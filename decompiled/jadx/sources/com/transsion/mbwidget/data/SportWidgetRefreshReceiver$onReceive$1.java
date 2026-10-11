package com.transsion.mbwidget.data;

import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mbwidget.data.SportWidgetRefreshReceiver$onReceive$1", f = "SportWidgetRefreshReceiver.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class SportWidgetRefreshReceiver$onReceive$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.mbwidget.data.SportWidgetRefreshReceiver$onReceive$1$1", f = "SportWidgetRefreshReceiver.kt", l = {33}, m = "invokeSuspend")
    /* renamed from: com.transsion.mbwidget.data.SportWidgetRefreshReceiver$onReceive$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                SportWidgetDataManager sportWidgetDataManager = SportWidgetDataManager.f55203a;
                this.label = 1;
                if (sportWidgetDataManager.g(this) == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f74408a;
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SportWidgetRefreshReceiver$onReceive$1(Context context, BroadcastReceiver.PendingResult pendingResult, Continuation<? super SportWidgetRefreshReceiver$onReceive$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$pendingResult = pendingResult;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportWidgetRefreshReceiver$onReceive$1(this.$ctx, this.$pendingResult, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                a.C0299a aVar = a.f27369a;
                aVar.c("SportWidget", "SportWidgetRefreshReceiver: alarm fired at " + System.currentTimeMillis(), true);
                Object unused = j.b((CoroutineContext) null, new AnonymousClass1((Continuation<? super AnonymousClass1>) null), 1, (Object) null);
                AppWidgetManager instance = AppWidgetManager.getInstance(this.$ctx);
                int[] appWidgetIds = instance.getAppWidgetIds(new ComponentName(this.$ctx, SportSchedulePreviewWidgetProvider.class));
                Intrinsics.e(appWidgetIds);
                if (appWidgetIds.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    Context context = this.$ctx;
                    for (int q11 : appWidgetIds) {
                        SportSchedulePreviewWidgetProvider.Companion companion = SportSchedulePreviewWidgetProvider.f55191a;
                        Intrinsics.e(context);
                        Intrinsics.e(instance);
                        companion.q(context, instance, q11, true);
                    }
                    a.f27369a.c("SportWidget", "SportWidgetRefreshReceiver: refreshed " + appWidgetIds.length + " sport widget(s)", true);
                } else {
                    aVar.c("SportWidget", "SportWidgetRefreshReceiver: no sport widget instance, skip", true);
                }
            } catch (Exception e11) {
                a.C0299a aVar2 = a.f27369a;
                a.C0299a.k(aVar2, "SportWidget", "SportWidgetRefreshReceiver error: " + e11.getMessage(), e11, false, 8, (Object) null);
                aVar2.c("SportWidget", "SportWidgetRefreshReceiver FAILED: " + e11.getMessage(), true);
            } catch (Throwable th2) {
                this.$pendingResult.finish();
                throw th2;
            }
            this.$pendingResult.finish();
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SportWidgetRefreshReceiver$onReceive$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
