package com.transsion.home.adapter.suboperate.adapter;

import ak.t;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.helper.b;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.widget.DownloadView;
import ds.c;
import ej.f;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import rl.h;

/* compiled from: source */
public final class SubHorizontalViewPagerAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f53578a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53579b;

    /* renamed from: c  reason: collision with root package name */
    private final OperateItem f53580c;

    /* renamed from: d  reason: collision with root package name */
    private final int f53581d;

    /* renamed from: e  reason: collision with root package name */
    private final int f53582e;

    /* compiled from: source */
    public static final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final ImageView f53583a;

        /* renamed from: b  reason: collision with root package name */
        private final DownloadView f53584b;

        /* renamed from: c  reason: collision with root package name */
        private final TextView f53585c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.h(view, "itemView");
            View findViewById = view.findViewById(R$id.home_sub_pager_item_image);
            Intrinsics.g(findViewById, "findViewById(...)");
            this.f53583a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.sub_operation_banner_download);
            Intrinsics.g(findViewById2, "findViewById(...)");
            this.f53584b = (DownloadView) findViewById2;
            View findViewById3 = view.findViewById(R$id.sub_operation_banner_title);
            Intrinsics.g(findViewById3, "findViewById(...)");
            this.f53585c = (TextView) findViewById3;
        }

        public final DownloadView f() {
            return this.f53584b;
        }

        public final TextView g() {
            return this.f53585c;
        }

        public final ImageView getImageView() {
            return this.f53583a;
        }
    }

    public SubHorizontalViewPagerAdapter(List list, int i11, OperateItem operateItem, int i12, int i13) {
        Intrinsics.h(list, "banners");
        Intrinsics.h(operateItem, "operateItem");
        this.f53578a = list;
        this.f53579b = i11;
        this.f53580c = operateItem;
        this.f53581d = i12;
        this.f53582e = i13;
    }

    private final Subject i(BannerData bannerData) {
        if (bannerData == null) {
            return null;
        }
        return new Subject(bannerData.getSubjectId(), Integer.valueOf(bannerData.getSubjectType()), (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, bannerData.getSeenStatus(), (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -32772, 134217727, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void l(BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, int i11, View view) {
        String deepLink;
        String str;
        if (bannerData != null && (deepLink = bannerData.getDeepLink()) != null) {
            b bVar = b.f52516a;
            String ops = bannerData.getOps();
            Uri g11 = bVar.g(Uri.parse(deepLink + "&module_name=opt_banner_free&autoPlay=true&ops=" + ops));
            if (g11 != null) {
                c.j(g11);
            }
            if (DownloadManagerApi.x0(DownloadManagerApi.f2153j.a(), bannerData.getSubjectId(), (String) null, false, false, 12, (Object) null)) {
                str = "play_subject";
            } else {
                str = "download_subject";
            }
            subHorizontalViewPagerAdapter.p(bannerData, i11, str);
        }
    }

    /* access modifiers changed from: private */
    public static final void m(a aVar, BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, Context context, int i11, View view) {
        String str;
        BannerData bannerData2 = bannerData;
        SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter2 = subHorizontalViewPagerAdapter;
        if (aVar.f().getShowType() != 2 && aVar.f().getShowType() != 3) {
            String a11 = SubTabFragment.f54435u.a(subHorizontalViewPagerAdapter2.f53579b);
            if (bannerData2 != null) {
                str = bannerData.getSubjectId();
            } else {
                str = null;
            }
            Subject subject = new Subject(str, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -2, 134217727, (DefaultConstructorMarker) null);
            Intrinsics.e(context);
            subHorizontalViewPagerAdapter2.o(bannerData2, i11, h.g(subject, a11, context, "opt_rank_list"));
        } else if (bannerData2 != null) {
            CourseManager.f53240a.w(bannerData.getSubjectId(), bannerData.getSeenStatus());
            wk.a.b(subHorizontalViewPagerAdapter2.i(bannerData2), SubTabFragment.f54435u.a(subHorizontalViewPagerAdapter2.f53579b), "opt_rank_list");
        }
    }

    private final void o(BannerData bannerData, int i11, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_banner");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("module_name", str);
        hashMap.put("tabId", String.valueOf(this.f53579b));
        if (bannerData != null) {
            il.b.c(bannerData, hashMap);
        }
        il.b.a(this.f53580c, hashMap);
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53579b), hashMap);
    }

    private final void p(BannerData bannerData, int i11, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_banner_poster");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("module_name", str);
        hashMap.put("tabId", String.valueOf(this.f53579b));
        if (bannerData != null) {
            il.b.c(bannerData, hashMap);
        }
        il.b.a(this.f53580c, hashMap);
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53579b), hashMap);
    }

    private final void q(BannerData bannerData, DownloadView downloadView) {
        boolean z10;
        Integer seenStatus;
        String str;
        boolean z11;
        boolean z12 = false;
        if (bannerData != null) {
            z10 = Intrinsics.c(bannerData.getHasResource(), Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (!z10 || !HomeTabId.Companion.h(Integer.valueOf(this.f53579b), true)) {
            if (bannerData != null) {
                z11 = Intrinsics.c(bannerData.getHasResource(), Boolean.TRUE);
            } else {
                z11 = false;
            }
            if (z11) {
                jg.c.k(downloadView);
            } else {
                jg.c.g(downloadView);
            }
        } else {
            jg.c.k(downloadView);
        }
        if (!HomeTabId.Companion.h(Integer.valueOf(this.f53579b), true)) {
            if (t.f50110a.b()) {
                if (bannerData != null && bannerData.getSubjectType() == SubjectType.SHORT_TV.getValue()) {
                    z12 = true;
                }
                if (!z12) {
                    downloadView.setShowPlayType();
                    return;
                }
            }
            if (bannerData != null) {
                str = bannerData.getSubjectId();
            } else {
                str = null;
            }
            DownloadView.setShowType$default(downloadView, str, (String) null, (Boolean) null, false, R$string.download_now, 14, (Object) null);
            return;
        }
        if (!(bannerData == null || (seenStatus = bannerData.getSeenStatus()) == null || seenStatus.intValue() != 1)) {
            z12 = true;
        }
        if (z12) {
            downloadView.setCourseAdded();
        } else {
            downloadView.setAddCourse();
        }
    }

    private final void r(a aVar, int i11) {
        if (HomeTabId.Companion.h(Integer.valueOf(this.f53579b), true)) {
            if (i11 == 1) {
                aVar.f().setCourseAdded();
            } else {
                aVar.f().setAddCourse();
            }
        }
    }

    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    /* renamed from: j */
    public void onBindViewHolder(a aVar, int i11) {
        String content;
        String str;
        String str2;
        Image image;
        Image image2;
        Intrinsics.h(aVar, "holder");
        Context context = aVar.getImageView().getContext();
        BannerData bannerData = (BannerData) this.f53578a.get(i11 % this.f53578a.size());
        aVar.getImageView().getLayoutParams().height = this.f53582e;
        String str3 = "";
        if (bannerData == null || !bannerData.getBuiltIn()) {
            f.a aVar2 = f.f61182a;
            Intrinsics.e(context);
            f.b m11 = aVar2.m(context);
            if (bannerData == null || (image2 = bannerData.getImage()) == null || (str = image2.getUrl()) == null) {
                str = str3;
            }
            f.b m12 = m11.g(str).m(this.f53581d);
            if (bannerData == null || (image = bannerData.getImage()) == null || (str2 = image.getThumbnail()) == null) {
                str2 = str3;
            }
            m12.l(str2).d(aVar.getImageView());
        } else {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubHorizontalViewPagerAdapter$onBindViewHolder$1(bannerData, aVar, (Continuation<? super SubHorizontalViewPagerAdapter$onBindViewHolder$1>) null), 3, (Object) null);
        }
        TextView g11 = aVar.g();
        if (!(bannerData == null || (content = bannerData.getContent()) == null)) {
            str3 = content;
        }
        g11.setText(str3);
        q(bannerData, aVar.f());
        aVar.getImageView().setOnClickListener(new l(bannerData, this, i11));
        aVar.f().setOnClickListener(new m(aVar, bannerData, this, context, i11));
    }

    /* renamed from: k */
    public void onBindViewHolder(a aVar, int i11, List list) {
        Intrinsics.h(aVar, "holder");
        Intrinsics.h(list, "payloads");
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if (obj instanceof Integer) {
                r(aVar, ((Number) obj).intValue());
                return;
            }
            return;
        }
        onBindViewHolder(aVar, i11);
    }

    /* renamed from: n */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_sub_horizontal_view_pager, viewGroup, false);
        Intrinsics.e(inflate);
        return new a(inflate);
    }
}
