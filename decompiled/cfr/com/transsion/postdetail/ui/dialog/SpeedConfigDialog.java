/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.helper.d;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.dialog.SpeedConfigDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.postdetail.ui.dialog.SpeedConfigDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.postdetail.ui.dialog.n;
import com.transsion.postdetail.ui.dialog.o;
import com.transsnet.downloader.R$style;
import java.io.Serializable;
import java.util.HashMap;
import jg.a;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

public final class SpeedConfigDialog
extends BaseDialog {
    private final Lazy c;
    private boolean d;
    private final Float[] e;
    private final HashMap f;
    private float g;

    public SpeedConfigDialog() {
        float f9;
        HashMap hashMap = Reflection.b(o.class);
        Serializable serializable = new SpeedConfigDialog$special$$inlined$activityViewModels$default$1(this);
        Serializable serializable2 = new SpeedConfigDialog$special$$inlined$activityViewModels$default$2(this);
        hashMap = FragmentViewModelLazyKt.a(this, (KClass)((Object)hashMap), serializable, serializable2);
        this.c = hashMap;
        hashMap = Float.valueOf(0.5f);
        serializable = Float.valueOf(0.75f);
        serializable2 = Float.valueOf(1.0f);
        Float f10 = Float.valueOf(1.25f);
        Float f11 = Float.valueOf(1.5f);
        Float f12 = Float.valueOf(2.0f);
        Float[] floatArray = new Float[]{hashMap, serializable, serializable2, f10, f11, f12};
        this.e = floatArray;
        this.f = hashMap = new HashMap();
        this.g = f9 = com.transsion.baselib.helper.d.a.d();
    }

    public static /* synthetic */ void n0(SpeedConfigDialog speedConfigDialog, float f9, View view) {
        SpeedConfigDialog.p0(speedConfigDialog, f9, view);
    }

    private final o o0() {
        return (o)this.c.getValue();
    }

    private static final void p0(SpeedConfigDialog speedConfigDialog, float f9, View view) {
        speedConfigDialog.r0(f9);
    }

    private final void r0(float f9) {
        float f10 = this.g;
        float f11 = f10 - f9;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 == false) {
            return;
        }
        Object object = this.f;
        Object object2 = Float.valueOf(f10);
        if ((object2 = (GradientTextView)((HashMap)object).get(object2)) != null) {
            f12 = -1;
            ((TextView)object2).setTextColor((int)f12);
        }
        object2 = this.f;
        object = Float.valueOf(f9);
        if ((object2 = (GradientTextView)((HashMap)object2).get(object)) != null) {
            object = Utils.a();
            int n8 = R$color.brand_new_gradient_start;
            f12 = b.getColor((Context)object, n8);
            Application application = Utils.a();
            int n9 = R$color.brand_new_gradient_center;
            n8 = b.getColor(application, n9);
            Application application2 = Utils.a();
            int n10 = R$color.brand_new_gradient_end;
            n9 = b.getColor(application2, n10);
            ((GradientTextView)object2).setGradientColors((int)f12, n8, n9);
        }
        this.g = f9;
        this.o0().c(f9);
        this.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n8);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        int n8 = R$layout.dialog_speed_config;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        SpeedConfigDialog speedConfigDialog = this;
        Object object = view;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        int n8 = R$id.ll_root;
        Object object2 = (LinearLayout)view.findViewById(n8);
        float f9 = 48.0f;
        int n9 = i.e(f9);
        int n10 = -1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n10, n9);
        for (Float f10 : this.e) {
            int n11;
            GradientTextView gradientTextView;
            float f11 = f10.floatValue();
            Object object3 = view.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            int n12 = 6;
            int n13 = 0;
            Application application = null;
            int n14 = 0;
            Object object4 = gradientTextView;
            Object object5 = string2;
            object = gradientTextView;
            gradientTextView = null;
            ((GradientTextView)object4)((Context)object3, null, 0, n12, null);
            ((TextView)object4).setGravity(17);
            float f12 = speedConfigDialog.g;
            float f13 = f12 == f11 ? 0 : (f12 < f11 ? -1 : 1);
            if (f13 == false) {
                object4 = Utils.a();
                n11 = R$color.brand_new_gradient_start;
                f13 = b.getColor((Context)object4, n11);
                object3 = Utils.a();
                n13 = R$color.brand_new_gradient_center;
                n11 = b.getColor((Context)object3, n13);
                application = Utils.a();
                n14 = R$color.brand_new_gradient_end;
                n13 = b.getColor(application, n14);
                ((GradientTextView)object).setGradientColors((int)f13, n11, n13);
            } else {
                object4 = Utils.a();
                n11 = R$color.white;
                f13 = b.getColor((Context)object4, n11);
                object3 = Utils.a();
                n13 = R$color.white;
                n11 = b.getColor((Context)object3, n13);
                application = Utils.a();
                n14 = R$color.white;
                n13 = b.getColor(application, n14);
                ((GradientTextView)object).setGradientColors((int)f13, n11, n13);
            }
            ((TextView)object).setTextSize(16.0f);
            object4 = view.getContext();
            Intrinsics.g(object4, (String)object5);
            object5 = a.c((Context)object4);
            ((TextView)object).setTypeface((Typeface)object5);
            n10 = (int)f11;
            f12 = n10;
            f13 = f12 == f11 ? 0 : (f12 < f11 ? -1 : 1);
            object3 = "x";
            if (f13 == false) {
                object4 = new StringBuilder();
                ((StringBuilder)object4).append(n10);
                ((StringBuilder)object4).append((String)object3);
                object5 = ((StringBuilder)object4).toString();
            } else {
                object5 = new StringBuilder();
                ((StringBuilder)object5).append(f11);
                ((StringBuilder)object5).append((String)object3);
                object5 = ((StringBuilder)object5).toString();
            }
            ((TextView)object).setText((CharSequence)object5);
            object5 = new n(speedConfigDialog, f11);
            ((View)object).setOnClickListener((View.OnClickListener)object5);
            ((ViewGroup)object2).addView((View)object, layoutParams);
            object5 = speedConfigDialog.f;
            object5.put(f10, object);
            object = view;
            n10 = -1;
        }
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            ((Window)object).setDimAmount(0.0f);
            float f14 = 0.0f;
            object2 = null;
            ((Window)object).setBackgroundDrawable(null);
            n8 = speedConfigDialog.d ? 1 : 0;
            if (n8 != 0) {
                n8 = com.tn.lib.widget.R$style.bottom_dialog_animation;
                ((Window)object).setWindowAnimations(n8);
                ((Window)object).setGravity(80);
                n8 = -2;
                f14 = 0.0f / 0.0f;
                int n15 = -1;
                ((Window)object).setLayout(n15, n8);
            } else {
                int n16 = -1;
                n8 = com.tn.lib.widget.R$style.ActionSheetDialogRight;
                ((Window)object).setWindowAnimations(n8);
                ((Window)object).setGravity(0x800005);
                f14 = 140.0f;
                n8 = a0.a(f14);
                ((Window)object).setLayout(n8, n16);
            }
            object = ImmersionBar.with(this);
            object2 = BarHide.FLAG_HIDE_BAR;
            ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
            ((ImmersionBar)object).init();
        }
    }

    public final void q0(boolean bl) {
        this.d = bl;
    }
}

