/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.animation.Animator;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadBottomAnalyzeFragment$b
implements Animator.AnimatorListener {
    final /* synthetic */ DownloadBottomAnalyzeFragment a;
    final /* synthetic */ Function0 b;

    DownloadBottomAnalyzeFragment$b(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Function0 function0) {
        this.a = downloadBottomAnalyzeFragment;
        this.b = function0;
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationEnd(Animator object) {
        Object object2 = "animation";
        Intrinsics.h(object, (String)object2);
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (bl && !(bl = ((Fragment)(object = this.a)).isStateSaved())) {
            object = this.b;
            if (object != null) {
                object.invoke();
            }
            object = this.a;
            ((DialogFragment)object).dismiss();
        }
        if ((object = DownloadBottomAnalyzeFragment.t0(this.a)) != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
        }
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }
}

