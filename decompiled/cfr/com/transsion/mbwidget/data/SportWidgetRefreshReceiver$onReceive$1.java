/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion;
import com.transsion.mbwidget.data.SportWidgetRefreshReceiver$onReceive$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class SportWidgetRefreshReceiver$onReceive$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
    int label;

    SportWidgetRefreshReceiver$onReceive$1(Context context, BroadcastReceiver.PendingResult pendingResult, Continuation continuation) {
        this.$ctx = context;
        this.$pendingResult = pendingResult;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$ctx;
        BroadcastReceiver.PendingResult pendingResult = this.$pendingResult;
        object = new SportWidgetRefreshReceiver$onReceive$1(context, pendingResult, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportWidgetRefreshReceiver$onReceive$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportWidgetRefreshReceiver$onReceive$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block11: {
            block10: {
                String string2 = "SportWidget";
                IntrinsicsKt.f();
                int n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                boolean bl = true;
                try {
                    Object object2 = a.a;
                    long l8 = System.currentTimeMillis();
                    Object object3 = new StringBuilder();
                    Object object4 = "SportWidgetRefreshReceiver: alarm fired at ";
                    ((StringBuilder)object3).append((String)object4);
                    ((StringBuilder)object3).append(l8);
                    Object object5 = ((StringBuilder)object3).toString();
                    ((a$a)object2).c(string2, (String)object5, bl);
                    Object object6 = null;
                    object5 = new SportWidgetRefreshReceiver$onReceive$1$1(null);
                    i.f(null, (Function2)object5, bl ? 1 : 0, null);
                    object5 = this.$ctx;
                    object5 = AppWidgetManager.getInstance((Context)object5);
                    object3 = this.$ctx;
                    object4 = SportSchedulePreviewWidgetProvider.class;
                    object6 = new ComponentName((Context)object3, (Class<?>)object4);
                    object6 = ((AppWidgetManager)object5).getAppWidgetIds((ComponentName)object6);
                    Intrinsics.e(object6);
                    boolean bl2 = ((Object)object6).length;
                    boolean bl3 = false;
                    object4 = null;
                    if (!bl2) {
                        bl2 = bl;
                    } else {
                        bl2 = false;
                        object3 = null;
                    }
                    if (!bl2) {
                        object2 = this.$ctx;
                        bl2 = ((Object)object6).length;
                        while (bl3 < bl2) {
                            Object object7 = object6[bl3];
                            SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion = SportSchedulePreviewWidgetProvider.a;
                            Intrinsics.e(object2);
                            Intrinsics.e(object5);
                            sportSchedulePreviewWidgetProvider$Companion.q((Context)object2, (AppWidgetManager)object5, (int)object7, bl);
                            bl3 += 1;
                        }
                        object2 = a.a;
                        int n9 = ((Object)object6).length;
                        object6 = new StringBuilder();
                        object3 = "SportWidgetRefreshReceiver: refreshed ";
                        ((StringBuilder)object6).append((String)object3);
                        ((StringBuilder)object6).append(n9);
                        object5 = " sport widget(s)";
                        ((StringBuilder)object6).append((String)object5);
                        object5 = ((StringBuilder)object6).toString();
                        ((a$a)object2).c(string2, (String)object5, bl);
                        break block10;
                    } else {
                        object5 = "SportWidgetRefreshReceiver: no sport widget instance, skip";
                        ((a$a)object2).c(string2, (String)object5, bl);
                    }
                    break block10;
                }
                catch (Throwable throwable2) {
                    break block11;
                }
                catch (Exception exception) {}
                a$a a$a = a.a;
                String string3 = "SportWidget";
                Object object8 = exception.getMessage();
                CharSequence charSequence = new StringBuilder();
                Object object9 = "SportWidgetRefreshReceiver error: ";
                charSequence.append((String)object9);
                charSequence.append((String)object8);
                charSequence = charSequence.toString();
                int n10 = 8;
                boolean bl4 = false;
                object8 = a$a;
                object9 = exception;
                a$a.k(a$a, string3, (String)charSequence, exception, false, n10, null);
                String string4 = exception.getMessage();
                object8 = new StringBuilder();
                string3 = "SportWidgetRefreshReceiver FAILED: ";
                ((StringBuilder)object8).append(string3);
                ((StringBuilder)object8).append(string4);
                string4 = ((StringBuilder)object8).toString();
                a$a.c(string2, string4, bl);
            }
            object = this.$pendingResult;
            ((BroadcastReceiver.PendingResult)object).finish();
            return Unit.a;
        }
        this.$pendingResult.finish();
        throw throwable2;
    }
}

