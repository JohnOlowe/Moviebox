/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.blankj.utilcode.util.y;
import com.therouter.TheRouter;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoCommentDialog$a;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoCommentDialog$bindingInflater$1;
import com.transsion.ugcvideodetail.dialog.a;
import com.transsion.ugcvideodetail.dialog.b;
import com.transsion.ugcvideodetail.dialog.c;
import com.transsion.ugcvideodetail.dialog.d;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsnet.downloader.R$style;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public final class UGCImmVideoCommentDialog
extends BaseViewBindingDialog {
    public static final UGCImmVideoCommentDialog$a h;
    private String d;
    private Fragment e;
    private String f = "";
    private int g;

    static {
        UGCImmVideoCommentDialog$a uGCImmVideoCommentDialog$a;
        h = uGCImmVideoCommentDialog$a = new UGCImmVideoCommentDialog$a(null);
    }

    public static /* synthetic */ void p0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        UGCImmVideoCommentDialog.w0(uGCImmVideoCommentDialog, view);
    }

    public static /* synthetic */ void q0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view, View view2) {
        UGCImmVideoCommentDialog.y0(uGCImmVideoCommentDialog, view, view2);
    }

    public static /* synthetic */ void r0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        UGCImmVideoCommentDialog.x0(uGCImmVideoCommentDialog, view);
    }

    public static /* synthetic */ WindowInsetsCompat s0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, Window window, View view, WindowInsetsCompat windowInsetsCompat) {
        return UGCImmVideoCommentDialog.u0(uGCImmVideoCommentDialog, window, view, windowInsetsCompat);
    }

    private final void t0() {
        Object object;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 35;
        if (n8 >= n9 && (object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            View view = ((Window)object).getDecorView();
            d d9 = new d(this, (Window)object);
            ViewCompat.setOnApplyWindowInsetsListener(view, d9);
        }
    }

    private static final WindowInsetsCompat u0(UGCImmVideoCommentDialog object, Window window, View object2, WindowInsetsCompat windowInsetsCompat) {
        object2 = "insets";
        Intrinsics.h(windowInsetsCompat, (String)object2);
        int n8 = WindowInsetsCompat$Type.navigationBars();
        n8 = windowInsetsCompat.isVisible(n8) ? 1 : 0;
        if (n8 != 0) {
            n8 = WindowInsetsCompat$Type.navigationBars();
            object2 = windowInsetsCompat.getInsets(n8);
            n8 = ((z0.c)object2).d;
        } else {
            n8 = dk.a.b(8);
        }
        if (n8 > 0 && (object = (qv.b)((BaseViewBindingDialog)object).o0()) != null && (object = ((qv.b)object).b) != null) {
            ((View)object).setPadding(0, 0, 0, n8);
        }
        ViewCompat.setOnApplyWindowInsetsListener(window.getDecorView(), null);
        return windowInsetsCompat;
    }

    private final int v0() {
        return y.c() * 7 / 10;
    }

    private static final void w0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        uGCImmVideoCommentDialog.dismissAllowingStateLoss();
    }

    private static final void x0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        uGCImmVideoCommentDialog.dismissAllowingStateLoss();
    }

    private static final void y0(UGCImmVideoCommentDialog object, View view, View view2) {
        object = ((UGCImmVideoCommentDialog)object).e;
        boolean bl = object instanceof ep.a;
        object = bl ? (ep.a)object : null;
        if (object != null) {
            object.s(view);
            object.q();
        }
    }

    public Function3 n0() {
        return UGCImmVideoCommentDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = com.transsion.baseui.R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        bundle = this.getArguments();
        if (bundle != null) {
            String string2;
            String string3 = "";
            this.d = string2 = bundle.getString("video_id", string3);
            if (string2 != null) {
                string3 = string2;
            }
            this.f = string3;
            string2 = "comment_count";
            this.g = n8 = bundle.getInt(string2, 0);
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = R$style.BottomShowAnimation;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            Object object2 = window.getDecorView();
            int n9 = 0;
            ((View)object2).setPadding(0, 0, 0, 0);
            object2 = window.getAttributes();
            if (object2 == null) {
                object2 = new WindowManager.LayoutParams();
            }
            ((WindowManager.LayoutParams)object2).width = -1;
            ((WindowManager.LayoutParams)object2).height = n9 = this.v0();
            n9 = 0;
            window.setBackgroundDrawable(null);
            window.setAttributes((WindowManager.LayoutParams)object2);
        }
        return object;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Object object;
        Object object2;
        Object object3;
        int n8;
        int n9;
        UGCImmVideoCommentDialog uGCImmVideoCommentDialog = this;
        View view2 = view;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.t0();
        Object object4 = (qv.b)this.o0();
        if (object4 != null && (object4 = ((qv.b)object4).d) != null && (object4 = ((View)object4).getLayoutParams()) != null) {
            n9 = this.v0();
            n8 = dk.a.b(48);
            ((ViewGroup.LayoutParams)object4).height = n9 -= n8;
        }
        if ((object4 = (qv.b)this.o0()) != null && (object4 = ((qv.b)object4).e) != null) {
            object3 = new a(uGCImmVideoCommentDialog);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object4 = (qv.b)this.o0()) != null && (object4 = ((qv.b)object4).k) != null) {
            object3 = new b(uGCImmVideoCommentDialog);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object4 = (qv.b)this.o0()) != null && (object4 = ((qv.b)object4).h) != null) {
            n9 = uGCImmVideoCommentDialog.g;
            if (n9 > 0) {
                n8 = 99;
                object3 = n9 > n8 ? "99+" : Integer.valueOf(n9);
                object2 = new StringBuilder();
                object = "(";
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(object3);
                ((StringBuilder)object2).append(")");
                object3 = ((StringBuilder)object2).toString();
            } else {
                object3 = "";
            }
            ((TextView)object4).setText((CharSequence)object3);
        }
        object4 = this.getParentFragment();
        n9 = object4 instanceof UGCImmVideoDetailFragment;
        n8 = 0;
        object2 = null;
        object4 = n9 != 0 ? (UGCImmVideoDetailFragment)object4 : null;
        n9 = 0;
        object3 = new Object[]{};
        object = object3 = TheRouter.d(IPostDetailApi.class, (Object[])object3);
        object = (IPostDetailApi)object3;
        if (object != null) {
            String string2 = uGCImmVideoCommentDialog.d;
            object3 = CommentTopicType.UGC_VIDEO;
            String string3 = ((CommentTopicType)((Object)object3)).getValue();
            Object object5 = object4 != null ? (object3 = ((UGCImmVideoDetailFragment)object4).I0()) : null;
            Object object6 = object4 != null ? (object3 = ((UGCImmVideoDetailFragment)object4).H0()) : null;
            Object object7 = object4 != null ? (object3 = ((UGCImmVideoDetailFragment)object4).G0()) : null;
            object3 = uGCImmVideoCommentDialog.d;
            if (object4 != null) {
                object2 = ((UGCImmVideoDetailFragment)object4).C0();
            }
            long l8 = 0L;
            boolean bl = true;
            boolean bl2 = true;
            String string4 = "";
            String string5 = "/ugc_video/immersive_detail";
            object2 = object.f(string2, string3, l8, bl, bl2, string4, null, (String)object5, (String)object6, (String)object7, (String)object3, string5, (String)object2);
        }
        uGCImmVideoCommentDialog.e = object2;
        if (object2 != null) {
            object4 = this.getChildFragmentManager();
            Intrinsics.g(object4, "getChildFragmentManager(...)");
            object4 = ((FragmentManager)object4).p();
            object3 = "beginTransaction()";
            Intrinsics.g(object4, (String)object3);
            n9 = R$id.fl_comment_container;
            ((w)object4).s(n9, (Fragment)object2);
            ((w)object4).i();
        }
        if ((object4 = (qv.b)this.o0()) != null && (object4 = ((qv.b)object4).f) != null) {
            object3 = new c(uGCImmVideoCommentDialog, view2);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
    }
}

