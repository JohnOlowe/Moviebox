/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.animation.Animator;
import android.app.Dialog;
import android.view.Window;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog;

public final class BaseSwipeDismissDialog$c
implements Animator.AnimatorListener {
    final /* synthetic */ BaseSwipeDismissDialog a;

    public BaseSwipeDismissDialog$c(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        this.a = baseSwipeDismissDialog;
    }

    public void onAnimationCancel(Animator animator2) {
    }

    public void onAnimationEnd(Animator object) {
        object = BaseSwipeDismissDialog.y0(this.a);
        if (object != null) {
            object.invoke();
        }
        if ((object = this.a.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            ((Window)object).setWindowAnimations(0);
        }
        this.a.dismissAllowingStateLoss();
    }

    public void onAnimationRepeat(Animator animator2) {
    }

    public void onAnimationStart(Animator animator2) {
    }
}

