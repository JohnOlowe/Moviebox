/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.a0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment$a;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment$b;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment$c;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment$d;
import com.transsion.postdetail.comment.a;
import com.transsion.postdetail.comment.b;
import com.transsion.postdetail.comment.c;
import com.transsion.postdetail.comment.d;
import com.transsion.postdetail.comment.e;
import com.transsion.postdetail.comment.f;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.usercenter.profile.report.ReportDialog;
import com.transsion.usercenter.profile.report.ReportDialog$a;
import com.transsion.usercenterapi.ReportType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import uh.b$a;

public final class CommentDeleteDialogFragment
extends DialogFragment {
    public static final CommentDeleteDialogFragment$a o;
    private long a;
    private long b;
    private TextView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private View k;
    private CommentDeleteDialogFragment$b l;
    private CommentViewModel m;
    private CommentDeleteDialogFragment$d n;

    static {
        CommentDeleteDialogFragment$a commentDeleteDialogFragment$a;
        o = commentDeleteDialogFragment$a = new CommentDeleteDialogFragment$a(null);
    }

    public CommentDeleteDialogFragment() {
        String string2;
        int n8 = R$layout.dialog_delete_comments;
        super(n8);
        Object object = "";
        this.g = object;
        this.h = string2 = CommentTopicType.POST.getValue();
        this.i = object;
        this.n = object = new CommentDeleteDialogFragment$d(this);
    }

    public static /* synthetic */ void X(CommentDeleteDialogFragment commentDeleteDialogFragment, View view, View view2) {
        CommentDeleteDialogFragment.h0(commentDeleteDialogFragment, view, view2);
    }

    public static /* synthetic */ void Y(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        CommentDeleteDialogFragment.i0(commentDeleteDialogFragment, view);
    }

    public static /* synthetic */ void Z(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        CommentDeleteDialogFragment.k0(commentDeleteDialogFragment, view);
    }

    public static /* synthetic */ void a0(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        CommentDeleteDialogFragment.j0(commentDeleteDialogFragment, view);
    }

    public static /* synthetic */ Unit b0(CommentDeleteDialogFragment commentDeleteDialogFragment, String string2) {
        return CommentDeleteDialogFragment.m0(commentDeleteDialogFragment, string2);
    }

    public static /* synthetic */ Unit c0(CommentDeleteDialogFragment commentDeleteDialogFragment, BaseDto baseDto) {
        return CommentDeleteDialogFragment.l0(commentDeleteDialogFragment, baseDto);
    }

    public static final /* synthetic */ String d0(CommentDeleteDialogFragment commentDeleteDialogFragment) {
        return commentDeleteDialogFragment.g;
    }

    private final float f0() {
        float f9;
        int n8 = this.j;
        if (n8 != 0) {
            n8 = 1132003328;
            f9 = 249.0f;
        } else {
            n8 = 1128857600;
            f9 = 201.0f;
        }
        return f9;
    }

    private final void g0(View view) {
        int n8 = R$id.tv_copy_comment;
        Object object = (TextView)view.findViewById(n8);
        this.c = object;
        n8 = R$id.tv_report_comment;
        object = (TextView)view.findViewById(n8);
        this.f = object;
        n8 = R$id.tv_delete_comment;
        object = (TextView)view.findViewById(n8);
        this.d = object;
        n8 = R$id.tv_cancel;
        object = (TextView)view.findViewById(n8);
        this.e = object;
        n8 = R$id.line;
        object = view.findViewById(n8);
        this.k = object;
        object = this.c;
        if (object != null) {
            c c9 = new c(this, view);
            ((View)object).setOnClickListener(c9);
        }
        if ((view = this.d) != null) {
            object = new d(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.f) != null) {
            object = new e(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.e) != null) {
            object = new f(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.c) != null) {
            n8 = R$string.comment_copy_tips;
            ((TextView)view).setText(n8);
        }
        if ((view = this.f) != null) {
            n8 = R$string.comment_report_tips;
            ((TextView)view).setText(n8);
        }
        if ((view = this.d) != null) {
            n8 = R$string.comment_delete_tips;
            ((TextView)view).setText(n8);
        }
        if ((view = this.e) != null) {
            n8 = R$string.player_delete_video_cancel;
            ((TextView)view).setText(n8);
        }
        this.p0();
    }

    private static final void h0(CommentDeleteDialogFragment commentDeleteDialogFragment, View object, View object2) {
        object2 = commentDeleteDialogFragment.i;
        String string2 = "Simple test";
        object2 = ClipData.newPlainText(string2, (CharSequence)object2);
        if ((object = ((View)object).getContext()) != null) {
            string2 = "clipboard";
            object = ((Context)object).getSystemService(string2);
        } else {
            object = null;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager)object).setPrimaryClip((ClipData)object2);
        object = uh.b.a;
        int n8 = R$string.comment_copy_success;
        object2 = commentDeleteDialogFragment.getString(n8);
        ((b$a)object).f((CharSequence)object2, 17);
        commentDeleteDialogFragment.dismiss();
    }

    private static final void i0(CommentDeleteDialogFragment object, View object2) {
        long l8;
        object2 = nh.m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            ((CommentDeleteDialogFragment)object).b = 0L;
            object2 = uh.b.a;
            int n8 = R$string.player_no_network_tip2;
            object = ((Fragment)object).getString(n8);
            ((b$a)object2).e((CharSequence)object);
            return;
        }
        object2 = ((CommentDeleteDialogFragment)object).g;
        bl = TextUtils.isEmpty((CharSequence)object2);
        if (bl) {
            ((DialogFragment)object).dismiss();
            return;
        }
        ((CommentDeleteDialogFragment)object).b = l8 = System.currentTimeMillis();
        object2 = ((CommentDeleteDialogFragment)object).g;
        ((CommentDeleteDialogFragment)object).e0((String)object2);
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (CommentViewModel)((v0)object).a(CommentViewModel.class);
        b0 b02 = ((CommentViewModel)object).j();
        Function1 function1 = new a(this);
        CommentDeleteDialogFragment$c commentDeleteDialogFragment$c = new CommentDeleteDialogFragment$c(function1);
        b02.j(this, commentDeleteDialogFragment$c);
        b02 = ((CommentViewModel)object).o();
        function1 = new b(this);
        commentDeleteDialogFragment$c = new CommentDeleteDialogFragment$c(function1);
        b02.j(this, commentDeleteDialogFragment$c);
        this.m = object;
    }

    private static final void j0(CommentDeleteDialogFragment object, View object2) {
        object2 = ReportDialog.h;
        Object object3 = ReportType.COMMENT.getValue();
        String string2 = ((CommentDeleteDialogFragment)object).g;
        object2 = ((ReportDialog$a)object2).a((String)object3, string2);
        object3 = ((Fragment)object).requireContext();
        ((BaseDialog)object2).k0((Context)object3, "report");
        object = ((CommentDeleteDialogFragment)object).n;
        ((ReportDialog)object2).A0((com.transsion.share.share.a)object);
    }

    private static final void k0(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        commentDeleteDialogFragment.dismiss();
    }

    private static final Unit l0(CommentDeleteDialogFragment object, BaseDto object2) {
        int n8;
        Object object3;
        if (object2 != null) {
            object3 = ((BaseDto)object2).getCode();
        } else {
            n8 = 0;
            object3 = null;
        }
        String string2 = "0";
        n8 = Intrinsics.c(object3, string2);
        int n9 = 17;
        if (n8 != 0) {
            object3 = ((CommentDeleteDialogFragment)object).l;
            if (object3 != null) {
                object2 = (String)((BaseDto)object2).getData();
                object3.a((String)object2);
            }
            object2 = uh.b.a;
            n8 = R$string.comment_delete_success;
            object3 = ((Fragment)object).getString(n8);
            ((b$a)object2).f((CharSequence)object3, n9);
            ((DialogFragment)object).dismiss();
        } else {
            object2 = uh.b.a;
            n8 = R$string.comment_delete_failed;
            object = ((Fragment)object).getString(n8);
            ((b$a)object2).f((CharSequence)object, n9);
        }
        return Unit.a;
    }

    private static final Unit m0(CommentDeleteDialogFragment object, String string2) {
        ((DialogFragment)object).dismiss();
        object = ((CommentDeleteDialogFragment)object).l;
        if (object != null) {
            object.a(string2);
        }
        return Unit.a;
    }

    private final void p0() {
        boolean bl = this.j;
        if (bl) {
            TextView textView = this.d;
            if (textView != null) {
                boolean bl2 = false;
                textView.setVisibility(0);
            }
        } else {
            View view = this.d;
            int n8 = 8;
            if (view != null) {
                view.setVisibility(n8);
            }
            if ((view = this.k) != null) {
                view.setVisibility(n8);
            }
        }
    }

    public final void e0(String string2) {
        Intrinsics.h(string2, "commentId");
        CommentViewModel commentViewModel = this.m;
        if (commentViewModel != null) {
            String string3 = this.h;
            commentViewModel.g(string3, string2);
        }
    }

    public final void n0(String string2) {
        Intrinsics.h(string2, "commentId");
        CommentViewModel commentViewModel = this.m;
        if (commentViewModel != null) {
            commentViewModel.t(string2);
        }
    }

    public final void o0(CommentDeleteDialogFragment$b commentDeleteDialogFragment$b) {
        this.l = commentDeleteDialogFragment$b;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n8 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n8);
        Window window = c9.getWindow();
        if (window != null) {
            int n9;
            window.setGravity(80);
            float f9 = 0.42f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            com.transsion.baseui.util.a a9 = com.transsion.baseui.util.a.a;
            layoutParams.width = n9 = a9.b((Context)object);
            float f10 = this.f0();
            layoutParams.height = n9 = a0.a(f10);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onViewCreated(View object, Bundle object2) {
        long l8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        this.g0((View)object);
        this.initViewModel();
        this.a = l8 = System.currentTimeMillis();
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "comment_content")) == null) {
            object = object2;
        }
        this.i = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "commentId")) != null) {
            object2 = object;
        }
        this.g = object2;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "TOPIC_TYPE"))) == null) {
            object = CommentTopicType.POST.getValue();
        }
        this.h = object;
    }

    public final void q0(FragmentManager fragmentManager, String string2, boolean bl) {
        Intrinsics.h(fragmentManager, "manager");
        this.j = bl;
        this.p0();
        this.show(fragmentManager, string2);
    }

    public void show(FragmentManager fragmentManager, String string2) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, string2);
    }
}

