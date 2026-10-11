package com.transsion.play.detail.fragment;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.tn.lib.widget.R$anim;
import com.transsion.baseui.fragment.PageStatusFragment;
import g4.a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J)\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lg4/a;", "T", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "transit", "", "enter", "nextAnim", "Landroid/view/animation/Animation;", "onCreateAnimation", "(IZI)Landroid/view/animation/Animation;", "Landroidx/fragment/app/Fragment;", "fragment", "id", "n0", "(Landroidx/fragment/app/Fragment;I)V", "force", "l0", "(Z)V", "a", "Z", "isRemoved", "()Z", "setRemoved", "PlayDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class BaseBottomDialogFragment<T extends a> extends PageStatusFragment<T> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f56804a = true;

    /* access modifiers changed from: private */
    public static final boolean k0(BaseBottomDialogFragment baseBottomDialogFragment) {
        if (baseBottomDialogFragment.f56804a) {
            return false;
        }
        m0(baseBottomDialogFragment, false, 1, (Object) null);
        return true;
    }

    public static /* synthetic */ void m0(BaseBottomDialogFragment baseBottomDialogFragment, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            baseBottomDialogFragment.l0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFragment");
    }

    public final void l0(boolean z10) {
        if (!this.f56804a || z10) {
            this.f56804a = true;
            try {
                FragmentManager parentFragmentManager = getParentFragmentManager();
                parentFragmentManager.g1();
                w p11 = parentFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction(...)");
                p11.r(this);
                p11.j();
                Intrinsics.e(parentFragmentManager);
            } catch (Throwable unused) {
            }
        }
    }

    public final void n0(Fragment fragment, int i11) {
        Intrinsics.h(fragment, "fragment");
        if (this.f56804a) {
            this.f56804a = false;
            try {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
                w p11 = childFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction()");
                p11.t(i11, this, getClass().getSimpleName());
                p11.j();
            } catch (Throwable unused) {
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getParentFragment() instanceof yn.a) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.play.detail.view.IDialogFragmentView");
            ((yn.a) parentFragment).R(new vn.a(this));
        }
    }

    public Animation onCreateAnimation(int i11, boolean z10, int i12) {
        if (z10) {
            return AnimationUtils.loadAnimation(getActivity(), R$anim.libui_base_dialog_in_vertical);
        }
        return AnimationUtils.loadAnimation(getActivity(), R$anim.libui_base_dialog_out_vertical);
    }

    public void onDestroy() {
        super.onDestroy();
        if (getParentFragment() instanceof yn.a) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.play.detail.view.IDialogFragmentView");
            ((yn.a) parentFragment).R((Function0) null);
        }
    }
}
