package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListItem;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import hl.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ov.c;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006'"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/adapter/d;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/RankingListItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "<init>", "(ILcom/transsion/home/bean/OperateItem;I)V", "Landroid/content/Context;", "context", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ugcVideo", "Landroid/view/ViewGroup;", "parent", "position", "Landroid/view/View;", "F1", "(Landroid/content/Context;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Landroid/view/ViewGroup;I)Landroid/view/View;", "pos", "E1", "(I)I", "rankListItem", "", "G1", "(Lcom/transsion/home/bean/RankingListItem;I)V", "H1", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/RankingListItem;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "perWidth", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class d extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i11, OperateItem operateItem, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_ugc_provider_ranklist : i11, operateItem, i12);
    }

    /* access modifiers changed from: private */
    public static final void D1(UGCContent uGCContent, d dVar, RankingListItem rankingListItem, int i11, View view) {
        c.h(uGCContent.getVideo(), Integer.valueOf(dVar.G), dVar.F.getOpId());
        dVar.H1(rankingListItem, i11);
    }

    private final int E1(int i11) {
        if (i11 == 0) {
            return R$drawable.ic_ugc_rank_01;
        }
        if (i11 == 1) {
            return R$drawable.ic_ugc_rank_02;
        }
        if (i11 != 2) {
            return R$drawable.ic_ugc_rank_default;
        }
        return R$drawable.ic_ugc_rank_03;
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x015c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.view.View F1(android.content.Context r7, com.transsion.ugcvideodetail.api.bean.UGCVideo r8, android.view.ViewGroup r9, int r10) {
        /*
            r6 = this;
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r7)
            int r1 = com.transsion.home.R$layout.item_ugc_provider_ranklist_items
            r2 = 0
            android.view.View r9 = r0.inflate(r1, r9, r2)
            int r0 = com.transsion.home.R$id.home_ugc_rankinglist_cover
            android.view.View r0 = r9.findViewById(r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
            ej.f$a r1 = ej.f.f61182a
            ej.f$b r1 = r1.m(r7)
            java.lang.String r3 = ""
            if (r8 == 0) goto L_0x002e
            com.transsion.moviedetailapi.bean.Cover r4 = r8.getCover()
            if (r4 == 0) goto L_0x002e
            java.lang.String r4 = r4.getUrl()
            if (r4 != 0) goto L_0x002f
        L_0x002e:
            r4 = r3
        L_0x002f:
            ej.f$b r1 = r1.g(r4)
            if (r8 == 0) goto L_0x0041
            com.transsion.moviedetailapi.bean.Cover r4 = r8.getCover()
            if (r4 == 0) goto L_0x0041
            java.lang.String r4 = r4.getThumbnail()
            if (r4 != 0) goto L_0x0042
        L_0x0041:
            r4 = r3
        L_0x0042:
            ej.f$b r1 = r1.l(r4)
            r1.d(r0)
            int r0 = com.transsion.home.R$id.home_ugc_rankinglist_title
            android.view.View r0 = r9.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r8 == 0) goto L_0x0059
            java.lang.String r4 = r8.getTitle()
            goto L_0x005a
        L_0x0059:
            r4 = r1
        L_0x005a:
            r0.setText(r4)
            int r0 = com.transsion.home.R$id.home_ugc_rankinglist_corner_text
            android.view.View r0 = r9.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r8 == 0) goto L_0x006e
            java.lang.String r4 = r8.getCorner()
            if (r4 == 0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            r4 = r3
        L_0x006f:
            r0.setText(r4)
            int r0 = com.transsion.home.R$id.home_ugc_ranklist_time_text
            android.view.View r0 = r9.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r8 == 0) goto L_0x0083
            java.lang.String r4 = r8.getTimeOrCount(r7)
            if (r4 == 0) goto L_0x0083
            goto L_0x0084
        L_0x0083:
            r4 = r3
        L_0x0084:
            r0.setText(r4)
            com.transsion.home.enum.HomeTabId$a r0 = com.transsion.home.p000enum.HomeTabId.Companion
            int r4 = r6.G
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r0 = r0.h(r4, r2)
            if (r0 == 0) goto L_0x00d0
            if (r8 == 0) goto L_0x00a2
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r0 = r8.getCreator()
            if (r0 == 0) goto L_0x00a2
            java.lang.String r0 = r0.getNickname()
            goto L_0x00a3
        L_0x00a2:
            r0 = r1
        L_0x00a3:
            if (r0 == 0) goto L_0x00d0
            int r0 = r0.length()
            if (r0 != 0) goto L_0x00ac
            goto L_0x00d0
        L_0x00ac:
            if (r8 == 0) goto L_0x00b2
            java.lang.String r1 = r8.getWatchNum()
        L_0x00b2:
            java.lang.String r0 = com.transsion.baseui.util.j.c(r1, r7)
            if (r8 == 0) goto L_0x00c4
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r8 = r8.getCreator()
            if (r8 == 0) goto L_0x00c4
            java.lang.String r8 = r8.getNickname()
            if (r8 != 0) goto L_0x00c5
        L_0x00c4:
            r8 = r3
        L_0x00c5:
            java.lang.String r1 = "special_#user_icon"
            java.lang.String[] r8 = new java.lang.String[]{r0, r1, r8}
            java.util.List r8 = kotlin.collections.CollectionsKt.q(r8)
            goto L_0x010f
        L_0x00d0:
            if (r8 == 0) goto L_0x00d6
            java.lang.String r1 = r8.getWatchNum()
        L_0x00d6:
            java.lang.String r0 = com.transsion.baseui.util.j.c(r1, r7)
            int r1 = r6.G
            com.transsion.home.enum.HomeTabId r2 = com.transsion.home.p000enum.HomeTabId.UGC_Trending
            int r2 = r2.getValue()
            r4 = 0
            if (r1 != r2) goto L_0x00f7
            if (r8 == 0) goto L_0x00f2
            java.lang.Long r8 = r8.getPublishTime()
            if (r8 == 0) goto L_0x00f2
            long r4 = r8.longValue()
        L_0x00f2:
            java.lang.String r8 = com.transsion.baseui.util.TimeUtilKt.j(r4)
            goto L_0x0107
        L_0x00f7:
            if (r8 == 0) goto L_0x0103
            java.lang.Long r8 = r8.getPublishTime()
            if (r8 == 0) goto L_0x0103
            long r4 = r8.longValue()
        L_0x0103:
            java.lang.String r8 = com.transsion.baseui.util.TimeUtilKt.i(r4)
        L_0x0107:
            java.lang.String[] r8 = new java.lang.String[]{r0, r8}
            java.util.List r8 = kotlin.collections.CollectionsKt.q(r8)
        L_0x010f:
            int r0 = com.transsion.home.R$id.home_ugc_rankinglist_tag
            android.view.View r0 = r9.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.text.SpannableStringBuilder r7 = com.transsion.baseui.util.q.e(r8, r7)
            r0.setText(r7)
            int r7 = com.transsion.home.R$id.home_ugc_rankinglist_rank
            android.view.View r7 = r9.findViewById(r7)
            androidx.appcompat.widget.AppCompatImageView r7 = (androidx.appcompat.widget.AppCompatImageView) r7
            if (r7 == 0) goto L_0x012f
            int r8 = r6.E1(r10)
            r7.setImageResource(r8)
        L_0x012f:
            int r7 = com.transsion.home.R$id.home_ugc_rankinglist_text
            android.view.View r7 = r9.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r8 = 2
            if (r10 <= r8) goto L_0x015c
            r8 = 9
            if (r10 >= r8) goto L_0x0152
            int r10 = r10 + 1
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "0"
            r8.append(r0)
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            goto L_0x0158
        L_0x0152:
            int r10 = r10 + 1
            java.lang.String r8 = java.lang.String.valueOf(r10)
        L_0x0158:
            r7.setText(r8)
            goto L_0x015f
        L_0x015c:
            r7.setText(r3)
        L_0x015f:
            kotlin.jvm.internal.Intrinsics.e(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.operateUGC.adapter.d.F1(android.content.Context, com.transsion.ugcvideodetail.api.bean.UGCVideo, android.view.ViewGroup, int):android.view.View");
    }

    private final void G1(RankingListItem rankingListItem, int i11) {
        UGCVideo uGCVideo;
        UGCContent uGCContent;
        List<UGCContent> contentList = rankingListItem.getContentList();
        if (contentList == null || (uGCContent = contentList.get(i11)) == null) {
            uGCVideo = null;
        } else {
            uGCVideo = uGCContent.getVideo();
        }
        UGCVideo uGCVideo2 = uGCVideo;
        d.a aVar = hl.d.f61692c;
        int i12 = this.G;
        OperateItem operateItem = this.F;
        String title = rankingListItem.getTitle();
        if (title == null) {
            title = "";
        }
        aVar.d(i12, i11, operateItem, uGCVideo2, MapsKt.f(TuplesKt.a("page_tab_name", title)));
    }

    private final void H1(RankingListItem rankingListItem, int i11) {
        UGCVideo uGCVideo;
        UGCContent uGCContent;
        List<UGCContent> contentList = rankingListItem.getContentList();
        if (contentList == null || (uGCContent = contentList.get(i11)) == null) {
            uGCVideo = null;
        } else {
            uGCVideo = uGCContent.getVideo();
        }
        UGCVideo uGCVideo2 = uGCVideo;
        d.a aVar = hl.d.f61692c;
        int i12 = this.G;
        OperateItem operateItem = this.F;
        String title = rankingListItem.getTitle();
        if (title == null) {
            title = "";
        }
        aVar.f(i12, i11, operateItem, uGCVideo2, MapsKt.f(TuplesKt.a("page_tab_name", title)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, RankingListItem rankingListItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(rankingListItem, WebConstants.FIELD_ITEM);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.home_ugc_rankinglist_liner);
        linearLayout.removeAllViews();
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = this.H;
        linearLayout.setLayoutParams(layoutParams);
        List<UGCContent> contentList = rankingListItem.getContentList();
        if (contentList != null) {
            int i11 = 0;
            for (Object next : contentList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                UGCContent uGCContent = (UGCContent) next;
                View F1 = F1(getContext(), uGCContent.getVideo(), linearLayout, i11);
                linearLayout.addView(F1);
                F1.setOnClickListener(new c(uGCContent, this, rankingListItem, i11));
                G1(rankingListItem, i11);
                i11 = i12;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(int i11, OperateItem operateItem, int i12) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(operateItem, "operateItem");
        this.F = operateItem;
        this.G = i12;
        this.H = Math.min(y.e(), y.c()) - a0.a(54.0f);
    }
}
