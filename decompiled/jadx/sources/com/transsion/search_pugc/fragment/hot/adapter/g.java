package com.transsion.search_pugc.fragment.hot.adapter;

import ak.h;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.constant.a;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/transsion/search_pugc/fragment/hot/adapter/g;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "parentName", "", "parentIndex", "", "showRank", "<init>", "(Ljava/lang/String;IZ)V", "video", "position", "", "F1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "E1", "()I", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "F", "Ljava/lang/String;", "G", "I", "H", "Z", "mIsLowDevice", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class g extends BaseQuickAdapter implements i {
    private final String F;
    private final int G;
    private final boolean H;
    private final boolean I = h.f50099a.a();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(String str, int i11, boolean z10) {
        super(R$layout.item_search_rank_item, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "parentName");
        this.F = str;
        this.G = i11;
        this.H = z10;
    }

    /* access modifiers changed from: private */
    public static final void D1(g gVar, UGCVideo uGCVideo, int i11, View view) {
        gVar.F1(uGCVideo, i11);
    }

    private final int E1() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return GravityCompat.END;
        }
        return GravityCompat.START;
    }

    private final void F1(UGCVideo uGCVideo, int i11) {
        com.transsion.search_pugc.g.f61110h.a(getContext()).t(uGCVideo, i11, this.F, this.G);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
            if (KeyboardUtils.g((Activity) context)) {
                Context context2 = getContext();
                Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
                KeyboardUtils.d((Activity) context2);
            }
        }
        a.h(uGCVideo, false, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
        String str;
        UGCVideoHashTag uGCVideoHashTag;
        String str2;
        String str3;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        int g02 = g0(uGCVideo);
        boolean z10 = true;
        if (!this.H) {
            int i11 = R$drawable.bg_hot_subject_no4;
            if (g02 == 0) {
                i11 = R$drawable.bg_hot_subject_no1;
            } else if (g02 == 1) {
                i11 = R$drawable.bg_hot_subject_no2;
            } else if (g02 == 2) {
                i11 = R$drawable.bg_hot_subject_no3;
            }
            baseViewHolder.setText(R$id.search_hot_rank_item_index_text, (CharSequence) String.valueOf(g02 + 1));
            baseViewHolder.setBackgroundResource(R$id.search_hot_rank_item_index_text, i11);
        } else {
            baseViewHolder.setVisible(R$id.search_hot_rank_item_index_text, false);
        }
        String str4 = "";
        if (this.I) {
            baseViewHolder.setGone(R$id.search_hot_rank_item_image_linear, true);
        } else {
            f.b m11 = f.f61182a.m(getContext());
            Cover cover = uGCVideo.getCover();
            if (cover == null || (str2 = cover.getUrl()) == null) {
                str2 = str4;
            }
            f.b g11 = m11.g(str2);
            Cover cover2 = uGCVideo.getCover();
            if (cover2 == null || (str3 = cover2.getThumbnail()) == null) {
                str3 = str4;
            }
            g11.l(str3).m(a0.a(50.0f)).d((ImageView) baseViewHolder.getView(R$id.search_hot_rank_item_image));
        }
        int i12 = R$id.search_hot_rank_item_title_text;
        String title = uGCVideo.getTitle();
        if (title == null) {
            title = str4;
        }
        baseViewHolder.setText(i12, (CharSequence) title);
        ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_title_text)).setGravity(E1());
        ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_subtitle_text)).setGravity(E1());
        baseViewHolder.itemView.setOnClickListener(new f(this, uGCVideo, g02));
        int i13 = R$id.search_hot_rank_item_corner;
        String corner = uGCVideo.getCorner();
        if (!(corner == null || corner.length() == 0)) {
            z10 = false;
        }
        baseViewHolder.setGone(i13, z10);
        int i14 = R$id.search_hot_rank_item_corner;
        String corner2 = uGCVideo.getCorner();
        if (corner2 != null) {
            str4 = corner2;
        }
        baseViewHolder.setText(i14, (CharSequence) str4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String watchNum = uGCVideo.getWatchNum();
        if (watchNum != null) {
            str = a.l(watchNum);
        } else {
            str = null;
        }
        spannableStringBuilder.append(str + " " + getContext().getString(R$string.views));
        List<UGCVideoHashTag> hashTags = uGCVideo.getHashTags();
        if (!(hashTags == null || (uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.l0(hashTags, 0)) == null)) {
            spannableStringBuilder.append("￼");
            spannableStringBuilder.append(uGCVideoHashTag.getTitle());
        }
        ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_subtitle_text)).setText(spannableStringBuilder);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }
}
