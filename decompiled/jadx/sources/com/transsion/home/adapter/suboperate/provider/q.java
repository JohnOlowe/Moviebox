package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.c;
import com.transsion.home.adapter.trending.provider.SubjectItemProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rl.h;

/* compiled from: source */
public final class q extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53756e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53757f;

    /* renamed from: g  reason: collision with root package name */
    private final SubjectItemProvider f53758g;

    public q(int i11, boolean z10) {
        this.f53756e = i11;
        this.f53757f = z10;
        this.f53758g = new SubjectItemProvider(z10);
    }

    /* access modifiers changed from: private */
    public static final void B(OperateItem operateItem, q qVar, View view) {
        int i11;
        List<Object> data;
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null) {
            h.f(feedsSubject, "opt_sub_feeds");
            BaseProviderMultiAdapter g11 = qVar.g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            qVar.D(i11, feedsSubject, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void C(OperateItem operateItem, q qVar, View view) {
        Subject feedsSubject;
        int i11;
        List<Object> data;
        if (!c.f52699a.a(view.getId(), 2000) && (feedsSubject = operateItem.getFeedsSubject()) != null) {
            h.g(feedsSubject, SubTabFragment.f54435u.a(qVar.f53756e), qVar.k(), "opt_sub_feeds");
            BaseProviderMultiAdapter g11 = qVar.g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            qVar.D(i11, feedsSubject, false);
        }
    }

    private final void D(int i11, Subject subject, boolean z10) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        if (z10) {
            str = "browse_feeds_item";
        } else {
            str = "click_feeds_item";
        }
        hashMap.put("event_type", str);
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("item_type", "rec");
        String ops = subject.getOps();
        String str3 = "";
        if (ops == null) {
            ops = str3;
        }
        hashMap.put("ops", ops);
        String subjectId = subject.getSubjectId();
        if (subjectId != null) {
            str3 = subjectId;
        }
        hashMap.put("subject_id", str3);
        if (subject.getBuiltIn()) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        hashMap.put("builtin", str2);
        hashMap.put("tabId", String.valueOf(this.f53756e));
        StringBuilder sb2 = new StringBuilder();
        List<ExplainBean> explains = subject.getExplains();
        if (explains != null) {
            for (ExplainBean type : explains) {
                sb2.append(type.getType());
                sb2.append(",");
            }
        }
        String sb3 = sb2.toString();
        Intrinsics.g(sb3, "toString(...)");
        hashMap.put("rec_explain_type", StringsKt.r1(sb3, ','));
        b.e(subject, hashMap);
        if (z10) {
            a.f52514a.e(SubTabFragment.f54435u.a(this.f53756e), hashMap);
        } else {
            a.f52514a.f(SubTabFragment.f54435u.a(this.f53756e), hashMap);
        }
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null) {
            this.f53758g.b(baseViewHolder, operateItem);
            BaseProviderMultiAdapter g11 = g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            D(i11, feedsSubject, true);
        }
        baseViewHolder.itemView.setOnClickListener(new o(operateItem, this));
        View G = this.f53758g.G();
        if (G != null) {
            G.setOnClickListener(new p(operateItem, this));
        }
    }

    public int l() {
        return PostItemType.SUBJECT.ordinal();
    }

    public int m() {
        return this.f53758g.m();
    }
}
