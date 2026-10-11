/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$mipmap;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.s;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class t
extends BaseQuickAdapter {
    public static final int J = 8;
    private final int F;
    private final float G;
    private final float H;
    private Function2 I;

    public t(int n8, int n9) {
        super(n8, null, 2, null);
        float f9;
        this.F = n9;
        n8 = y.e();
        n9 = a0.a(32.0f);
        this.G = f9 = (float)(n8 - n9) / 2.0f;
        f9 *= 9.0f;
        float f10 = 16;
        this.H = f9 /= f10;
    }

    public /* synthetic */ t(int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_sub_operation_ranking_education;
        }
        this(n8, n9);
    }

    public static /* synthetic */ void B1(Subject subject, t t8, View view) {
        t.E1(subject, t8, view);
    }

    private static final void E1(Subject subject, t object, View object2) {
        CourseManager.v(CourseManager.a, subject, null, 2, null);
        object2 = SubTabFragment.u;
        int n8 = ((t)object).F;
        object = ((SubTabFragment$a)object2).a(n8);
        wk.a.b(subject, (String)object, "opt_ranking");
    }

    private final void G1(BaseViewHolder baseViewHolder, int n8) {
        int n9 = 1;
        n8 = n8 == n9 ? R$mipmap.ic_added : R$mipmap.ic_add;
        n9 = R$id.sub_operation_ranking_education_add_icon;
        baseViewHolder.setImageResource(n9, n8);
    }

    protected void C1(BaseViewHolder object, Subject subject) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(subject, "item");
        int n9 = R$id.sub_operation_ranking_education_title;
        Object object2 = subject.getTitle();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        n9 = R$id.sub_operation_ranking_education_tag;
        object2 = a.b(this.getContext(), subject);
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        n9 = R$id.sub_operation_ranking_education_cover;
        Object object3 = (ImageView)((BaseViewHolder)object).getView(n9);
        object2 = ((View)object3).getLayoutParams();
        float f9 = this.H;
        ((ViewGroup.LayoutParams)object2).height = n8 = (int)f9;
        object2 = f.a;
        Object object4 = ((View)object3).getContext();
        Intrinsics.g(object4, "getContext(...)");
        object2 = ((f$a)object2).m((Context)object4);
        object4 = subject.getCover();
        Object object5 = "";
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = object5;
        }
        object2 = ((f$b)object2).g((String)object4);
        f9 = this.G;
        n8 = (int)f9;
        object2 = ((f$b)object2).m(n8);
        object4 = subject.getCover();
        if (object4 != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
            object5 = object4;
        }
        ((f$b)object2).l((String)object5).d((ImageView)object3);
        n9 = R$id.sub_operation_ranking_education_add_icon;
        object3 = (ImageView)((BaseViewHolder)object).getView(n9);
        object2 = new s(subject, this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = subject.getSeenStatus();
        if (object3 != null) {
            n9 = (Integer)object3;
        } else {
            n9 = 0;
            object3 = null;
        }
        this.G1((BaseViewHolder)object, n9);
        object = this.I;
        if (object != null) {
            n9 = this.g0(subject);
            object3 = n9;
            object.invoke(object3, subject);
        }
    }

    protected void D1(BaseViewHolder baseViewHolder, Subject object, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        String string2 = "item";
        Intrinsics.h(object, string2);
        object = "payloads";
        Intrinsics.h(list2, (String)object);
        int n8 = list2.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = list2.size() + -1;
        object = list2.get(n8);
        boolean bl = object instanceof Integer;
        if (bl) {
            object = (Number)object;
            n8 = ((Number)object).intValue();
            this.G1(baseViewHolder, n8);
        }
    }

    public final void F1(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.I = function2;
    }
}

