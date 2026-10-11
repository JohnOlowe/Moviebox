package com.transsion.publish.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tn.lib.widget.TnTextView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/transsion/publish/view/CustomHeader;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "title", "", "setTitle", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "click", "setOnBackClick", "(Landroid/view/View$OnClickListener;)V", "setOnEditClick", "onSearchClick", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "iBack", "Lcom/tn/lib/widget/TnTextView;", "b", "Lcom/tn/lib/widget/TnTextView;", "vTitle", "c", "iSearch", "d", "vEdit", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CustomHeader extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f59525a;

    /* renamed from: b  reason: collision with root package name */
    private final TnTextView f59526b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f59527c;

    /* renamed from: d  reason: collision with root package name */
    private final TnTextView f59528d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CustomHeader(android.content.Context r7, android.util.AttributeSet r8) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            r6.<init>(r7, r8)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r7)
            int r1 = com.transsion.publish.R$layout.common_layout_header
            r2 = 1
            r0.inflate(r1, r6, r2)
            int r0 = com.transsion.publish.R$id.iv_back
            android.view.View r0 = r6.findViewById(r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r6.f59525a = r0
            int r0 = com.transsion.publish.R$id.tv_title
            android.view.View r0 = r6.findViewById(r0)
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            com.tn.lib.widget.TnTextView r0 = (com.tn.lib.widget.TnTextView) r0
            r6.f59526b = r0
            int r0 = com.transsion.publish.R$id.iv_search
            android.view.View r0 = r6.findViewById(r0)
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r6.f59527c = r0
            int r0 = com.transsion.publish.R$id.tv_edit
            android.view.View r0 = r6.findViewById(r0)
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            com.tn.lib.widget.TnTextView r0 = (com.tn.lib.widget.TnTextView) r0
            r6.f59528d = r0
            r0 = 0
            if (r8 == 0) goto L_0x0066
            int r1 = r8.getAttributeCount()
            r3 = r0
        L_0x0050:
            if (r3 >= r1) goto L_0x0066
            java.lang.String r4 = r8.getAttributeName(r3)
            java.lang.String r5 = "titleValue"
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0063
            int r1 = r8.getAttributeResourceValue(r3, r0)
            goto L_0x0067
        L_0x0063:
            int r3 = r3 + 1
            goto L_0x0050
        L_0x0066:
            r1 = r0
        L_0x0067:
            int[] r3 = com.transsion.publish.R$styleable.CustomHeader
            android.content.res.TypedArray r7 = r7.obtainStyledAttributes(r8, r3)
            java.lang.String r3 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r3)
            if (r1 == 0) goto L_0x0079
            com.tn.lib.widget.TnTextView r3 = r6.f59526b
            r3.setTextById(r1)
        L_0x0079:
            if (r8 == 0) goto L_0x0096
            int r1 = r8.getAttributeCount()
            r3 = r0
        L_0x0080:
            if (r3 >= r1) goto L_0x0096
            java.lang.String r4 = r8.getAttributeName(r3)
            java.lang.String r5 = "rightValue"
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0093
            int r8 = r8.getAttributeResourceValue(r3, r0)
            goto L_0x0097
        L_0x0093:
            int r3 = r3 + 1
            goto L_0x0080
        L_0x0096:
            r8 = r0
        L_0x0097:
            com.tn.lib.widget.TnTextView r1 = r6.f59528d
            int r3 = com.tn.lib.widget.R$color.cl01
            int r3 = com.blankj.utilcode.util.h.a(r3)
            r1.setTextColor(r3)
            com.tn.lib.widget.TnTextView r1 = r6.f59528d
            android.graphics.Typeface r3 = android.graphics.Typeface.DEFAULT_BOLD
            r1.setTypeface(r3)
            if (r8 == 0) goto L_0x00b0
            com.tn.lib.widget.TnTextView r1 = r6.f59528d
            r1.setTextById(r8)
        L_0x00b0:
            int r8 = com.transsion.publish.R$styleable.CustomHeader_showSearch
            boolean r8 = r7.getBoolean(r8, r0)
            int r1 = com.transsion.publish.R$styleable.CustomHeader_showEdit
            boolean r1 = r7.getBoolean(r1, r0)
            android.widget.ImageView r3 = r6.f59527c
            r4 = 8
            if (r8 == 0) goto L_0x00c4
            r8 = r0
            goto L_0x00c5
        L_0x00c4:
            r8 = r4
        L_0x00c5:
            r3.setVisibility(r8)
            com.tn.lib.widget.TnTextView r8 = r6.f59528d
            if (r1 == 0) goto L_0x00cd
            goto L_0x00ce
        L_0x00cd:
            r0 = r4
        L_0x00ce:
            r8.setVisibility(r0)
            int r8 = com.transsion.publish.R$styleable.CustomHeader_isBack
            boolean r8 = r7.getBoolean(r8, r2)
            android.widget.ImageView r0 = r6.f59525a
            if (r8 != r2) goto L_0x00de
            int r8 = com.tn.lib.widget.R$mipmap.libui_ic_back_black
            goto L_0x00e0
        L_0x00de:
            int r8 = com.tn.lib.widget.R$mipmap.libui_ic_back_black
        L_0x00e0:
            r0.setImageResource(r8)
            r7.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.view.CustomHeader.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void onSearchClick(View.OnClickListener onClickListener) {
        this.f59527c.setOnClickListener(onClickListener);
    }

    public final void setOnBackClick(View.OnClickListener onClickListener) {
        this.f59525a.setOnClickListener(onClickListener);
    }

    public final void setOnEditClick(View.OnClickListener onClickListener) {
        this.f59528d.setOnClickListener(onClickListener);
    }

    public final void setTitle(String str) {
        this.f59526b.setText(str);
    }
}
