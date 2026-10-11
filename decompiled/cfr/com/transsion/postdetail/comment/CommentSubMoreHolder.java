/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.res.Resources;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.comment.a0;
import com.transsion.postdetail.comment.g0;
import com.transsion.postdetail.comment.h0;
import kotlin.jvm.internal.Intrinsics;
import qo.a;

public final class CommentSubMoreHolder
extends BaseViewHolder
implements h0 {
    private TextView a;
    private View b;
    private ProgressBar c;

    public CommentSubMoreHolder(View view) {
        TextView textView;
        Intrinsics.h(view, "view");
        super(view);
        int n8 = R$id.item_comment_sub_more_txt;
        this.a = textView = (TextView)view.findViewById(n8);
        n8 = R$id.item_comment_sub_more_layout;
        textView = view.findViewById(n8);
        this.b = textView;
        n8 = R$id.item_comment_sub_more_loading;
        view = (ProgressBar)view.findViewById(n8);
        this.c = view;
    }

    public static /* synthetic */ void f(CommentSubMoreHolder commentSubMoreHolder, n6.a a9, g0 g02, View view) {
        CommentSubMoreHolder.g(commentSubMoreHolder, a9, g02, view);
    }

    private static final void g(CommentSubMoreHolder object, n6.a a9, g0 g02, View view) {
        view = ((CommentSubMoreHolder)object).b;
        if (view != null) {
            int n8 = 8;
            view.setVisibility(n8);
        }
        if ((object = ((CommentSubMoreHolder)object).c) != null) {
            view = null;
            ((View)object).setVisibility(0);
        }
        a9 = (a)a9;
        int n9 = 1;
        ((a)a9).g(n9 != 0);
        if (g02 != null) {
            n9 = 5;
            g02.T((a)a9, n9);
        }
    }

    public void d(int n8, n6.a a9, g0 g02) {
        n8 = 0;
        View view = null;
        boolean bl = a9 instanceof a;
        if (bl) {
            Object object = a9;
            object = (a)a9;
            int n9 = ((a)object).e();
            int n10 = ((a)object).b();
            n9 = Math.max(n9 - n10, 0);
            n10 = 8;
            if (n9 <= 0) {
                this.itemView.setVisibility(n10);
                return;
            }
            this.itemView.setVisibility(0);
            Object object2 = this.itemView.getResources();
            int n11 = R$string.comment_sub_more_tip;
            Object object3 = n9;
            int n12 = 1;
            Object[] objectArray = new Object[n12];
            objectArray[0] = object3;
            object3 = ((Resources)object2).getString(n11, objectArray);
            Intrinsics.g(object3, "getString(...)");
            object2 = this.a;
            if (object2 != null) {
                ((TextView)object2).setText((CharSequence)object3);
            }
            if (bl = ((a)object).f()) {
                object = this.b;
                if (object != null) {
                    ((View)object).setVisibility(n10);
                }
                if ((object = this.c) != null) {
                    ((View)object).setVisibility(0);
                }
            } else {
                object = this.b;
                if (object != null) {
                    ((View)object).setVisibility(0);
                }
                if ((view = this.c) != null) {
                    view.setVisibility(n10);
                }
            }
            if ((view = this.b) != null && (n8 = view.getVisibility()) == 0) {
                view = this.b;
                if (view != null) {
                    object = new a0(this, a9, g02);
                    view.setOnClickListener((View.OnClickListener)object);
                }
            } else {
                view = this.b;
                if (view != null) {
                    a9 = null;
                    view.setOnClickListener(null);
                }
            }
        }
    }
}

