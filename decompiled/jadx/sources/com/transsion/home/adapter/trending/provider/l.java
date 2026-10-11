package com.transsion.home.adapter.trending.provider;

import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class l extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53904e;

    public l(int i11) {
        this.f53904e = (y.e() - a0.a(((float) ((i11 - 1) * 8)) + 24.0f)) / i11;
    }

    public int l() {
        return PostItemType.GRID_SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.item_grid_feeds_subject;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String str;
        String str2;
        String str3;
        Cover cover;
        String thumbnail;
        Cover cover2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_cover);
        f.b m11 = f.f61182a.m(k());
        Subject feedsSubject = operateItem.getFeedsSubject();
        String str4 = "";
        if (feedsSubject == null || (cover2 = feedsSubject.getCover()) == null || (str = cover2.getUrl()) == null) {
            str = str4;
        }
        f.b g11 = m11.g(str);
        Subject feedsSubject2 = operateItem.getFeedsSubject();
        if (!(feedsSubject2 == null || (cover = feedsSubject2.getCover()) == null || (thumbnail = cover.getThumbnail()) == null)) {
            str4 = thumbnail;
        }
        g11.l(str4).m(this.f53904e).d(shapeableImageView);
        int i11 = R$id.tv_title;
        Subject feedsSubject3 = operateItem.getFeedsSubject();
        Integer num = null;
        if (feedsSubject3 != null) {
            str2 = feedsSubject3.getTitle();
        } else {
            str2 = null;
        }
        baseViewHolder.setText(i11, (CharSequence) str2);
        CornerTextView cornerTextView = (CornerTextView) baseViewHolder.getView(R$id.tv_tips);
        Subject feedsSubject4 = operateItem.getFeedsSubject();
        if (feedsSubject4 != null) {
            str3 = feedsSubject4.getCorner();
        } else {
            str3 = null;
        }
        Subject feedsSubject5 = operateItem.getFeedsSubject();
        if (feedsSubject5 != null) {
            num = feedsSubject5.getSubjectType();
        }
        cornerTextView.setTextWithType(str3, num);
    }
}
