/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.c0;
import com.google.android.material.bottomsheet.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$string;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment$a;
import com.transsion.moviedetail.fragment.g0;
import com.transsion.moviedetail.fragment.h0;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import java.util.Date;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oh.b;

public final class ResourceDetectorDialogFragment
extends BaseDialog {
    public static final ResourceDetectorDialogFragment$a e;
    private ResourceDetectors c;
    private String d;

    static {
        ResourceDetectorDialogFragment$a resourceDetectorDialogFragment$a;
        e = resourceDetectorDialogFragment$a = new ResourceDetectorDialogFragment$a(null);
    }

    public ResourceDetectorDialogFragment() {
        int n8 = R$layout.dialog_resource_detector_layout;
        super(n8);
        this.d = "";
    }

    public static /* synthetic */ void n0(ResourceDetectorDialogFragment resourceDetectorDialogFragment, View view) {
        ResourceDetectorDialogFragment.t0(resourceDetectorDialogFragment, view);
    }

    public static /* synthetic */ void o0(ResourceDetectorDialogFragment resourceDetectorDialogFragment, View view) {
        ResourceDetectorDialogFragment.s0(resourceDetectorDialogFragment, view);
    }

    private final int p0() {
        int n8 = this.getResources().getDisplayMetrics().heightPixels;
        int n9 = n8 / 3;
        return n8 - n9;
    }

    private final SpannableString q0(String object) {
        SpannableString spannableString = new SpannableString((CharSequence)object);
        int n8 = StringsKt.c0((CharSequence)object, "etc", false, 2, null);
        int n9 = 17;
        String string2 = "#1FBDFF";
        if (n8 == 0) {
            object = Result.Companion;
            n8 = Color.parseColor(string2);
            object = new ForegroundColorSpan(n8);
            n8 = spannableString.length();
            spannableString.setSpan(object, 0, n8, n9);
            object = Unit.a;
            try {
                Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                Result$Companion result$Companion = Result.Companion;
                Object object2 = ResultKt.a(throwable);
                Result.constructor-impl(object2);
            }
            return spannableString;
        }
        Object object3 = Result.Companion;
        int n10 = Color.parseColor(string2);
        object3 = new ForegroundColorSpan(n10);
        String string3 = "etc";
        int n11 = 6;
        int n12 = StringsKt.o0((CharSequence)object, string3, 0, false, n11, null);
        spannableString.setSpan(object3, 0, n12, n9);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object3 = Result.Companion;
            Object object4 = ResultKt.a(throwable);
            Result.constructor-impl(object4);
        }
        return spannableString;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void r0(View var1_1) {
        block21: {
            block18: {
                block17: {
                    block19: {
                        block16: {
                            block20: {
                                var2_2 = R$id.ivClose;
                                var3_3 = (ImageView)var1_1.findViewById(var2_2);
                                var4_4 = new g0(this);
                                var3_3.setOnClickListener((View.OnClickListener)var4_4);
                                var2_2 = R$id.tvTitle;
                                var3_3 = (TextView)var1_1.findViewById(var2_2);
                                var4_4 = this.d;
                                var3_3.setText((CharSequence)var4_4);
                                var2_2 = R$id.tvUrl;
                                var3_3 = (TextView)var1_1.findViewById(var2_2);
                                var4_4 = null;
                                if (var3_3 != null) {
                                    var5_5 = this.c;
                                    if (var5_5 != null) {
                                        var5_5 = var5_5.getResourceLink();
                                    } else {
                                        var6_7 = 0;
                                        var5_5 = null;
                                    }
                                    var3_3.setText((CharSequence)var5_5);
                                }
                                var2_2 = R$id.tvSourceData;
                                var3_3 = (TextView)var1_1.findViewById(var2_2);
                                var5_5 = "";
                                if (var3_3 != null) {
                                    var7_8 = this.c;
                                    if (var7_8 == null || (var7_8 = var7_8.getSource()) == null) {
                                        var7_8 = var5_5;
                                    }
                                    var7_8 = this.q0((String)var7_8);
                                    var3_3.setText((CharSequence)var7_8);
                                    var7_8 = new h0(this);
                                    var3_3.setOnClickListener((View.OnClickListener)var7_8);
                                }
                                var2_2 = R$id.tvSizeData;
                                var3_3 = (TextView)var1_1.findViewById(var2_2);
                                var8_10 = 0L;
                                if (var3_3 == null) break block19;
                                var10_11 = this.c;
                                if (var10_11 == null || (var10_11 = var10_11.getType()) == null || (var11_12 = var10_11.intValue()) != 0) break block20;
                                var10_11 = this.c;
                                if (var10_11 != null && (var10_11 = var10_11.getTotalSize()) != null) {
                                    var12_13 = var10_11.longValue();
                                    break block16;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    while (true) {
                                        var12_13 = var8_10;
                                        break block16;
                                        break;
                                    }
                                }
                            }
                            ** while ((var10_11 = this.c) == null || (var10_11 = var10_11.getFirstSize()) == null)
lbl46:
                            // 1 sources

                            var12_13 = var10_11.longValue();
                        }
                        var14_14 = 1;
                        var10_11 = b.a(var12_13, var14_14);
                        var3_3.setText((CharSequence)var10_11);
                    }
                    if ((var3_3 = (TextView)var1_1.findViewById(var2_2 = R$id.tvDateData)) == null) break block21;
                    try {
                        var10_11 = Result.Companion;
                        var10_11 = this.c;
                        if (var10_11 != null && (var10_11 = var10_11.getUploadTime()) != null) {
                            var8_10 = Long.parseLong((String)var10_11);
                            var11_12 = 1000;
                        }
                        ** GOTO lbl-1000
                    }
                    catch (Throwable var7_9) {
                        break block17;
                    }
                    var12_13 = var11_12;
                    var8_10 *= var12_13;
lbl-1000:
                    // 2 sources

                    {
                        var7_8 = c0.g(var8_10);
                        var15_15 = "yyyy-MM-dd";
                        var7_8 = c0.b((Date)var7_8, (String)var15_15);
                        var15_15 = "date2String(...)";
                        Intrinsics.g(var7_8, (String)var15_15);
                    }
                    try {
                        var5_5 = Unit.a;
                        Result.constructor-impl(var5_5);
                        break block18;
                    }
                    catch (Throwable var5_6) {
                        var16_16 = var7_8;
                        var7_8 = var5_6;
                        var5_5 = var16_16;
                    }
                }
                var15_15 = Result.Companion;
                Result.constructor-impl(ResultKt.a((Throwable)var7_8));
                var7_8 = var5_5;
            }
            var3_3.setText((CharSequence)var7_8);
        }
        if ((var1_1 = (TextView)var1_1.findViewById(var2_2 = R$id.tvUploadedBy)) != null) {
            var3_3 = var1_1.getContext();
            var6_7 = R$string.base_ui_uploaded_by;
            var3_3 = var3_3.getString(var6_7);
            var5_5 = this.c;
            if (var5_5 != null) {
                var4_4 = var5_5.getUploadBy();
            }
            var5_5 = new StringBuilder();
            var5_5.append((String)var3_3);
            var5_5.append(" ");
            var5_5.append((String)var4_4);
            var3_3 = var5_5.toString();
            var1_1.setText((CharSequence)var3_3);
        }
    }

    private static final void s0(ResourceDetectorDialogFragment resourceDetectorDialogFragment, View view) {
        resourceDetectorDialogFragment.dismissAllowingStateLoss();
    }

    private static final void t0(ResourceDetectorDialogFragment resourceDetectorDialogFragment, View object) {
        object = TheRouter.c("/web/web");
        Object object2 = resourceDetectorDialogFragment.c;
        object2 = object2 != null ? ((ResourceDetectors)object2).getResourceLink() : null;
        object = ((Navigator)object).K("url", (String)object2).z("load_url_only", true);
        object2 = resourceDetectorDialogFragment.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        resourceDetectorDialogFragment.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        object = this.getArguments();
        if (object != null) {
            Object object2 = (ResourceDetectors)((Bundle)object).getSerializable("arguments_resource_detectors");
            this.c = object2;
            object2 = "arguments_resource_detectors_title";
            this.d = object = ((BaseBundle)object).getString((String)object2);
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        c c9 = new c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            layoutParams.height = n10 = this.p0();
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onResume() {
        Object object = this.getDialog();
        if (object != null) {
            Window window = ((Dialog)object).getWindow();
            if (window != null) {
                int n8 = -1;
                int n9 = -2;
                window.setLayout(n8, n9);
            }
            if ((object = ((Dialog)object).getWindow()) != null) {
                int n10 = 80;
                ((Window)object).setGravity(n10);
            }
        }
        super.onResume();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.r0(view);
    }
}

