/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.content.Context;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.fragment.result.provider.t;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseItemProvider
implements t {
    private final /* synthetic */ t e;

    public d(t t8) {
        Intrinsics.h(t8, "reportable");
        this.e = t8;
    }

    public void a(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.a(uGCVideo, n8);
    }

    public void c(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.c(uGCVideo, n8);
    }

    public void d(SearchResultItem searchResultItem, int n8) {
        Intrinsics.h(searchResultItem, "item");
        this.e.d(searchResultItem, n8);
    }

    public void e(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.e(uGCVideo, n8);
    }

    public int l() {
        return SearchType.HASH_TAG.ordinal();
    }

    public int m() {
        return R$layout.provider_result_hashtag;
    }

    public void y(BaseViewHolder object, SearchResultItem object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = R$id.tv;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = ((SearchResultItem)object2).getHashTag();
        if (object2 != null && (object2 = ((UGCVideoHashTag)object2).getTitle()) != null) {
            object3 = this.k();
            Object object4 = g.h;
            Context context = this.k();
            object4 = ((g$b)object4).a(context).e();
            object2 = com.transsion.search_pugc.constant.a.d((String)object2, (Context)object3, (String)object4);
        } else {
            object2 = null;
        }
        object2 = String.valueOf(object2);
        ((TextView)object).setText((CharSequence)object2);
    }
}

