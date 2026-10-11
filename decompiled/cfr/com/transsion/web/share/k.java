/*
 * Decompiled with CFR 0.152.
 */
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
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.web.R$string;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.share.WebShareDialog;
import com.transsion.web.share.WebShareDialog$a;
import com.transsion.web.share.g;
import com.transsion.web.share.h;
import com.transsion.web.share.i;
import com.transsion.web.share.j;
import com.transsion.web.share.k$a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kr.p;
import lg.a$a;
import org.json.JSONObject;

public final class k {
    private final Fragment a;
    private final Function2 b;
    private b c;
    private boolean d;
    private long e;
    private final String f;
    private final String g;
    private final String h;
    private final androidx.activity.result.a i;
    private String j;

    public k(Fragment object, Function2 object2) {
        Intrinsics.h(object, "fragment");
        Intrinsics.h(object2, "shareCallback");
        this.a = object;
        this.b = object2;
        this.f = "fail";
        this.g = "cancel";
        this.h = "success";
        this.i = object2 = new j(this);
        f.j j8 = new f.j();
        this.c = object2 = ((Fragment)object).registerForActivityResult(j8, (androidx.activity.result.a)object2);
        object = ((Fragment)object).getLifecycle();
        object2 = new k$a(this);
        ((Lifecycle)object).a((t)object2);
        this.j = "";
    }

    public static /* synthetic */ Unit a(k k8, boolean bl) {
        return k.i(k8, bl);
    }

    public static /* synthetic */ Unit b(k k8, boolean bl) {
        return k.j(k8, bl);
    }

    public static /* synthetic */ void c(k k8, ActivityResult activityResult) {
        k.n(k8, activityResult);
    }

    public static /* synthetic */ Unit d(Context context, k k8, String string2, String string3, String string4) {
        return k.l(context, k8, string2, string3, string4);
    }

    public static final /* synthetic */ void e(k k8, long l8) {
        k8.e = l8;
    }

    private final Intent f(Context object, String string2, String object2, String string3) {
        if ((object = this.g((Context)object, (String)object2, string3)) == null) {
            return null;
        }
        object2 = new Intent("android.intent.action.SEND");
        ((Intent)object2).setType("text/plain");
        ((Intent)object2).putExtra("android.intent.extra.TEXT", string2);
        ((Intent)object2).setPackage((String)object);
        return object2;
    }

    private final String g(Context context, String object, String string2) {
        boolean bl;
        a a9;
        boolean bl2;
        if (object != null && (bl2 = (a9 = com.transsion.baseui.util.a.a).c(context, (String)object))) {
            return object;
        }
        if (string2 != null && (bl = ((a)(object = com.transsion.baseui.util.a.a)).c(context, string2))) {
            return string2;
        }
        return null;
    }

    private static final Unit i(k object, boolean bl) {
        if (bl) {
            String string3 = ((k)object).h;
            super.m(string3);
        } else {
            String string2 = ((k)object).f;
            super.m(string2);
            object = com.tn.lib.widget.toast.core.h.a;
            int n8 = R$string.web_app_not_exist;
            ((com.tn.lib.widget.toast.core.h)object).k(n8);
        }
        return Unit.a;
    }

