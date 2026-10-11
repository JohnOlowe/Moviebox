/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.edcation.CourseManager;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.ForYouEduAdapter$convert$1$1;
import com.transsion.moviedetail.adapter.d;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class ForYouEduAdapter
extends BaseQuickAdapter
implements r6.i {
    private final int F;
    private final float G;
    private final float H;

    public ForYouEduAdapter(List list2) {
        float f9;
        int n8;
        Intrinsics.h(list2, "data");
        int n9 = R$layout.movie_detail_item_for_you_edu;
        super(n9, list2);
        this.F = n8 = y.e();
        n9 = a0.a(40.0f);
        this.G = f9 = (float)(n8 - n9) / 3.0f;
        this.H = f9 = f9 * 149.0f / 107.0f;
    }

    public static /* synthetic */ void B1(Subject subject, View view) {
        ForYouEduAdapter.F1(subject, view);
    }

    private final void E1(BaseViewHolder object, Subject subject) {
        int n8 = R$id.ivAdd;
        if ((object = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n8)) != null) {
            int n9;
            Object object2 = subject.getSeenStatus();
            if (object2 == null || (n8 = ((Integer)object2).intValue()) != (n9 = 1)) {
                n9 = 0;
            }
            ((View)object).setSelected(n9 != 0);
            object2 = new d(subject);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void F1(Subject subject, View view) {
        CourseManager.v(CourseManager.a, subject, null, 2, null);
    }

    protected void C1(BaseViewHolder baseViewHolder, Subject subject) {
        Object object;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, "item");
        int n8 = R$id.iv_cover;
        View view = (ShapeableImageView)baseViewHolder.getViewOrNull(n8);
        CharSequence charSequence = "getContext(...)";
        if (view != null) {
            boolean bl = subject.getBuiltIn();
            int n9 = 0;
            float f9 = 0.0f;
            Object object2 = null;
            if (bl) {
                object = y0.c();
                n0 n02 = o0.a((CoroutineContext)object);
                ForYouEduAdapter$convert$1$1 forYouEduAdapter$convert$1$1 = new ForYouEduAdapter$convert$1$1(subject, (ShapeableImageView)view, null);
                int n10 = 3;
                i.d(n02, null, null, forYouEduAdapter$convert$1$1, n10, null);
            } else {
                object = f.a;
                Object object3 = view.getContext();
                Intrinsics.g(object3, charSequence);
                object = ((f$a)object).m((Context)object3);
                object3 = subject.getCover();
                if (object3 != null) {
                    object2 = ((Cover)object3).getUrl();
                }
                object = ((f$b)object).g((String)object2);
                n9 = (int)this.G;
                object = ((f$b)object).m(n9);
                f9 = this.H;
                n9 = (int)f9;
                object = ((f$b)object).c(n9);
                object2 = subject.getCover();
                if (object2 == null || (object2 = ((Cover)object2).getThumbnail()) == null) {
                    object2 = "";
                }
                object = ((f$b)object).l((String)object2);
                ((f$b)object).d((ImageView)view);
            }
        }
        if ((view = (AppCompatTextView)baseViewHolder.getViewOrNull(n8 = R$id.tv_title)) != null) {
            object = subject.getTitle();
            ((TextView)view).setText((CharSequence)object);
        }
        if ((view = (AppCompatTextView)baseViewHolder.getViewOrNull(n8 = R$id.tvTag)) != null) {
            object = view.getContext();
            Intrinsics.g(object, charSequence);
            charSequence = a.b((Context)object, subject);
            ((TextView)view).setText(charSequence);
        }
        this.E1(baseViewHolder, subject);
    }

    protected void D1(BaseViewHolder baseViewHolder, Subject subject, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        int n8 = list2.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = list2.size() + -1;
        boolean bl = (list2 = list2.get(n8)) instanceof Integer;
        if (bl) {
            this.E1(baseViewHolder, subject);
        }
    }
}

