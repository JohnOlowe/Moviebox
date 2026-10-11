package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.c;
import com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.web.api.WebConstants;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nh.m;
import rl.h;

/* compiled from: source */
public class SubFeedsSingleImageProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53638e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53639f;

    /* renamed from: g  reason: collision with root package name */
    private final SubjectSingleImgItemProvider f53640g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f53641h = LazyKt.b(new r());

    public SubFeedsSingleImageProvider(int i11, boolean z10) {
        this.f53638e = i11;
        this.f53639f = z10;
        this.f53640g = new SubjectSingleImgItemProvider(z10);
    }

    /* access modifiers changed from: private */
    public static final void D(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider, View view) {
        AppCompatActivity appCompatActivity;
        int i11;
        List<Object> data;
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject == null) {
            return;
        }
        if (m.f34545a.e()) {
            h.f(feedsSubject, "opt_sub_feeds");
            BaseProviderMultiAdapter g11 = subFeedsSingleImageProvider.g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            subFeedsSingleImageProvider.H(i11, feedsSubject, false);
            return;
        }
        Context k11 = subFeedsSingleImageProvider.k();
        if (k11 instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) k11;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            t1 unused = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new SubFeedsSingleImageProvider$convert$2$1$1$1(subFeedsSingleImageProvider, operateItem, feedsSubject, (Continuation<? super SubFeedsSingleImageProvider$convert$2$1$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void E(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider, View view) {
        Subject feedsSubject;
        int i11;
        List<Object> data;
        if (!c.f52699a.a(view.getId(), 2000) && (feedsSubject = operateItem.getFeedsSubject()) != null) {
            h.g(feedsSubject, SubTabFragment.f54435u.a(subFeedsSingleImageProvider.f53638e), subFeedsSingleImageProvider.k(), "opt_sub_feeds");
            BaseProviderMultiAdapter g11 = subFeedsSingleImageProvider.g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            subFeedsSingleImageProvider.H(i11, feedsSubject, false);
        }
    }

    /* access modifiers changed from: private */
    public static final MusicLikedFragmentViewModel G() {
        return new MusicLikedFragmentViewModel();
    }

    /* access modifiers changed from: private */
    public final void H(int i11, Subject subject, boolean z10) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        if (z10) {
            str = "browse_feeds_single_item";
        } else {
            str = "click_feeds_single_item";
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
        hashMap.put("tabId", String.valueOf(this.f53638e));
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
            a.f52514a.e(SubTabFragment.f54435u.a(this.f53638e), hashMap);
        } else {
            a.f52514a.f(SubTabFragment.f54435u.a(this.f53638e), hashMap);
        }
    }

    /* renamed from: C */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null) {
            this.f53640g.b(baseViewHolder, operateItem);
            BaseProviderMultiAdapter g11 = g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            H(i11, feedsSubject, true);
        }
        baseViewHolder.itemView.setOnClickListener(new s(operateItem, this));
        View H = this.f53640g.H();
        if (H != null) {
            H.setOnClickListener(new t(operateItem, this));
        }
    }

    /* access modifiers changed from: protected */
    public final MusicLikedFragmentViewModel F() {
        return (MusicLikedFragmentViewModel) this.f53641h.getValue();
    }

    public int l() {
        return PostItemType.SINGLE_SUBJECT.ordinal();
    }

    public int m() {
        return this.f53640g.m();
    }
}
