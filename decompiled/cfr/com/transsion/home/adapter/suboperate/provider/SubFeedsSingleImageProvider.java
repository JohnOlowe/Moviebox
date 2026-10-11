/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.c;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider$convert$2$1$1$1;
import com.transsion.home.adapter.suboperate.provider.r;
import com.transsion.home.adapter.suboperate.provider.s;
import com.transsion.home.adapter.suboperate.provider.t;
import com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import il.b;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import nh.m;
import rl.h;

public class SubFeedsSingleImageProvider
extends BaseItemProvider {
    private final int e;
    private final boolean f;
    private final SubjectSingleImgItemProvider g;
    private final Lazy h;

    public SubFeedsSingleImageProvider(int n8, boolean bl) {
        this.e = n8;
        this.f = bl;
        Object object = new SubjectSingleImgItemProvider(bl);
        this.g = object;
        object = new r();
        this.h = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider, View view) {
        SubFeedsSingleImageProvider.E(operateItem, subFeedsSingleImageProvider, view);
    }

    public static final /* synthetic */ void B(SubFeedsSingleImageProvider subFeedsSingleImageProvider, int n8, Subject subject, boolean bl) {
        subFeedsSingleImageProvider.H(n8, subject, bl);
    }

    private static final void D(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider, View object) {
        object = operateItem.getFeedsSubject();
        if (object != null) {
            Object object2 = m.a;
            boolean bl = ((m)object2).e();
            if (bl) {
                rl.h.f((Subject)object, "opt_sub_feeds");
                object2 = subFeedsSingleImageProvider.g();
                int n8 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(operateItem) : -1;
                subFeedsSingleImageProvider.H(n8, (Subject)object, false);
                return;
            }
            object2 = subFeedsSingleImageProvider.k();
            boolean bl2 = object2 instanceof AppCompatActivity;
            if (bl2) {
                object2 = (AppCompatActivity)object2;
            } else {
                bl = false;
                object2 = null;
            }
            if (object2 != null) {
                LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object2);
                SubFeedsSingleImageProvider$convert$2$1$1$1 subFeedsSingleImageProvider$convert$2$1$1$1 = new SubFeedsSingleImageProvider$convert$2$1$1$1(subFeedsSingleImageProvider, operateItem, (Subject)object, null);
                int n9 = 3;
                i.d(lifecycleCoroutineScope, null, null, subFeedsSingleImageProvider$convert$2$1$1$1, n9, null);
            }
        }
    }

    private static final void E(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider, View object) {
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
        int n9 = subFeedsSingleImageProvider.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        Context context = subFeedsSingleImageProvider.k();
        String string2 = "opt_sub_feeds";
        rl.h.g((Subject)object, (String)object2, context, string2);
        object2 = subFeedsSingleImageProvider.g();
        int n10 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(operateItem) : -1;
        subFeedsSingleImageProvider.H(n10, (Subject)object, false);
    }

    private static final MusicLikedFragmentViewModel G() {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = new MusicLikedFragmentViewModel();
        return musicLikedFragmentViewModel;
    }

    private final void H(int n8, Subject object, boolean bl) {
        int n9;
        HashMap<Object, CharSequence> hashMap = new HashMap<Object, CharSequence>();
        Object object2 = bl ? "browse_feeds_single_item" : "click_feeds_single_item";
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

    public static /* synthetic */ MusicLikedFragmentViewModel y() {
        return SubFeedsSingleImageProvider.G();
    }

    public static /* synthetic */ void z(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider, View view) {
        SubFeedsSingleImageProvider.D(operateItem, subFeedsSingleImageProvider, view);
    }

    public void C(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Object object2 = operateItem.getFeedsSubject();
        if (object2 != null) {
            this.g.E((BaseViewHolder)object, operateItem);
            Object object3 = this.g();
            int n8 = object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null ? object3.indexOf(operateItem) : -1;
            boolean bl = true;
            this.H(n8, (Subject)object2, bl);
        }
        object = ((RecyclerView$b0)object).itemView;
        object2 = new s(operateItem, this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.g.H();
        if (object != null) {
            object2 = new t(operateItem, this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    protected final MusicLikedFragmentViewModel F() {
        return (MusicLikedFragmentViewModel)this.h.getValue();
    }

    public int l() {
        return PostItemType.SINGLE_SUBJECT.ordinal();
    }

    public int m() {
        return this.g.m();
    }
}

