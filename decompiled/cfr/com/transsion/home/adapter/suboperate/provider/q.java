/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.c;
import com.transsion.home.adapter.suboperate.provider.o;
import com.transsion.home.adapter.suboperate.provider.p;
import com.transsion.home.adapter.trending.provider.SubjectItemProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import il.b;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rl.h;

public final class q
extends BaseItemProvider {
    private final int e;
    private final boolean f;
    private final SubjectItemProvider g;

    public q(int n8, boolean bl) {
        SubjectItemProvider subjectItemProvider;
        this.e = n8;
        this.f = bl;
        this.g = subjectItemProvider = new SubjectItemProvider(bl);
    }

    private static final void B(OperateItem operateItem, q q8, View object) {
        object = operateItem.getFeedsSubject();
        if (object != null) {
            h.f((Subject)object, "opt_sub_feeds");
            Object object2 = q8.g();
            int n8 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(operateItem) : -1;
            object2 = null;
            q8.D(n8, (Subject)object, false);
        }
    }

    private static final void C(OperateItem operateItem, q q8, View object) {
        Object object2 = c.a;
        int n8 = ((View)object).getId();
        long l8 = 2000L;
        if ((n8 = (int)(((c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = operateItem.getFeedsSubject();
        if (object == null) {
            return;
        }
        object2 = SubTabFragment.u;
        int n9 = q8.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        Context context = q8.k();
        String string2 = "opt_sub_feeds";
        h.g((Subject)object, (String)object2, context, string2);
        object2 = q8.g();
        int n10 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(operateItem) : -1;
        q8.D(n10, (Subject)object, false);
    }

    private final void D(int n8, Subject object, boolean bl) {
        int n9;
        HashMap<Object, CharSequence> hashMap = new HashMap<Object, CharSequence>();
        Object object2 = bl ? "browse_feeds_item" : "click_feeds_item";
        String string2 = "event_type";
        hashMap.put(string2, (CharSequence)object2);
        Object object3 = String.valueOf(n8);
        hashMap.put("sequence", (CharSequence)object3);
        hashMap.put("item_type", "rec");
        object3 = ((Subject)object).getOps();
        object2 = "";
        if (object3 == null) {
            object3 = object2;
        }
        string2 = "ops";
        hashMap.put(string2, (CharSequence)object3);
        object3 = ((Subject)object).getSubjectId();
        if (object3 != null) {
            object2 = object3;
        }
        object3 = "subject_id";
        hashMap.put(object3, (CharSequence)object2);
        n8 = ((Subject)object).getBuiltIn() ? 1 : 0;
        object3 = n8 != 0 ? "1" : "0";
        hashMap.put("builtin", (CharSequence)object3);
        n8 = this.e;
        object3 = String.valueOf(n8);
        hashMap.put("tabId", (CharSequence)object3);
        object3 = new StringBuilder();
        object2 = ((Subject)object).getExplains();
        if (object2 != null) {
            object2 = ((Iterable)object2).iterator();
            while ((n9 = object2.hasNext()) != 0) {
                string2 = ((ExplainBean)object2.next()).getType();
                ((StringBuilder)object3).append(string2);
                string2 = ",";
                ((StringBuilder)object3).append(string2);
            }
        }
        object3 = ((StringBuilder)object3).toString();
        Intrinsics.g(object3, "toString(...)");
        int n10 = 1;
        object2 = new char[n10];
        n9 = 44;
        object2[0] = n9;
        object3 = StringsKt.r1((String)object3, (char[])object2);
        object2 = "rec_explain_type";
        hashMap.put(object2, (CharSequence)object3);
        b.e((Subject)object, hashMap);
        if (bl) {
            object3 = com.transsion.baselib.helper.a.a;
            object = SubTabFragment.u;
            int n11 = this.e;
            object = ((SubTabFragment$a)object).a(n11);
            ((a)object3).e((String)object, hashMap);
        } else {
            object3 = com.transsion.baselib.helper.a.a;
            object = SubTabFragment.u;
            int n12 = this.e;
            object = ((SubTabFragment$a)object).a(n12);
            ((a)object3).f((String)object, hashMap);
        }
    }

    public static /* synthetic */ void y(OperateItem operateItem, q q8, View view) {
        q.B(operateItem, q8, view);
    }

    public static /* synthetic */ void z(OperateItem operateItem, q q8, View view) {
        q.C(operateItem, q8, view);
    }

    public void A(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Object object2 = operateItem.getFeedsSubject();
        if (object2 != null) {
            this.g.E((BaseViewHolder)object, operateItem);
            Object object3 = this.g();
            int n8 = object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null ? object3.indexOf(operateItem) : -1;
            boolean bl = true;
            this.D(n8, (Subject)object2, bl);
        }
        object = ((RecyclerView$b0)object).itemView;
        object2 = new o(operateItem, this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.g.G();
        if (object != null) {
            object2 = new p(operateItem, this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public int l() {
        return PostItemType.SUBJECT.ordinal();
    }

    public int m() {
        return this.g.m();
    }
}

