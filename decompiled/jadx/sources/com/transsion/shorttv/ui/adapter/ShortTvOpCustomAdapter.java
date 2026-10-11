package com.transsion.shorttv.ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import as.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.utils.i;
import com.transsion.web.api.WebConstants;
import java.util.HashMap;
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
import ks.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010 R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0018\u0010(\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/transsion/shorttv/ui/adapter/ShortTvOpCustomAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv/bean/BannerData;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "", "pageName", "Lcom/transsion/shorttv/bean/CustomData;", "customData", "firstItem", "", "isTablet", "<init>", "(ILjava/lang/String;Lcom/transsion/shorttv/bean/CustomData;Lcom/transsion/shorttv/bean/BannerData;Z)V", "item", "position", "", "C1", "(Lcom/transsion/shorttv/bean/BannerData;I)V", "Lcom/transsion/shorttv/bean/OperateItem;", "D1", "(Lcom/transsion/shorttv/bean/OperateItem;)V", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv/bean/BannerData;)V", "F", "Ljava/lang/String;", "G", "Lcom/transsion/shorttv/bean/CustomData;", "H", "Z", "I", "itemWidth", "J", "itemHeight", "K", "hiddenTitle", "L", "Lcom/transsion/shorttv/bean/OperateItem;", "operateItem", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvOpCustomAdapter extends BaseQuickAdapter {
    private final String F;
    private final CustomData G;
    private final boolean H;
    private final int I;
    private final int J;
    private final boolean K;
    private OperateItem L;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShortTvOpCustomAdapter(int i11, String str, CustomData customData, BannerData bannerData, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.short_tv_op_custom_item : i11, str, customData, bannerData, z10);
    }

    private final void C1(BannerData bannerData, int i11) {
        Integer num;
        String ops;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_custom_item");
        hashMap.put("sequence", String.valueOf(i11));
        if (!(bannerData == null || (ops = bannerData.getOps()) == null)) {
            hashMap.put("ops", ops);
        }
        CustomData customData = this.G;
        if (customData != null) {
            num = Integer.valueOf(customData.getRowCount());
        } else {
            num = null;
        }
        hashMap.put("rowCount", String.valueOf(num));
        if (bannerData != null) {
            i.b(bannerData, hashMap);
        }
        OperateItem operateItem = this.L;
        if (operateItem != null) {
            i.a(operateItem, hashMap);
        }
        b.f75608a.a();
        hj.i.f61672a.D(this.F, hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, BannerData bannerData) {
        String str;
        String str2;
        String thumbnail;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        BannerData bannerData2 = bannerData;
        Intrinsics.h(baseViewHolder2, "holder");
        Intrinsics.h(bannerData2, WebConstants.FIELD_ITEM);
        if (this.I >= 10 && this.J >= 10) {
            z(baseViewHolder2, getItemViewType(baseViewHolder.getBindingAdapterPosition()));
            ImageView imageView = (ImageView) baseViewHolder2.getView(R$id.sub_operation_variable_image);
            TextView textView = (TextView) baseViewHolder2.getView(R$id.sub_operation_variable_item_title);
            imageView.getLayoutParams().width = this.I;
            imageView.getLayoutParams().height = this.J;
            textView.setMaxWidth(this.I);
            if (this.K) {
                yr.b.b(textView);
            } else {
                yr.b.e(textView);
            }
            if (bannerData.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvOpCustomAdapter$convert$1(bannerData2, imageView, (Continuation<? super ShortTvOpCustomAdapter$convert$1>) null), 3, (Object) null);
            } else {
                b.a aVar = as.b.f64415a;
                Context context = getContext();
                Image image = bannerData.getImage();
                if (image == null || (str = image.getUrl()) == null) {
                    str = "";
                }
                Image image2 = bannerData.getImage();
                if (image2 == null || (thumbnail = image2.getThumbnail()) == null) {
                    str2 = "";
                } else {
                    str2 = thumbnail;
                }
                b.a.m(aVar, context, imageView, str, 0, 0, false, str2, false, false, false, false, false, 0, 8120, (Object) null);
            }
            textView.setText(bannerData.getContent());
            C1(bannerData2, getData().indexOf(bannerData2));
        }
    }

    public final void D1(OperateItem operateItem) {
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.L = operateItem;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0099  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShortTvOpCustomAdapter(int r4, java.lang.String r5, com.transsion.shorttv.bean.CustomData r6, com.transsion.shorttv.bean.BannerData r7, boolean r8) {
        /*
            r3 = this;
            java.lang.String r0 = "pageName"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            r0 = 0
            r1 = 2
            r3.<init>(r4, r0, r1, r0)
            r3.F = r5
            r3.G = r6
            r3.H = r8
            r4 = 1
            if (r6 == 0) goto L_0x0018
            int r5 = r6.getRowCount()
            goto L_0x0019
        L_0x0018:
            r5 = r4
        L_0x0019:
            int r5 = kotlin.ranges.RangesKt.f(r5, r4)
            r2 = 0
            if (r8 == 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = r2
        L_0x0022:
            int r5 = r5 + r1
            int r8 = com.blankj.utilcode.util.y.e()
            int r1 = com.blankj.utilcode.util.y.c()
            int r8 = kotlin.ranges.RangesKt.i(r8, r1)
            float r8 = (float) r8
            int r8 = com.blankj.utilcode.util.a0.b(r8)
            if (r6 == 0) goto L_0x003b
            java.util.List r1 = r6.getItems()
            goto L_0x003c
        L_0x003b:
            r1 = r0
        L_0x003c:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0065
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0047
            goto L_0x0065
        L_0x0047:
            if (r6 == 0) goto L_0x005b
            java.util.List r1 = r6.getItems()
            if (r1 == 0) goto L_0x005b
            java.lang.Object r1 = r1.get(r2)
            com.transsion.shorttv.bean.BannerData r1 = (com.transsion.shorttv.bean.BannerData) r1
            if (r1 == 0) goto L_0x005b
            java.lang.String r0 = r1.getContent()
        L_0x005b:
            if (r0 == 0) goto L_0x0063
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0065
        L_0x0063:
            r2 = r4
            goto L_0x0071
        L_0x0065:
            if (r6 == 0) goto L_0x0071
            java.lang.Boolean r6 = r6.getHiddenTitle()
            if (r6 == 0) goto L_0x0071
            boolean r2 = r6.booleanValue()
        L_0x0071:
            r3.K = r2
            int r8 = r8 + -12
            int r6 = r5 * 8
            int r8 = r8 - r6
            int r8 = r8 + -12
            float r6 = (float) r8
            r8 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 * r8
            float r5 = (float) r5
            float r6 = r6 / r5
            int r5 = com.blankj.utilcode.util.a0.a(r6)
            r3.I = r5
            if (r7 == 0) goto L_0x0099
            com.transsion.shorttv.bean.Image r6 = r7.getImage()
            if (r6 == 0) goto L_0x0099
            java.lang.Integer r6 = r6.getHeight()
            if (r6 == 0) goto L_0x0099
            int r6 = r6.intValue()
            goto L_0x009a
        L_0x0099:
            r6 = r4
        L_0x009a:
            float r6 = (float) r6
            float r6 = r6 * r8
            if (r7 == 0) goto L_0x00ae
            com.transsion.shorttv.bean.Image r7 = r7.getImage()
            if (r7 == 0) goto L_0x00ae
            java.lang.Integer r7 = r7.getWidth()
            if (r7 == 0) goto L_0x00ae
            int r4 = r7.intValue()
        L_0x00ae:
            float r4 = (float) r4
            float r6 = r6 / r4
            float r4 = (float) r5
            float r6 = r6 * r4
            int r4 = (int) r6
            r3.J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.adapter.ShortTvOpCustomAdapter.<init>(int, java.lang.String, com.transsion.shorttv.bean.CustomData, com.transsion.shorttv.bean.BannerData, boolean):void");
    }
}
