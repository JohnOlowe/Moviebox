package com.transsion.baseui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import ck.g;
import ck.u;
import com.blankj.utilcode.util.d;
import hj.a;
import hj.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ#\u0010\u0018\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u0004J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010\u0015J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00105\u001a\u0004\u0018\u0001008VX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/transsion/baseui/dialog/BaseDialog;", "Landroidx/fragment/app/DialogFragment;", "Lhj/a;", "<init>", "()V", "", "contentLayoutId", "(I)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "tag", "", "m0", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "e0", "Landroid/content/Context;", "context", "c0", "(Landroid/content/Context;)I", "getClassTag", "()Ljava/lang/String;", "manager", "show", "k0", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", "fragment", "l0", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "onResume", "onStart", "onPause", "onDestroy", "d0", "", "b0", "()Z", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "j0", "(Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "a", "Landroid/content/DialogInterface$OnDismissListener;", "Lhj/b;", "b", "Lkotlin/Lazy;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "base-dialog_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseDialog extends DialogFragment implements a {

    /* renamed from: a  reason: collision with root package name */
    private DialogInterface.OnDismissListener f52609a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52610b = LazyKt.b(new ck.a(this));

    public BaseDialog() {
    }

    private final int c0(Context context) {
        try {
            return d.a();
        } catch (Exception unused) {
            int i11 = 0;
            try {
                Resources resources = context.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                if (identifier > 0) {
                    i11 = resources.getDimensionPixelSize(identifier);
                }
            } catch (Exception unused2) {
            }
            return i11;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void e0() {
        /*
            r11 = this;
            android.app.Dialog r0 = r11.getDialog()
            if (r0 == 0) goto L_0x00c8
            android.view.Window r0 = r0.getWindow()
            if (r0 != 0) goto L_0x000e
            goto L_0x00c8
        L_0x000e:
            android.view.View r0 = r0.getDecorView()
            if (r0 != 0) goto L_0x0015
            return
        L_0x0015:
            android.view.View r1 = r11.getView()
            if (r1 != 0) goto L_0x001c
            return
        L_0x001c:
            android.content.Context r2 = r11.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            int r2 = r11.c0(r2)
            boolean r3 = r1 instanceof android.view.ViewGroup
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L_0x0056
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r6.setFitsSystemWindows(r5)
            android.graphics.drawable.Drawable r7 = r6.getBackground()
            if (r7 != 0) goto L_0x0056
            int r7 = r6.getChildCount()
            if (r7 <= 0) goto L_0x0046
            android.view.View r7 = r6.getChildAt(r5)
            goto L_0x0047
        L_0x0046:
            r7 = r4
        L_0x0047:
            if (r7 == 0) goto L_0x0053
            android.graphics.drawable.Drawable r7 = r7.getBackground()
            if (r7 == 0) goto L_0x0053
            r6.setBackground(r7)
            goto L_0x0056
        L_0x0053:
            r1.setBackgroundColor(r5)
        L_0x0056:
            ck.c r6 = new ck.c
            r6.<init>(r2, r1)
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(r0, r6)
            if (r2 <= 0) goto L_0x00bb
            if (r3 == 0) goto L_0x0078
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            int r7 = r6.getChildCount()
            if (r7 <= 0) goto L_0x0078
            android.view.View r6 = r6.getChildAt(r5)
            boolean r7 = r6 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x0076
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            goto L_0x007d
        L_0x0076:
            r6 = r4
            goto L_0x007d
        L_0x0078:
            if (r3 == 0) goto L_0x0076
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
        L_0x007d:
            if (r6 == 0) goto L_0x009c
            int r7 = r6.getPaddingLeft()
            int r8 = r6.getPaddingTop()
            int r9 = r6.getPaddingRight()
            int r10 = r6.getPaddingBottom()
            if (r10 >= r2) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r2 = r10
        L_0x0093:
            int r10 = r6.getPaddingBottom()
            if (r10 == r2) goto L_0x009c
            r6.setPadding(r7, r8, r9, r2)
        L_0x009c:
            if (r3 == 0) goto L_0x00bb
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.graphics.drawable.Drawable r2 = r1.getBackground()
            if (r2 != 0) goto L_0x00bb
            int r2 = r1.getChildCount()
            if (r2 <= 0) goto L_0x00b0
            android.view.View r4 = r1.getChildAt(r5)
        L_0x00b0:
            if (r4 == 0) goto L_0x00bb
            android.graphics.drawable.Drawable r2 = r4.getBackground()
            if (r2 == 0) goto L_0x00bb
            r1.setBackground(r2)
        L_0x00bb:
            androidx.core.view.ViewCompat.requestApplyInsets(r0)
            ck.d r1 = new ck.d
            r1.<init>(r0)
            r2 = 100
            r0.postDelayed(r1, r2)
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.dialog.BaseDialog.e0():void");
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final androidx.core.view.WindowInsetsCompat f0(int r4, android.view.View r5, android.view.View r6, androidx.core.view.WindowInsetsCompat r7) {
        /*
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.String r0 = "insets"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            int r0 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            z0.c r0 = r7.getInsets(r0)
            java.lang.String r1 = "getInsets(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            int r2 = androidx.core.view.WindowInsetsCompat.Type.systemGestures()
            z0.c r2 = r7.getInsets(r2)
            kotlin.jvm.internal.Intrinsics.g(r2, r1)
            int r0 = r0.f21406d
            r1 = 0
            if (r0 <= 0) goto L_0x0029
        L_0x0027:
            r4 = r0
            goto L_0x0032
        L_0x0029:
            int r0 = r2.f21406d
            if (r0 <= 0) goto L_0x002e
            goto L_0x0027
        L_0x002e:
            if (r4 <= 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r4 = r1
        L_0x0032:
            r6.setPadding(r1, r1, r1, r1)
            if (r4 <= 0) goto L_0x0075
            boolean r6 = r5 instanceof android.view.ViewGroup
            r0 = 0
            if (r6 == 0) goto L_0x0051
            r2 = r5
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r3 = r2.getChildCount()
            if (r3 <= 0) goto L_0x0051
            android.view.View r5 = r2.getChildAt(r1)
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto L_0x0056
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x0056
        L_0x0051:
            if (r6 == 0) goto L_0x0056
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L_0x0056:
            if (r0 == 0) goto L_0x0075
            int r5 = r0.getPaddingLeft()
            int r6 = r0.getPaddingTop()
            int r1 = r0.getPaddingRight()
            int r2 = r0.getPaddingBottom()
            if (r2 >= r4) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r4 = r2
        L_0x006c:
            int r2 = r0.getPaddingBottom()
            if (r2 == r4) goto L_0x0075
            r0.setPadding(r5, r6, r1, r4)
        L_0x0075:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.dialog.BaseDialog.f0(int, android.view.View, android.view.View, androidx.core.view.WindowInsetsCompat):androidx.core.view.WindowInsetsCompat");
    }

    /* access modifiers changed from: private */
    public static final void g0(View view) {
        ViewCompat.requestApplyInsets(view);
    }

    /* access modifiers changed from: private */
    public static final b h0(BaseDialog baseDialog) {
        return baseDialog.newLogViewConfig();
    }

    /* access modifiers changed from: private */
    public static final void i0(BaseDialog baseDialog) {
        baseDialog.e0();
    }

    private final void m0(FragmentManager fragmentManager, String str) {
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

    public boolean b0() {
        return true;
    }

    public String d0() {
        return null;
    }

    public final String getClassTag() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public b getLogViewConfig() {
        return (b) this.f52610b.getValue();
    }

    public void j0(DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.h(onDismissListener, "dismissListener");
        this.f52609a = onDismissListener;
    }

    public void k0(Context context, String str) {
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                try {
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                    m0(supportFragmentManager, str);
                } catch (IllegalStateException e11) {
                    e11.printStackTrace();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public void l0(Fragment fragment, String str) {
        Intrinsics.h(fragment, "fragment");
        try {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            show(childFragmentManager, str);
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public b newLogViewConfig() {
        return a.C0709a.a(this);
    }

    public void onDestroy() {
        super.onDestroy();
        g.f50658a.a(d0());
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f52609a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void onPause() {
        super.onPause();
        a.C0709a.b(this);
    }

    public void onResume() {
        super.onResume();
        a.C0709a.c(this);
    }

    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (Build.VERSION.SDK_INT >= 35 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setNavigationBarColor(0);
            window.setStatusBarColor(0);
            window.getDecorView().post(new ck.b(this));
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
                a.C0299a aVar = lg.a.f27369a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("show dialog hasShownAnyDialogInSession ");
                sb2.append(this);
                sb2.append(" :");
                u uVar = u.f50681a;
                sb2.append(uVar.b());
                a.C0299a.g(aVar, sb2.toString(), false, 2, (Object) null);
                if (!uVar.b()) {
                    uVar.c(true);
                } else if (!b0()) {
                    return;
                }
                super.show(fragmentManager, str);
            }
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public BaseDialog(int i11) {
        super(i11);
    }
}
