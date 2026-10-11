package com.transsion.home.view;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oh.h;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/transsion/home/view/RankingAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "datas", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "Lkotlin/Pair;", "", "F", "Lkotlin/Pair;", "pairWH", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RankingAdapter extends BaseQuickAdapter {
    public static final int G = 8;
    private final Pair<Integer, Integer> F = h.f34729a.b();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RankingAdapter(List<Subject> list) {
        super(R$layout.item_ranking, list);
        Intrinsics.h(list, "datas");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        String str;
        String str2;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder.getViewOrNull(R$id.item_root);
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = this.F.getFirst().intValue();
            layoutParams.height = -2;
            constraintLayout.setLayoutParams(layoutParams);
        }
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
        List list = null;
        if (shapeableImageView != null) {
            ViewGroup.LayoutParams layoutParams2 = shapeableImageView.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = this.F.getSecond().intValue();
            if (subject.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new RankingAdapter$convert$2$1(subject, shapeableImageView, (Continuation<? super RankingAdapter$convert$2$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = subject.getCover();
                String str3 = "";
                if (cover == null || (str2 = cover.getUrl()) == null) {
                    str2 = str3;
                }
                f.b c11 = m11.g(str2).m(this.F.getFirst().intValue()).c(this.F.getSecond().intValue());
                Cover cover2 = subject.getCover();
                if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                    str3 = thumbnail;
                }
                c11.l(str3).d(shapeableImageView);
            }
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_score);
        if (appCompatTextView != null) {
            c.k(appCompatTextView);
            appCompatTextView.setText(subject.getImdbRate());
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_title);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(subject.getTitle());
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_tag);
        if (appCompatTextView3 != null) {
            String tag = subject.getTag();
            if (tag == null || tag.length() == 0) {
                appCompatTextView3.setTextColor(b.getColor(appCompatTextView3.getContext(), R$color.text_03));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(subject.getCountryName());
                String genre = subject.getGenre();
                if (genre != null) {
                    list = StringsKt.S0(genre, new String[]{","}, false, 0, 6, (Object) null);
                }
                if (list != null && (!list.isEmpty())) {
                    sb2.append(" ");
                    sb2.append((String) list.get(0));
                }
                str = sb2.toString();
            } else {
                appCompatTextView3.setTextColor(b.getColor(appCompatTextView3.getContext(), R$color.rank_tag_color));
                str = subject.getTag();
            }
            appCompatTextView3.setText(str);
        }
    }
}
