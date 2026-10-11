package com.transsion.home.fragment.rank;

import ak.k;
import ak.t;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.viewmodel.RankAllViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.usercenter.R$color;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import gl.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import nh.m;
import r6.i;
import rl.h;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/transsion/home/fragment/rank/RankListFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/v;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "e0", "(Landroid/view/LayoutInflater;)Lgl/v;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "Lcom/transsion/home/bean/RankAllData;", "data", "k0", "(Lcom/transsion/home/bean/RankAllData;)V", "errorView", "j0", "(Landroid/view/View;)V", "startLoading", "hideLoading", "Lcom/transsion/home/viewmodel/RankAllViewModel;", "a", "Lcom/transsion/home/viewmodel/RankAllViewModel;", "viewModel", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "b", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "mMainAdapter", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "headerView", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RankListFragment extends BaseFragment<v> {

    /* renamed from: a  reason: collision with root package name */
    private RankAllViewModel f54329a;

    /* renamed from: b  reason: collision with root package name */
    private BaseQuickAdapter f54330b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f54331c;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/transsion/home/fragment/rank/RankListFragment$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "<init>", "()V", "", "seconds", "", "E1", "(I)Ljava/lang/String;", "item", "pos", "", "I1", "(Lcom/transsion/moviedetailapi/bean/Subject;I)V", "position", "H1", "G1", "F1", "(I)I", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter implements i {
        public static final int F = 8;

        public a() {
            super(R$layout.item_movie_rank_education_subject, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: private */
        public static final void D1(a aVar, Subject subject, int i11, View view) {
            aVar.I1(subject, i11);
        }

        private final String E1(int i11) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60), Integer.valueOf(i11 % 60)}, 3));
            Intrinsics.g(format, "format(...)");
            return format;
        }

        private final int F1(int i11) {
            if (i11 == 0) {
                return R$mipmap.ic_rank_01;
            }
            if (i11 == 1) {
                return R$mipmap.ic_rank_02;
            }
            if (i11 != 2) {
                return R$mipmap.ic_rank_defalut;
            }
            return R$mipmap.ic_rank_03;
        }

        private final void G1(Subject subject, int i11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            il.b.e(subject, linkedHashMap);
            linkedHashMap.put("event_type", "rank_item_browse");
            linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            hj.i.f61672a.D("rank_all_page", linkedHashMap);
        }

        private final void H1(Subject subject, int i11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            il.b.e(subject, linkedHashMap);
            linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            linkedHashMap.put("event_type", "rank_item_click");
            linkedHashMap.put("click_type", "poster_click");
            hj.i.f61672a.p("rank_all_page", linkedHashMap);
        }

        private final void I1(Subject subject, int i11) {
            h.f(subject, "rank_all");
            H1(subject, i11);
        }

        /* access modifiers changed from: protected */
        /* renamed from: C1 */
        public void F(BaseViewHolder baseViewHolder, Subject subject) {
            String str;
            String str2;
            int i11;
            String str3;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(subject, WebConstants.FIELD_ITEM);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.rank_item_image);
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            Cover cover = subject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            f.b g11 = m11.g(str);
            Cover cover2 = subject.getCover();
            if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                str2 = "";
            }
            g11.l(str2).d(imageView);
            int e11 = k.e(getData(), subject);
            AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getViewOrNull(R$id.rank_item_rank_tag);
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(F1(e11));
            }
            if (e11 > 2) {
                if (e11 < 9) {
                    str3 = "0" + (e11 + 1);
                } else {
                    str3 = String.valueOf(e11 + 1);
                }
                baseViewHolder.setText(R$id.rank_item_tag_rank, (CharSequence) str3);
            } else {
                baseViewHolder.setText(R$id.rank_item_tag_rank, (CharSequence) "");
            }
            TextView textView = (TextView) baseViewHolder.getView(R$id.rank_item_rank_duration);
            Integer durationSeconds = subject.getDurationSeconds();
            if (durationSeconds != null) {
                i11 = durationSeconds.intValue();
            } else {
                i11 = 0;
            }
            textView.setText(E1(i11));
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.rank_item_title);
            textView2.setText(subject.getTitle());
            textView2.setGravity(il.a.d());
            ((TextView) baseViewHolder.getView(R$id.rank_item_des)).setText(subject.getViewers() + " students");
            baseViewHolder.itemView.setOnClickListener(new n(this, subject, e11));
            G1(subject, e11);
        }

        public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
            return r6.h.a(this, baseQuickAdapter);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/transsion/home/fragment/rank/RankListFragment$b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "<init>", "()V", "item", "", "pos", "", "M1", "(Lcom/transsion/moviedetailapi/bean/Subject;I)V", "N1", "position", "", "type", "K1", "(Lcom/transsion/moviedetailapi/bean/Subject;ILjava/lang/String;)V", "J1", "I1", "(I)I", "subject", "Lcom/transsnet/downloader/widget/DownloadView;", "downloadView", "L1", "(Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsnet/downloader/widget/DownloadView;)V", "holder", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class b extends BaseQuickAdapter implements i {
        public static final int F = 8;

        public b() {
            super(R$layout.item_movie_rank_subject, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: private */
        public static final void F1(TextView textView, TextView textView2, Subject subject) {
            int i11;
            if (textView2.getLineCount() > 1) {
                i11 = 2;
            } else {
                i11 = 3;
            }
            textView.setMaxLines(i11);
            textView.setText(subject.getDescription());
        }

        /* access modifiers changed from: private */
        public static final void G1(b bVar, Subject subject, int i11, View view) {
            bVar.N1(subject, i11);
        }

        /* access modifiers changed from: private */
        public static final void H1(b bVar, Subject subject, int i11, View view) {
            bVar.M1(subject, i11);
        }

        private final int I1(int i11) {
            if (i11 == 0) {
                return R$mipmap.ic_rank_01;
            }
            if (i11 == 1) {
                return R$mipmap.ic_rank_02;
            }
            if (i11 != 2) {
                return R$mipmap.ic_rank_defalut;
            }
            return R$mipmap.ic_rank_03;
        }

        private final void J1(Subject subject, int i11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            il.b.e(subject, linkedHashMap);
            linkedHashMap.put("event_type", "rank_item_browse");
            linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            hj.i.f61672a.D("rank_all_page", linkedHashMap);
        }

        private final void K1(Subject subject, int i11, String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            il.b.e(subject, linkedHashMap);
            linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            linkedHashMap.put("event_type", "rank_item_click");
            linkedHashMap.put("click_type", str);
            hj.i.f61672a.p("rank_all_page", linkedHashMap);
        }

        private final void L1(Subject subject, DownloadView downloadView) {
            boolean z10;
            if (subject != null) {
                z10 = Intrinsics.c(subject.getHasResource(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (z10) {
                jg.c.k(downloadView);
                if (t.f50110a.b()) {
                    Integer subjectType = subject.getSubjectType();
                    int value = SubjectType.SHORT_TV.getValue();
                    if (subjectType == null || subjectType.intValue() != value) {
                        downloadView.setShowPlayType();
                        return;
                    }
                }
                DownloadView.setShowType$default(downloadView, subject.getSubjectId(), (String) null, (Boolean) null, false, R$string.download_movie, 14, (Object) null);
                return;
            }
            jg.c.h(downloadView);
        }

        private final void M1(Subject subject, int i11) {
            K1(subject, i11, h.g(subject, "rank_all_page", getContext(), "rank_all"));
        }

        private final void N1(Subject subject, int i11) {
            h.f(subject, "rank_all");
            K1(subject, i11, "poster_click");
        }

        /* access modifiers changed from: protected */
        /* renamed from: E1 */
        public void F(BaseViewHolder baseViewHolder, Subject subject) {
            String str;
            String str2;
            String str3;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(subject, WebConstants.FIELD_ITEM);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.rank_item_image);
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            Cover cover = subject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            f.b g11 = m11.g(str);
            Cover cover2 = subject.getCover();
            if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                str2 = "";
            }
            g11.l(str2).d(imageView);
            int e11 = k.e(getData(), subject);
            AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getViewOrNull(R$id.rank_item_rank_tag);
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(I1(e11));
            }
            baseViewHolder.setText(R$id.rank_item_corner, (CharSequence) subject.getCorner());
            if (e11 > 2) {
                if (e11 < 9) {
                    str3 = "0" + (e11 + 1);
                } else {
                    str3 = String.valueOf(e11 + 1);
                }
                baseViewHolder.setText(R$id.rank_item_tag_rank, (CharSequence) str3);
            } else {
                baseViewHolder.setText(R$id.rank_item_tag_rank, (CharSequence) "");
            }
            TextView textView = (TextView) baseViewHolder.getView(R$id.rank_item_title);
            textView.setText(subject.getTitle());
            textView.setGravity(il.a.d());
            textView.post(new o((TextView) baseViewHolder.getView(R$id.rank_item_des), textView, subject));
            L1(subject, (DownloadView) baseViewHolder.getView(R$id.rank_item_download));
            baseViewHolder.setText(R$id.rank_item_imdb, (CharSequence) subject.getImdbRate());
            baseViewHolder.itemView.setOnClickListener(new p(this, subject, e11));
            baseViewHolder.getView(R$id.rank_item_download).setOnClickListener(new q(this, subject, e11));
            J1(subject, e11);
        }

        public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
            return r6.h.a(this, baseQuickAdapter);
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54332a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54332a = function1;
        }

        public final Function a() {
            return this.f54332a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f54332a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void f0(RankListFragment rankListFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            RankAllViewModel rankAllViewModel = rankListFragment.f54329a;
            if (rankAllViewModel != null) {
                rankAllViewModel.l();
                return;
            }
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
        v vVar = (v) rankListFragment.getMViewBinding();
        if (vVar != null && (recyclerView = vVar.f61554b) != null) {
            recyclerView.postDelayed(new m(rankListFragment), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(RankListFragment rankListFragment) {
        r6.f h02;
        BaseQuickAdapter baseQuickAdapter = rankListFragment.f54330b;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit h0(RankListFragment rankListFragment, RankAllData rankAllData) {
        ConstraintLayout b11;
        Collection collection;
        r6.f h02;
        if (rankAllData == null) {
            BaseQuickAdapter baseQuickAdapter = rankListFragment.f54330b;
            if (!(baseQuickAdapter == null || (h02 = baseQuickAdapter.h0()) == null)) {
                h02.v();
            }
        } else {
            BaseQuickAdapter baseQuickAdapter2 = rankListFragment.f54330b;
            if (baseQuickAdapter2 != null) {
                List<Subject> subjects = rankAllData.getSubjects();
                if (subjects != null) {
                    collection = subjects;
                } else {
                    collection = new ArrayList();
                }
                baseQuickAdapter2.q(collection);
            }
            v vVar = (v) rankListFragment.getMViewBinding();
            if (!(vVar == null || (b11 = vVar.getRoot()) == null)) {
                b11.postDelayed(new l(rankListFragment, rankAllData), 300);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void i0(RankListFragment rankListFragment, RankAllData rankAllData) {
        boolean z10;
        BaseQuickAdapter baseQuickAdapter;
        r6.f h02;
        r6.f h03;
        BaseQuickAdapter baseQuickAdapter2;
        r6.f h04;
        BaseQuickAdapter baseQuickAdapter3 = rankListFragment.f54330b;
        if (!(baseQuickAdapter3 == null || (h03 = baseQuickAdapter3.h0()) == null || !h03.r() || (baseQuickAdapter2 = rankListFragment.f54330b) == null || (h04 = baseQuickAdapter2.h0()) == null)) {
            h04.s();
        }
        Pager pager = rankAllData.getPager();
        if (pager != null) {
            z10 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (!z10 && (baseQuickAdapter = rankListFragment.f54330b) != null && (h02 = baseQuickAdapter.h0()) != null) {
            r6.f.u(h02, false, 1, (Object) null);
        }
    }

    /* renamed from: e0 */
    public v getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f54329a = (RankAllViewModel) new v0((y0) activity).a(RankAllViewModel.class);
        }
        v c11 = v.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void hideLoading() {
        ConstraintLayout constraintLayout;
        v vVar = (v) getMViewBinding();
        if (vVar != null && (constraintLayout = vVar.f61555c) != null) {
            jg.c.h(constraintLayout);
        }
    }

    public void initView(View view, Bundle bundle) {
        Integer num;
        BaseQuickAdapter baseQuickAdapter;
        RecyclerView recyclerView;
        Bundle arguments;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || (arguments = parentFragment.getArguments()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(arguments.getInt("tabId"));
        }
        if (HomeTabId.Companion.h(num, true)) {
            baseQuickAdapter = new a();
        } else {
            baseQuickAdapter = new b();
        }
        this.f54330b = baseQuickAdapter;
        v vVar = (v) getMViewBinding();
        if (vVar != null && (recyclerView = vVar.f61554b) != null) {
            recyclerView.setAdapter(this.f54330b);
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setItemAnimator((RecyclerView.j) null);
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.addItemDecoration(new ig.f(0.0f, 16.0f, 0.0f, 5, (DefaultConstructorMarker) null));
            }
        }
    }

    public final void j0(View view) {
        Intrinsics.h(view, "errorView");
        BaseQuickAdapter baseQuickAdapter = this.f54330b;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.n1((Collection<Object>) null);
        }
        BaseQuickAdapter baseQuickAdapter2 = this.f54330b;
        if (baseQuickAdapter2 != null) {
            baseQuickAdapter2.Y0(view);
        }
    }

    public final void k0(RankAllData rankAllData) {
        boolean z10;
        RecyclerView recyclerView;
        r6.f h02;
        r6.f h03;
        r6.f h04;
        Pager pager;
        String str;
        String str2;
        List<Subject> list;
        BaseQuickAdapter baseQuickAdapter = this.f54330b;
        if (baseQuickAdapter != null) {
            if (rankAllData != null) {
                list = rankAllData.getSubjects();
            } else {
                list = null;
            }
            baseQuickAdapter.n1(list);
        }
        TextView textView = this.f54331c;
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            if (rankAllData != null) {
                str2 = rankAllData.getTitle();
            } else {
                str2 = null;
            }
            textView2.setText(str2);
            textView2.setPadding(a0.a(12.0f), a0.a(16.0f), a0.a(12.0f), 0);
            textView2.setTextSize(2, 16.0f);
            textView2.setTextColor(androidx.core.content.b.getColor(textView2.getContext(), R$color.pair_text_191F2B));
            textView2.setMaxLines(2);
            textView2.setGravity(il.a.d());
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setTypeface(Typeface.create("ans-serif", 1));
            BaseQuickAdapter baseQuickAdapter2 = this.f54330b;
            if (baseQuickAdapter2 != null) {
                BaseQuickAdapter.y(baseQuickAdapter2, textView2, 0, 0, 6, (Object) null);
            }
            this.f54331c = textView2;
        } else if (textView != null) {
            if (rankAllData != null) {
                str = rankAllData.getTitle();
            } else {
                str = null;
            }
            textView.setText(str);
        }
        if (rankAllData == null || (pager = rankAllData.getPager()) == null) {
            z10 = false;
        } else {
            z10 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        }
        if (z10) {
            BaseQuickAdapter baseQuickAdapter3 = this.f54330b;
            if (!(baseQuickAdapter3 == null || (h04 = baseQuickAdapter3.h0()) == null)) {
                h04.z(true);
            }
            BaseQuickAdapter baseQuickAdapter4 = this.f54330b;
            if (!(baseQuickAdapter4 == null || (h03 = baseQuickAdapter4.h0()) == null)) {
                h03.y(true);
            }
        } else {
            BaseQuickAdapter baseQuickAdapter5 = this.f54330b;
            if (!(baseQuickAdapter5 == null || (h02 = baseQuickAdapter5.h0()) == null)) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
        v vVar = (v) getMViewBinding();
        if (vVar != null && (recyclerView = vVar.f61554b) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void lazyLoadData() {
        b0 i11;
        r6.f h02;
        BaseQuickAdapter baseQuickAdapter = this.f54330b;
        if (!(baseQuickAdapter == null || (h02 = baseQuickAdapter.h0()) == null)) {
            h02.D(new j(this));
        }
        RankAllViewModel rankAllViewModel = this.f54329a;
        if (rankAllViewModel != null && (i11 = rankAllViewModel.i()) != null) {
            i11.j(this, new c(new k(this)));
        }
    }

    public void startLoading() {
        ConstraintLayout constraintLayout;
        v vVar = (v) getMViewBinding();
        if (vVar != null && (constraintLayout = vVar.f61555c) != null) {
            jg.c.k(constraintLayout);
        }
    }
}
