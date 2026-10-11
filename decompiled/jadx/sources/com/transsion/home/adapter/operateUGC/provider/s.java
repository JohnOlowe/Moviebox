package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import ej.f;
import hl.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class s extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53510e;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Integer f53511a;

        /* renamed from: b  reason: collision with root package name */
        private List f53512b;

        public a(Integer num, List list) {
            Intrinsics.h(list, "contentList");
            this.f53511a = num;
            this.f53512b = list;
        }

        public final List a() {
            return this.f53512b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f53511a, aVar.f53511a) && Intrinsics.c(this.f53512b, aVar.f53512b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            Integer num = this.f53511a;
            if (num == null) {
                i11 = 0;
            } else {
                i11 = num.hashCode();
            }
            return (i11 * 31) + this.f53512b.hashCode();
        }

        public String toString() {
            Integer num = this.f53511a;
            List list = this.f53512b;
            return "MusicRankData(index=" + num + ", contentList=" + list + ")";
        }
    }

    public s(int i11) {
        this.f53510e = i11;
    }

    /* access modifiers changed from: private */
    public static final void B(OperateItem operateItem, s sVar, View view) {
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null) {
            String title = operateItem.getTitle();
            k.g(deepLink, "&filmListTitle=" + title);
        }
        sVar.E(operateItem);
    }

    /* access modifiers changed from: private */
    public static final void C(OperateItem operateItem, s sVar, View view) {
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null) {
            String title = operateItem.getTitle();
            k.g(deepLink, "&filmListTitle=" + title);
        }
        sVar.E(operateItem);
    }

    private final void D(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        hashMap.put(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        hashMap.put("tabId", String.valueOf(this.f53510e));
        il.b.a(operateItem, hashMap);
        com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.f53510e), hashMap);
    }

    private final void E(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        hashMap.put(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        hashMap.put("tabId", String.valueOf(this.f53510e));
        il.b.a(operateItem, hashMap);
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53510e), hashMap);
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.provider_ugc_common_title);
        textView.setText(operateItem.getTitle());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.provider_ugc_common_more_text);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            c.h(textView2);
        } else {
            c.k(textView2);
            textView.setOnClickListener(new q(operateItem, this));
            textView2.setOnClickListener(new r(operateItem, this));
            D(operateItem);
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.provider_ugc_common_recycler);
        b bVar = new b(0, operateItem, this.f53510e, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(bVar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setOnFlingListener((RecyclerView.p) null);
        new n().attachToRecyclerView(recyclerView);
        ArrayList arrayList = new ArrayList();
        List<UGCContent> contentList = operateItem.getContentList();
        if (contentList != null) {
            int i11 = RangesKt.i(contentList.size(), 9);
            a aVar = null;
            for (int i12 = 0; i12 < i11; i12++) {
                if (aVar == null) {
                    aVar = new a(Integer.valueOf(i12 / 3), new ArrayList());
                }
                aVar.a().add(contentList.get(i12));
                if (aVar.a().size() == 3) {
                    arrayList.add(aVar);
                    aVar = null;
                }
            }
            bVar.n1(arrayList);
        }
    }

    public int l() {
        return PostItemType.UGC_MUSIC_RANK.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_common;
    }

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006$"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/provider/s$b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/adapter/operateUGC/provider/s$a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "<init>", "(ILcom/transsion/home/bean/OperateItem;I)V", "Landroid/content/Context;", "context", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "ugcContent", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "E1", "(Landroid/content/Context;Lcom/transsion/ugcvideodetail/api/bean/UGCContent;Landroid/view/ViewGroup;)Landroid/view/View;", "rankListItem", "position", "", "F1", "(Lcom/transsion/home/adapter/operateUGC/provider/s$a;I)V", "G1", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/adapter/operateUGC/provider/s$a;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "perWidth", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class b extends BaseQuickAdapter {
        public static final int I = 8;
        private final OperateItem F;
        private final int G;
        private final int H;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(int i11, OperateItem operateItem, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? R$layout.item_provider_ranklist : i11, operateItem, i12);
        }

        /* access modifiers changed from: private */
        public static final void D1(UGCContent uGCContent, b bVar, a aVar, int i11, View view) {
            ov.c.e(uGCContent, Integer.valueOf(bVar.G), bVar.F.getOpId());
            bVar.G1(aVar, i11);
        }

        private final View E1(Context context, UGCContent uGCContent, ViewGroup viewGroup) {
            String str;
            List list;
            String str2;
            View inflate = LayoutInflater.from(context).inflate(R$layout.item_ugc_music_rank, viewGroup, false);
            UGCVideo video = uGCContent.getVideo();
            if (video == null) {
                Intrinsics.e(inflate);
                return inflate;
            }
            View findViewById = inflate.findViewById(R$id.home_ugc_music_rank_image);
            Intrinsics.g(findViewById, "findViewById(...)");
            ShapeableImageView shapeableImageView = (ShapeableImageView) findViewById;
            f.b m11 = f.f61182a.m(context);
            Cover cover = video.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            m11.g(str).m(this.H).d(shapeableImageView);
            ((TextView) inflate.findViewById(R$id.home_ugc_music_rank_corner)).setText(video.getCorner());
            ImageView imageView = (ImageView) inflate.findViewById(R$id.home_ugc_music_rank_type_icon);
            Intrinsics.e(imageView);
            Integer num = null;
            UGCVideoTypeKt.i(imageView, video, (Integer) null, 4, (Object) null);
            TextView textView = (TextView) inflate.findViewById(R$id.home_ugc_music_rank_time_text);
            Long duration = video.getDuration();
            if (duration != null) {
                num = Integer.valueOf((int) duration.longValue());
            }
            textView.setText(TimeUtilKt.a(num));
            ((TextView) inflate.findViewById(R$id.home_ugc_music_rank_title)).setText(video.getTitle());
            if (video.isVerticalImmStyle()) {
                list = CollectionsKt.q("special_#shorts_icon", Utils.a().getString(R$string.ugc_video_shorts), j.c(video.getWatchNum(), context));
            } else {
                String c11 = j.c(video.getWatchNum(), context);
                long j11 = 0;
                if (this.G == HomeTabId.UGC_Trending.getValue()) {
                    Long publishTime = video.getPublishTime();
                    if (publishTime != null) {
                        j11 = publishTime.longValue();
                    }
                    str2 = TimeUtilKt.j(j11);
                } else {
                    Long publishTime2 = video.getPublishTime();
                    if (publishTime2 != null) {
                        j11 = publishTime2.longValue();
                    }
                    str2 = TimeUtilKt.i(j11);
                }
                list = CollectionsKt.q(c11, str2);
            }
            ((TextView) inflate.findViewById(R$id.home_ugc_music_rank_subtitle)).setText(q.e(list, context));
            Intrinsics.e(inflate);
            return inflate;
        }

        private final void F1(a aVar, int i11) {
            UGCVideo video;
            UGCContent uGCContent = (UGCContent) CollectionsKt.l0(aVar.a(), i11);
            if (uGCContent != null && (video = uGCContent.getVideo()) != null) {
                d.a.e(d.f61692c, this.G, i11, this.F, video, (Map) null, 16, (Object) null);
            }
        }

        private final void G1(a aVar, int i11) {
            int i12 = i11;
            d.a.g(d.f61692c, this.G, i12, this.F, ((UGCContent) aVar.a().get(i11)).getVideo(), (Map) null, 16, (Object) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: C1 */
        public void F(BaseViewHolder baseViewHolder, a aVar) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
            LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.sub_operation_rankinglist_root);
            linearLayout.removeAllViews();
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = this.H;
            marginLayoutParams.rightMargin = dk.a.b(8);
            linearLayout.setLayoutParams(marginLayoutParams);
            linearLayout.setBackground((Drawable) null);
            int i11 = 0;
            for (Object next : aVar.a()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                UGCContent uGCContent = (UGCContent) next;
                View E1 = E1(getContext(), uGCContent, linearLayout);
                linearLayout.addView(E1);
                E1.setOnClickListener(new t(uGCContent, this, aVar, i11));
                F1(aVar, i11);
                i11 = i12;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(int i11, OperateItem operateItem, int i12) {
            super(i11, (List) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.h(operateItem, "operateItem");
            this.F = operateItem;
            this.G = i12;
            this.H = y.e() - dk.a.b(68);
        }
    }
}
