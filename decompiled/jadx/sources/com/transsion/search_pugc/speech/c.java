package com.transsion.search_pugc.speech;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.report.launch.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: c  reason: collision with root package name */
    public static final a f64727c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Function0 f64728a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64729b = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final String c() {
        String simpleName = c.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final Handler d() {
        return (Handler) this.f64729b.getValue();
    }

    private final SpeechRecognizer f(Context context) {
        f fVar = f.f64732a;
        String c11 = c();
        String str = Build.MODEL;
        fVar.a(c11 + " --> getSpeechRecognizerOneParameterStrategy() --> deviceModel = " + str + " --> 采用第一种策略");
        return SpeechRecognizer.createSpeechRecognizer(context);
    }

    private final SpeechRecognizer g(Context context) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            f fVar = f.f64732a;
            String c11 = c();
            String str = Build.MODEL;
            fVar.a(c11 + " --> deviceModel = " + str + " --> 采用第二种策略");
            List<ResolveInfo> queryIntentServices = Utils.a().getPackageManager().queryIntentServices(new Intent("android.speech.RecognitionService"), 0);
            Intrinsics.g(queryIntentServices, "queryIntentServices(...)");
            ResolveInfo resolveInfo = queryIntentServices.get(0);
            String c12 = c();
            String str2 = resolveInfo.serviceInfo.packageName;
            fVar.a(c12 + " --> getSpeechRecognizerTwoParameterStrategy() --> packageName = " + str2 + " --> name = info.serviceInfo.name --> info = " + resolveInfo + " --> deviceModel = " + str);
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            obj = Result.m1constructorimpl(SpeechRecognizer.createSpeechRecognizer(context, new ComponentName(serviceInfo.packageName, serviceInfo.name)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = null;
        }
        return (SpeechRecognizer) obj;
    }

    /* access modifiers changed from: private */
    public static final Handler h() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final void l(c cVar) {
        b.f1681a.b().putString("initialize_strategy", "initialize_two");
        f fVar = f.f64732a;
        String c11 = cVar.c();
        fVar.a(c11 + " --> startListening() --> 标记当前不支持第一种策略 --> 回调给场景重新加载对象");
        Function0 function0 = cVar.f64728a;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
        q.f64745a.f();
    }

    public final SpeechRecognizer e(Context context) {
        b bVar = b.f1681a;
        if (!TextUtils.isEmpty(bVar.b().getString("initialize_one_affirm", ""))) {
            f fVar = f.f64732a;
            String c11 = c();
            fVar.a(c11 + " --> getSpeechRecognizer() --> 确定了支持第一种策略，直接返回");
            return f(context);
        } else if (TextUtils.equals("TECNO AC8", Build.MODEL)) {
            return g(context);
        } else {
            String string = bVar.b().getString("initialize_strategy", "initialize_one");
            if (Intrinsics.c(string, "initialize_one")) {
                return f(context);
            }
            if (Intrinsics.c(string, "initialize_two")) {
                return g(context);
            }
            return f(context);
        }
    }

    public final void i() {
        d().removeCallbacksAndMessages((Object) null);
        f fVar = f.f64732a;
        String c11 = c();
        fVar.a(c11 + " --> onReadyForSpeech() --> 当前策略起作用了");
        b.f1681a.b().putString("initialize_strategy_affirm", "initialize_one_affirm");
    }

    public final void j(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f64728a = function0;
    }

    public final void k() {
        if (TextUtils.equals(b.f1681a.b().getString("initialize_strategy", "initialize_one"), "initialize_two")) {
            f fVar = f.f64732a;
            String c11 = c();
            fVar.a(c11 + " --> startListening() --> 当前策略已经是第二种策略了");
            return;
        }
        d().removeCallbacksAndMessages((Object) null);
        d().postDelayed(new b(this), 3000);
        f fVar2 = f.f64732a;
        String c12 = c();
        fVar2.a(c12 + " --> startListening() --> 开启倒计时");
    }
}
