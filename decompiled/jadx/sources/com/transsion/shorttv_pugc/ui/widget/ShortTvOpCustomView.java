package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.CustomData;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.web.api.WebConstants;
import ds.c;
import dt.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.i;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/widget/ShortTvOpCustomView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "pageName", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "item", "", "tabId", "", "isTablet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;I)V", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;)V", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/transsion/shorttv_pugc/bean/BannerData;", "bannerData", "", "l", "(Lcom/transsion/shorttv_pugc/bean/BannerData;)V", "position", "operateItem", "k", "(Lcom/transsion/shorttv_pugc/bean/BannerData;ILcom/transsion/shorttv_pugc/bean/OperateItem;)V", "j", "(Lcom/transsion/shorttv_pugc/bean/OperateItem;)V", "updateData", "a", "Ljava/lang/String;", "b", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "c", "I", "d", "Z", "Lms/i;", "e", "Lms/i;", "viewBinding", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvOpCustomAdapter;", "f", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvOpCustomAdapter;", "mAdapter", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvOpCustomView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f66538a;

    /* renamed from: b  reason: collision with root package name */
    private final OperateItem f66539b;

    /* renamed from: c  reason: collision with root package name */
    private final int f66540c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f66541d;

    /* renamed from: e  reason: collision with root package name */
    private final i f66542e;

    /* renamed from: f  reason: collision with root package name */
    private ShortTvOpCustomAdapter f66543f;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0055, code lost:
        r1 = r1.getItems();
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShortTvOpCustomView(java.lang.String r15, com.transsion.shorttv_pugc.bean.OperateItem r16, int r17, boolean r18, android.content.Context r19, android.util.AttributeSet r20, int r21) {
        /*
            r14 = this;
            r0 = r14
            r3 = r15
            r9 = r16
            r10 = r19
            java.lang.String r1 = "pageName"
            kotlin.jvm.internal.Intrinsics.h(r15, r1)
            java.lang.String r1 = "item"
            kotlin.jvm.internal.Intrinsics.h(r9, r1)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.h(r10, r1)
            r1 = r20
            r2 = r21
            r14.<init>(r10, r1, r2)
            r0.f66538a = r3
            r0.f66539b = r9
            r1 = r17
            r0.f66540c = r1
            r6 = r18
            r0.f66541d = r6
            int r1 = com.transsion.shorttv.R$layout.short_tv_op_custom
            android.view.View.inflate(r10, r1, r14)
            ms.i r1 = ms.i.a(r14)
            java.lang.String r2 = "bind(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r0.f66542e = r1
            android.widget.TextView r2 = r1.f75795c
            java.lang.String r4 = r16.getTitle()
            r2.setText(r4)
            androidx.recyclerview.widget.RecyclerView r11 = r1.f75794b
            java.lang.String r1 = "subOperationVariableRecycle"
            kotlin.jvm.internal.Intrinsics.g(r11, r1)
            com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter r12 = new com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter
            com.transsion.shorttv_pugc.bean.CustomData r4 = r16.getCustomData()
            com.transsion.shorttv_pugc.bean.CustomData r1 = r16.getCustomData()
            r13 = 0
            if (r1 == 0) goto L_0x0063
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L_0x0063
            java.lang.Object r1 = r1.get(r13)
            com.transsion.shorttv_pugc.bean.BannerData r1 = (com.transsion.shorttv_pugc.bean.BannerData) r1
        L_0x0061:
            r5 = r1
            goto L_0x0065
        L_0x0063:
            r1 = 0
            goto L_0x0061
        L_0x0065:
            r7 = 1
            r8 = 0
            r2 = 0
            r1 = r12
            r3 = r15
            r6 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.f66543f = r12
            r11.setAdapter(r12)
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r10, r13, r13)
            r11.setLayoutManager(r1)
            int r1 = r11.getItemDecorationCount()
            if (r1 != 0) goto L_0x0092
            com.transsion.shorttv_pugc.base.widget.k r1 = new com.transsion.shorttv_pugc.base.widget.k
            r6 = 2
            r7 = 0
            r3 = 1090519040(0x41000000, float:8.0)
            r4 = 0
            r5 = 1094713344(0x41400000, float:12.0)
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            r11.addItemDecoration(r1)
        L_0x0092:
            com.transsion.shorttv_pugc.bean.CustomData r1 = r16.getCustomData()
            if (r1 == 0) goto L_0x00a1
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L_0x00a1
            java.util.Collection r1 = (java.util.Collection) r1
            goto L_0x00a6
        L_0x00a1:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x00a6:
            r12.n1(r1)
            com.transsion.shorttv_pugc.ui.widget.n r1 = new com.transsion.shorttv_pugc.ui.widget.n
            r1.<init>(r14)
            r12.w1(r1)
            r14.j(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.ShortTvOpCustomView.<init>(java.lang.String, com.transsion.shorttv_pugc.bean.OperateItem, int, boolean, android.content.Context, android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: private */
    public static final void i(ShortTvOpCustomView shortTvOpCustomView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<BannerData> items;
        BannerData bannerData;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        CustomData customData = shortTvOpCustomView.f66539b.getCustomData();
        if (customData != null && (items = customData.getItems()) != null && (bannerData = items.get(i11)) != null) {
            shortTvOpCustomView.l(bannerData);
            shortTvOpCustomView.k(bannerData, i11, shortTvOpCustomView.f66539b);
        }
    }

    private final void j(OperateItem operateItem) {
        String str;
        String opId;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_custom");
        String str2 = "";
        if (operateItem == null || (str = operateItem.getTitle()) == null) {
            str = str2;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        if (!(operateItem == null || (opId = operateItem.getOpId()) == null)) {
            str2 = opId;
        }
        hashMap.put("opId", str2);
        if (operateItem != null) {
            ShortTvExtKt.a(operateItem, hashMap);
        }
        hj.i.f61672a.D(this.f66538a, hashMap);
    }

    private final void k(BannerData bannerData, int i11, OperateItem operateItem) {
        Integer num;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_custom_item");
        hashMap.put("sequence", String.valueOf(i11));
        CustomData customData = operateItem.getCustomData();
        if (customData != null) {
            num = Integer.valueOf(customData.getRowCount());
        } else {
            num = null;
        }
        hashMap.put("rowCount", String.valueOf(num));
        if (bannerData != null) {
            ShortTvExtKt.b(bannerData, hashMap);
        }
        ShortTvExtKt.a(operateItem, hashMap);
        hj.i.f61672a.p(this.f66538a, hashMap);
    }

    private final void l(BannerData bannerData) {
        String deepLink = bannerData.getDeepLink();
        if (deepLink != null) {
            a aVar = a.f72919a;
            String ops = bannerData.getOps();
            Uri a11 = aVar.a(Uri.parse(deepLink + "&module_name=opt_custom&ops=" + ops));
            if (a11 != null) {
                c.j(a11);
            }
        }
    }

    public final void updateData(OperateItem operateItem) {
        Collection collection;
        List<BannerData> items;
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ShortTvOpCustomAdapter shortTvOpCustomAdapter = this.f66543f;
        if (shortTvOpCustomAdapter != null) {
            shortTvOpCustomAdapter.D1(operateItem);
        }
        this.f66542e.f75795c.setText(operateItem.getTitle());
        ShortTvOpCustomAdapter shortTvOpCustomAdapter2 = this.f66543f;
        if (shortTvOpCustomAdapter2 != null) {
            CustomData customData = operateItem.getCustomData();
            if (customData == null || (items = customData.getItems()) == null) {
                collection = new ArrayList();
            } else {
                collection = items;
            }
            shortTvOpCustomAdapter2.n1(collection);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvOpCustomView(String str, OperateItem operateItem, int i11, boolean z10, Context context) {
        this(str, operateItem, i11, z10, context, (AttributeSet) null);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvOpCustomView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet) {
        this(str, operateItem, i11, z10, context, attributeSet, 0);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }
}
