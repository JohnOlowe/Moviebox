/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.tn.lib.widget.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.postdetail.ui.view.d1;
import com.transsion.postdetail.ui.view.e1;
import com.transsion.postdetail.ui.view.f1;
import com.transsion.postdetail.ui.view.g1;
import com.transsion.postdetail.ui.view.h1;
import com.transsion.postdetail.ui.view.i1;
import com.transsion.postdetail.ui.view.j1;
import com.transsion.postdetail.ui.view.k1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import so.s0;

public final class PostDetailOperationView
extends ConstraintLayout {
    private s0 a;

    public PostDetailOperationView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostDetailOperationView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostDetailOperationView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        this.a = object = s0.c(LayoutInflater.from((Context)object));
        int n9 = -1;
        n8 = -2;
        object = new ConstraintLayout$b(n9, n8);
        object2 = this.a;
        if (object2 != null) {
            object2 = ((s0)object2).b();
        } else {
            n9 = 0;
            object2 = null;
        }
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
    }

    private static final void A(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ Unit h() {
        return PostDetailOperationView.s();
    }

    public static /* synthetic */ Unit i() {
        return PostDetailOperationView.r();
    }

    public static /* synthetic */ void j(Function0 function0, View view) {
        PostDetailOperationView.q(function0, view);
    }

    public static /* synthetic */ void k(Function0 function0, View view) {
        PostDetailOperationView.A(function0, view);
    }

    public static /* synthetic */ void l(Function0 function0, View view) {
        PostDetailOperationView.y(function0, view);
    }

    public static /* synthetic */ Unit m() {
        return PostDetailOperationView.u();
    }

    public static /* synthetic */ Unit n() {
        return PostDetailOperationView.t();
    }

    public static /* synthetic */ void o(Function0 function0, View view) {
        PostDetailOperationView.w(function0, view);
    }

    private final void p(Function0 object, PostSubjectItem object2) {
        Object object3 = this.a;
        if (object3 != null && (object3 = ((s0)object3).h) != null) {
            j1 j12 = new j1((Function0)object);
            ((View)object3).setOnClickListener(j12);
        }
        long l8 = object2 != null && (object = ((PostSubjectItem)object2).getStat()) != null && (object = ((Stat)object).getCommentCount()) != null ? (Long)object : 0L;
        object = j.a(l8);
        object2 = this.a;
        if (object2 != null && (object2 = ((s0)object2).f) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private static final void q(Function0 function0, View view) {
        function0.invoke();
    }

    private static final Unit r() {
        return Unit.a;
    }

    private static final Unit s() {
        return Unit.a;
    }

    public static /* synthetic */ void showData$default(PostDetailOperationView postDetailOperationView, PostSubjectItem postSubjectItem, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            function0 = new d1();
        }
        Function0 function05 = function0;
        int n10 = n8 & 4;
        if (n10 != 0) {
            function02 = new e1();
        }
        Function0 function06 = function02;
        n10 = n8 & 8;
        if (n10 != 0) {
            function03 = new f1();
        }
        Function0 function07 = function03;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            function04 = new g1();
        }
        postDetailOperationView.showData(postSubjectItem, function05, function06, function07, function04);
    }

    private static final Unit t() {
        return Unit.a;
    }

    private static final Unit u() {
        return Unit.a;
    }

    private final void v(Function0 object, PostSubjectItem object2) {
        boolean bl;
        Object object3 = MediaType.AUDIO.getValue();
        if (object2 != null && (object2 = ((PostSubjectItem)object2).getMedia()) != null) {
            object2 = ((Media)object2).getMediaType();
        } else {
            bl = false;
            object2 = null;
        }
        bl = TextUtils.equals((CharSequence)object3, (CharSequence)object2);
        if (bl) {
            object2 = this.a;
            if (object2 != null && (object2 = ((s0)object2).i) != null) {
                object3 = new h1((Function0)object);
                ((View)object2).setOnClickListener((View.OnClickListener)object3);
            }
        } else {
            object = this.a;
            if (object != null) {
                object2 = ((s0)object).i;
                int n8 = 8;
                ((View)object2).setVisibility(n8);
                object = ((s0)object).c;
                ((View)object).setVisibility(n8);
            }
        }
    }

    private static final void w(Function0 function0, View view) {
        function0.invoke();
    }

    private final void x(Function0 object, PostSubjectItem object2) {
        int n8;
        Object object3;
        Object object4 = this.a;
        if (object4 != null && (object4 = ((s0)object4).j) != null) {
            object3 = new k1((Function0)object);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        if (object2 != null) {
            object = ((PostSubjectItem)object2).getHasLike();
            object4 = Boolean.TRUE;
            n8 = Intrinsics.c(object, object4) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        n8 = n8 != 0 ? R$mipmap.movie_detail_icon_liked : R$drawable.ic_movie_like;
        long l8 = object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null && (object2 = ((Stat)object2).getLikeCount()) != null ? (Long)object2 : 0L;
        object2 = j.a(l8);
        object4 = "0";
        boolean bl = TextUtils.equals((CharSequence)object4, (CharSequence)object2);
        if (bl) {
            object2 = "";
        }
        if ((object4 = this.a) != null) {
            object3 = ((s0)object4).d;
            ((AppCompatImageView)object3).setImageResource(n8);
            object = ((s0)object4).g;
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    private static final void y(Function0 function0, View view) {
        c c9 = c.a;
        int n8 = view.getId();
        long l8 = 2000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) == 0) {
            function0.invoke();
        }
    }

    private final void z(Function0 function0) {
        Object object = this.a;
        if (object != null && (object = ((s0)object).k) != null) {
            i1 i12 = new i1(function0);
            ((View)object).setOnClickListener(i12);
        }
    }

    public final void showData(PostSubjectItem postSubjectItem, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        Intrinsics.h(function0, "onCLickLike");
        Intrinsics.h(function02, "onCLickComment");
        Intrinsics.h(function03, "onCLickShare");
        Intrinsics.h(function04, "onCLickDownload");
        this.x(function0, postSubjectItem);
        this.p(function02, postSubjectItem);
        this.z(function03);
        this.v(function04, postSubjectItem);
    }

    public final void updateCommentNum(long l8) {
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            Object object;
            Object object2 = this.a;
            if (object2 != null && (object2 = ((s0)object2).f) != null) {
                object = j.a(l8);
                ((TextView)object2).setText((CharSequence)object);
            }
            if ((object = this.a) != null && (object = ((s0)object).f) != null) {
                boolean bl = false;
                ((View)object).setVisibility(0);
            }
        } else {
            Object object = this.a;
            if (object != null && (object = ((s0)object).f) != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
        }
    }
}

