/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.widget.RemoteViews;
import com.transsion.mbwidget.PlayWidgetProvider;
import com.transsion.mbwidget.PlayWidgetProvider$Companion;
import com.transsion.mbwidget.PlayWidgetProvider$Companion$updateWidget$1$1;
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

final class PlayWidgetProvider$Companion$updateWidget$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    PlayWidgetProvider$Companion$updateWidget$1(int n8, Context context, AppWidgetManager appWidgetManager, Continuation continuation) {
        this.$appWidgetId = n8;
        this.$context = context;
        this.$appWidgetManager = appWidgetManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$appWidgetId;
        Context context = this.$context;
        AppWidgetManager appWidgetManager = this.$appWidgetManager;
        object = new PlayWidgetProvider$Companion$updateWidget$1(n8, context, appWidgetManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlayWidgetProvider$Companion$updateWidget$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlayWidgetProvider$Companion$updateWidget$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            int n8;
            Object object2;
            Object object3;
            int n9;
            Object object4;
            block6: {
                int n10;
                block2: {
                    block3: {
                        block4: {
                            object4 = IntrinsicsKt.f();
                            int n11 = this.label;
                            n9 = 2;
                            n10 = 1;
                            if (n11 == 0) break block2;
                            if (n11 == n10) break block3;
                            if (n11 != n9) break block4;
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
                int n12 = this.$appWidgetId;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("updateWidget: ");
                ((StringBuilder)object3).append(n12);
                object = this.$context.getPackageName();
                int n13 = R$layout.widget_subject_play_small;
                object3 = new RemoteViews((String)object, n13);
                object = PlayWidgetProvider.a;
                object2 = this.$context;
                n8 = this.$appWidgetId;
                this.L$0 = object3;
                this.label = n10;
                object = PlayWidgetProvider$Companion.a((PlayWidgetProvider$Companion)object, (Context)object2, (RemoteViews)object3, n8, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = y0.c();
            object2 = this.$appWidgetManager;
            n8 = this.$appWidgetId;
            PlayWidgetProvider$Companion$updateWidget$1$1 playWidgetProvider$Companion$updateWidget$1$1 = new PlayWidgetProvider$Companion$updateWidget$1$1((AppWidgetManager)object2, n8, (RemoteViews)object3, null);
            this.L$0 = null;
            this.label = n9;
            object = i.g((CoroutineContext)object, playWidgetProvider$Companion$updateWidget$1$1, this);
            if (object == object4) {
                return object4;
            }
        }
        return Unit.a;
    }
}

