package com.transsion.shorttv_pugc.base.activity;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import g4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b&\u0018\u0000 +*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u0001%B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH$¢\u0006\u0004\b\u0013\u0010\u0006J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\"\u0010*\u001a\u00028\u00008\u0006@\u0006X.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/transsion/shorttv_pugc/base/activity/BaseCommonActivity;", "Lg4/a;", "T", "Landroidx/appcompat/app/AppCompatActivity;", "Lnh/n;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "bundle", "", "intercept", "(Landroid/content/Context;Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getViewBinding", "()Lg4/a;", "setView", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onDisconnected", "onResume", "onPause", "finish", "onDestroy", "", "isMonitorNetworkState", "()Z", "", "getPageName", "()Ljava/lang/String;", "a", "Lg4/a;", "getMViewBinding", "setMViewBinding", "(Lg4/a;)V", "mViewBinding", "b", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseCommonActivity<T extends g4.a> extends AppCompatActivity implements n {

    /* renamed from: b  reason: collision with root package name */
    public static final a f65938b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    public g4.a f65939a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public void finish() {
        if (getIntent().getBooleanExtra(com.transsion.baseui.activity.BaseCommonActivity.EXTRA_SHOW_HOME_BUTTON, false)) {
            finishAffinity();
        }
        super.finish();
    }

    public final g4.a getMViewBinding() {
        g4.a aVar = this.f65939a;
        if (aVar != null) {
            return aVar;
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.base.activity.BaseCommonActivity.intercept(android.content.Context, android.os.Bundle):void");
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
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        if (isMonitorNetworkState()) {
            m.f34545a.m(this);
        }
        e.b((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        e.d((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        e.f((String) null, this, 1, (Object) null);
    }

    public final void setMViewBinding(g4.a aVar) {
        Intrinsics.h(aVar, "<set-?>");
        this.f65939a = aVar;
    }

    /* access modifiers changed from: protected */
    public abstract void setView();

    public void onConnected() {
        n.a.a(this);
    }

    public void onDisconnected() {
    }
}
