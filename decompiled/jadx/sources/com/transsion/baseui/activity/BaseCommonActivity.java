package com.transsion.baseui.activity;

import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.i;
import androidx.compose.runtime.k;
import androidx.compose.runtime.v1;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.blankj.utilcode.util.a0;
import com.google.android.material.card.MaterialCardView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.c;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import g4.a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b'\u0018\u0000 1*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u00012B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00028\u0000H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H$¢\u0006\u0004\b\u001a\u0010\u0006J\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\u0007H\u0007¢\u0006\u0004\b*\u0010+R\"\u0010,\u001a\u00028\u00008\u0006@\u0006X.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/transsion/baseui/activity/BaseCommonActivity;", "Lg4/a;", "T", "Landroidx/appcompat/app/AppCompatActivity;", "Lnh/n;", "<init>", "()V", "", "X", "Landroid/view/View;", "W", "()Landroid/view/View;", "", "getClassTag", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "bundle", "intercept", "(Landroid/content/Context;Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getViewBinding", "()Lg4/a;", "setView", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onDisconnected", "onResume", "onPause", "finish", "onDestroy", "", "isMonitorNetworkState", "()Z", "getPageName", "EnterHomeView", "(Landroidx/compose/runtime/i;I)V", "mViewBinding", "Lg4/a;", "getMViewBinding", "setMViewBinding", "(Lg4/a;)V", "Companion", "a", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseCommonActivity<T extends g4.a> extends AppCompatActivity implements n {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String EXTRA_SHOW_HOME_BUTTON = "show_enter_home";
    public static final String TAG = "BaseCommonActivity";
    public T mViewBinding;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements Function2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseCommonActivity f52593a;

        b(BaseCommonActivity baseCommonActivity) {
            this.f52593a = baseCommonActivity;
        }

        public final void a(i iVar, int i11) {
            if ((i11 & 3) != 2 || !iVar.h()) {
                if (k.H()) {
                    k.Q(-541145127, i11, -1, "com.transsion.baseui.activity.BaseCommonActivity.getEnterHomeView.<anonymous>.<anonymous> (BaseCommonActivity.kt:205)");
                }
                this.f52593a.EnterHomeView(iVar, 0);
                if (k.H()) {
                    k.P();
                    return;
                }
                return;
            }
            iVar.G();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((i) obj, ((Number) obj2).intValue());
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit U(BaseCommonActivity baseCommonActivity) {
        if (c.f52699a.a(R$mipmap.ic_tab_home, 2000)) {
            return Unit.f74408a;
        }
        Navigator.x(TheRouter.c("/main/tab").F("tabIndex", 0), baseCommonActivity, (bg.c) null, 2, (Object) null);
        hj.i iVar = hj.i.f61672a;
        String pageName = baseCommonActivity.getPageName();
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "deeplink_enter_home_click");
        Unit unit = Unit.f74408a;
        iVar.p(pageName, hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V(BaseCommonActivity baseCommonActivity, int i11, i iVar, int i12) {
        baseCommonActivity.EnterHomeView(iVar, v1.a(i11 | 1));
        return Unit.f74408a;
    }

    private final View W() {
        ComposeView composeView = new ComposeView(this, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        ViewTreeLifecycleOwner.b(composeView, this);
        ViewTreeViewModelStoreOwner.b(composeView, this);
        ViewTreeSavedStateRegistryOwner.b(composeView, this);
        composeView.setContent(androidx.compose.runtime.internal.b.b(-541145127, true, new b(this)));
        return composeView;
    }

    private final void X() {
        if (getIntent().getBooleanExtra(EXTRA_SHOW_HOME_BUTTON, false)) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
            layoutParams.y = a0.a(120.0f);
            layoutParams.flags = Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
            layoutParams.format = -3;
            getWindowManager().addView(W(), layoutParams);
            hj.i iVar = hj.i.f61672a;
            String pageName = getPageName();
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "deeplink_enter_home_browse");
            Unit unit = Unit.f74408a;
            iVar.D(pageName, hashMap);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void EnterHomeView(androidx.compose.runtime.i r30, int r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r31
            r2 = 976578532(0x3a3567e4, float:6.920083E-4)
            r3 = r30
            androidx.compose.runtime.i r15 = r3.g(r2)
            r14 = 6
            r3 = r1 & 6
            r4 = 2
            r13 = 4
            if (r3 != 0) goto L_0x001f
            boolean r3 = r15.A(r0)
            if (r3 == 0) goto L_0x001c
            r3 = r13
            goto L_0x001d
        L_0x001c:
            r3 = r4
        L_0x001d:
            r3 = r3 | r1
            goto L_0x0020
        L_0x001f:
            r3 = r1
        L_0x0020:
            r5 = r3 & 3
            if (r5 != r4) goto L_0x0031
            boolean r4 = r15.h()
            if (r4 != 0) goto L_0x002b
            goto L_0x0031
        L_0x002b:
            r15.G()
            r3 = r15
            goto L_0x0218
        L_0x0031:
            boolean r4 = androidx.compose.runtime.k.H()
            if (r4 == 0) goto L_0x003d
            r4 = -1
            java.lang.String r5 = "com.transsion.baseui.activity.BaseCommonActivity.EnterHomeView (BaseCommonActivity.kt:213)"
            androidx.compose.runtime.k.Q(r2, r3, r4, r5)
        L_0x003d:
            int r2 = com.transsion.baseui.R$mipmap.ic_tab_home
            r12 = 0
            androidx.compose.ui.graphics.painter.Painter r3 = i0.e.c(r2, r15, r12)
            androidx.compose.ui.b$a r2 = androidx.compose.ui.b.f5736a
            androidx.compose.ui.b$c r2 = r2.h()
            androidx.compose.ui.f$a r11 = androidx.compose.ui.f.f5827a
            r4 = 36
            float r4 = (float) r4
            float r4 = o0.i.g(r4)
            androidx.compose.ui.f r4 = androidx.compose.foundation.layout.SizeKt.e(r11, r4)
            int r5 = com.tn.lib.widget.R$color.bg_01_70_reverse
            long r5 = i0.b.a(r5, r15, r12)
            float r7 = (float) r12
            float r8 = o0.i.g(r7)
            r9 = 20
            float r9 = (float) r9
            float r10 = o0.i.g(r9)
            float r7 = o0.i.g(r7)
            float r9 = o0.i.g(r9)
            q.f r7 = q.g.d(r8, r10, r9, r7)
            androidx.compose.ui.f r16 = androidx.compose.foundation.BackgroundKt.a(r4, r5, r7)
            r4 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r15.P(r4)
            java.lang.Object r4 = r15.y()
            androidx.compose.runtime.i$a r5 = androidx.compose.runtime.i.f5385a
            java.lang.Object r6 = r5.a()
            if (r4 != r6) goto L_0x0092
            p.i r4 = p.h.a()
            r15.p(r4)
        L_0x0092:
            r17 = r4
            p.i r17 = (p.i) r17
            r15.K()
            r4 = 5004770(0x4c5de2, float:7.013177E-39)
            r15.P(r4)
            boolean r4 = r15.A(r0)
            java.lang.Object r6 = r15.y()
            if (r4 != 0) goto L_0x00af
            java.lang.Object r4 = r5.a()
            if (r6 != r4) goto L_0x00b7
        L_0x00af:
            com.transsion.baseui.activity.d r6 = new com.transsion.baseui.activity.d
            r6.<init>(r0)
            r15.p(r6)
        L_0x00b7:
            r22 = r6
            kotlin.jvm.functions.Function0 r22 = (kotlin.jvm.functions.Function0) r22
            r15.K()
            r23 = 28
            r24 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            androidx.compose.ui.f r4 = androidx.compose.foundation.ClickableKt.b(r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r5 = 693286680(0x2952b718, float:4.6788176E-14)
            r15.x(r5)
            androidx.compose.foundation.layout.b r5 = androidx.compose.foundation.layout.b.f4485a
            androidx.compose.foundation.layout.b$d r5 = r5.c()
            r6 = 48
            androidx.compose.ui.layout.t r2 = androidx.compose.foundation.layout.a0.b(r5, r2, r15, r6)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r15.x(r5)
            int r5 = androidx.compose.runtime.g.a(r15, r12)
            androidx.compose.runtime.s r6 = r15.n()
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.f6873c1
            kotlin.jvm.functions.Function0 r8 = r7.a()
            kotlin.jvm.functions.Function3 r4 = androidx.compose.ui.layout.LayoutKt.a(r4)
            androidx.compose.runtime.f r9 = r15.i()
            boolean r9 = r9 instanceof androidx.compose.runtime.f
            if (r9 != 0) goto L_0x0103
            androidx.compose.runtime.g.b()
        L_0x0103:
            r15.C()
            boolean r9 = r15.e()
            if (r9 == 0) goto L_0x0110
            r15.F(r8)
            goto L_0x0113
        L_0x0110:
            r15.o()
        L_0x0113:
            androidx.compose.runtime.i r8 = androidx.compose.runtime.f3.a(r15)
            kotlin.jvm.functions.Function2 r9 = r7.c()
            androidx.compose.runtime.f3.b(r8, r2, r9)
            kotlin.jvm.functions.Function2 r2 = r7.e()
            androidx.compose.runtime.f3.b(r8, r6, r2)
            kotlin.jvm.functions.Function2 r2 = r7.b()
            boolean r6 = r8.e()
            if (r6 != 0) goto L_0x013d
            java.lang.Object r6 = r8.y()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
            if (r6 != 0) goto L_0x014b
        L_0x013d:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r8.p(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r8.k(r5, r2)
        L_0x014b:
            androidx.compose.runtime.i r2 = androidx.compose.runtime.h2.b(r15)
            androidx.compose.runtime.h2 r2 = androidx.compose.runtime.h2.a(r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)
            r4.invoke(r2, r15, r5)
            r2 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r15.x(r2)
            androidx.compose.foundation.layout.d0 r2 = androidx.compose.foundation.layout.d0.f4498a
            r2 = 8
            float r2 = (float) r2
            float r2 = o0.i.g(r2)
            androidx.compose.ui.f r2 = androidx.compose.foundation.layout.SizeKt.l(r11, r2)
            androidx.compose.foundation.layout.e0.a(r2, r15, r14)
            r2 = 18
            float r2 = (float) r2
            float r2 = o0.i.g(r2)
            androidx.compose.ui.f r5 = androidx.compose.foundation.layout.SizeKt.j(r11, r2)
            androidx.compose.ui.graphics.v1$a r16 = androidx.compose.ui.graphics.v1.f6324b
            int r2 = com.tn.lib.widget.R$color.bg_01
            long r17 = i0.b.a(r2, r15, r12)
            r20 = 2
            r21 = 0
            r19 = 0
            androidx.compose.ui.graphics.v1 r9 = androidx.compose.ui.graphics.v1.a.b(r16, r17, r19, r20, r21)
            r2 = 432(0x1b0, float:6.05E-43)
            r16 = 56
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = r15
            r14 = r11
            r11 = r2
            r2 = r12
            r12 = r16
            androidx.compose.foundation.ImageKt.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            float r3 = (float) r13
            float r3 = o0.i.g(r3)
            androidx.compose.ui.f r3 = androidx.compose.foundation.layout.SizeKt.l(r14, r3)
            r12 = 6
            androidx.compose.foundation.layout.e0.a(r3, r15, r12)
            int r3 = com.tn.lib.widget.R$string.tab_home
            java.lang.String r3 = i0.h.a(r3, r15, r2)
            int r4 = com.tn.lib.widget.R$color.bg_01
            long r5 = i0.b.a(r4, r15, r2)
            r2 = 14
            long r7 = o0.x.c(r2)
            androidx.compose.ui.text.font.h$a r2 = androidx.compose.ui.text.font.h.f7774b
            androidx.compose.ui.text.font.s r11 = r2.b()
            androidx.compose.ui.text.font.p$a r2 = androidx.compose.ui.text.font.p.f7799b
            androidx.compose.ui.text.font.p r10 = r2.c()
            r26 = 0
            r27 = 130962(0x1ff92, float:1.83517E-40)
            r4 = 0
            r9 = 0
            r16 = 0
            r2 = r12
            r12 = r16
            r16 = 0
            r2 = r14
            r14 = r16
            r28 = r15
            r15 = r16
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 199680(0x30c00, float:2.79811E-40)
            r24 = r28
            androidx.compose.material3.TextKt.a(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r3 = 12
            float r3 = (float) r3
            float r3 = o0.i.g(r3)
            androidx.compose.ui.f r2 = androidx.compose.foundation.layout.SizeKt.l(r2, r3)
            r3 = r28
            r4 = 6
            androidx.compose.foundation.layout.e0.a(r2, r3, r4)
            r3.N()
            r3.r()
            r3.N()
            r3.N()
            boolean r2 = androidx.compose.runtime.k.H()
            if (r2 == 0) goto L_0x0218
            androidx.compose.runtime.k.P()
        L_0x0218:
            androidx.compose.runtime.g2 r2 = r3.j()
            if (r2 == 0) goto L_0x0226
            com.transsion.baseui.activity.e r3 = new com.transsion.baseui.activity.e
            r3.<init>(r0, r1)
            r2.a(r3)
        L_0x0226:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.activity.BaseCommonActivity.EnterHomeView(androidx.compose.runtime.i, int):void");
    }

    public void finish() {
        if (getIntent().getBooleanExtra(EXTRA_SHOW_HOME_BUTTON, false)) {
            finishAffinity();
        }
        super.finish();
    }

    public final String getClassTag() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final T getMViewBinding() {
        T t11 = this.mViewBinding;
        if (t11 != null) {
            return t11;
        }
        Intrinsics.z("mViewBinding");
        return null;
    }

    public String getPageName() {
        return "";
    }

    public abstract g4.a getViewBinding();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: android.os.Bundle} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004c A[Catch:{ all -> 0x001f }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void intercept(android.content.Context r9, android.os.Bundle r10) {
        /*
            r8 = this;
            r0 = 1
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x001f }
            if (r10 != 0) goto L_0x0006
            return
        L_0x0006:
            ih.b r1 = ih.b.f2362a     // Catch:{ all -> 0x001f }
            java.lang.String r1 = r1.n()     // Catch:{ all -> 0x001f }
            java.lang.String r2 = "9"
            boolean r2 = android.text.TextUtils.equals(r1, r2)     // Catch:{ all -> 0x001f }
            if (r2 != 0) goto L_0x0022
            java.lang.String r2 = "10"
            boolean r1 = android.text.TextUtils.equals(r1, r2)     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x001d
            goto L_0x0022
        L_0x001d:
            r1 = 0
            goto L_0x0023
        L_0x001f:
            r9 = move-exception
            goto L_0x00a4
        L_0x0022:
            r1 = r0
        L_0x0023:
            if (r9 == 0) goto L_0x009d
            if (r1 == 0) goto L_0x009d
            java.lang.Class r1 = r9.getClass()     // Catch:{ all -> 0x001f }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x001f }
            r10.setClassLoader(r1)     // Catch:{ all -> 0x001f }
            java.lang.String r1 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            android.os.Bundle r10 = r10.getBundle(r1)     // Catch:{ all -> 0x001f }
            if (r10 == 0) goto L_0x0096
            java.util.Set r1 = r10.keySet()     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0096
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x001f }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x001f }
        L_0x0046:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x001f }
            if (r2 == 0) goto L_0x0096
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x001f }
            java.lang.Object r3 = r10.get(r2)     // Catch:{ all -> 0x001f }
            boolean r4 = r3 instanceof android.os.Bundle     // Catch:{ all -> 0x001f }
            r5 = 0
            if (r4 == 0) goto L_0x005e
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch:{ all -> 0x001f }
            goto L_0x005f
        L_0x005e:
            r3 = r5
        L_0x005f:
            if (r3 == 0) goto L_0x0066
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ all -> 0x001f }
            goto L_0x0067
        L_0x0066:
            r3 = r5
        L_0x0067:
            lg.a$a r4 = lg.a.f27369a     // Catch:{ all -> 0x001f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x001f }
            r6.<init>()     // Catch:{ all -> 0x001f }
            java.lang.String r7 = "BaseCommonActivity --> intercept() --> classLoader = "
            r6.append(r7)     // Catch:{ all -> 0x001f }
            r6.append(r3)     // Catch:{ all -> 0x001f }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x001f }
            r4.j(r3, r0)     // Catch:{ all -> 0x001f }
            java.lang.Object r2 = r10.get(r2)     // Catch:{ all -> 0x001f }
            boolean r3 = r2 instanceof android.os.Bundle     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x0088
            r5 = r2
            android.os.Bundle r5 = (android.os.Bundle) r5     // Catch:{ all -> 0x001f }
        L_0x0088:
            if (r5 == 0) goto L_0x0046
            java.lang.Class r2 = r9.getClass()     // Catch:{ all -> 0x001f }
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch:{ all -> 0x001f }
            r5.setClassLoader(r2)     // Catch:{ all -> 0x001f }
            goto L_0x0046
        L_0x0096:
            lg.a$a r9 = lg.a.f27369a     // Catch:{ all -> 0x001f }
            java.lang.String r10 = "BaseCommonActivity --> intercept() --> 当前系统版本9、10 替换BootClassLoader -- ClassLoader"
            r9.j(r10, r0)     // Catch:{ all -> 0x001f }
        L_0x009d:
            kotlin.Unit r9 = kotlin.Unit.f74408a     // Catch:{ all -> 0x001f }
            java.lang.Object r9 = kotlin.Result.m1constructorimpl(r9)     // Catch:{ all -> 0x001f }
            goto L_0x00ae
        L_0x00a4:
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.a(r9)
            java.lang.Object r9 = kotlin.Result.m1constructorimpl(r9)
        L_0x00ae:
            java.lang.Throwable r9 = kotlin.Result.m4exceptionOrNullimpl(r9)
            if (r9 != 0) goto L_0x00b5
            goto L_0x00cb
        L_0x00b5:
            lg.a$a r10 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "BaseCommonActivity --> intercept() --> it = "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r10.j(r9, r0)
        L_0x00cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.activity.BaseCommonActivity.intercept(android.content.Context, android.os.Bundle):void");
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        intercept(this, bundle);
        super.onCreate(bundle);
        if (isMonitorNetworkState()) {
            m.f34545a.l(this);
        }
        setMViewBinding(getViewBinding());
        setView();
        X();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        if (isMonitorNetworkState()) {
            m.f34545a.m(this);
        }
        k.f((String) null, this, 1, (Object) null);
    }

    public void onDisconnected() {
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        k.k((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        Intent launchIntentForPackage;
        try {
            super.onResume();
            k.o((String) null, this, 1, (Object) null);
        } catch (IllegalArgumentException unused) {
            if (isTaskRoot()) {
                String simpleName = getClass().getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                if (StringsKt.c0(simpleName, "MainActivity", false, 2, (Object) null) && (launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName())) != null) {
                    launchIntentForPackage.addFlags(268468224);
                    startActivity(launchIntentForPackage);
                }
            }
            finish();
        }
    }

    public final void setMViewBinding(T t11) {
        Intrinsics.h(t11, "<set-?>");
        this.mViewBinding = t11;
    }

    /* access modifiers changed from: protected */
    public abstract void setView();

    public void onConnected() {
        n.a.a(this);
    }
}
