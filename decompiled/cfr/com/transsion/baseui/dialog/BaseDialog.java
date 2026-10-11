/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import ck.a;
import ck.b;
import ck.c;
import ck.d;
import ck.g;
import ck.u;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public abstract class BaseDialog
extends DialogFragment
implements hj.a {
    private DialogInterface.OnDismissListener a;
    private final Lazy b;

    public BaseDialog() {
        Object object = new a(this);
        this.b = object = LazyKt.b((Function0)object);
    }

    public BaseDialog(int n8) {
        super(n8);
        Object object = new a(this);
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void X(View view) {
        BaseDialog.g0(view);
    }

    public static /* synthetic */ hj.b Y(BaseDialog baseDialog) {
        return BaseDialog.h0(baseDialog);
    }

    public static /* synthetic */ WindowInsetsCompat Z(int n8, View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        return BaseDialog.f0(n8, view, view2, windowInsetsCompat);
    }

    public static /* synthetic */ void a0(BaseDialog baseDialog) {
        BaseDialog.i0(baseDialog);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int c0(Context object) {
        try {
            return com.blankj.utilcode.util.d.a();
        }
        catch (Exception exception) {
            String string2;
            String string3;
            String string4;
            int n8 = 0;
            try {
                object = ((Context)object).getResources();
                string4 = "navigation_bar_height";
                string3 = "dimen";
                string2 = "android";
            }
            catch (Exception exception2) {
                return n8;
            }
            int n9 = ((Resources)object).getIdentifier(string4, string3, string2);
            if (n9 <= 0) return n8;
            n8 = ((Resources)object).getDimensionPixelSize(n9);
            return n8;
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void e0() {
        block18: {
            block19: {
                block17: {
                    var1_1 = this.getDialog();
                    if (var1_1 == null || (var1_1 = var1_1.getWindow()) == null) break block18;
                    if ((var1_1 = var1_1.getDecorView()) == null) {
                        return;
                    }
                    var2_2 = this.getView();
                    if (var2_2 == null) {
                        return;
                    }
                    var3_3 = this.requireContext();
                    var4_4 = "requireContext(...)";
                    Intrinsics.g(var3_3, var4_4);
                    var5_5 = this.c0((Context)var3_3);
                    var6_6 = var2_2 instanceof ViewGroup;
                    var7_7 = null;
                    if (var6_6) {
                        var8_8 = var2_2;
                        var8_8 = (ViewGroup)var2_2;
                        var8_8.setFitsSystemWindows(false);
                        var9_9 = var8_8.getBackground();
                        if (var9_9 == null) {
                            var10_10 = var8_8.getChildCount();
                            if (var10_10 > 0) {
                                var9_9 = var8_8.getChildAt(0);
                            } else {
                                var10_10 = 0;
                                var9_9 = null;
                            }
                            if (var9_9 != null && (var9_9 = var9_9.getBackground()) != null) {
                                var8_8.setBackground((Drawable)var9_9);
                            } else {
                                var2_2.setBackgroundColor(0);
                            }
                        }
                    }
                    var8_8 = new c(var5_5, (View)var2_2);
                    ViewCompat.setOnApplyWindowInsetsListener((View)var1_1, (OnApplyWindowInsetsListener)var8_8);
                    if (var5_5 <= 0) break block19;
                    if (!var6_6) ** GOTO lbl45
                    var8_8 = var2_2;
                    var8_8 = (ViewGroup)var2_2;
                    var10_10 = var8_8.getChildCount();
                    if (var10_10 <= 0) ** GOTO lbl45
                    var10_10 = (var8_8 = var8_8.getChildAt(0)) instanceof ViewGroup;
                    if (var10_10 != 0) {
                        var8_8 = (ViewGroup)var8_8;
                    } else {
                        while (true) {
                            var8_8 = null;
                            break block17;
                            break;
                        }
lbl45:
                        // 2 sources

                        if (!var6_6) ** continue;
                        var8_8 = var2_2;
                        var8_8 = (ViewGroup)var2_2;
                    }
                }
                if (var8_8 != null) {
                    var10_10 = var8_8.getPaddingLeft();
                    var11_11 = var8_8.getPaddingTop();
                    var12_12 = var8_8.getPaddingRight();
                    var13_13 = var8_8.getPaddingBottom();
                    if (var13_13 >= var5_5) {
                        var5_5 = var13_13;
                    }
                    var13_13 = var8_8.getPaddingBottom();
                    if (var13_13 != var5_5) {
                        var8_8.setPadding(var10_10, var11_11, var12_12, var5_5);
                    }
                }
                if (var6_6 && (var3_3 = (var2_2 = (ViewGroup)var2_2).getBackground()) == null) {
                    var5_5 = var2_2.getChildCount();
                    if (var5_5 > 0) {
                        var7_7 = var2_2.getChildAt(0);
                    }
                    if (var7_7 != null && (var3_3 = var7_7.getBackground()) != null) {
                        var2_2.setBackground((Drawable)var3_3);
                    }
                }
            }
            ViewCompat.requestApplyInsets((View)var1_1);
            var2_2 = new d((View)var1_1);
            var14_14 = 100;
            var1_1.postDelayed((Runnable)var2_2, var14_14);
        }
    }

    /*
     * Unable to fully structure code
     */
    private static final WindowInsetsCompat f0(int var0, View var1_1, View var2_2, WindowInsetsCompat var3_3) {
        block11: {
            Intrinsics.h(var2_2, "v");
            Intrinsics.h(var3_3, "insets");
            var4_4 = WindowInsetsCompat$Type.navigationBars();
            var5_5 = var3_3.getInsets(var4_4);
            var6_6 = "getInsets(...)";
            Intrinsics.g(var5_5, var6_6);
            var7_7 = WindowInsetsCompat$Type.systemGestures();
            var8_8 = var3_3.getInsets(var7_7);
            Intrinsics.g(var8_8, var6_6);
            var4_4 = var5_5.d;
            var9_9 = 0;
            var6_6 = null;
            if (var4_4 > 0) {
                while (true) {
                    var0 = var4_4;
                    break;
                }
            } else {
                if ((var4_4 = var8_8.d) > 0) ** continue;
                if (var0 <= 0) {
                    var0 = 0;
                }
            }
            var2_2.setPadding(0, 0, 0, 0);
            if (var0 <= 0) break block11;
            var10_10 = var1_1 instanceof ViewGroup;
            var4_4 = 0;
            var5_5 = null;
            if (var10_10 == 0) ** GOTO lbl-1000
            var8_8 = var1_1;
            var8_8 = (ViewGroup)var1_1;
            var11_11 = var8_8.getChildCount();
            if (var11_11 > 0) {
                var1_1 = var8_8.getChildAt(0);
                var10_10 = var1_1 instanceof ViewGroup;
                if (var10_10 != 0) {
                    var5_5 = var1_1;
                    var5_5 = (ViewGroup)var1_1;
                }
            } else if (var10_10 != 0) {
                var5_5 = var1_1;
                var5_5 = (ViewGroup)var1_1;
            }
            if (var5_5 != null) {
                var12_12 = var5_5.getPaddingLeft();
                var10_10 = var5_5.getPaddingTop();
                var9_9 = var5_5.getPaddingRight();
                var7_7 = var5_5.getPaddingBottom();
                if (var7_7 >= var0) {
                    var0 = var7_7;
                }
                var7_7 = var5_5.getPaddingBottom();
                if (var7_7 != var0) {
                    var5_5.setPadding(var12_12, var10_10, var9_9, var0);
                }
            }
        }
        return var3_3;
    }

    private static final void g0(View view) {
        ViewCompat.requestApplyInsets(view);
    }

    private static final hj.b h0(BaseDialog baseDialog) {
        return baseDialog.newLogViewConfig();
    }

    private static final void i0(BaseDialog baseDialog) {
        baseDialog.e0();
    }

    private final void m0(FragmentManager fragmentManager, String string2) {
        block6: {
            IllegalStateException illegalStateException2;
            block8: {
                Exception exception2;
                block7: {
                    block5: {
                        fragmentManager.g0();
                        boolean bl = this.isAdded();
                        if (bl) break block5;
                        Fragment fragment = fragmentManager.k0(string2);
                        if (fragment != null) break block5;
                        try {
                            this.show(fragmentManager, string2);
                            break block6;
                        }
                        catch (Exception exception2) {
                            break block7;
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block8;
                        }
                    }
                    return;
                }
                exception2.printStackTrace();
                break block6;
            }
            illegalStateException2.printStackTrace();
        }
    }

    public boolean b0() {
        return true;
    }

    public String d0() {
        return null;
    }

    public final String getClassTag() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public hj.b getLogViewConfig() {
        return (hj.b)this.b.getValue();
    }

    public void j0(DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.h(onDismissListener, "dismissListener");
        this.a = onDismissListener;
    }

    public void k0(Context object, String string2) {
        block8: {
            boolean bl = object instanceof FragmentActivity;
            if (bl) {
                Object object2 = object;
                object2 = (FragmentActivity)object;
                boolean bl2 = ((Activity)object2).isFinishing();
                if (!bl2 && !(bl = ((Activity)object2).isDestroyed())) {
                    IllegalStateException illegalStateException2;
                    block10: {
                        object = (FragmentActivity)object;
                        object = ((FragmentActivity)object).getSupportFragmentManager();
                        object2 = "getSupportFragmentManager(...)";
                        Intrinsics.g(object, (String)object2);
                        try {
                            this.m0((FragmentManager)object, string2);
                            break block8;
                        }
                        catch (Exception exception) {
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block10;
                        }
                        exception.printStackTrace();
                        break block8;
                    }
                    illegalStateException2.printStackTrace();
                }
            }
        }
    }

    public void l0(Fragment object, String string2) {
        block5: {
            IllegalStateException illegalStateException2;
            block7: {
                String string3 = "fragment";
                Intrinsics.h(object, string3);
                object = ((Fragment)object).getChildFragmentManager();
                string3 = "getChildFragmentManager(...)";
                Intrinsics.g(object, string3);
                try {
                    this.show((FragmentManager)object, string2);
                    break block5;
                }
                catch (Exception exception) {
                }
                catch (IllegalStateException illegalStateException2) {
                    break block7;
                }
                exception.printStackTrace();
                break block5;
            }
            illegalStateException2.printStackTrace();
        }
    }

    public hj.b newLogViewConfig() {
        return hj.a$a.a(this);
    }

    public void onDestroy() {
        super.onDestroy();
        g g9 = g.a;
        String string2 = this.d0();
        g9.a(string2);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void onPause() {
        super.onPause();
        hj.a$a.b(this);
    }

    public void onResume() {
        super.onResume();
        hj.a$a.c(this);
    }

    public void onStart() {
        Object object;
        super.onStart();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 35;
        if (n8 >= n9 && (object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n9 = 0;
            WindowCompat.setDecorFitsSystemWindows((Window)object, false);
            ((Window)object).setNavigationBarColor(0);
            ((Window)object).setStatusBarColor(0);
            object = ((Window)object).getDecorView();
            b b9 = new b(this);
            ((View)object).post(b9);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void show(FragmentManager fragmentManager, String string2) {
        IllegalStateException illegalStateException2;
        block8: {
            Exception exception2;
            block7: {
                block6: {
                    Object object;
                    boolean bl;
                    block5: {
                        Object object2 = "manager";
                        Intrinsics.h(fragmentManager, (String)object2);
                        try {
                            fragmentManager.g0();
                            bl = this.isAdded();
                            if (bl) return;
                            object2 = fragmentManager.k0(string2);
                            if (object2 != null) {
                                return;
                            }
                            object2 = lg.a.a;
                            CharSequence charSequence = new StringBuilder();
                            object = "show dialog hasShownAnyDialogInSession ";
                            charSequence.append((String)object);
                            charSequence.append(this);
                            object = " :";
                            charSequence.append((String)object);
                            object = u.a;
                            int n8 = ((u)object).b();
                            charSequence.append(n8 != 0);
                            charSequence = charSequence.toString();
                            n8 = 2;
                            a$a.g((a$a)object2, (String)charSequence, false, n8, null);
                            bl = ((u)object).b();
                            if (!bl) break block5;
                            bl = this.b0();
                            if (!bl) {
                                return;
                            }
                            break block6;
                        }
                        catch (Exception exception2) {
                            break block7;
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block8;
                        }
                    }
                    bl = true;
                    ((u)object).c(bl);
                }
                super.show(fragmentManager, string2);
                return;
            }
            exception2.printStackTrace();
            return;
        }
        illegalStateException2.printStackTrace();
    }
}

