package com.transsion.baseui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import ck.e;
import ck.f;
import com.transsion.baselib.report.g;
import com.transsion.baseui.R$style;
import g4.a;
import hj.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B)\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0010H&¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010%\u001a\u00020\u0010H&¢\u0006\u0004\b%\u0010\u001dJ\u0011\u0010&\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b)\u0010\u0012J!\u0010,\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0010¢\u0006\u0004\b.\u0010\u001dJ\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u001dJ\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010\u001dJ\u000f\u00101\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u0010\u001dR.\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010;\u001a\u00028\u00008DX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010@\u001a\u0004\u0018\u00010<8VX\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/transsion/baseui/dialog/BaseDialogFragment;", "Lg4/a;", "VB", "Landroidx/fragment/app/DialogFragment;", "Lcom/transsion/baselib/report/g;", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "bindingInflater", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "tag", "", "h0", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "inflater", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "()V", "Landroid/view/Window;", "window", "d0", "(Landroid/view/Window;)V", "Z", "()Z", "initView", "c0", "b0", "()Ljava/lang/String;", "manager", "show", "Landroid/content/Context;", "context", "g0", "(Landroid/content/Context;Ljava/lang/String;)V", "a0", "onResume", "onPause", "onDestroy", "a", "Lkotlin/jvm/functions/Function3;", "b", "Lg4/a;", "_binding", "c", "Lkotlin/Lazy;", "getMViewBinding", "()Lg4/a;", "mViewBinding", "Lhj/b;", "d", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseDialogFragment<VB extends a> extends DialogFragment implements g {

    /* renamed from: a  reason: collision with root package name */
    private final Function3 f52611a;

    /* renamed from: b  reason: collision with root package name */
    private a f52612b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f52613c = LazyKt.b(new e(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f52614d = LazyKt.b(new f(this));

    public BaseDialogFragment(Function3 function3) {
        Intrinsics.h(function3, "bindingInflater");
        this.f52611a = function3;
    }

    /* access modifiers changed from: private */
    public static final b e0(BaseDialogFragment baseDialogFragment) {
        return baseDialogFragment.newLogViewConfig();
    }

    /* access modifiers changed from: private */
    public static final a f0(BaseDialogFragment baseDialogFragment) {
        a aVar = baseDialogFragment.f52612b;
        Intrinsics.e(aVar);
        return aVar;
    }

    private final void h0(FragmentManager fragmentManager, String str) {
        try {
            fragmentManager.g0();
            if (isAdded()) {
                return;
            }
            if (fragmentManager.k0(str) == null) {
                show(fragmentManager, str);
            }
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* access modifiers changed from: protected */
    public boolean Z() {
        return true;
    }

    public final void a0() {
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public String b0() {
        return null;
    }

    public abstract void c0();

    /* access modifiers changed from: protected */
    public void d0(Window window) {
        Intrinsics.h(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -2;
        attributes.width = -2;
        window.setGravity(17);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(Z());
        }
        window.setAttributes(attributes);
    }

    public final void g0(Context context, String str) {
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                try {
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                    h0(supportFragmentManager, str);
                } catch (IllegalStateException e11) {
                    e11.printStackTrace();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public b getLogViewConfig() {
        return (b) this.f52614d.getValue();
    }

    /* access modifiers changed from: protected */
    public final a getMViewBinding() {
        return (a) this.f52613c.getValue();
    }

    public abstract void initView();

    public b newLogViewConfig() {
        return g.a.a(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.NormalDialogTheme);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        this.f52612b = (a) this.f52611a.invoke(layoutInflater, viewGroup, Boolean.FALSE);
        initView();
        View root = getMViewBinding().getRoot();
        Intrinsics.g(root, "getRoot(...)");
        return root;
    }

    public void onDestroy() {
        super.onDestroy();
        ck.g.f50658a.a(b0());
    }

    public void onPause() {
        super.onPause();
        g.a.b(this);
    }

    public void onResume() {
        super.onResume();
        g.a.c(this);
    }

    public void onStart() {
        Window window;
        super.onStart();
        c0();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            d0(window);
        }
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        try {
            fragmentManager.g0();
            if (isAdded()) {
                return;
            }
            if (fragmentManager.k0(str) == null) {
                super.show(fragmentManager, str);
                ck.g.f50658a.b(b0());
            }
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
