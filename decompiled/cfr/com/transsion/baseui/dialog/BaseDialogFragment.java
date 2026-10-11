/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import ck.f;
import ck.g;
import com.transsion.baselib.report.g$a;
import com.transsion.baseui.R$style;
import g4.a;
import hj.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseDialogFragment
extends DialogFragment
implements com.transsion.baselib.report.g {
    private final Function3 a;
    private a b;
    private final Lazy c;
    private final Lazy d;

    public BaseDialogFragment(Function3 object) {
        Intrinsics.h(object, "bindingInflater");
        this.a = object;
        super(this);
        this.c = object = LazyKt.b((Function0)object);
        object = new f(this);
        this.d = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b X(BaseDialogFragment baseDialogFragment) {
        return BaseDialogFragment.e0(baseDialogFragment);
    }

    public static /* synthetic */ a Y(BaseDialogFragment baseDialogFragment) {
        return BaseDialogFragment.f0(baseDialogFragment);
    }

    private static final b e0(BaseDialogFragment baseDialogFragment) {
        return baseDialogFragment.newLogViewConfig();
    }

    private static final a f0(BaseDialogFragment object) {
        object = ((BaseDialogFragment)object).b;
        Intrinsics.e(object);
        return object;
    }

    private final void h0(FragmentManager fragmentManager, String string2) {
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

    protected boolean Z() {
        return true;
    }

    public final void a0() {
        try {
            this.dismissAllowingStateLoss();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        catch (IllegalStateException illegalStateException) {
            illegalStateException.printStackTrace();
        }
    }

    public String b0() {
        return null;
    }

    public abstract void c0();

    protected void d0(Window window) {
        int n8;
        Intrinsics.h(window, "window");
        WindowManager.LayoutParams layoutParams = window.getAttributes();
        layoutParams.height = n8 = -2;
        layoutParams.width = n8;
        n8 = 17;
        window.setGravity(n8);
        Dialog dialog = this.getDialog();
        if (dialog != null) {
            boolean bl = this.Z();
            dialog.setCanceledOnTouchOutside(bl);
        }
        window.setAttributes(layoutParams);
    }

    public final void g0(Context object, String string2) {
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
                            this.h0((FragmentManager)object, string2);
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

    public b getLogViewConfig() {
        return (b)this.d.getValue();
    }

    protected final a getMViewBinding() {
        return (a)this.c.getValue();
    }

    public abstract void initView();

    public b newLogViewConfig() {
        return g$a.a(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.NormalDialogTheme;
        this.setStyle(0, n8);
    }

    public View onCreateView(LayoutInflater object, ViewGroup viewGroup, Bundle object2) {
        Intrinsics.h(object, "inflater");
        object2 = this.a;
        Boolean bl = Boolean.FALSE;
        this.b = object = (a)object2.invoke(object, viewGroup, bl);
        this.initView();
        object = this.getMViewBinding().getRoot();
        Intrinsics.g(object, "getRoot(...)");
        return object;
    }

    public void onDestroy() {
        super.onDestroy();
        g g9 = g.a;
        String string2 = this.b0();
        g9.a(string2);
    }

    public void onPause() {
        super.onPause();
        g$a.b(this);
    }

    public void onResume() {
        super.onResume();
        g$a.c(this);
    }

    public void onStart() {
        super.onStart();
        this.c0();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            this.d0((Window)object);
        }
    }

    public void show(FragmentManager object, String string2) {
        block8: {
            IllegalStateException illegalStateException2;
            block10: {
                Exception exception2;
                block9: {
                    block7: {
                        Object object2 = "manager";
                        Intrinsics.h(object, (String)object2);
                        ((FragmentManager)object).g0();
                        boolean bl = this.isAdded();
                        if (bl) break block7;
                        object2 = ((FragmentManager)object).k0(string2);
                        if (object2 != null) break block7;
                        super.show((FragmentManager)object, string2);
                        object = g.a;
                        string2 = this.b0();
                        try {
                            ((g)object).b(string2);
                            break block8;
                        }
                        catch (Exception exception2) {
                            break block9;
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block10;
                        }
                    }
                    return;
                }
                exception2.printStackTrace();
                break block8;
            }
            illegalStateException2.printStackTrace();
        }
    }
}

