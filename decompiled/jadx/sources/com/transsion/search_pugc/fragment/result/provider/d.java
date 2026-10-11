package com.transsion.search_pugc.fragment.result.provider;

import android.text.SpannableString;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d extends BaseItemProvider implements t {

    /* renamed from: e  reason: collision with root package name */
    private final /* synthetic */ t f64654e;

    public d(t tVar) {
        Intrinsics.h(tVar, "reportable");
        this.f64654e = tVar;
    }

    public void a(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64654e.a(uGCVideo, i11);
    }

    public void c(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64654e.c(uGCVideo, i11);
    }

    public void d(SearchResultItem searchResultItem, int i11) {
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        this.f64654e.d(searchResultItem, i11);
    }

    public void e(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64654e.e(uGCVideo, i11);
    }

    public int l() {
        return SearchType.HASH_TAG.ordinal();
    }

    public int m() {
        return R$layout.provider_result_hashtag;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, SearchResultItem searchResultItem) {
        SpannableString spannableString;
        String title;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.f33513tv);
        UGCVideoHashTag hashTag = searchResultItem.getHashTag();
        if (hashTag == null || (title = hashTag.getTitle()) == null) {
            spannableString = null;
        } else {
            spannableString = a.d(title, k(), g.f61110h.a(k()).e());
        }
        textView.setText(String.valueOf(spannableString));
    }
}
