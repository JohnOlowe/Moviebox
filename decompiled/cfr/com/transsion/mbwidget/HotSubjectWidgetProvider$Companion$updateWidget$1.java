/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$updateWidget$1$1;
import com.transsion.mbwidget.R$layout;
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
import lg.a;
import lg.a$a;

final class HotSubjectWidgetProvider$Companion$updateWidget$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $refreshId;
    Object L$0;
    int label;

    HotSubjectWidgetProvider$Companion$updateWidget$1(int n8, String string2, Context context, AppWidgetManager appWidgetManager, Continuation continuation) {
        this.$appWidgetId = n8;
        this.$refreshId = string2;
        this.$context = context;
        this.$appWidgetManager = appWidgetManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$appWidgetId;
        String string2 = this.$refreshId;
        Context context = this.$context;
        AppWidgetManager appWidgetManager = this.$appWidgetManager;
        object = new HotSubjectWidgetProvider$Companion$updateWidget$1(n8, string2, context, appWidgetManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HotSubjectWidgetProvider$Companion$updateWidget$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HotSubjectWidgetProvider$Companion$updateWidget$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Context context;
            Object object2;
            Object object3;
            int n8;
            Object object4;
            block6: {
                int n9;
                int n10;
                block2: {
                    block3: {
                        block4: {
                            object4 = IntrinsicsKt.f();
                            n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object3 = (RemoteViews)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = a.a;
                n10 = this.$appWidgetId;
                object2 = this.$refreshId;
                Object object5 = new StringBuilder();
                ((StringBuilder)object5).append("HotSubjectWidgetProvider-updateWidget: ");
                ((StringBuilder)object5).append(n10);
                ((StringBuilder)object5).append(" -refreshId:");
                ((StringBuilder)object5).append((String)object2);
                object3 = ((StringBuilder)object5).toString();
                object2 = "DeskWidget_";
                ((a$a)object).c((String)object2, (String)object3, n9 != 0);
                object = this.$context.getPackageName();
                int n11 = R$layout.widget_subject_big;
                object3 = new RemoteViews((String)object, n11);
                object5 = HotSubjectWidgetProvider.a;
                context = this.$context;
                int n12 = this.$appWidgetId;
                String string2 = this.$refreshId;
                this.L$0 = object3;
                this.label = n9;
                object = HotSubjectWidgetProvider$Companion.a((HotSubjectWidgetProvider$Companion)object5, context, (RemoteViews)object3, n12, string2, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = y0.c();
            object2 = this.$appWidgetManager;
            int n13 = this.$appWidgetId;
            context = null;
            HotSubjectWidgetProvider$Companion$updateWidget$1$1 hotSubjectWidgetProvider$Companion$updateWidget$1$1 = new HotSubjectWidgetProvider$Companion$updateWidget$1$1((AppWidgetManager)object2, n13, (RemoteViews)object3, null);
            this.L$0 = null;
            this.label = n8;
            object = i.g((CoroutineContext)object, hotSubjectWidgetProvider$Companion$updateWidget$1$1, this);
            if (object == object4) {
                return object4;
            }
        }
        return Unit.a;
    }
}

