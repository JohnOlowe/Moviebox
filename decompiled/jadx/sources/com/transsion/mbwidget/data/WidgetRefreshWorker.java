package com.transsion.mbwidget.data;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.s;
import com.transsion.gslb.GslbSdk;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.PlayWidgetProvider;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH@¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/transsion/mbwidget/data/WidgetRefreshWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/s$a;", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "a", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WidgetRefreshWorker extends CoroutineWorker {

    /* renamed from: g  reason: collision with root package name */
    public static final a f55222g = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            boolean z10;
            boolean z11;
            try {
                Result.Companion companion = Result.Companion;
                AppWidgetManager instance = AppWidgetManager.getInstance(GslbSdk.context);
                if (WidgetDataManager.f55212a.y()) {
                    int[] appWidgetIds = instance.getAppWidgetIds(new ComponentName(GslbSdk.context, HotSubjectWidgetProvider.class));
                    Intrinsics.e(appWidgetIds);
                    if (appWidgetIds.length == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        for (int f11 : appWidgetIds) {
                            HotSubjectWidgetProvider.Companion companion2 = HotSubjectWidgetProvider.f55185a;
                            Context context = GslbSdk.context;
                            Intrinsics.g(context, "context");
                            Intrinsics.e(instance);
                            HotSubjectWidgetProvider.Companion.f(companion2, context, instance, f11, (String) null, 8, (Object) null);
                        }
                    }
                }
                int[] appWidgetIds2 = instance.getAppWidgetIds(new ComponentName(GslbSdk.context, PlayWidgetProvider.class));
                Intrinsics.e(appWidgetIds2);
                if (appWidgetIds2.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    for (int c11 : appWidgetIds2) {
                        PlayWidgetProvider.Companion companion3 = PlayWidgetProvider.f55190a;
                        Context context2 = GslbSdk.context;
                        Intrinsics.g(context2, "context");
                        Intrinsics.e(instance);
                        companion3.c(context2, instance, c11);
                    }
                }
                a.C0299a.f(lg.a.f27369a, "DeskWidget_", "doWork, refresh completed", false, 4, (Object) null);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WidgetRefreshWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "params");
    }

    public Object n(Continuation continuation) {
        a.C0299a aVar = lg.a.f27369a;
        boolean y10 = WidgetDataManager.f55212a.y();
        a.C0299a.f(aVar, "DeskWidget_", "doWork, refresh:" + y10, false, 4, (Object) null);
        f55222g.a();
        s.a c11 = s.a.c();
        Intrinsics.g(c11, "success(...)");
        return c11;
    }
}
