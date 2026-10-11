/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog$a;
import com.transsion.postdetail.ui.dialog.a;
import com.transsion.postdetail.ui.dialog.b;
import com.transsion.postdetail.ui.dialog.c;
import com.transsion.postdetail.ui.dialog.d;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.ui.fragment.CommentFragment$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetailapi.CommentTopicType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import so.g;

public final class ImmVideoCommentDialog
extends BaseDialog {
    public static final ImmVideoCommentDialog$a m;
    private g c;
    private PostSubjectItem d;
    private CommentFragment e;
    private String f;
    private String g;
    private String h;
    private CommentFragment$b i;
    private Function2 j;
    private boolean k;
    private CommentBean l;

    static {
        ImmVideoCommentDialog$a immVideoCommentDialog$a;
        m = immVideoCommentDialog$a = new ImmVideoCommentDialog$a(null);
    }

    public ImmVideoCommentDialog() {
        String string2;
        int n8 = R$layout.dialog_imm_video_comment;
        super(n8);
        this.f = string2 = "";
        this.g = string2;
        this.h = string2;
    }

    public static /* synthetic */ void n0(ImmVideoCommentDialog immVideoCommentDialog, View view) {
        ImmVideoCommentDialog.u0(immVideoCommentDialog, view);
    }

    public static /* synthetic */ void o0(ImmVideoCommentDialog immVideoCommentDialog, AppCompatTextView appCompatTextView) {
        ImmVideoCommentDialog.x0(immVideoCommentDialog, appCompatTextView);
    }

    public static /* synthetic */ void p0(ImmVideoCommentDialog immVideoCommentDialog, View view) {
        ImmVideoCommentDialog.t0(immVideoCommentDialog, view);
    }

    public static /* synthetic */ Unit q0(ImmVideoCommentDialog immVideoCommentDialog, String string2, Boolean bl) {
        return ImmVideoCommentDialog.v0(immVideoCommentDialog, string2, bl);
    }

    private final int s0() {
        int n8 = this.getResources().getDisplayMetrics().heightPixels;
        int n9 = n8 / 3;
        return n8 - n9;
    }

    private static final void t0(ImmVideoCommentDialog immVideoCommentDialog, View view) {
        immVideoCommentDialog.dismiss();
    }

    private static final void u0(ImmVideoCommentDialog immVideoCommentDialog, View object) {
        CommentFragment commentFragment = immVideoCommentDialog.e;
        if (commentFragment != null) {
            commentFragment.s((View)object);
        }
        if ((object = immVideoCommentDialog.e) != null) {
            commentFragment = null;
            ((CommentFragment)object).d1(null);
        }
        com.transsion.postdetail.helper.a a9 = com.transsion.postdetail.helper.a.a;
        PostSubjectItem postSubjectItem = immVideoCommentDialog.d;
        com.transsion.postdetail.helper.a.f(a9, postSubjectItem, null, null, 6, null);
    }

    private static final Unit v0(ImmVideoCommentDialog object, String string2, Boolean bl) {
        object = ((ImmVideoCommentDialog)object).j;
        if (object != null) {
            object = (Unit)object.invoke(string2, bl);
        }
        return Unit.a;
    }

    private final void w0() {
        Object object = this.c;
        if (object != null && (object = ((g)object).e) != null) {
            d d9 = new d(this, (AppCompatTextView)object);
            long l8 = 500L;
            ((View)object).postDelayed(d9, l8);
        }
    }

    private static final void x0(ImmVideoCommentDialog immVideoCommentDialog, AppCompatTextView object) {
        Object object2 = immVideoCommentDialog.e;
        if (object2 != null) {
            ((CommentFragment)object2).s((View)object);
        }
        if ((object = immVideoCommentDialog.e) != null) {
            object2 = immVideoCommentDialog.l;
            ((CommentFragment)object).d1((CommentBean)object2);
        }
        com.transsion.postdetail.helper.a a9 = com.transsion.postdetail.helper.a.a;
        PostSubjectItem postSubjectItem = immVideoCommentDialog.d;
        com.transsion.postdetail.helper.a.f(a9, postSubjectItem, null, null, 6, null);
    }

    public void A0(CommentFragment$b b9) {
        this.i = b9;
    }

    public final void B0() {
        this.k = true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("videocomment", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        object = this.getArguments();
        if (object != null) {
            Object object2 = (PostSubjectItem)((Bundle)object).getSerializable("POST_ITEM");
            this.d = object2;
            String string2 = "";
            object2 = ((BaseBundle)object).getString("comment_id", string2);
            String string3 = "getString(...)";
            Intrinsics.g(object2, string3);
            this.f = object2;
            object2 = ((BaseBundle)object).getString("PAGE_NAME", string2);
            Intrinsics.g(object2, string3);
            this.g = object2;
            object2 = "page_from";
            object = ((BaseBundle)object).getString((String)object2, string2);
            Intrinsics.g(object, string3);
            this.h = object;
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n9);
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
            com.transsion.baseui.util.a a9 = com.transsion.baseui.util.a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            layoutParams.height = n10 = this.s0();
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onViewCreated(View view, Bundle bundle) {
        boolean bl;
        int n8;
        ImmVideoCommentDialog immVideoCommentDialog = this;
        Object object = view;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        Object object2 = so.g.a(view);
        this.c = object2;
        if (object2 != null && (object2 = ((g)object2).c) != null && (object2 = ((View)object2).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object2).height = n8 = this.s0();
        }
        if ((object2 = immVideoCommentDialog.c) != null && (object2 = ((g)object2).d) != null) {
            object = new a(immVideoCommentDialog);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = immVideoCommentDialog.c) != null && (object2 = ((g)object2).e) != null) {
            object = new b(immVideoCommentDialog);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        object2 = this.getChildFragmentManager();
        Intrinsics.g(object2, "getChildFragmentManager(...)");
        object2 = ((FragmentManager)object2).p();
        Intrinsics.g(object2, "beginTransaction()");
        CommentFragment$a commentFragment$a = CommentFragment.O;
        object = immVideoCommentDialog.d;
        if (object != null) {
            object = ((PostSubjectItem)object).getPostId();
        } else {
            n8 = 0;
            object = null;
        }
        Object object3 = object;
        String string2 = CommentTopicType.POST.getValue();
        object = immVideoCommentDialog.d;
        long l8 = object != null && (object = ((PostSubjectItem)object).getStat()) != null && (object = ((Stat)object).getCommentCount()) != null ? (Long)object : 0L;
        String string3 = immVideoCommentDialog.f;
        String string4 = immVideoCommentDialog.h;
        int n9 = 8088;
        object = CommentFragment$a.b(commentFragment$a, (String)object3, string2, l8, false, false, string3, string4, null, null, null, null, null, null, n9, null);
        int n10 = R$id.fl_comment_container;
        ((w)object2).s(n10, (Fragment)object);
        immVideoCommentDialog.e = object;
        ((w)object2).i();
        object2 = immVideoCommentDialog.e;
        if (object2 != null) {
            object = this.r0();
            ((CommentFragment)object2).b1((CommentFragment$b)object);
        }
        if ((object2 = immVideoCommentDialog.e) != null) {
            object = new c(immVideoCommentDialog);
            ((CommentFragment)object2).Z0((Function2)object);
        }
        if (bl = immVideoCommentDialog.k) {
            this.w0();
        }
    }

    public CommentFragment$b r0() {
        return this.i;
    }

    public final void y0(CommentBean commentBean) {
        this.l = commentBean;
    }

    public final void z0(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.j = function2;
    }
}

