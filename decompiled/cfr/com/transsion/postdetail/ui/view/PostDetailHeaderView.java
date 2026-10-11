/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.view.b1;
import com.transsion.postdetail.ui.view.c1;
import com.transsion.postdetail.util.n;
import ej.f;
import ej.f$a;
import ej.f$b;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class PostDetailHeaderView
extends ConstraintLayout {
    private Function0 a;
    private ConstraintLayout b;
    private ConstraintLayout c;
    private AppCompatTextView d;
    private AppCompatTextView e;
    private AppCompatTextView f;
    private AppCompatTextView g;
    private ShapeableImageView h;
    private PostSubjectItem i;

    public PostDetailHeaderView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostDetailHeaderView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostDetailHeaderView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        int n9 = R$layout.view_post_detail_header_layout;
        View.inflate(context, n9, this);
        this.m();
        this.j();
    }

    public static /* synthetic */ void h(PostDetailHeaderView postDetailHeaderView, View view) {
        PostDetailHeaderView.l(postDetailHeaderView, view);
    }

    public static /* synthetic */ void i(PostDetailHeaderView postDetailHeaderView, View view) {
        PostDetailHeaderView.k(postDetailHeaderView, view);
    }

    private final void j() {
        View.OnClickListener onClickListener;
        ConstraintLayout constraintLayout = this.b;
        if (constraintLayout != null) {
            onClickListener = new b1(this);
            constraintLayout.setOnClickListener(onClickListener);
        }
        if ((constraintLayout = this.c) != null) {
            onClickListener = new c1(this);
            constraintLayout.setOnClickListener(onClickListener);
        }
    }

    private static final void k(PostDetailHeaderView postDetailHeaderView, View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 2000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) == 0) {
            object = TheRouter.c("/profile/user_profile");
            object2 = postDetailHeaderView.i;
            object2 = object2 != null && (object2 = ((PostSubjectItem)object2).getUser()) != null ? ((User)object2).getUserId() : null;
            String string2 = "userId";
            object = ((Navigator)object).K(string2, (String)object2);
            object2 = postDetailHeaderView.getContext();
            int n9 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
            a a9 = com.transsion.postdetail.helper.a.a;
            PostSubjectItem postSubjectItem = postDetailHeaderView.i;
            int n10 = 6;
            com.transsion.postdetail.helper.a.d(a9, postSubjectItem, null, null, n10, null);
        }
    }

    private static final void l(PostDetailHeaderView object, View view) {
        object = ((PostDetailHeaderView)object).a;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private final void m() {
        View view;
        int n8 = R$id.ivAvatar;
        this.h = view = (ShapeableImageView)this.findViewById(n8);
        n8 = R$id.tvName;
        view = (AppCompatTextView)this.findViewById(n8);
        this.g = view;
        n8 = R$id.tvPostTime;
        view = (AppCompatTextView)this.findViewById(n8);
        this.f = view;
        n8 = R$id.tvTip;
        view = (AppCompatTextView)this.findViewById(n8);
        this.e = view;
        n8 = R$id.tvSubject;
        view = (AppCompatTextView)this.findViewById(n8);
        this.d = view;
        n8 = R$id.llSubject;
        view = (ConstraintLayout)this.findViewById(n8);
        this.c = view;
        n8 = R$id.llHeaderRootView;
        view = (ConstraintLayout)this.findViewById(n8);
        this.b = view;
    }

    public static /* synthetic */ void showData$default(PostDetailHeaderView postDetailHeaderView, PostSubjectItem postSubjectItem, Function0 function0, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function0 = null;
        }
        postDetailHeaderView.showData(postSubjectItem, function0);
    }

    public final void showData(PostSubjectItem object, Function0 object2) {
        float f9;
        int n8;
        Object object3;
        Intrinsics.h(object, "postSubjectItem");
        this.i = object;
        this.a = object2;
        object2 = this.g;
        String string2 = null;
        if (object2 != null) {
            object3 = ((PostSubjectItem)object).getUser();
            if (object3 != null) {
                object3 = ((User)object3).getNickname();
            } else {
                n8 = 0;
                object3 = null;
                f9 = 0.0f;
            }
            ((TextView)object2).setText((CharSequence)object3);
        }
        if ((object2 = this.h) != null) {
            f9 = 32.0f;
            n8 = a0.a(f9);
            Object object4 = ej.f.a;
            Object object5 = ((View)object2).getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object5, string3);
            object4 = ((f$a)object4).m((Context)object5);
            object5 = ((PostSubjectItem)object).getUser();
            if (object5 == null || (object5 = ((User)object5).getAvatar()) == null) {
                object5 = "";
            }
            object4 = ((f$b)object4).g((String)object5).m(n8);
            object3 = ((f$b)object4).c(n8);
            ((f$b)object3).d((ImageView)object2);
        }
        if ((object2 = this.f) != null) {
            object3 = ((PostSubjectItem)object).getCreatedAt();
            if (object3 == null) {
                jg.c.g((View)object2);
            } else {
                jg.c.k((View)object2);
                object3 = ((PostSubjectItem)object).getCreatedAt();
                long l8 = object3 != null ? Long.parseLong((String)object3) : 0L;
                object3 = n.a(l8);
                ((TextView)object2).setText((CharSequence)object3);
            }
        }
        if ((object2 = ((PostSubjectItem)object).getGroup()) != null) {
            object2 = this.c;
            if (object2 != null) {
                jg.c.k((View)object2);
            }
            if ((object2 = this.e) != null) {
                jg.c.k((View)object2);
            }
            if ((object2 = this.d) != null) {
                if ((object = ((PostSubjectItem)object).getGroup()) != null) {
                    string2 = ((Group)object).getName();
                }
                ((TextView)object2).setText(string2);
            }
        } else {
            object = this.c;
            if (object != null) {
                jg.c.g((View)object);
            }
            if ((object = this.e) != null) {
                jg.c.g((View)object);
            }
        }
    }
}

