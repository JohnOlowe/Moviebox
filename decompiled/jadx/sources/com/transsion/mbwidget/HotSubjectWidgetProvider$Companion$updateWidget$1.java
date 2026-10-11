package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$updateWidget$1", f = "HotSubjectWidgetProvider.kt", l = {114, 115}, m = "invokeSuspend")
/* compiled from: source */
final class HotSubjectWidgetProvider$Companion$updateWidget$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $refreshId;
    Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$updateWidget$1$1", f = "HotSubjectWidgetProvider.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$updateWidget$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(appWidgetManager, i14, remoteViews, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                appWidgetManager.updateAppWidget(i14, remoteViews);
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HotSubjectWidgetProvider$Companion$updateWidget$1(int i11, String str, Context context, AppWidgetManager appWidgetManager, Continuation<? super HotSubjectWidgetProvider$Companion$updateWidget$1> continuation) {
        super(2, continuation);
        this.$appWidgetId = i11;
        this.$refreshId = str;
        this.$context = context;
        this.$appWidgetManager = appWidgetManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSubjectWidgetProvider$Companion$updateWidget$1(this.$appWidgetId, this.$refreshId, this.$context, this.$appWidgetManager, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        final RemoteViews remoteViews;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            int i12 = this.$appWidgetId;
            String str = this.$refreshId;
            aVar.c("DeskWidget_", "HotSubjectWidgetProvider-updateWidget: " + i12 + " -refreshId:" + str, true);
            remoteViews = new RemoteViews(this.$context.getPackageName(), R$layout.widget_subject_big);
            HotSubjectWidgetProvider.Companion companion = HotSubjectWidgetProvider.f55185a;
            Context context = this.$context;
            int i13 = this.$appWidgetId;
            String str2 = this.$refreshId;
            this.L$0 = remoteViews;
            this.label = 1;
            if (companion.c(context, remoteViews, i13, str2, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            remoteViews = (RemoteViews) this.L$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a2 c11 = y0.c();
        final AppWidgetManager appWidgetManager = this.$appWidgetManager;
        final int i14 = this.$appWidgetId;
        AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
        this.L$0 = null;
        this.label = 2;
        if (i.g(c11, r32, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HotSubjectWidgetProvider$Companion$updateWidget$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
