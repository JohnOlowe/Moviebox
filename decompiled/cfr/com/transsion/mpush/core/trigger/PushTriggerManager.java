/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.bytedance.sdk.openadsdk.core.settings.a;
import com.transsion.mpush.core.trigger.PushTriggerManager$handleBroadcastAction$1;
import com.transsion.mpush.core.trigger.PushTriggerReceiver;
import com.transsion.mpush.core.trigger.b;
import com.transsion.mpush.core.trigger.c;
import com.transsion.mpush.core.trigger.d;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class PushTriggerManager {
    public static final PushTriggerManager a;
    private static n0 b;
    private static AtomicBoolean c;
    private static PushTriggerReceiver d;
    private static b e;
    private static Context f;

    static {
        Object object = new PushTriggerManager();
        a = object;
        object = l2.b(null, 1, null);
        i0 i02 = y0.a();
        b = o0.a(object.plus(i02));
        c = object = new AtomicBoolean(false);
    }

    private PushTriggerManager() {
    }

    public static /* synthetic */ Unit a(String string2) {
        return PushTriggerManager.e(string2);
    }

    public static /* synthetic */ Unit b() {
        return PushTriggerManager.f();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void c(String string2) {
        a$a a$a = lg.a.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u6536\u5230\u7cfb\u7edf\u5e7f\u64ad\uff0c\u52a8\u4f5c\uff1a");
        ((StringBuilder)object).append(string2);
        String[] stringArray = ((StringBuilder)object).toString();
        int n8 = 4;
        String string3 = "M_PUSH_SDK";
        object = a$a;
        a$a.l(a$a, string3, (String)stringArray, false, n8, null);
        int n9 = string2.hashCode();
        int n10 = -1454123155;
        if (n9 != n10) {
            n10 = 823795052;
            if (!(n9 != n10 ? n9 != (n10 = 833559602) || (n9 = (int)(string2.equals(object = "android.intent.action.USER_UNLOCKED") ? 1 : 0)) == 0 : (n9 = (int)(string2.equals(object = "android.intent.action.USER_PRESENT") ? 1 : 0)) == 0)) {
                stringArray = new String[]{"\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u68c0\u6d4b\u5230\u89e3\u9501\u4e8b\u4ef6\uff0c\u5ef6\u8fdf2\u79d2\u540e\u89e6\u53d1"};
                n8 = 4;
                string3 = "M_PUSH_SDK";
                object = a$a;
                a$a.r(a$a, string3, stringArray, false, n8, null);
                n0 n02 = b;
                string2 = null;
                PushTriggerManager$handleBroadcastAction$1 pushTriggerManager$handleBroadcastAction$1 = new PushTriggerManager$handleBroadcastAction$1(null);
                int n11 = 3;
                i.d(n02, null, null, pushTriggerManager$handleBroadcastAction$1, n11, null);
                return;
            }
        } else {
            object = "android.intent.action.SCREEN_ON";
            n9 = string2.equals(object) ? 1 : 0;
            if (n9 != 0) {
                stringArray = new String[]{"\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u68c0\u6d4b\u5230\u4eae\u5c4f\u4e8b\u4ef6\uff0c\u89e6\u53d1\u63a8\u9001\u68c0\u6d4b"};
                n8 = 4;
                string3 = "M_PUSH_SDK";
                object = a$a;
                a$a.r(a$a, string3, stringArray, false, n8, null);
                string2 = "\u4eae\u5c4f";
                n9 = 1;
                this.g(string2, n9);
                return;
            }
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u5ffd\u7565\u672a\u77e5\u7684\u5e7f\u64ad\u52a8\u4f5c\uff1a");
        ((StringBuilder)object).append(string2);
        stringArray = ((StringBuilder)object).toString();
        n8 = 4;
        string3 = "M_PUSH_SDK";
        object = a$a;
        a$a.f(a$a, string3, (String)stringArray, false, n8, null);
    }

    private static final Unit e(String string2) {
        Intrinsics.h(string2, "action");
        a.c(string2);
        return Unit.a;
    }

    private static final Unit f() {
        a.g("\u7f51\u7edc\u53ef\u7528", 3);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(Context object) {
        block6: {
            String[] stringArray;
            String string2;
            Object object2;
            int n8;
            int n9;
            Object object3;
            Object object4;
            block7: {
                Throwable throwable2;
                block5: {
                    block4: {
                        int n10;
                        block3: {
                            Intrinsics.h(object, "context");
                            object4 = c;
                            int n11 = 0;
                            object3 = null;
                            int n12 = 1;
                            boolean bl = ((AtomicBoolean)object4).compareAndSet(false, n12 != 0);
                            if (!bl) break block6;
                            f = ((Context)object).getApplicationContext();
                            object3 = lg.a.a;
                            n9 = 4;
                            n8 = 0;
                            object2 = "M_PUSH_SDK";
                            string2 = "\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u5f00\u59cb\u521d\u59cb\u5316PushTriggerManager";
                            stringArray = null;
                            a$a.l((a$a)object3, (String)object2, string2, false, n9, null);
                            object3 = new c();
                            d = object4 = new PushTriggerReceiver((Function1)object3);
                            object4 = new IntentFilter();
                            ((IntentFilter)object4).addAction("android.intent.action.SCREEN_ON");
                            object3 = "android.intent.action.USER_PRESENT";
                            ((IntentFilter)object4).addAction((String)object3);
                            n11 = Build.VERSION.SDK_INT;
                            n12 = 24;
                            if (n11 >= n12) {
                                object2 = "android.intent.action.USER_UNLOCKED";
                                ((IntentFilter)object4).addAction((String)object2);
                            }
                            try {
                                object2 = Result.Companion;
                                n12 = 33;
                                n10 = 2;
                                if (n11 < n12) break block3;
                                object3 = ((Context)object).getApplicationContext();
                                object2 = d;
                                object4 = com.bytedance.sdk.openadsdk.core.settings.a.a((Context)object3, (BroadcastReceiver)object2, (IntentFilter)object4, n10);
                                break block4;
                            }
                            catch (Throwable throwable2) {
                                break block5;
                            }
                        }
                        object3 = ((Context)object).getApplicationContext();
                        object2 = d;
                        object4 = androidx.core.content.b.registerReceiver((Context)object3, (BroadcastReceiver)object2, (IntentFilter)object4, n10);
                    }
                    Result.constructor-impl(object4);
                    break block7;
                }
                object3 = Result.Companion;
                object4 = ResultKt.a(throwable2);
                Result.constructor-impl(object4);
            }
            object = ((Context)object).getApplicationContext();
            Intrinsics.g(object, "getApplicationContext(...)");
            object3 = new d();
            e = object4 = new b((Context)object, (Function0)object3);
            ((b)object4).e();
            object2 = lg.a.a;
            object = "\u3010\u89e6\u53d1\u7ba1\u7406\u3011PushTriggerManager\u521d\u59cb\u5316\u6210\u529f\uff0c\u5e7f\u64ad\u63a5\u6536\u5668\u548c\u7f51\u7edc\u76d1\u542c\u5668\u5df2\u6ce8\u518c";
            stringArray = new String[]{object};
            n8 = 4;
            string2 = "M_PUSH_SDK";
            n9 = 0;
            a$a.r((a$a)object2, string2, stringArray, false, n8, null);
        }
    }

    public final void g(String string2, int n8) {
        Intrinsics.h(string2, "reason");
        Serializable serializable = c;
        boolean bl = ((AtomicBoolean)serializable).get();
        if (!bl) {
            a$a.f(lg.a.a, "M_PUSH_SDK", "\u3010\u89e6\u53d1\u7ba1\u7406\u3011triggerPull \u5ffd\u7565\uff1aSDK \u672a\u521d\u59cb\u5316\u6216\u5df2\u9500\u6bc1", false, 4, null);
            return;
        }
        a$a a$a = lg.a.a;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u89e6\u53d1\u63a8\u9001\u62c9\u53d6\uff0c\u539f\u56e0\uff1a");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append("\uff0c\u89e6\u53d1\u6e90\uff1a");
        ((StringBuilder)serializable).append(n8);
        string2 = ((StringBuilder)serializable).toString();
        String[] stringArray = new String[]{string2};
        a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
        ln.a.a.m(n8);
    }
}

