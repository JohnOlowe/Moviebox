/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.search_pugc.speech.a;
import com.transsion.search_pugc.speech.b;
import com.transsion.search_pugc.speech.c$a;
import com.transsion.search_pugc.speech.f;
import com.transsion.search_pugc.speech.q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    public static final c$a c;
    private Function0 a;
    private final Lazy b;

    static {
        c$a c$a;
        c = c$a = new c$a(null);
    }

    public c() {
        Object object = new a();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void a(c c9) {
        com.transsion.search_pugc.speech.c.l(c9);
    }

    public static /* synthetic */ Handler b() {
        return com.transsion.search_pugc.speech.c.h();
    }

    private final String c() {
        String string2 = c.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final Handler d() {
        return (Handler)this.b.getValue();
    }

    private final SpeechRecognizer f(Context context) {
        f f9 = f.a;
        String string2 = this.c();
        String string3 = Build.MODEL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> getSpeechRecognizerOneParameterStrategy() --> deviceModel = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> \u91c7\u7528\u7b2c\u4e00\u79cd\u7b56\u7565");
        string2 = stringBuilder.toString();
        f9.a(string2);
        return SpeechRecognizer.createSpeechRecognizer(context);
    }

    private final SpeechRecognizer g(Context object) {
        Object object2 = " --> deviceModel = ";
        Object object3 = Result.Companion;
        object3 = f.a;
        Object object4 = this.c();
        String string2 = Build.MODEL;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append((String)object2);
        ((StringBuilder)object5).append(string2);
        object4 = " --> \u91c7\u7528\u7b2c\u4e8c\u79cd\u7b56\u7565";
        ((StringBuilder)object5).append((String)object4);
        object4 = ((StringBuilder)object5).toString();
        ((f)object3).a((String)object4);
        object4 = Utils.a();
        object4 = ((Context)object4).getPackageManager();
        Object object6 = "android.speech.RecognitionService";
        object5 = new Intent((String)object6);
        object6 = null;
        object4 = ((PackageManager)object4).queryIntentServices((Intent)object5, 0);
        object5 = "queryIntentServices(...)";
        Intrinsics.g(object4, (String)object5);
        object4 = object4.get(0);
        object4 = (ResolveInfo)object4;
        object5 = this.c();
        object6 = ((ResolveInfo)object4).serviceInfo;
        object6 = ((ServiceInfo)object6).packageName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object5);
        object5 = " --> getSpeechRecognizerTwoParameterStrategy() --> packageName = ";
        stringBuilder.append((String)object5);
        stringBuilder.append((String)object6);
        object5 = " --> name = info.serviceInfo.name --> info = ";
        stringBuilder.append((String)object5);
        stringBuilder.append(object4);
        stringBuilder.append((String)object2);
        stringBuilder.append(string2);
        object2 = stringBuilder.toString();
        ((f)object3).a((String)object2);
        object3 = ((ResolveInfo)object4).serviceInfo;
        object4 = ((ServiceInfo)object3).packageName;
        object3 = ((ServiceInfo)object3).name;
        object2 = new ComponentName((String)object4, (String)object3);
        object = SpeechRecognizer.createSpeechRecognizer((Context)object, (ComponentName)object2);
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            object = null;
        }
        return (SpeechRecognizer)object;
    }

    private static final Handler h() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final void l(c object) {
        com.transsion.baselib.report.launch.b.a.b().putString("initialize_strategy", "initialize_two");
        f f9 = f.a;
        String string2 = ((c)object).c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> startListening() --> \u6807\u8bb0\u5f53\u524d\u4e0d\u652f\u6301\u7b2c\u4e00\u79cd\u7b56\u7565 --> \u56de\u8c03\u7ed9\u573a\u666f\u91cd\u65b0\u52a0\u8f7d\u5bf9\u8c61");
        string2 = stringBuilder.toString();
        f9.a(string2);
        object = ((c)object).a;
        if (object != null) {
            object = (Unit)object.invoke();
        }
        q.a.f();
    }

    public final SpeechRecognizer e(Context object) {
        boolean bl;
        Object object2 = com.transsion.baselib.report.launch.b.a;
        Object object3 = ((com.transsion.baselib.report.launch.b)object2).b();
        CharSequence charSequence = "initialize_one_affirm";
        String string2 = "";
        boolean bl2 = TextUtils.isEmpty((CharSequence)(object3 = ((MMKV)object3).getString((String)charSequence, string2)));
        if (!bl2) {
            object2 = f.a;
            object3 = this.c();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(" --> getSpeechRecognizer() --> \u786e\u5b9a\u4e86\u652f\u6301\u7b2c\u4e00\u79cd\u7b56\u7565\uff0c\u76f4\u63a5\u8fd4\u56de");
            object3 = ((StringBuilder)charSequence).toString();
            ((f)object2).a((String)object3);
            return this.f((Context)object);
        }
        object3 = "TECNO AC8";
        charSequence = Build.MODEL;
        bl2 = TextUtils.equals((CharSequence)object3, charSequence);
        if (bl2) {
            return this.g((Context)object);
        }
        object2 = ((com.transsion.baselib.report.launch.b)object2).b();
        object3 = "initialize_strategy";
        charSequence = "initialize_one";
        bl2 = Intrinsics.c(object2 = ((MMKV)object2).getString((String)object3, (String)charSequence), charSequence);
        object = bl2 ? this.f((Context)object) : ((bl = Intrinsics.c(object2, object3 = "initialize_two")) ? this.g((Context)object) : this.f((Context)object));
        return object;
    }

    public final void i() {
        this.d().removeCallbacksAndMessages(null);
        f f9 = f.a;
        String string2 = this.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onReadyForSpeech() --> \u5f53\u524d\u7b56\u7565\u8d77\u4f5c\u7528\u4e86");
        string2 = stringBuilder.toString();
        f9.a(string2);
        com.transsion.baselib.report.launch.b.a.b().putString("initialize_strategy_affirm", "initialize_one_affirm");
    }

    public final void j(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.a = function0;
    }

    public final void k() {
        Object object;
        Object object2 = com.transsion.baselib.report.launch.b.a.b();
        CharSequence charSequence = "initialize_one";
        boolean bl = TextUtils.equals((CharSequence)(object2 = ((MMKV)object2).getString("initialize_strategy", (String)charSequence)), (CharSequence)(object = "initialize_two"));
        if (bl) {
            object2 = f.a;
            object = this.c();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(" --> startListening() --> \u5f53\u524d\u7b56\u7565\u5df2\u7ecf\u662f\u7b2c\u4e8c\u79cd\u7b56\u7565\u4e86");
            object = ((StringBuilder)charSequence).toString();
            ((f)object2).a((String)object);
            return;
        }
        this.d().removeCallbacksAndMessages(null);
        object2 = this.d();
        object = new b(this);
        ((Handler)object2).postDelayed((Runnable)object, 3000L);
        object2 = f.a;
        object = this.c();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(" --> startListening() --> \u5f00\u542f\u5012\u8ba1\u65f6");
        object = ((StringBuilder)charSequence).toString();
        ((f)object2).a((String)object);
    }
}

