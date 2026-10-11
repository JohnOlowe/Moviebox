/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.transsion.mbwidget.R$layout;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$1;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2;
import com.transsion.mbwidget.data.SportMatch;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.utils.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;

final class SportSchedulePreviewWidgetProvider$Companion$updateWidget$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $hDp;
    final /* synthetic */ boolean $reportExposure;
    final /* synthetic */ int $wDp;
    Object L$0;
    Object L$1;
    int label;

    SportSchedulePreviewWidgetProvider$Companion$updateWidget$1(Context context, int n8, int n9, int n10, boolean bl, AppWidgetManager appWidgetManager, Continuation continuation) {
        this.$context = context;
        this.$wDp = n8;
        this.$hDp = n9;
        this.$appWidgetId = n10;
        this.$reportExposure = bl;
        this.$appWidgetManager = appWidgetManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        int n8 = this.$wDp;
        int n9 = this.$hDp;
        int n10 = this.$appWidgetId;
        boolean bl = this.$reportExposure;
        AppWidgetManager appWidgetManager = this.$appWidgetManager;
        object = new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1(context, n8, n9, n10, bl, appWidgetManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportSchedulePreviewWidgetProvider$Companion$updateWidget$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportSchedulePreviewWidgetProvider$Companion$updateWidget$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception;
        Exception exception22;
        int n8;
        Object object2;
        int n9;
        Object object3;
        Object object4;
        Object object5;
        int n10;
        int n11;
        int n12;
        String string2;
        Object object6;
        SportSchedulePreviewWidgetProvider$Companion$updateWidget$1 sportSchedulePreviewWidgetProvider$Companion$updateWidget$1;
        block22: {
            Object object7;
            int n13;
            block21: {
                String string3;
                int n14;
                block19: {
                    block20: {
                        sportSchedulePreviewWidgetProvider$Companion$updateWidget$1 = this;
                        object6 = IntrinsicsKt.f();
                        n14 = this.label;
                        string2 = "root";
                        n12 = 4;
                        n13 = 3;
                        n11 = 2;
                        n10 = 1;
                        if (n14 != 0) {
                            if (n14 != n10) {
                                if (n14 != n11) {
                                    if (n14 != n13) {
                                        if (n14 == n12) {
                                            ResultKt.b(object);
                                            return Unit.a;
                                        }
                                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw illegalStateException;
                                    }
                                    ResultKt.b(object);
                                    return Unit.a;
                                }
                                object7 = (SportMatch)this.L$1;
                                object5 = (RemoteViews)this.L$0;
                                ResultKt.b(object);
                                break block19;
                            }
                            object7 = (RemoteViews)this.L$0;
                            ResultKt.b(object);
                            object4 = object;
                            break block20;
                        }
                        ResultKt.b(object);
                        object3 = this.$context;
                        object3 = ((Context)object3).getPackageName();
                        n9 = R$layout.widget_sport;
                        object7 = new RemoteViews((String)object3, n9);
                        object3 = SportWidgetDataManager.a;
                        this.L$0 = object7;
                        this.label = n10;
                        object4 = ((SportWidgetDataManager)object3).k(this);
                        if (object4 != object6) break block20;
                        return object6;
                    }
                    object2 = object4;
                    object2 = (SportMatch)object4;
                    object4 = SportSchedulePreviewWidgetProvider.a;
                    n8 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$wDp;
                    n9 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$hDp;
                    SportSchedulePreviewWidgetProvider$Companion.a((SportSchedulePreviewWidgetProvider$Companion)object4, (RemoteViews)object7, n8, n9);
                    object3 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$context;
                    n9 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$appWidgetId;
                    sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.L$0 = object7;
                    sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.L$1 = object2;
                    sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.label = n11;
                    object5 = object4;
                    object4 = object3;
                    object3 = object7;
                    object5 = SportSchedulePreviewWidgetProvider$Companion.b((SportSchedulePreviewWidgetProvider$Companion)object5, (Context)object4, (RemoteViews)object7, n9, (SportMatch)object2, this);
                    if (object5 == object6) {
                        return object6;
                    }
                    object5 = object7;
                    object7 = object2;
                }
                try {
                    n10 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$reportExposure ? 1 : 0;
                    if (n10 != 0) {
                        object4 = a.a;
                        object3 = object7 != null ? "match" : string2;
                    }
                    break block21;
                }
                catch (Exception exception22) {
                    exception = exception22;
                }
                break block22;
                if (object7 != null) {
                    string3 = ((SportMatch)object7).getMatchId();
                } else {
                    n9 = 0;
                    string3 = null;
                }
                if (object7 != null) {
                    object7 = ((SportMatch)object7).getDeeplink();
                } else {
                    n14 = 0;
                    object7 = null;
                }
                ((a)object4).g((String)object3, string3, (String)object7);
            }
            object7 = y0.c();
            object3 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$appWidgetManager;
            n9 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$appWidgetId;
            object4 = new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$1((AppWidgetManager)object3, n9, (RemoteViews)object5, null);
            sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.L$0 = null;
            sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.L$1 = null;
            sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.label = n13;
            if ((object7 = i.g((CoroutineContext)object7, (Function2)object4, sportSchedulePreviewWidgetProvider$Companion$updateWidget$1)) != object6) return Unit.a;
            return object6;
        }
        object2 = lg.a.a;
        Object object8 = exception22.getMessage();
        object5 = new StringBuilder();
        ((StringBuilder)object5).append("updateWidget error: ");
        ((StringBuilder)object5).append((String)object8);
        String string4 = ((StringBuilder)object5).toString();
        int n15 = 8;
        String string5 = "SportWidget_";
        a$a.k((a$a)object2, string5, string4, exception, false, n15, null);
        object5 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$context.getPackageName();
        n10 = R$layout.widget_sport;
        object8 = new RemoteViews((String)object5, n10);
        object5 = SportSchedulePreviewWidgetProvider.a;
        n10 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$wDp;
        n8 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$hDp;
        SportSchedulePreviewWidgetProvider$Companion.a((SportSchedulePreviewWidgetProvider$Companion)object5, (RemoteViews)object8, n10, n8);
        object4 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$context;
        n8 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$appWidgetId;
        SportSchedulePreviewWidgetProvider$Companion.d((SportSchedulePreviewWidgetProvider$Companion)object5, (Context)object4, (RemoteViews)object8, n8);
        n11 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$reportExposure ? 1 : 0;
        if (n11 != 0) {
            object5 = a.a;
            ((a)object5).g(string2, null, null);
        }
        object5 = y0.c();
        object3 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$appWidgetManager;
        n9 = sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.$appWidgetId;
        object4 = new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2((AppWidgetManager)object3, n9, (RemoteViews)object8, null);
        sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.L$0 = null;
        sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.L$1 = null;
        sportSchedulePreviewWidgetProvider$Companion$updateWidget$1.label = n12;
        object8 = i.g((CoroutineContext)object5, (Function2)object4, sportSchedulePreviewWidgetProvider$Companion$updateWidget$1);
        if (object8 != object6) return Unit.a;
        return object6;
    }
}

