/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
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
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.install.a;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import com.transsion.wrapperad.install.ui.d;
import com.transsion.wrapperad.install.ui.e;
import com.transsion.wrapperad.install.ui.f;
import hj.i;
import ii.b;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class AppInstalledTipView
extends FrameLayout
implements com.transsion.wrapperad.install.ui.a {
    private WeakReference a;
    private AppChangeInfo b;
    private View c;
    private boolean d;

    public AppInstalledTipView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public AppInstalledTipView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public AppInstalledTipView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public /* synthetic */ AppInstalledTipView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ Unit a(AppInstalledTipView appInstalledTipView) {
        return AppInstalledTipView.c(appInstalledTipView);
    }

    public static /* synthetic */ void b(AppInstalledTipView appInstalledTipView, AppChangeInfo appChangeInfo, Activity activity, View view) {
        AppInstalledTipView.e(appInstalledTipView, appChangeInfo, activity, view);
    }

    private static final Unit c(AppInstalledTipView appInstalledTipView) {
        appInstalledTipView.setVisibility(8);
        ii.b.a.e("AppInstallTip", true);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d(Activity object, AppChangeInfo object2) {
        block9: {
            block10: {
                block11: {
                    Throwable throwable3;
                    block8: {
                        Object object3;
                        Object object4;
                        Object object5;
                        block7: {
                            int n8;
                            int n9;
                            if (object == null || (n9 = ((Activity)object).isFinishing()) != 0 || (n9 = ((Activity)object).isDestroyed()) != 0) break block9;
                            object5 = this.c;
                            if (object5 == null) {
                                object5 = LayoutInflater.from(this.getContext());
                                n8 = R$layout.base_ui_app_installed_tip_view_layout;
                                object4 = null;
                                this.c = object5 = ((LayoutInflater)object5).inflate(n8, null);
                                this.addView((View)object5);
                            }
                            object5 = com.transsion.wrapperad.install.a.a;
                            object3 = this.getClassTag();
                            object4 = new StringBuilder();
                            ((StringBuilder)object4).append((String)object3);
                            ((StringBuilder)object4).append(" --> showView() --> \u5c55\u793a");
                            object3 = ((StringBuilder)object4).toString();
                            ((a)object5).a((String)object3);
                            object5 = this.c;
                            if (object5 != null && (object5 = (ShapeableImageView)((View)object5).findViewById(n8 = R$id.ivIcon)) != null) {
                                try {
                                    object3 = Result.Companion;
                                    object3 = this.getContext();
                                    object3 = Glide.with((Context)object3);
                                    object4 = ((AppChangeInfo)object2).getIcon();
                                    object3 = ((RequestManager)object3).load((Drawable)object4);
                                    object5 = ((RequestBuilder)object3).into((ImageView)object5);
                                    object5 = Result.constructor-impl(object5);
                                }
                                catch (Throwable throwable2) {
                                    object3 = Result.Companion;
                                    object5 = Result.constructor-impl(ResultKt.a(throwable2));
                                }
                                Result.box-impl(object5);
                            }
                            if ((object5 = this.c) != null && (object5 = (FrameLayout)((View)object5).findViewById(n8 = R$id.flContainer)) != null) {
                                object3 = new f(this, (AppChangeInfo)object2, (Activity)object);
                                ((View)object5).setOnClickListener((View.OnClickListener)object3);
                            }
                            if ((object = this.c) == null || (object = (TextView)((View)object).findViewById(n9 = R$id.tvTitle)) == null) break block10;
                            try {
                                object5 = Result.Companion;
                                object5 = ((AppChangeInfo)object2).getAppName();
                                object3 = new StringBuilder();
                                ((StringBuilder)object3).append((String)object5);
                                object5 = " app installed.";
                                ((StringBuilder)object3).append((String)object5);
                                object5 = ((StringBuilder)object3).toString();
                                object3 = yx.a.a;
                                object4 = this.getContext();
                                String string2 = "getContext(...)";
                                Intrinsics.g(object4, string2);
                                object2 = ((AppChangeInfo)object2).getAppName();
                                if (object2 != null) break block7;
                                object2 = "";
                            }
                            catch (Throwable throwable3) {
                                break block8;
                            }
                        }
                        object2 = ((yx.a)object3).b((Context)object4, (String)object2, (String)object5);
                        ((TextView)object).setText((CharSequence)object2);
                        object = Unit.a;
                        object = Result.constructor-impl(object);
                        break block11;
                    }
                    object2 = Result.Companion;
                    object = Result.constructor-impl(ResultKt.a(throwable3));
                }
                Result.box-impl(object);
            }
            return;
        }
        object = com.transsion.wrapperad.install.a.a;
        object2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> showView() --> activity == null || activity.isFinishing || activity.isDestroyed");
        object2 = stringBuilder.toString();
        ((a)object).a((String)object2);
    }

    private static final void e(AppInstalledTipView object, AppChangeInfo object2, Activity activity, View hashMap) {
        boolean bl;
        hashMap = ti.e.a;
        Context context = ((View)object).getContext();
        CharSequence charSequence = ((AppChangeInfo)object2).getPackageName();
        boolean bl2 = ((ti.e)((Object)hashMap)).b(context, (String)charSequence);
        boolean bl3 = true;
        if (bl2) {
            hashMap = com.transsion.wrapperad.install.a.a;
            object = ((AppInstalledTipView)object).getClassTag();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(" --> showView() --> \u5df2\u5b89\u88c5\u5e94\u7528\u88ab\u6253\u5f00");
            object = ((StringBuilder)charSequence).toString();
            ((a)((Object)hashMap)).a((String)object);
            bl = bl3;
        } else {
            hashMap = com.transsion.wrapperad.install.a.a;
            object = ((AppInstalledTipView)object).getClassTag();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(" --> showView() --> \u6253\u5f00\u5e94\u7528\u5931\u8d25");
            object = ((StringBuilder)charSequence).toString();
            ((a)((Object)hashMap)).a((String)object);
            bl = false;
            object = null;
        }
        hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "ad_active");
        charSequence = activity.getClass().getSimpleName();
        hashMap.put("activity_name", (String)charSequence);
        object2 = ((AppChangeInfo)object2).getPackageName();
        hashMap.put("package_name", (String)object2);
        object = String.valueOf(bl);
        hashMap.put("is_success", (String)object);
        object = i.a;
        object2 = activity.getClass().getSimpleName();
        Intrinsics.g(object2, "getSimpleName(...)");
        ((i)object).s((String)object2, "click", hashMap);
        com.transsion.wrapperad.install.ui.d.a.h(bl3);
        ii.b.a.e("AppInstallTip", bl3);
    }

    private final void f(int n8) {
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = n8;
        this.setLayoutParams(layoutParams);
    }

    private final String getClassTag() {
        String string2 = AppInstalledTipView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void checkShow() {
        Serializable serializable;
        boolean bl;
        int n8 = 8;
        this.setVisibility(n8);
        Object object = ii.b.a;
        String string2 = "AppInstallTip";
        boolean n9 = ((b)object).a(string2);
        if (!n9) {
            return;
        }
        Object object2 = com.transsion.wrapperad.install.ui.d.a.j();
        Object object3 = this.a;
        if (object3 != null && (object3 = (Activity)((Reference)object3).get()) != null && !(bl = Intrinsics.c(object2, serializable = this.b)) && object2 != null) {
            serializable = new HashMap();
            serializable.put("dialog_name", "ad_active");
            Object object4 = object3.getClass().getSimpleName();
            serializable.put("activity_name", object4);
            serializable.put("module_name", "show");
            String string3 = ((AppChangeInfo)object2).getPackageName();
            serializable.put("package_name", string3);
            object4 = i.a;
            object3 = object3.getClass().getSimpleName();
            Intrinsics.g(object3, "getSimpleName(...)");
            string3 = "dialog_show";
            ((i)object4).s((String)object3, string3, (Map)((Object)serializable));
        }
        this.b = object2;
        object3 = null;
        bl = false;
        serializable = null;
        if (object2 == null) {
            boolean bl2 = this.d;
            if (bl2) {
                this.d = false;
            }
            int n10 = 2;
            ii.b.d((b)object, string2, false, n10, null);
            this.setVisibility(n8);
        } else {
            boolean bl3 = ((b)object).a(string2);
            if (!bl3) {
                this.setVisibility(n8);
                return;
            }
            AppChangeInfo appChangeInfo = this.b;
            if (appChangeInfo != null) {
                boolean bl4;
                this.setVisibility(0);
                this.d = bl4 = true;
                object2 = new e(this);
                ((b)object).f(string2, (Function0)object2);
                object = this.a;
                if (object != null) {
                    object3 = object = ((Reference)object).get();
                    object3 = (Activity)object;
                }
                this.d((Activity)object3, appChangeInfo);
            }
        }
    }

    public final void onActivityPause(Activity object) {
        Intrinsics.h(object, "activity");
        a a9 = com.transsion.wrapperad.install.a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onActivityPause ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        a9.a((String)object);
        this.a = null;
        this.reset();
    }

    public final void onActivityResume(Activity activity) {
        WeakReference<Activity> weakReference = com.transsion.wrapperad.install.a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onActivityResume ");
        stringBuilder.append(activity);
        string2 = stringBuilder.toString();
        ((a)((Object)weakReference)).a(string2);
        weakReference = activity != null ? new WeakReference<Activity>(activity) : null;
        this.a = weakReference;
        com.transsion.wrapperad.install.ui.d.a.l(this);
        this.checkShow();
    }

    public void onAppInstalledTipEnd() {
        Serializable serializable;
        Object object = this.a;
        if (object != null && (object = (Activity)((Reference)object).get()) != null && (serializable = this.b) != null) {
            serializable = new HashMap();
            serializable.put("dialog_name", "ad_active");
            Object object2 = object.getClass().getSimpleName();
            String string2 = "activity_name";
            serializable.put(string2, object2);
            object2 = this.b;
            if (object2 == null || (object2 = ((AppChangeInfo)object2).getPackageName()) == null) {
                object2 = " appChangeInfo == null";
            }
            serializable.put("package_name", object2);
            serializable.put("module_name", "auto_close");
            object2 = i.a;
            object = object.getClass().getSimpleName();
            Intrinsics.g(object, "getSimpleName(...)");
            string2 = "dialog_show";
            ((i)object2).s((String)object, string2, (Map)((Object)serializable));
        }
        this.reset();
        ii.b.a.e("AppInstallTip", true);
    }

    public void onAppInstalledTipStart() {
        this.checkShow();
    }

    protected void onConfigurationChanged(Configuration object) {
        String string2 = "newConfig";
        Intrinsics.h(object, string2);
        super.onConfigurationChanged((Configuration)object);
        int n8 = ((Configuration)object).orientation;
        int n9 = 1;
        float f9 = Float.MIN_VALUE;
        int n10 = 2;
        if (n8 != n9) {
            if (n8 == n10) {
                object = lg.a.a;
                string2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> onConfigurationChanged() --> \u6a2a\u5c4f \u6a21\u5f0f");
                string2 = stringBuilder.toString();
                a$a.g((a$a)object, string2, false, n10, null);
                float f10 = 336.0f;
                n8 = a0.a(f10);
                this.f(n8);
            }
        } else {
            object = lg.a.a;
            string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> onConfigurationChanged() --> \u7ad6\u5c4f \u6a21\u5f0f");
            string2 = stringBuilder.toString();
            a$a.g((a$a)object, string2, false, n10, null);
            n8 = y.e();
            f9 = 12.0f;
            n9 = a0.a(f9) * n10;
            this.f(n8 -= n9);
        }
    }

    public final void reset() {
        com.transsion.wrapperad.install.ui.d.a.d();
    }
}

