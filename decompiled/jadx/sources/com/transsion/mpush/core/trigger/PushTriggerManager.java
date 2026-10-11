package com.transsion.mpush.core.trigger;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.core.content.b;
import com.cloud.tmc.integration.event.EventConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class PushTriggerManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PushTriggerManager f56483a = new PushTriggerManager();

    /* renamed from: b  reason: collision with root package name */
    private static n0 f56484b = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.a()));

    /* renamed from: c  reason: collision with root package name */
    private static AtomicBoolean f56485c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    private static PushTriggerReceiver f56486d;

    /* renamed from: e  reason: collision with root package name */
    private static b f56487e;

    /* renamed from: f  reason: collision with root package name */
    private static Context f56488f;

    private PushTriggerManager() {
    }

    private final void c(String str) {
        a.C0299a aVar = a.f27369a;
        a.C0299a.l(aVar, "M_PUSH_SDK", "【触发管理】收到系统广播，动作：" + str, false, 4, (Object) null);
        int hashCode = str.hashCode();
        if (hashCode != -1454123155) {
            if (hashCode == 823795052 ? str.equals("android.intent.action.USER_PRESENT") : hashCode == 833559602 && str.equals("android.intent.action.USER_UNLOCKED")) {
                a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【触发管理】检测到解锁事件，延迟2秒后触发"}, false, 4, (Object) null);
                t1 unused = k.d(f56484b, (CoroutineContext) null, (CoroutineStart) null, new PushTriggerManager$handleBroadcastAction$1((Continuation<? super PushTriggerManager$handleBroadcastAction$1>) null), 3, (Object) null);
                return;
            }
        } else if (str.equals("android.intent.action.SCREEN_ON")) {
            a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【触发管理】检测到亮屏事件，触发推送检测"}, false, 4, (Object) null);
            g("亮屏", 1);
            return;
        }
        a.C0299a.f(aVar, "M_PUSH_SDK", "【触发管理】忽略未知的广播动作：" + str, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit e(String str) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        f56483a.c(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f() {
        f56483a.g("网络可用", 3);
        return Unit.f74408a;
    }

    public final void d(Context context) {
        Intent intent;
        Intrinsics.h(context, "context");
        if (f56485c.compareAndSet(false, true)) {
            f56488f = context.getApplicationContext();
            a.C0299a.l(a.f27369a, "M_PUSH_SDK", "【触发管理】开始初始化PushTriggerManager", false, 4, (Object) null);
            f56486d = new PushTriggerReceiver(new c());
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24) {
                intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            }
            try {
                Result.Companion companion = Result.Companion;
                if (i11 >= 33) {
                    intent = context.getApplicationContext().registerReceiver(f56486d, intentFilter, 2);
                } else {
                    intent = b.registerReceiver(context.getApplicationContext(), f56486d, intentFilter, 2);
                }
                Result.m1constructorimpl(intent);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            b bVar = new b(applicationContext, new d());
            f56487e = bVar;
            bVar.e();
            a.C0299a.r(a.f27369a, "M_PUSH_SDK", new String[]{"【触发管理】PushTriggerManager初始化成功，广播接收器和网络监听器已注册"}, false, 4, (Object) null);
        }
    }

    public final void g(String str, int i11) {
        Intrinsics.h(str, "reason");
        if (!f56485c.get()) {
            a.C0299a.f(a.f27369a, "M_PUSH_SDK", "【触发管理】triggerPull 忽略：SDK 未初始化或已销毁", false, 4, (Object) null);
            return;
        }
        a.C0299a aVar = a.f27369a;
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【触发管理】触发推送拉取，原因：" + str + "，触发源：" + i11}, false, 4, (Object) null);
        ln.a.f62636a.m(i11);
    }
}
