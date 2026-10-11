package com.transsion.web.share;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.c;
import com.cloud.tmc.integration.utils.share.config.ShareConstant;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.tn.lib.widget.toast.core.h;
import com.transsion.web.R$string;
import com.transsion.web.fragment.WebFragmentV2;
import f.j;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kr.p;
import lg.a;
import org.json.JSONObject;

/* compiled from: source */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f70234a;

    /* renamed from: b  reason: collision with root package name */
    private final Function2 f70235b;

    /* renamed from: c  reason: collision with root package name */
    private b f70236c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f70237d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public long f70238e;

    /* renamed from: f  reason: collision with root package name */
    private final String f70239f = "fail";

    /* renamed from: g  reason: collision with root package name */
    private final String f70240g = "cancel";

    /* renamed from: h  reason: collision with root package name */
    private final String f70241h = NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS;

    /* renamed from: i  reason: collision with root package name */
    private final androidx.activity.result.a f70242i;

    /* renamed from: j  reason: collision with root package name */
    private String f70243j;

    /* compiled from: source */
    public static final class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f70244a;

        a(k kVar) {
            this.f70244a = kVar;
        }

        public /* synthetic */ void onCreate(u uVar) {
            e.a(this, uVar);
        }

        public /* synthetic */ void onDestroy(u uVar) {
            e.b(this, uVar);
        }

        public /* synthetic */ void onPause(u uVar) {
            e.c(this, uVar);
        }

        public void onResume(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.d(this, uVar);
            this.f70244a.f70238e = 0;
        }

        public /* synthetic */ void onStart(u uVar) {
            e.e(this, uVar);
        }

        public void onStop(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.f(this, uVar);
            if (!c.l()) {
                this.f70244a.f70238e = SystemClock.elapsedRealtime();
            }
        }
    }

    public k(Fragment fragment, Function2 function2) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(function2, "shareCallback");
        this.f70234a = fragment;
        this.f70235b = function2;
        j jVar = new j(this);
        this.f70242i = jVar;
        this.f70236c = fragment.registerForActivityResult(new j(), jVar);
        fragment.getLifecycle().a(new a(this));
        this.f70243j = "";
    }

    private final Intent f(Context context, String str, String str2, String str3) {
        String g11 = g(context, str2, str3);
        if (g11 == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(ShareConstant.SHARE_TYPE_TEXT);
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setPackage(g11);
        return intent;
    }

    private final String g(Context context, String str, String str2) {
        if (str != null && com.transsion.baseui.util.a.f52697a.c(context, str)) {
            return str;
        }
        if (str2 == null || !com.transsion.baseui.util.a.f52697a.c(context, str2)) {
            return null;
        }
        return str2;
    }

    /* access modifiers changed from: private */
    public static final Unit i(k kVar, boolean z10) {
        if (z10) {
            kVar.m(kVar.f70241h);
        } else {
            kVar.m(kVar.f70239f);
            h.f33286a.k(R$string.web_app_not_exist);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j(k kVar, boolean z10) {
        if (z10) {
            kVar.m(kVar.f70241h);
        } else {
            kVar.m(kVar.f70239f);
            h.f33286a.k(R$string.web_app_not_exist);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l(Context context, k kVar, String str, String str2, String str3) {
        Object obj;
        Unit unit;
        Intrinsics.h(str, "packageName");
        Intrinsics.h(str3, "txt");
        if (str.length() == 0) {
            ClipData newPlainText = ClipData.newPlainText("MovieBox", str3);
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(newPlainText);
            }
            h.f33286a.k(R$string.web_copied);
            kVar.m(kVar.f70241h);
        } else {
            Intent f11 = kVar.f(context, str3, str, str2);
            if (f11 == null) {
                h.f33286a.k(R$string.web_app_not_exist);
                kVar.m(kVar.f70239f);
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    b bVar = kVar.f70236c;
                    if (bVar != null) {
                        bVar.a(f11);
                        unit = Unit.f74408a;
                    } else {
                        unit = null;
                    }
                    obj = Result.m1constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                if (Result.m4exceptionOrNullimpl(obj) != null) {
                    kVar.m(kVar.f70239f);
                    obj = Unit.f74408a;
                }
                Unit unit2 = (Unit) obj;
            }
        }
        return Unit.f74408a;
    }

    private final void m(String str) {
        this.f70235b.invoke(this.f70243j, str);
    }

    /* access modifiers changed from: private */
    public static final void n(k kVar, ActivityResult activityResult) {
        String str;
        Intrinsics.h(activityResult, "activityResult");
        try {
            if (kVar.f70237d) {
                int resultCode = activityResult.getResultCode();
                if (resultCode == -1) {
                    str = kVar.f70241h;
                } else if (resultCode != 0) {
                    str = kVar.f70239f;
                } else {
                    h.f33286a.k(com.transsion.share.R$string.cancel);
                    str = kVar.f70240g;
                }
            } else {
                if (kVar.f70238e != 0) {
                    if (SystemClock.elapsedRealtime() - kVar.f70238e >= 1500) {
                        str = kVar.f70241h;
                    }
                }
                a.C0299a aVar = lg.a.f27369a;
                String a11 = WebFragmentV2.A.a();
                Intrinsics.g(a11, "<get-TAG>(...)");
                long j11 = kVar.f70238e;
                a.C0299a.f(aVar, a11, "操作太快了 leaveVskitTime:" + j11, false, 4, (Object) null);
                str = kVar.f70239f;
            }
            a.C0299a aVar2 = lg.a.f27369a;
            String a12 = WebFragmentV2.A.a();
            Intrinsics.g(a12, "<get-TAG>(...)");
            int resultCode2 = activityResult.getResultCode();
            a.C0299a.f(aVar2, a12, "shareResultActivityResultCallback:" + str + "  ----  " + resultCode2, false, 4, (Object) null);
            kVar.m(str);
        } catch (Exception unused) {
        }
    }

    public final void h(Activity activity, String str, String str2) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("packageName");
        String optString2 = jSONObject.optString("txt");
        this.f70243j = str2;
        Context context = this.f70234a.getContext();
        if (context != null) {
            if (Intrinsics.c(optString, "copyLink")) {
                ClipData newPlainText = ClipData.newPlainText("MovieBox", optString2);
                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(newPlainText);
                }
                h.f33286a.k(R$string.web_copied);
                m(this.f70241h);
            } else if (optString == null || optString.length() == 0) {
                m("0");
            } else if (TextUtils.equals(optString, "com.whatsapp")) {
                p pVar = p.f75606a;
                Intrinsics.e(optString2);
                pVar.d(activity, optString2, new h(this));
            } else if (TextUtils.equals(optString, "org.telegram.messenger")) {
                p pVar2 = p.f75606a;
                Intrinsics.e(optString2);
                pVar2.c(activity, optString2, new i(this));
            }
        }
    }

    public final void k(String str, String str2, FragmentManager fragmentManager) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        Intrinsics.h(fragmentManager, "fragmentManager");
        this.f70243j = str2;
        Context context = this.f70234a.getContext();
        if (context != null) {
            try {
                if (fragmentManager.k0("WebShareDialog") == null) {
                    WebShareDialog a11 = WebShareDialog.f70207g.a(str);
                    a11.r0(new g(context, this));
                    a11.show(fragmentManager, "WebShareDialog");
                }
            } catch (Exception unused) {
                m(this.f70239f);
            }
        }
    }
}
