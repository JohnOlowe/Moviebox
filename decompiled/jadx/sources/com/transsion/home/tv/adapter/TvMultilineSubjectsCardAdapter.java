package com.transsion.home.tv.adapter;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import hj.i;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/transsion/home/tv/adapter/TvMultilineSubjectsCardAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/BannerData;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "", "tabId", "<init>", "(Lcom/transsion/home/bean/OperateItem;I)V", "item", "position", "", "C1", "(Lcom/transsion/home/bean/BannerData;I)V", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/BannerData;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "cardSize", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TvMultilineSubjectsCardAdapter extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H = a.b(73);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TvMultilineSubjectsCardAdapter(OperateItem operateItem, int i11) {
        super(R$layout.item_tv_multiline_subjects_card, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(operateItem, "operateItem");
        this.F = operateItem;
        this.G = i11;
    }

    private final void C1(BannerData bannerData, int i11) {
        Integer num;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_custom_item");
        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        CustomData customData = this.F.getCustomData();
        if (customData != null) {
            num = Integer.valueOf(customData.getRowCount());
        } else {
            num = null;
        }
        hashMap.put("rowCount", String.valueOf(num));
        hashMap.put("tabId", String.valueOf(this.G));
        if (bannerData == null || (str = bannerData.getDeepLink()) == null) {
            str = "";
        }
        hashMap.put("content_id", str);
        if (bannerData != null) {
            b.g(bannerData, hashMap);
        }
        b.b(this.F, hashMap);
        i.f61672a.E(TVChannelHomeFragment.f54692k.b(this.G), hashMap, BrowseType.CONTENT);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, BannerData bannerData) {
        int i11;
        String str;
        String str2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(bannerData, WebConstants.FIELD_ITEM);
        z(baseViewHolder, getItemViewType(baseViewHolder.getBindingAdapterPosition()));
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.tvMultilineCover);
        Integer num = null;
        imageView.setImageDrawable((Drawable) null);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i12 = this.H;
        layoutParams.width = i12;
        layoutParams.height = i12;
        imageView.setLayoutParams(layoutParams);
        if (bannerData.getBuiltIn()) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new TvMultilineSubjectsCardAdapter$convert$2(bannerData, imageView, (Continuation<? super TvMultilineSubjectsCardAdapter$convert$2>) null), 3, (Object) null);
        } else {
            f.b m11 = f.f61182a.m(getContext());
            Image image = bannerData.getImage();
            if (image != null) {
                str = image.getUrl();
            } else {
                str = null;
            }
            String str3 = "";
            if (str == null) {
                str = str3;
            }
            f.b g11 = m11.g(str);
            Image image2 = bannerData.getImage();
            if (image2 != null) {
                str2 = image2.getThumbnail();
            } else {
                str2 = null;
            }
            if (str2 != null) {
                str3 = str2;
            }
            g11.l(str3).d(imageView);
        }
        Integer valueOf = Integer.valueOf(baseViewHolder.getBindingAdapterPosition());
        if (valueOf.intValue() >= 0) {
            num = valueOf;
        }
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = getData().indexOf(bannerData);
        }
        if (i11 >= 0) {
            C1(bannerData, i11);
        }
    }
}
