package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.install.a;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import hj.i;
import ii.b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ti.e;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010\u001dJ\r\u0010#\u001a\u00020\u0012¢\u0006\u0004\b#\u0010\u001dR\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010/¨\u00061"}, d2 = {"Lcom/transsion/wrapperad/install/ui/AppInstalledTipView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/wrapperad/install/ui/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getClassTag", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Lcom/transsion/wrapperad/install/appinfo/AppChangeInfo;", "appChangeInfo", "", "d", "(Landroid/app/Activity;Lcom/transsion/wrapperad/install/appinfo/AppChangeInfo;)V", "widthPX", "f", "(I)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onAppInstalledTipEnd", "()V", "onAppInstalledTipStart", "onActivityResume", "(Landroid/app/Activity;)V", "onActivityPause", "checkShow", "reset", "Ljava/lang/ref/WeakReference;", "a", "Ljava/lang/ref/WeakReference;", "mActivityRef", "b", "Lcom/transsion/wrapperad/install/appinfo/AppChangeInfo;", "Landroid/view/View;", "c", "Landroid/view/View;", "tipView", "", "Z", "isShowingNotified", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class AppInstalledTipView extends FrameLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference f70285a;

    /* renamed from: b  reason: collision with root package name */
    private AppChangeInfo f70286b;

    /* renamed from: c  reason: collision with root package name */
    private View f70287c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f70288d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AppInstalledTipView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit c(AppInstalledTipView appInstalledTipView) {
        appInstalledTipView.setVisibility(8);
        b.f61994a.e("AppInstallTip", true);
        return Unit.f74408a;
    }

    private final void d(Activity activity, AppChangeInfo appChangeInfo) {
        TextView textView;
        Object obj;
        FrameLayout frameLayout;
        ShapeableImageView shapeableImageView;
        Object obj2;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            a.f70280a.a(getClassTag() + " --> showView() --> activity == null || activity.isFinishing || activity.isDestroyed");
            return;
        }
        if (this.f70287c == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.base_ui_app_installed_tip_view_layout, (ViewGroup) null);
            this.f70287c = inflate;
            addView(inflate);
        }
        a.f70280a.a(getClassTag() + " --> showView() --> 展示");
        View view = this.f70287c;
        if (!(view == null || (shapeableImageView = (ShapeableImageView) view.findViewById(R$id.ivIcon)) == null)) {
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.m1constructorimpl(Glide.with(getContext()).load(appChangeInfo.getIcon()).into((ImageView) shapeableImageView));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj2);
        }
        View view2 = this.f70287c;
        if (!(view2 == null || (frameLayout = (FrameLayout) view2.findViewById(R$id.flContainer)) == null)) {
            frameLayout.setOnClickListener(new f(this, appChangeInfo, activity));
        }
        View view3 = this.f70287c;
        if (view3 != null && (textView = (TextView) view3.findViewById(R$id.tvTitle)) != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                String str = appChangeInfo.getAppName() + " app installed.";
                yx.a aVar = yx.a.f77567a;
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                String appName = appChangeInfo.getAppName();
                if (appName == null) {
                    appName = "";
                }
                textView.setText(aVar.b(context, appName, str));
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th3));
            }
            Result.m0boximpl(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(AppInstalledTipView appInstalledTipView, AppChangeInfo appChangeInfo, Activity activity, View view) {
        boolean z10;
        if (e.f63655a.b(appInstalledTipView.getContext(), appChangeInfo.getPackageName())) {
            a aVar = a.f70280a;
            String classTag = appInstalledTipView.getClassTag();
            aVar.a(classTag + " --> showView() --> 已安装应用被打开");
            z10 = true;
        } else {
            a aVar2 = a.f70280a;
            String classTag2 = appInstalledTipView.getClassTag();
            aVar2.a(classTag2 + " --> showView() --> 打开应用失败");
            z10 = false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "ad_active");
        hashMap.put("activity_name", activity.getClass().getSimpleName());
        hashMap.put("package_name", appChangeInfo.getPackageName());
        hashMap.put("is_success", String.valueOf(z10));
        i iVar = i.f61672a;
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        iVar.s(simpleName, "click", hashMap);
        d.f70305a.h(true);
        b.f61994a.e("AppInstallTip", true);
    }

    private final void f(int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i11;
            setLayoutParams(layoutParams);
        }
    }

    private final String getClassTag() {
        String simpleName = AppInstalledTipView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void checkShow() {
        /*
            r8 = this;
            r0 = 8
            r8.setVisibility(r0)
            ii.b r1 = ii.b.f61994a
            java.lang.String r2 = "AppInstallTip"
            boolean r3 = r1.a(r2)
            if (r3 != 0) goto L_0x0010
            return
        L_0x0010:
            com.transsion.wrapperad.install.ui.d r3 = com.transsion.wrapperad.install.ui.d.f70305a
            com.transsion.wrapperad.install.appinfo.AppChangeInfo r3 = r3.j()
            java.lang.ref.WeakReference r4 = r8.f70285a
            if (r4 == 0) goto L_0x0069
            java.lang.Object r4 = r4.get()
            android.app.Activity r4 = (android.app.Activity) r4
            if (r4 == 0) goto L_0x0069
            com.transsion.wrapperad.install.appinfo.AppChangeInfo r5 = r8.f70286b
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r3, r5)
            if (r5 != 0) goto L_0x0069
            if (r3 == 0) goto L_0x0069
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r6 = "dialog_name"
            java.lang.String r7 = "ad_active"
            r5.put(r6, r7)
            java.lang.Class r6 = r4.getClass()
            java.lang.String r6 = r6.getSimpleName()
            java.lang.String r7 = "activity_name"
            r5.put(r7, r6)
            java.lang.String r6 = "module_name"
            java.lang.String r7 = "show"
            r5.put(r6, r7)
            java.lang.String r6 = "package_name"
            java.lang.String r7 = r3.getPackageName()
            r5.put(r6, r7)
            hj.i r6 = hj.i.f61672a
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r7 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r7)
            java.lang.String r7 = "dialog_show"
            r6.s(r4, r7, r5)
        L_0x0069:
            r8.f70286b = r3
            r4 = 0
            r5 = 0
            if (r3 != 0) goto L_0x007d
            boolean r3 = r8.f70288d
            if (r3 == 0) goto L_0x0075
            r8.f70288d = r5
        L_0x0075:
            r3 = 2
            ii.b.d(r1, r2, r5, r3, r4)
            r8.setVisibility(r0)
            goto L_0x00a7
        L_0x007d:
            boolean r3 = r1.a(r2)
            if (r3 != 0) goto L_0x0087
            r8.setVisibility(r0)
            return
        L_0x0087:
            com.transsion.wrapperad.install.appinfo.AppChangeInfo r0 = r8.f70286b
            if (r0 == 0) goto L_0x00a7
            r8.setVisibility(r5)
            r3 = 1
            r8.f70288d = r3
            com.transsion.wrapperad.install.ui.e r3 = new com.transsion.wrapperad.install.ui.e
            r3.<init>(r8)
            r1.f(r2, r3)
            java.lang.ref.WeakReference r1 = r8.f70285a
            if (r1 == 0) goto L_0x00a4
            java.lang.Object r1 = r1.get()
            r4 = r1
            android.app.Activity r4 = (android.app.Activity) r4
        L_0x00a4:
            r8.d(r4, r0)
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.install.ui.AppInstalledTipView.checkShow():void");
    }

    public final void onActivityPause(Activity activity) {
        Intrinsics.h(activity, "activity");
        a aVar = a.f70280a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onActivityPause " + activity);
        this.f70285a = null;
        reset();
    }

    public final void onActivityResume(Activity activity) {
        WeakReference weakReference;
        a aVar = a.f70280a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onActivityResume " + activity);
        if (activity != null) {
            weakReference = new WeakReference(activity);
        } else {
            weakReference = null;
        }
        this.f70285a = weakReference;
        d.f70305a.l(this);
        checkShow();
    }

    public void onAppInstalledTipEnd() {
        Activity activity;
        String str;
        WeakReference weakReference = this.f70285a;
        if (!(weakReference == null || (activity = (Activity) weakReference.get()) == null || this.f70286b == null)) {
            HashMap hashMap = new HashMap();
            hashMap.put("dialog_name", "ad_active");
            hashMap.put("activity_name", activity.getClass().getSimpleName());
            AppChangeInfo appChangeInfo = this.f70286b;
            if (appChangeInfo == null || (str = appChangeInfo.getPackageName()) == null) {
                str = " appChangeInfo == null";
            }
            hashMap.put("package_name", str);
            hashMap.put("module_name", "auto_close");
            i iVar = i.f61672a;
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            iVar.s(simpleName, "dialog_show", hashMap);
        }
        reset();
        b.f61994a.e("AppInstallTip", true);
    }

    public void onAppInstalledTipStart() {
        checkShow();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        int i11 = configuration.orientation;
        if (i11 == 1) {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = getClassTag();
            a.C0299a.g(aVar, classTag + " --> onConfigurationChanged() --> 竖屏 模式", false, 2, (Object) null);
            f(y.e() - (a0.a(12.0f) * 2));
        } else if (i11 == 2) {
            a.C0299a aVar2 = lg.a.f27369a;
            String classTag2 = getClassTag();
            a.C0299a.g(aVar2, classTag2 + " --> onConfigurationChanged() --> 横屏 模式", false, 2, (Object) null);
            f(a0.a(336.0f));
        }
    }

    public final void reset() {
        d.f70305a.d();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AppInstalledTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppInstalledTipView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AppInstalledTipView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
    }
}
