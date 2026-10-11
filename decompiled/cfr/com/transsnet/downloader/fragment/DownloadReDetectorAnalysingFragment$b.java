/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.animation.Animator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import com.airbnb.lottie.LottieAnimationView;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import py.y;

public final class DownloadReDetectorAnalysingFragment$b
implements Animator.AnimatorListener {
    final /* synthetic */ DownloadReDetectorAnalysingFragment a;
    final /* synthetic */ Function0 b;
    final /* synthetic */ DownloadUrlBean c;

    DownloadReDetectorAnalysingFragment$b(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment, Function0 function0, DownloadUrlBean downloadUrlBean) {
        this.a = downloadReDetectorAnalysingFragment;
        this.b = function0;
        this.c = downloadUrlBean;
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationEnd(Animator object) {
        boolean bl;
        Object object2 = "animation";
        Intrinsics.h(object, (String)object2);
        object = (y)this.a.getMViewBinding();
        if (object != null && (object = ((y)object).b) != null) {
            ((LottieAnimationView)object).removeAnimatorListener(this);
        }
        if ((bl = ((Fragment)(object = this.a)).isAdded()) && !(bl = ((Fragment)(object = this.a)).isStateSaved())) {
            object = this.b;
            if (object != null) {
                object.invoke();
            }
            if ((object = this.c) == null) {
                object2 = lg.a.a;
                String string2 = this.a.getTAG();
                Intrinsics.g(string2, "<get-TAG>(...)");
                int n8 = 4;
                String string3 = "onAnalyzeSuccess ,  close 2";
                a$a.f((a$a)object2, string2, string3, false, n8, null);
                object = this.a.s0();
                if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).m()) != null) {
                    object2 = Boolean.TRUE;
                    ((b0)object).q(object2);
                }
                object = this.a;
                ((DownloadReDetectorBaseFragment)object).m0();
            }
        }
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }
}

