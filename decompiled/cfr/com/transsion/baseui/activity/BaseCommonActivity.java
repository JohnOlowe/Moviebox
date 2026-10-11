/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.b$d;
import androidx.compose.foundation.layout.d0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.g;
import androidx.compose.runtime.h2;
import androidx.compose.runtime.i$a;
import androidx.compose.ui.b$c;
import androidx.compose.ui.f;
import androidx.compose.ui.f$a;
import androidx.compose.ui.graphics.a5;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.v1$a;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.font.p;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.activity.BaseCommonActivity$a;
import com.transsion.baseui.activity.BaseCommonActivity$b;
import com.transsion.baseui.activity.d;
import com.transsion.baseui.activity.e;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.util.c;
import g4.a;
import i0.b;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;
import nh.n$a;
import o0.x;
import p.h;
import p.i;

public abstract class BaseCommonActivity
extends AppCompatActivity
implements n {
    public static final int $stable = 0;
    public static final BaseCommonActivity$a Companion;
    public static final String EXTRA_SHOW_HOME_BUTTON = "show_enter_home";
    public static final String TAG = "BaseCommonActivity";
    public a mViewBinding;

    static {
        BaseCommonActivity$a baseCommonActivity$a;
        Companion = baseCommonActivity$a = new BaseCommonActivity$a(null);
        $stable = 8;
    }

    public static /* synthetic */ Unit R(BaseCommonActivity baseCommonActivity, int n8, androidx.compose.runtime.i i8, int n9) {
        return BaseCommonActivity.V(baseCommonActivity, n8, i8, n9);
    }

    public static /* synthetic */ Unit T(BaseCommonActivity baseCommonActivity) {
        return BaseCommonActivity.U(baseCommonActivity);
    }

    private static final Unit U(BaseCommonActivity object) {
        Object object2 = c.a;
        int n8 = R$mipmap.ic_tab_home;
        long l8 = 2000L;
        boolean bl = ((c)object2).a(n8, l8);
        if (bl) {
            return Unit.a;
        }
        Navigator.x(TheRouter.c("/main/tab").F("tabIndex", 0), (Context)object, null, 2, null);
        object2 = hj.i.a;
        object = ((BaseCommonActivity)object).getPageName();
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "deeplink_enter_home_click");
        ((hj.i)object2).p((String)object, hashMap);
        return Unit.a;
    }

    private static final Unit V(BaseCommonActivity baseCommonActivity, int n8, androidx.compose.runtime.i i8, int n9) {
        n8 = androidx.compose.runtime.v1.a(n8 | 1);
        baseCommonActivity.EnterHomeView(i8, n8);
        return Unit.a;
    }

    private final View W() {
        ComposeView composeView;
        Object object = composeView;
        composeView = new ComposeView(this, null, 0, 6, null);
        ViewTreeLifecycleOwner.b(composeView, this);
        ViewTreeViewModelStoreOwner.b(composeView, this);
        ViewTreeSavedStateRegistryOwner.b(composeView, this);
        object = new BaseCommonActivity$b(this);
        object = androidx.compose.runtime.internal.b.b(-541145127, true, object);
        composeView.setContent((Function2)object);
        return composeView;
    }

    private final void X() {
        Object object = this.getIntent();
        Object object2 = EXTRA_SHOW_HOME_BUTTON;
        HashMap<String, String> hashMap = null;
        boolean bl = ((Intent)object).getBooleanExtra((String)object2, false);
        if (bl) {
            int n8;
            object = new WindowManager.LayoutParams();
            ((WindowManager.LayoutParams)object).height = n8 = -2;
            ((WindowManager.LayoutParams)object).width = n8;
            ((WindowManager.LayoutParams)object).gravity = 8388691;
            ((WindowManager.LayoutParams)object).y = n8 = a0.a(120.0f);
            ((WindowManager.LayoutParams)object).flags = 136;
            ((WindowManager.LayoutParams)object).format = n8 = -3;
            object2 = this.getWindowManager();
            hashMap = this.W();
            object2.addView((View)((Object)hashMap), (ViewGroup.LayoutParams)object);
            object = hj.i.a;
            object2 = this.getPageName();
            hashMap = new HashMap<String, String>();
            String string2 = "deeplink_enter_home_browse";
            hashMap.put("event_type", string2);
            ((hj.i)object).D((String)object2, hashMap);
        }
    }

    public final void EnterHomeView(androidx.compose.runtime.i i8, int n8) {
        Object object;
        float f9;
        BaseCommonActivity baseCommonActivity = this;
        int n9 = n8;
        int n10 = 976578532;
        float f10 = 6.920083E-4f;
        Object object2 = i8;
        androidx.compose.runtime.i i9 = i8.g(n10);
        int n11 = 6;
        int n12 = n8 & 6;
        int n13 = 2;
        float f11 = 2.8E-45f;
        int n14 = 4;
        float f12 = 5.6E-45f;
        if (n12 == 0) {
            n12 = i9.A(this) ? 1 : 0;
            if (n12 != 0) {
                n12 = n14;
                f9 = f12;
            } else {
                n12 = n13;
                f9 = f11;
            }
            n12 |= n9;
        } else {
            n12 = n8;
        }
        int n15 = n12 & 3;
        if (n15 == n13 && (n13 = (int)(i9.h() ? 1 : 0)) != 0) {
            i9.G();
            object2 = i9;
        } else {
            Object object3;
            n13 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n13 != 0) {
                n13 = -1;
                f11 = 0.0f / 0.0f;
                object3 = "com.transsion.baseui.activity.BaseCommonActivity.EnterHomeView (BaseCommonActivity.kt:213)";
                androidx.compose.runtime.k.Q(n10, n12, n13, (String)object3);
            }
            n10 = R$mipmap.ic_tab_home;
            int n16 = 0;
            float f13 = 0.0f;
            object2 = i0.e.c(n10, i9, 0);
            object = androidx.compose.ui.b.a.h();
            Object object4 = f.a;
            f11 = o0.i.g(36);
            Object object5 = SizeKt.e((f)object4, f11);
            n15 = R$color.bg_01_70_reverse;
            long l8 = b.a(n15, i9, 0);
            float f14 = 0.0f;
            float f15 = o0.i.g(f14);
            int n17 = 20;
            float f16 = n17;
            float f17 = o0.i.g(f16);
            f14 = o0.i.g(f14);
            f16 = o0.i.g(f16);
            Object object6 = q.g.d(f15, f17, f16, f14);
            Object object7 = BackgroundKt.a((f)object5, l8, (a5)object6);
            n13 = 1849434622;
            f11 = 1.4556069E28f;
            i9.P(n13);
            object5 = i9.y();
            object3 = androidx.compose.runtime.i.a;
            Object object8 = ((i$a)object3).a();
            if (object5 == object8) {
                object5 = h.a();
                i9.p(object5);
            }
            Object object9 = object5;
            object9 = (i)object5;
            i9.K();
            f11 = 7.013177E-39f;
            i9.P(5004770);
            n13 = i9.A(baseCommonActivity) ? 1 : 0;
            object8 = i9.y();
            if (n13 != 0 || object8 == (object5 = ((i$a)object3).a())) {
                object8 = new d(baseCommonActivity);
                i9.p(object8);
            }
            Object object10 = object8;
            object10 = (Function0)object8;
            i9.K();
            int n18 = 28;
            object5 = ClickableKt.b((f)object7, (i)object9, null, false, null, null, (Function0)object10, n18, null);
            i9.x(693286680);
            object3 = androidx.compose.foundation.layout.b.a.c();
            int n19 = 48;
            object = androidx.compose.foundation.layout.a0.b((b$d)object3, (b$c)object, i9, n19);
            i9.x(-1323940314);
            n15 = g.a(i9, 0);
            object8 = i9.n();
            object6 = ComposeUiNode.c1;
            Object object11 = ((ComposeUiNode$Companion)object6).a();
            object5 = LayoutKt.a((f)object5);
            Object object12 = i9.i();
            n17 = object12 instanceof androidx.compose.runtime.f;
            if (n17 == 0) {
                g.b();
            }
            i9.C();
            n17 = i9.e() ? 1 : 0;
            if (n17 != 0) {
                i9.F((Function0)object11);
            } else {
                i9.o();
            }
            object11 = f3.a(i9);
            object12 = ((ComposeUiNode$Companion)object6).c();
            f3.b((androidx.compose.runtime.i)object11, object, (Function2)object12);
            object = ((ComposeUiNode$Companion)object6).e();
            f3.b((androidx.compose.runtime.i)object11, object8, (Function2)object);
            object = ((ComposeUiNode$Companion)object6).b();
            n19 = object11.e() ? 1 : 0;
            if (n19 != 0 || (n19 = (int)(Intrinsics.c(object8 = object11.y(), object6 = Integer.valueOf(n15)) ? 1 : 0)) == 0) {
                object8 = n15;
                object11.p(object8);
                object3 = n15;
                object11.k(object3, (Function2)object);
            }
            object = h2.a(h2.b(i9));
            object3 = 0;
            object5.invoke(object, i9, object3);
            i9.x(2058660585);
            object = d0.a;
            f10 = o0.i.g(8);
            e0.a(SizeKt.l((f)object4, f10), i9, n11);
            f10 = o0.i.g(18);
            object3 = SizeKt.j((f)object4, f10);
            object7 = v1.b;
            long l9 = b.a(R$color.bg_01, i9, 0);
            object12 = v1$a.b((v1$a)object7, l9, 0, 2, null);
            n19 = 0;
            object8 = null;
            f14 = 0.0f;
            object6 = null;
            f15 = 0.0f;
            object11 = null;
            Object object13 = i9;
            f$a f$a = object4;
            int n20 = 432;
            n16 = 56;
            f13 = 7.8E-44f;
            ImageKt.a((Painter)object2, null, (f)object3, null, null, 0.0f, (v1)object12, i9, n20, n16);
            f9 = o0.i.g(n14);
            object2 = SizeKt.l((f)object4, f9);
            n16 = 6;
            f13 = 8.4E-45f;
            e0.a((f)object2, i9, n16);
            object2 = i0.h.a(R$string.tab_home, i9, 0);
            l8 = b.a(R$color.bg_01, i9, 0);
            long l10 = x.c(14);
            object4 = androidx.compose.ui.text.font.h.b.b();
            object13 = p.b.c();
            int n21 = 130962;
            object5 = null;
            n17 = 0;
            f16 = 0.0f;
            object12 = null;
            n10 = n16;
            f10 = f13;
            long l11 = 0L;
            object7 = null;
            object = f$a;
            n11 = 0;
            f$a = null;
            androidx.compose.runtime.i i10 = i9;
            i9 = null;
            long l12 = 0L;
            object10 = null;
            n18 = 0;
            int n22 = 199680;
            TextKt.a((String)object2, null, l8, l10, null, (p)object13, (androidx.compose.ui.text.font.h)object4, l11, null, null, l12, 0, false, 0, 0, null, null, i10, n22, 0, n21);
            n12 = 12;
            f9 = o0.i.g(n12);
            object = SizeKt.l((f)object, f9);
            object2 = i10;
            n13 = 6;
            f11 = 8.4E-45f;
            e0.a((f)object, i10, n13);
            i10.N();
            i10.r();
            i10.N();
            i10.N();
            n10 = androidx.compose.runtime.k.H() ? 1 : 0;
            if (n10 != 0) {
                androidx.compose.runtime.k.P();
            }
        }
        object = object2.j();
        if (object != null) {
            object2 = new e(baseCommonActivity, n9);
            object.a((Function2)object2);
        }
    }

    public void finish() {
        String string2;
        Intent intent = this.getIntent();
        boolean bl = intent.getBooleanExtra(string2 = EXTRA_SHOW_HOME_BUTTON, false);
        if (bl) {
            this.finishAffinity();
        }
        super.finish();
    }

    public final String getClassTag() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final a getMViewBinding() {
        a a9 = this.mViewBinding;
        if (a9 != null) {
            return a9;
        }
        Intrinsics.z("mViewBinding");
        return null;
    }

    public String getPageName() {
        return "";
    }

    public abstract a getViewBinding();

    /*
     * Exception decompiling
     */
    public final void intercept(Context var1_1, Bundle var2_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [5 : 90->94)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
    }

    protected void onCreate(Bundle object) {
        this.intercept(this, (Bundle)object);
        super.onCreate((Bundle)object);
        boolean bl = this.isMonitorNetworkState();
        if (bl) {
            object = m.a;
            ((m)object).l(this);
        }
        object = this.getViewBinding();
        this.setMViewBinding((a)object);
        this.setView();
        this.X();
    }

    protected void onDestroy() {
        super.onDestroy();
        boolean bl = this.isMonitorNetworkState();
        if (bl) {
            m m8 = m.a;
            m8.m(this);
        }
        k.f(null, this, 1, null);
    }

    public void onDisconnected() {
    }

    protected void onPause() {
        super.onPause();
        k.k(null, this, 1, null);
    }

    protected void onResume() {
        boolean bl = false;
        Object object = null;
        try {
            super.onResume();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            int n8 = this.isTaskRoot();
            if (n8 != 0) {
                String string2 = this.getClass().getSimpleName();
                Intrinsics.g(string2, "getSimpleName(...)");
                int n9 = 2;
                String string3 = "MainActivity";
                bl = StringsKt.c0(string2, string3, false, n9, null);
                if (bl) {
                    object = ((Context)this).getPackageManager();
                    string2 = ((Context)this).getPackageName();
                    if ((object = ((PackageManager)object).getLaunchIntentForPackage(string2)) != null) {
                        n8 = 0x10008000;
                        ((Intent)object).addFlags(n8);
                        ((Context)this).startActivity((Intent)object);
                    }
                }
            }
            this.finish();
            return;
        }
        k.o(null, this, 1, null);
    }

    public final void setMViewBinding(a a9) {
        Intrinsics.h(a9, "<set-?>");
        this.mViewBinding = a9;
    }

    protected abstract void setView();
}