    private static final Unit j(k object, boolean bl) {
        if (bl) {
            String string3 = ((k)object).h;
            super.m(string3);
        } else {
            String string2 = ((k)object).f;
            super.m(string2);
            object = com.tn.lib.widget.toast.core.h.a;
            int n8 = R$string.web_app_not_exist;
            ((com.tn.lib.widget.toast.core.h)object).k(n8);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit l(Context object, k k8, String object2, String string2, String string3) {
        block9: {
            Throwable throwable2;
            block8: {
                block7: {
                    block6: {
                        Intrinsics.h(object2, "packageName");
                        String string4 = "txt";
                        Intrinsics.h(string3, string4);
                        int n8 = object2.length();
                        if (n8 == 0) {
                            object2 = ClipData.newPlainText("MovieBox", string3);
                            string2 = "clipboard";
                            if ((object = (ClipboardManager)((Context)object).getSystemService(string2)) != null) {
                                ((ClipboardManager)object).setPrimaryClip((ClipData)object2);
                            }
                            object = com.tn.lib.widget.toast.core.h.a;
                            int n9 = R$string.web_copied;
                            ((com.tn.lib.widget.toast.core.h)object).k(n9);
                            object = k8.h;
                            k8.m((String)object);
                            return Unit.a;
                        }
                        if ((object = k8.f((Context)object, string3, (String)object2, string2)) == null) {
                            object = com.tn.lib.widget.toast.core.h.a;
                            int n10 = R$string.web_app_not_exist;
                            ((com.tn.lib.widget.toast.core.h)object).k(n10);
                            object = k8.f;
                            k8.m((String)object);
                            return Unit.a;
                        }
                        try {
                            object2 = Result.Companion;
                            object2 = k8.c;
                            if (object2 == null) break block6;
                            ((b)object2).a(object);
                            object = Unit.a;
                            break block7;
                        }
                        catch (Throwable throwable2) {
                            break block8;
                        }
                    }
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block9;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            object = k8.f;
            k8.m((String)object);
            object = Unit.a;
        }
        object = (Unit)object;
        return Unit.a;
    }

    private final void m(String string2) {
        Function2 function2 = this.b;
        String string3 = this.j;
        function2.invoke(string3, string2);
    }

    /*
     * Unable to fully structure code
     */
    private static final void n(k var0, ActivityResult var1_1) {
        block39: {
            block36: {
                block37: {
                    block38: {
                        var2_2 = "activityResult";
                        Intrinsics.h(var1_1, (String)var2_2);
                        try {
                            var3_3 = var0.d;
                            var4_4 = "<get-TAG>(...)";
                            if (var3_3 == 0) break block36;
                        }
                        catch (Exception v0) {
                            ** continue;
                        }
                        var3_3 = var1_1.getResultCode();
                        var5_5 = -1;
                        if (var3_3 == var5_5) break block37;
                        if (var3_3 == 0) break block38;
                        var2_2 = var0.f;
                        break block39;
                    }
                    var2_2 = com.tn.lib.widget.toast.core.h.a;
                    var5_5 = com.transsion.share.R$string.cancel;
                    var2_2.k(var5_5);
                    var2_2 = var0.g;
                    break block39;
                }
                var2_2 = var0.h;
                break block39;
            }
            var6_6 = var0.e;
            var8_7 = 0L;
            var3_3 = var6_6 == var8_7 ? 0 : (var6_6 < var8_7 ? -1 : 1);
            if (var3_3 == 0) ** GOTO lbl-1000
            var6_6 = SystemClock.elapsedRealtime();
            var8_7 = var0.e;
            var6_6 -= var8_7;
            var8_7 = 1500L;
            var3_3 = var6_6 == var8_7 ? 0 : (var6_6 < var8_7 ? -1 : 1);
            if (var3_3 >= 0) {
                var2_2 = var0.h;
            } else lbl-1000:
            // 2 sources

            {
                var10_8 = lg.a.a;
                var2_2 = WebFragmentV2.A;
                var11_9 = var2_2.a();
                Intrinsics.g(var11_9, (String)var4_4);
                var8_7 = var0.e;
                var2_2 = new StringBuilder();
                var12_10 = "\u64cd\u4f5c\u592a\u5feb\u4e86 leaveVskitTime:";
                var2_2.append(var12_10);
                var2_2.append(var8_7);
                var13_11 = var2_2.toString();
                var14_12 = 4;
                a$a.f(var10_8, (String)var11_9, var13_11, false, var14_12, null);
                var2_2 = var0.f;
            }
        }
        var10_8 = lg.a.a;
        var11_9 = WebFragmentV2.A;
        var11_9 = var11_9.a();
        Intrinsics.g(var11_9, (String)var4_4);
        var15_13 = var1_1.getResultCode();
        var4_4 = new StringBuilder();
        var13_11 = "shareResultActivityResultCallback:";
        var4_4.append(var13_11);
        var4_4.append((String)var2_2);
        var13_11 = "  ----  ";
        var4_4.append(var13_11);
        var4_4.append(var15_13);
        var13_11 = var4_4.toString();
        var14_12 = 4;
        a$a.f(var10_8, (String)var11_9, var13_11, false, var14_12, null);
        var0.m((String)var2_2);
lbl102:
        // 2 sources

    }

    public final void h(Activity object, String object2, String object3) {
        int n8;
        Intrinsics.h(object, "activity");
        Intrinsics.h(object2, "data");
        Intrinsics.h(object3, "callbackId");
        Object object4 = new JSONObject((String)object2);
        object2 = ((JSONObject)object4).optString("packageName");
        String string2 = "txt";
        object4 = ((JSONObject)object4).optString(string2);
        this.j = object3;
        object3 = this.a.getContext();
        if (object3 == null) {
            return;
        }
        string2 = "copyLink";
        boolean bl = Intrinsics.c(object2, string2);
        if (bl) {
            object = ClipData.newPlainText("MovieBox", (CharSequence)object4);
            object2 = (ClipboardManager)((Context)object3).getSystemService("clipboard");
            if (object2 != null) {
                ((ClipboardManager)object2).setPrimaryClip((ClipData)object);
            }
            object = com.tn.lib.widget.toast.core.h.a;
            int n9 = R$string.web_copied;
            ((com.tn.lib.widget.toast.core.h)object).k(n9);
            object = this.h;
            this.m((String)object);
        } else if (object2 != null && (n8 = object2.length()) != 0) {
            object3 = "com.whatsapp";
            n8 = TextUtils.equals((CharSequence)object2, (CharSequence)object3) ? 1 : 0;
            if (n8 != 0) {
                object2 = p.a;
                Intrinsics.e(object4);
                object3 = new h(this);
                ((p)object2).d((Activity)object, (String)object4, (Function1)object3);
            } else {
                object3 = "org.telegram.messenger";
                boolean bl2 = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
                if (bl2) {
                    object2 = p.a;
                    Intrinsics.e(object4);
                    object3 = new i(this);
                    ((p)object2).c((Activity)object, (String)object4, (Function1)object3);
                }
            }
        } else {
            object = "0";
            this.m((String)object);
        }
    }

    public final void k(String object, String object2, FragmentManager fragmentManager) {
        Object object3;
        String string2;
        block9: {
            Intrinsics.h(object, "data");
            Intrinsics.h(object2, "callbackId");
            string2 = "fragmentManager";
            Intrinsics.h(fragmentManager, string2);
            this.j = object2;
            object2 = this.a.getContext();
            if (object2 == null) {
                return;
            }
            string2 = "WebShareDialog";
            object3 = fragmentManager.k0(string2);
            if (object3 == null) break block9;
            return;
        }
        object3 = WebShareDialog.g;
        object = ((WebShareDialog$a)object3).a((String)object);
        object3 = new g((Context)object2, this);
        ((WebShareDialog)object).r0((Function3)object3);
        try {
            ((BaseDialog)object).show(fragmentManager, string2);
        }
        catch (Exception exception) {
            object = this.f;
            this.m((String)object);
        }
    }
}

