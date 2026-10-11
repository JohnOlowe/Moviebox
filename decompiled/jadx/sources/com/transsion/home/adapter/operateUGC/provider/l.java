package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.view.LayoutInflater;
import android.view.View;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.view.FlowLayout;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import hj.i;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class l extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Integer f53498e;

    public l(Integer num) {
        this.f53498e = num;
    }

    /* access modifiers changed from: private */
    public static final void A(l lVar, UGCVideoHashTag uGCVideoHashTag, OperateItem operateItem, FlowLayout flowLayout, View view, View view2) {
        lVar.C(uGCVideoHashTag, operateItem, flowLayout.indexOfChild(view));
        String deepLink = uGCVideoHashTag.getDeepLink();
        if (deepLink != null) {
            Integer num = lVar.f53498e;
            k.g(deepLink, "&tabId=" + num);
        }
    }

    private final void B(UGCVideoHashTag uGCVideoHashTag, OperateItem operateItem, int i11) {
        String str;
        int i12;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", WebConstants.FIELD_ITEM);
        if (uGCVideoHashTag == null || (str = uGCVideoHashTag.getTitle()) == null) {
            str = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        b.a(operateItem, hashMap);
        i iVar = i.f61672a;
        SubTabFragment.a aVar = SubTabFragment.f54435u;
        Integer num = this.f53498e;
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = 1;
        }
        iVar.D(aVar.a(i12), hashMap);
    }

    private final void C(UGCVideoHashTag uGCVideoHashTag, OperateItem operateItem, int i11) {
        String str;
        int i12;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", WebConstants.FIELD_ITEM);
        if (uGCVideoHashTag == null || (str = uGCVideoHashTag.getTitle()) == null) {
            str = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        b.a(operateItem, hashMap);
        i iVar = i.f61672a;
        SubTabFragment.a aVar = SubTabFragment.f54435u;
        Integer num = this.f53498e;
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = 1;
        }
        iVar.p(aVar.a(i12), hashMap);
    }

    public int l() {
        return PostItemType.HASH_TAG.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_hashtag;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        int i11 = R$id.tv_op_ugc_hashtag_title;
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        baseViewHolder.setText(i11, (CharSequence) title);
        FlowLayout flowLayout = (FlowLayout) baseViewHolder.getView(R$id.fl_op_ugc_hashtag_layout);
        flowLayout.removeAllViews();
        LayoutInflater from = LayoutInflater.from(k());
        List<UGCVideoHashTag> hashtagList = operateItem.getHashtagList();
        if (hashtagList == null) {
            hashtagList = CollectionsKt.l();
        }
        for (UGCVideoHashTag next : hashtagList) {
            View inflate = from.inflate(R$layout.item_hashtag_chip, flowLayout, false);
            GradientTextView gradientTextView = (GradientTextView) inflate.findViewById(R$id.hashtag_chip_text);
            String title2 = next.getTitle();
            if (title2 == null) {
                title2 = next.getTag();
            }
            gradientTextView.setText(title2);
            inflate.setOnClickListener(new k(this, next, operateItem, flowLayout, inflate));
            flowLayout.addView(inflate);
            B(next, operateItem, flowLayout.indexOfChild(inflate));
        }
    }
}
