package com.transsion.home.adapter.suboperate.adapter;

import ak.g;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.web.api.WebConstants;
import ej.f;
import hl.d;
import il.b;
import java.util.HashMap;
import jg.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B=\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010$\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001e¨\u0006%"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/SubCustomAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/BannerData;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "Lcom/transsion/home/bean/CustomData;", "customData", "firstItem", "tabId", "", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;Lcom/transsion/home/bean/CustomData;Lcom/transsion/home/bean/BannerData;IZ)V", "item", "position", "", "C1", "(Lcom/transsion/home/bean/BannerData;I)V", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/BannerData;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "Lcom/transsion/home/bean/CustomData;", "H", "I", "Z", "J", "itemWidth", "K", "itemHeight", "L", "hiddenTitle", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubCustomAdapter extends BaseQuickAdapter {
    public static final int M = 8;
    private final OperateItem F;
    private final CustomData G;
    private final int H;
    private final boolean I;
    private final int J;
    private final int K;
    private final boolean L;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubCustomAdapter(int i11, OperateItem operateItem, CustomData customData, BannerData bannerData, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_sub_operation_variable_item : i11, operateItem, customData, bannerData, i12, z10);
    }

    private final void C1(BannerData bannerData, int i11) {
        Integer num;
        if (g.f50097a.b()) {
            d.f61692c.a(this.H, i11, this.F, bannerData);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_custom_item");
        hashMap.put("sequence", String.valueOf(i11));
        CustomData customData = this.G;
        if (customData != null) {
            num = Integer.valueOf(customData.getRowCount());
        } else {
            num = null;
        }
        hashMap.put("rowCount", String.valueOf(num));
        hashMap.put("tabId", String.valueOf(this.H));
        if (bannerData != null) {
            b.c(bannerData, hashMap);
        }
        b.a(this.F, hashMap);
        a.f52514a.e(SubTabFragment.f54435u.a(this.H), hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, BannerData bannerData) {
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(bannerData, WebConstants.FIELD_ITEM);
        if (this.J >= 10 && this.K >= 10) {
            z(baseViewHolder, getItemViewType(baseViewHolder.getBindingAdapterPosition()));
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.sub_operation_variable_image);
            TextView textView = (TextView) baseViewHolder.getView(R$id.sub_operation_variable_item_title);
            imageView.getLayoutParams().width = this.J;
            imageView.getLayoutParams().height = this.K;
            textView.setMaxWidth(this.J);
            if (this.L) {
                c.g(textView);
            } else {
                c.k(textView);
            }
            if (bannerData.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubCustomAdapter$convert$1(bannerData, imageView, (Continuation<? super SubCustomAdapter$convert$1>) null), 3, (Object) null);
            } else {
                f.b m11 = f.f61182a.m(getContext());
                Image image = bannerData.getImage();
                String str2 = "";
                if (image == null || (str = image.getUrl()) == null) {
                    str = str2;
                }
                f.b g11 = m11.g(str);
                Image image2 = bannerData.getImage();
                if (!(image2 == null || (thumbnail = image2.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                g11.l(str2).i(R$mipmap.ic_img_placeholder).d(imageView);
            }
            textView.setText(bannerData.getContent());
            C1(bannerData, getData().indexOf(bannerData));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SubCustomAdapter(int r3, com.transsion.home.bean.OperateItem r4, com.transsion.home.bean.CustomData r5, com.transsion.home.bean.BannerData r6, int r7, boolean r8) {
        /*
            r2 = this;
            java.lang.String r0 = "operateItem"
            kotlin.jvm.internal.Intrinsics.h(r4, r0)
            r0 = 0
            r1 = 2
            r2.<init>(r3, r0, r1, r0)
            r2.F = r4
            r2.G = r5
            r2.H = r7
            r2.I = r8
            r3 = 1
            if (r5 == 0) goto L_0x001a
            int r4 = r5.getRowCount()
            goto L_0x001b
        L_0x001a:
            r4 = r3
        L_0x001b:
            int r4 = kotlin.ranges.RangesKt.f(r4, r3)
            r7 = 0
            if (r8 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = r7
        L_0x0024:
            int r4 = r4 + r1
            int r8 = com.blankj.utilcode.util.y.e()
            int r1 = com.blankj.utilcode.util.y.c()
            int r8 = kotlin.ranges.RangesKt.i(r8, r1)
            float r8 = (float) r8
            int r8 = com.blankj.utilcode.util.a0.b(r8)
            if (r5 == 0) goto L_0x003d
            java.util.List r1 = r5.getItems()
            goto L_0x003e
        L_0x003d:
            r1 = r0
        L_0x003e:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0067
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0049
            goto L_0x0067
        L_0x0049:
            if (r5 == 0) goto L_0x005d
            java.util.List r1 = r5.getItems()
            if (r1 == 0) goto L_0x005d
            java.lang.Object r1 = r1.get(r7)
            com.transsion.home.bean.BannerData r1 = (com.transsion.home.bean.BannerData) r1
            if (r1 == 0) goto L_0x005d
            java.lang.String r0 = r1.getContent()
        L_0x005d:
            if (r0 == 0) goto L_0x0065
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0067
        L_0x0065:
            r7 = r3
            goto L_0x0073
        L_0x0067:
            if (r5 == 0) goto L_0x0073
            java.lang.Boolean r5 = r5.getHiddenTitle()
            if (r5 == 0) goto L_0x0073
            boolean r7 = r5.booleanValue()
        L_0x0073:
            r2.L = r7
            int r8 = r8 + -12
            int r5 = r4 * 8
            int r8 = r8 - r5
            int r8 = r8 + -24
            float r5 = (float) r8
            r7 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r7
            float r4 = (float) r4
            float r5 = r5 / r4
            int r4 = com.blankj.utilcode.util.a0.a(r5)
            r2.J = r4
            if (r6 == 0) goto L_0x009b
            com.transsion.moviedetailapi.bean.Image r5 = r6.getImage()
            if (r5 == 0) goto L_0x009b
            java.lang.Integer r5 = r5.getHeight()
            if (r5 == 0) goto L_0x009b
            int r5 = r5.intValue()
            goto L_0x009c
        L_0x009b:
            r5 = r3
        L_0x009c:
            float r5 = (float) r5
            float r5 = r5 * r7
            if (r6 == 0) goto L_0x00b0
            com.transsion.moviedetailapi.bean.Image r6 = r6.getImage()
            if (r6 == 0) goto L_0x00b0
            java.lang.Integer r6 = r6.getWidth()
            if (r6 == 0) goto L_0x00b0
            int r3 = r6.intValue()
        L_0x00b0:
            float r3 = (float) r3
            float r5 = r5 / r3
            float r3 = (float) r4
            float r5 = r5 * r3
            int r3 = (int) r5
            r2.K = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.suboperate.adapter.SubCustomAdapter.<init>(int, com.transsion.home.bean.OperateItem, com.transsion.home.bean.CustomData, com.transsion.home.bean.BannerData, int, boolean):void");
    }
}
