package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.core.content.b;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.helper.d;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsnet.downloader.R$style;
import java.util.HashMap;
import jg.a;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R0\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020)0(j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020)`*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/transsion/postdetail/ui/dialog/SpeedConfigDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "speed", "", "r0", "(F)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/transsion/postdetail/ui/dialog/o;", "c", "Lkotlin/Lazy;", "o0", "()Lcom/transsion/postdetail/ui/dialog/o;", "speedViewModel", "", "d", "Z", "isPortrait", "()Z", "q0", "(Z)V", "", "e", "[Ljava/lang/Float;", "speedConfigs", "Ljava/util/HashMap;", "Lcom/transsion/baseui/widget/GradientTextView;", "Lkotlin/collections/HashMap;", "f", "Ljava/util/HashMap;", "itemViewMap", "g", "F", "currentSpeed", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SpeedConfigDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f58318c = FragmentViewModelLazyKt.a(this, Reflection.b(o.class), new SpeedConfigDialog$special$$inlined$activityViewModels$default$1(this), new SpeedConfigDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: d  reason: collision with root package name */
    private boolean f58319d;

    /* renamed from: e  reason: collision with root package name */
    private final Float[] f58320e = {Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f)};

    /* renamed from: f  reason: collision with root package name */
    private final HashMap f58321f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private float f58322g = d.f52517a.d();

    private final o o0() {
        return (o) this.f58318c.getValue();
    }

    /* access modifiers changed from: private */
    public static final void p0(SpeedConfigDialog speedConfigDialog, float f11, View view) {
        speedConfigDialog.r0(f11);
    }

    private final void r0(float f11) {
        float f12 = this.f58322g;
        if (f12 != f11) {
            GradientTextView gradientTextView = (GradientTextView) this.f58321f.get(Float.valueOf(f12));
            if (gradientTextView != null) {
                gradientTextView.setTextColor(-1);
            }
            GradientTextView gradientTextView2 = (GradientTextView) this.f58321f.get(Float.valueOf(f11));
            if (gradientTextView2 != null) {
                gradientTextView2.setGradientColors(b.getColor(Utils.a(), R$color.brand_new_gradient_start), b.getColor(Utils.a(), R$color.brand_new_gradient_center), b.getColor(Utils.a(), R$color.brand_new_gradient_end));
            }
            this.f58322g = f11;
            o0().c(f11);
            dismiss();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.DownloadBottomDialogTheme);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        return layoutInflater.inflate(R$layout.dialog_speed_config, viewGroup, false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        String str;
        View view2 = view;
        Intrinsics.h(view2, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        LinearLayout linearLayout = (LinearLayout) view2.findViewById(R$id.ll_root);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i.e(48.0f));
        Float[] fArr = this.f58320e;
        int length = fArr.length;
        int i11 = 0;
        while (i11 < length) {
            Float f11 = fArr[i11];
            float floatValue = f11.floatValue();
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = "getContext(...)";
            GradientTextView gradientTextView = r10;
            GradientTextView gradientTextView2 = new GradientTextView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
            gradientTextView.setGravity(17);
            if (this.f58322g == floatValue) {
                gradientTextView.setGradientColors(b.getColor(Utils.a(), R$color.brand_new_gradient_start), b.getColor(Utils.a(), R$color.brand_new_gradient_center), b.getColor(Utils.a(), R$color.brand_new_gradient_end));
            } else {
                gradientTextView.setGradientColors(b.getColor(Utils.a(), R$color.white), b.getColor(Utils.a(), R$color.white), b.getColor(Utils.a(), R$color.white));
            }
            gradientTextView.setTextSize(16.0f);
            Context context2 = view.getContext();
            Intrinsics.g(context2, str2);
            gradientTextView.setTypeface(a.c(context2));
            int i12 = (int) floatValue;
            if (((float) i12) == floatValue) {
                str = i12 + "x";
            } else {
                str = floatValue + "x";
            }
            gradientTextView.setText(str);
            gradientTextView.setOnClickListener(new n(this, floatValue));
            linearLayout.addView(gradientTextView, layoutParams);
            this.f58321f.put(f11, gradientTextView);
            i11++;
            View view3 = view;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable((Drawable) null);
            if (this.f58319d) {
                window.setWindowAnimations(com.tn.lib.widget.R$style.bottom_dialog_animation);
                window.setGravity(80);
                window.setLayout(-1, -2);
            } else {
                window.setWindowAnimations(com.tn.lib.widget.R$style.ActionSheetDialogRight);
                window.setGravity(GravityCompat.END);
                window.setLayout(a0.a(140.0f), -1);
            }
            ImmersionBar with = ImmersionBar.with((DialogFragment) this);
            with.hideBar(BarHide.FLAG_HIDE_BAR);
            with.init();
        }
    }

    public final void q0(boolean z10) {
        this.f58319d = z10;
    }
}
