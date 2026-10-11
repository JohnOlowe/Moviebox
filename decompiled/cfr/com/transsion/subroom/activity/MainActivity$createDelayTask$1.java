/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.thread.b;
import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.x;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.version.update.UpdateManager;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;
import vj.d;

final class MainActivity$createDelayTask$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MainActivity this$0;

    MainActivity$createDelayTask$1(MainActivity mainActivity, Continuation continuation) {
        this.this$0 = mainActivity;
        super(2, continuation);
    }

    public static /* synthetic */ void a() {
        MainActivity$createDelayTask$1.d();
    }

    private static final void d() {
        DownloadNotificationUtils.a.G();
    }

    public final Continuation create(Object object, Continuation continuation) {
        MainActivity mainActivity = this.this$0;
        object = new MainActivity$createDelayTask$1(mainActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MainActivity$createDelayTask$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainActivity$createDelayTask$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        block8: {
            int n8;
            String string2;
            String string3;
            String string4;
            Object object3;
            boolean bl;
            boolean bl2;
            block9: {
                boolean bl3;
                block10: {
                    block4: {
                        block5: {
                            block6: {
                                block7: {
                                    object2 = IntrinsicsKt.f();
                                    boolean bl4 = this.label;
                                    bl2 = 3 != 0;
                                    bl3 = 2 != 0;
                                    bl = true;
                                    if (!bl4) break block4;
                                    if (bl4 == bl) break block5;
                                    if (bl4 == bl3) break block6;
                                    if (bl4 != bl2) break block7;
                                    ResultKt.b(object);
                                    break block8;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block9;
                        }
                        ResultKt.b(object);
                        break block10;
                    }
                    ResultKt.b(object);
                    this.label = bl;
                    long l8 = 2000L;
                    object = u0.a(l8, this);
                    if (object == object2) {
                        return object2;
                    }
                }
                UpdateManager updateManager = UpdateManager.f.a();
                object3 = this.this$0;
                this.label = bl3;
                string4 = "main_page";
                string3 = "wefeed-mobile-bff";
                string2 = "";
                n8 = 0;
                int n9 = 16;
                object = UpdateManager.j(updateManager, (Activity)object3, string4, string3, string2, false, this, n9, null);
                if (object == object2) {
                    return object2;
                }
            }
            object = (Boolean)object;
            boolean bl5 = (Boolean)object;
            if (bl5) {
                object = new UpdateResultEvent(bl);
                FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                String string5 = UpdateResultEvent.class.getName();
                String string6 = "getName(...)";
                Intrinsics.g(string5, string6);
                long l9 = 0L;
                flowEventBus.postEvent(string5, object, l9);
                object3 = a.a;
                n8 = 4;
                string4 = "update";
                string3 = "NeedUpdate";
                string2 = null;
                a$a.f((a$a)object3, string4, string3, false, n8, null);
            }
            this.label = bl2;
            long l10 = 5000L;
            object = u0.a(l10, this);
            if (object == object2) {
                return object2;
            }
        }
        object = b.a;
        object2 = new x();
        ((b)object).a((Runnable)object2);
        object = FBSender.a;
        object2 = this.this$0.getApplication();
        Intrinsics.g(object2, "getApplication(...)");
        ((FBSender)object).j((Application)object2);
        object = d.a;
        object2 = Utils.a();
        Intrinsics.g(object2, "getApp(...)");
        ((d)object).g((Context)object2);
        return Unit.a;
    }
}

