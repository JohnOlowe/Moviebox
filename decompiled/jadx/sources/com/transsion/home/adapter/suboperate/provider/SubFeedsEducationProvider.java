package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import il.b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import rl.h;
import wk.a;

/* compiled from: source */
public final class SubFeedsEducationProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53632e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53633f = y.e();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/transsion/home/adapter/suboperate/provider/SubFeedsEducationProvider$MyViewHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "tabId", "Landroid/view/View;", "view", "<init>", "(ILandroid/view/View;)V", "", "k", "()V", "h", "j", "Lcom/transsion/home/bean/OperateItem;", "item", "i", "(Lcom/transsion/home/bean/OperateItem;)V", "a", "I", "Lkotlinx/coroutines/t1;", "b", "Lkotlinx/coroutines/t1;", "mObserveJob", "c", "Lcom/transsion/home/bean/OperateItem;", "mCurrentItem", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private static final class MyViewHolder extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final int f53634a;

        /* renamed from: b  reason: collision with root package name */
        private t1 f53635b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public OperateItem f53636c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public MyViewHolder(int i11, View view) {
            super(view);
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            this.f53634a = i11;
        }

        /* access modifiers changed from: private */
        public final void k() {
            Subject feedsSubject;
            Integer seenStatus;
            OperateItem operateItem = this.f53636c;
            if (operateItem == null || (feedsSubject = operateItem.getFeedsSubject()) == null || (seenStatus = feedsSubject.getSeenStatus()) == null || seenStatus.intValue() != 1) {
                DownloadView downloadView = (DownloadView) getViewOrNull(R$id.ll_download);
                if (downloadView != null) {
                    downloadView.setAddCourse();
                    return;
                }
                return;
            }
            DownloadView downloadView2 = (DownloadView) getViewOrNull(R$id.ll_download);
            if (downloadView2 != null) {
                downloadView2.setCourseAdded();
            }
        }

        public final void h() {
            if (HomeTabId.Companion.h(Integer.valueOf(this.f53634a), true)) {
                this.f53635b = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubFeedsEducationProvider$MyViewHolder$registerCourse$1(this, (Continuation<? super SubFeedsEducationProvider$MyViewHolder$registerCourse$1>) null), 3, (Object) null);
            }
        }

        public final void i(OperateItem operateItem) {
            Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
            this.f53636c = operateItem;
        }

        public final void j() {
            t1 t1Var = this.f53635b;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f53635b = null;
        }
    }

    public SubFeedsEducationProvider(int i11) {
        this.f53632e = i11;
    }

    /* access modifiers changed from: private */
    public static final Unit C(Subject subject, boolean z10, boolean z11, long j11) {
        subject.setLoadCoverSuccess(z10);
        subject.setCoverCache(z11);
        subject.setLoadCoverDuration(j11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void D(OperateItem operateItem, SubFeedsEducationProvider subFeedsEducationProvider, View view) {
        int i11;
        List<Object> data;
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null) {
            h.f(feedsSubject, "opt_sub_feeds");
            BaseProviderMultiAdapter g11 = subFeedsEducationProvider.g();
            if (g11 == null || (data = g11.getData()) == null) {
                i11 = -1;
            } else {
                i11 = data.indexOf(operateItem);
            }
            subFeedsEducationProvider.G(i11, feedsSubject, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void E(OperateItem operateItem, Subject subject, SubFeedsEducationProvider subFeedsEducationProvider, View view) {
        CourseManager.v(CourseManager.f53240a, operateItem.getFeedsSubject(), (Boolean) null, 2, (Object) null);
        a.b(subject, SubTabFragment.f54435u.a(subFeedsEducationProvider.f53632e), "opt_feeds");
    }

    private final String F(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60), Integer.valueOf(i11 % 60)}, 3));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final void G(int i11, Subject subject, boolean z10) {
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
        hashMap.put("tabId", String.valueOf(this.f53632e));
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
            com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.f53632e), hashMap);
        } else {
            com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53632e), hashMap);
        }
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String subjectId;
        int i11;
        int i12;
        List<Object> data;
        Integer seenStatus;
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        if (baseViewHolder instanceof MyViewHolder) {
            ((MyViewHolder) baseViewHolder).i(operateItem);
        }
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null && (subjectId = feedsSubject.getSubjectId()) != null && subjectId.length() != 0) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
            if (shapeableImageView != null) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = feedsSubject.getCover();
                String str2 = "";
                if (cover == null || (str = cover.getUrl()) == null) {
                    str = str2;
                }
                f.b g11 = m11.g(str);
                Cover cover2 = feedsSubject.getCover();
                if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                g11.l(str2).i(R$color.skeleton).m(this.f53633f).b(new l(feedsSubject)).d(shapeableImageView);
            }
            baseViewHolder.setText(R$id.tv_subject, (CharSequence) feedsSubject.getTitle());
            baseViewHolder.setText(R$id.tv_subject_year, (CharSequence) a.b(k(), feedsSubject));
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_duration);
            c.k(textView);
            Integer durationSeconds = feedsSubject.getDurationSeconds();
            if (durationSeconds != null) {
                i11 = durationSeconds.intValue();
            } else {
                i11 = 0;
            }
            textView.setText(F(i11));
            baseViewHolder.itemView.setOnClickListener(new m(operateItem, this));
            DownloadView downloadView = (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
            if (downloadView != null) {
                if (Intrinsics.c(feedsSubject.getHasResource(), Boolean.TRUE)) {
                    c.k(downloadView);
                } else {
                    c.g(downloadView);
                }
                downloadView.setOnClickListener(new n(operateItem, feedsSubject, this));
            }
            Subject feedsSubject2 = operateItem.getFeedsSubject();
            if (feedsSubject2 == null || (seenStatus = feedsSubject2.getSeenStatus()) == null || seenStatus.intValue() != 1) {
                DownloadView downloadView2 = (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
                if (downloadView2 != null) {
                    downloadView2.setAddCourse();
                }
            } else {
                DownloadView downloadView3 = (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
                if (downloadView3 != null) {
                    downloadView3.setCourseAdded();
                }
            }
            BaseProviderMultiAdapter g12 = g();
            if (g12 == null || (data = g12.getData()) == null) {
                i12 = -1;
            } else {
                i12 = data.indexOf(operateItem);
            }
            G(i12, feedsSubject, true);
        }
    }

    public int l() {
        return PostItemType.EDUCATION_SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_subject_education;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        return new MyViewHolder(this.f53632e, s6.a.a(viewGroup, m()));
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        if (baseViewHolder instanceof MyViewHolder) {
            ((MyViewHolder) baseViewHolder).h();
        }
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        if (baseViewHolder instanceof MyViewHolder) {
            ((MyViewHolder) baseViewHolder).j();
        }
    }
}
