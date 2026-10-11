package com.transsion.shorttv_pugc.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.f;
import r6.g;
import r6.i;
import r6.l;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/o;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "Lr6/l;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;)V", "baseQuickAdapter", "Lr6/f;", "b", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/f;", "Lr6/g;", "f", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/g;", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class o extends BaseQuickAdapter implements i, l {
    public o() {
        super(R$layout.pugc_short_tv_item_episode, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0065, code lost:
        if (r3 != null) goto L_0x006c;
     */
    /* renamed from: B1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r20, com.transsion.shorttv_pugc.ShorttvModel.UGCVideo r21) {
        /*
            r19 = this;
            r0 = r20
            java.lang.String r1 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r0, r1)
            java.lang.String r1 = "item"
            r2 = r21
            kotlin.jvm.internal.Intrinsics.h(r2, r1)
            et.b$a r3 = et.b.f72960a
            android.content.Context r4 = r19.getContext()
            int r1 = com.transsion.shorttv.R$id.iv_cover
            android.view.View r1 = r0.getView(r1)
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            com.transsion.shorttv_pugc.bean.Cover r1 = r21.getCover()
            java.lang.String r6 = ""
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = r1.getUrl()
            if (r1 != 0) goto L_0x002c
        L_0x002b:
            r1 = r6
        L_0x002c:
            com.transsion.shorttv_pugc.bean.Cover r7 = r21.getCover()
            if (r7 == 0) goto L_0x003b
            java.lang.String r7 = r7.getThumbnail()
            if (r7 != 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r10 = r7
            goto L_0x003c
        L_0x003b:
            r10 = r6
        L_0x003c:
            r17 = 8120(0x1fb8, float:1.1379E-41)
            r18 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r6 = r1
            et.b.a.m(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            int r1 = com.transsion.shorttv.R$id.tv_title
            android.view.View r1 = r0.getView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r3 = r21.getEpTitle()
            r4 = 0
            if (r3 == 0) goto L_0x0068
            boolean r5 = kotlin.text.StringsKt.q0(r3)
            if (r5 != 0) goto L_0x0064
            goto L_0x0065
        L_0x0064:
            r3 = r4
        L_0x0065:
            if (r3 == 0) goto L_0x0068
            goto L_0x006c
        L_0x0068:
            java.lang.String r3 = r21.getTitle()
        L_0x006c:
            r1.setText(r3)
            int r1 = com.transsion.shorttv.R$id.tv_duration
            java.lang.Long r3 = r21.getDuration()
            if (r3 == 0) goto L_0x0080
            long r5 = r3.longValue()
            java.lang.String r3 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.p(r5)
            goto L_0x0081
        L_0x0080:
            r3 = r4
        L_0x0081:
            r0.setText((int) r1, (java.lang.CharSequence) r3)
            int r1 = com.transsion.shorttv.R$id.tv_language
            java.lang.String r3 = r21.getCorner()
            r0.setText((int) r1, (java.lang.CharSequence) r3)
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>()
            java.lang.String r3 = r21.getWatchNum()
            if (r3 == 0) goto L_0x009d
            java.lang.String r3 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.t(r3)
            goto L_0x009e
        L_0x009d:
            r3 = r4
        L_0x009e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r3 = " views"
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r1.append(r3)
            java.lang.String r3 = "￼"
            r1.append(r3)
            android.content.Context r3 = r19.getContext()
            android.text.style.ImageSpan r3 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.f(r3)
            int r5 = r1.length()
            r6 = 1
            int r5 = r5 - r6
            int r7 = r1.length()
            r8 = 33
            r1.setSpan(r3, r5, r7, r8)
            java.lang.String r3 = r21.getReleaseDate()
            if (r3 == 0) goto L_0x00d8
            java.lang.String r4 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.q(r3)
        L_0x00d8:
            java.lang.String r3 = java.lang.String.valueOf(r4)
            r1.append(r3)
            int r3 = com.transsion.shorttv.R$id.tv_info
            r0.setText((int) r3, (java.lang.CharSequence) r1)
            int r1 = com.transsion.shorttv.R$id.v_corner
            java.lang.String r3 = r21.getCorner()
            if (r3 == 0) goto L_0x00f5
            int r3 = r3.length()
            if (r3 != 0) goto L_0x00f3
            goto L_0x00f5
        L_0x00f3:
            r3 = 0
            goto L_0x00f6
        L_0x00f5:
            r3 = r6
        L_0x00f6:
            r3 = r3 ^ r6
            r0.setVisible(r1, r3)
            int r1 = com.transsion.shorttv.R$id.tv_title
            android.view.View r0 = r0.getView(r1)
            com.transsion.shorttv_pugc.base.widget.ShortTvGradientTextView r0 = (com.transsion.shorttv_pugc.base.widget.ShortTvGradientTextView) r0
            boolean r1 = r21.isSelected()
            if (r1 == 0) goto L_0x012a
            android.content.Context r1 = r19.getContext()
            int r2 = com.transsion.shorttv.R$color.short_tv_main_gradient_start
            int r1 = androidx.core.content.b.getColor(r1, r2)
            android.content.Context r2 = r19.getContext()
            int r3 = com.transsion.shorttv.R$color.short_tv_main_gradient_center
            int r2 = androidx.core.content.b.getColor(r2, r3)
            android.content.Context r3 = r19.getContext()
            int r4 = com.transsion.shorttv.R$color.short_tv_main_gradient_end
            int r3 = androidx.core.content.b.getColor(r3, r4)
            r0.setGradientColors(r1, r2, r3)
            goto L_0x014b
        L_0x012a:
            android.content.Context r1 = r19.getContext()
            int r2 = com.transsion.shorttv.R$color.short_tv_white_80
            int r1 = androidx.core.content.b.getColor(r1, r2)
            android.content.Context r2 = r19.getContext()
            int r3 = com.transsion.shorttv.R$color.short_tv_white_80
            int r2 = androidx.core.content.b.getColor(r2, r3)
            android.content.Context r3 = r19.getContext()
            int r4 = com.transsion.shorttv.R$color.short_tv_white_80
            int r3 = androidx.core.content.b.getColor(r3, r4)
            r0.setGradientColors(r1, r2, r3)
        L_0x014b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.adapter.o.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.shorttv_pugc.ShorttvModel$UGCVideo):void");
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        return new f(baseQuickAdapter);
    }

    public g f(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        return new g(baseQuickAdapter);
    }
}
