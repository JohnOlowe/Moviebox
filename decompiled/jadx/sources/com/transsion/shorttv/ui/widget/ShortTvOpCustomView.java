package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.adapter.ShortTvOpCustomAdapter;
import com.transsion.shorttv.utils.i;
import com.transsion.web.api.WebConstants;
import ds.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ks.b;
import ms.n0;
import zr.a;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsion/shorttv/ui/widget/ShortTvOpCustomView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "pageName", "Lcom/transsion/shorttv/bean/OperateItem;", "item", "", "tabId", "", "isTablet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;I)V", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;)V", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/transsion/shorttv/bean/BannerData;", "bannerData", "", "l", "(Lcom/transsion/shorttv/bean/BannerData;)V", "position", "operateItem", "k", "(Lcom/transsion/shorttv/bean/BannerData;ILcom/transsion/shorttv/bean/OperateItem;)V", "j", "(Lcom/transsion/shorttv/bean/OperateItem;)V", "updateData", "a", "Ljava/lang/String;", "b", "Lcom/transsion/shorttv/bean/OperateItem;", "c", "I", "d", "Z", "Lms/n0;", "e", "Lms/n0;", "viewBinding", "Lcom/transsion/shorttv/ui/adapter/ShortTvOpCustomAdapter;", "f", "Lcom/transsion/shorttv/ui/adapter/ShortTvOpCustomAdapter;", "mAdapter", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvOpCustomView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f65689a;

    /* renamed from: b  reason: collision with root package name */
    private final OperateItem f65690b;

    /* renamed from: c  reason: collision with root package name */
    private final int f65691c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f65692d;

    /* renamed from: e  reason: collision with root package name */
    private final n0 f65693e;

    /* renamed from: f  reason: collision with root package name */
    private ShortTvOpCustomAdapter f65694f;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0055, code lost:
        r1 = r1.getItems();
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShortTvOpCustomView(java.lang.String r15, com.transsion.shorttv.bean.OperateItem r16, int r17, boolean r18, android.content.Context r19, android.util.AttributeSet r20, int r21) {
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
            r0.f65689a = r3
            r0.f65690b = r9
            r1 = r17
            r0.f65691c = r1
            r6 = r18
            r0.f65692d = r6
            int r1 = com.transsion.shorttv.R$layout.short_tv_op_custom
            android.view.View.inflate(r10, r1, r14)
            ms.n0 r1 = ms.n0.a(r14)
            java.lang.String r2 = "bind(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r0.f65693e = r1
            android.widget.TextView r2 = r1.f75878c
            java.lang.String r4 = r16.getTitle()
            r2.setText(r4)
            androidx.recyclerview.widget.RecyclerView r11 = r1.f75877b
            java.lang.String r1 = "subOperationVariableRecycle"
            kotlin.jvm.internal.Intrinsics.g(r11, r1)
            com.transsion.shorttv.ui.adapter.ShortTvOpCustomAdapter r12 = new com.transsion.shorttv.ui.adapter.ShortTvOpCustomAdapter
            com.transsion.shorttv.bean.CustomData r4 = r16.getCustomData()
            com.transsion.shorttv.bean.CustomData r1 = r16.getCustomData()
            r13 = 0
            if (r1 == 0) goto L_0x0063
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L_0x0063
            java.lang.Object r1 = r1.get(r13)
            com.transsion.shorttv.bean.BannerData r1 = (com.transsion.shorttv.bean.BannerData) r1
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
            r0.f65694f = r12
            r11.setAdapter(r12)
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.<init>(r10, r13, r13)
            r11.setLayoutManager(r1)
            int r1 = r11.getItemDecorationCount()
            if (r1 != 0) goto L_0x0092
            com.transsion.shorttv.base.widget.m r1 = new com.transsion.shorttv.base.widget.m
            r6 = 2
            r7 = 0
            r3 = 1090519040(0x41000000, float:8.0)
            r4 = 0
            r5 = 1094713344(0x41400000, float:12.0)
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            r11.addItemDecoration(r1)
        L_0x0092:
            com.transsion.shorttv.bean.CustomData r1 = r16.getCustomData()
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
            com.transsion.shorttv.ui.widget.q r1 = new com.transsion.shorttv.ui.widget.q
            r1.<init>(r14)
            r12.w1(r1)
            com.transsion.shorttv.ui.adapter.ShortTvOpCustomAdapter r1 = r0.f65694f
            if (r1 == 0) goto L_0x00b8
            r1.D1(r9)
        L_0x00b8:
            r14.j(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvOpCustomView.<init>(java.lang.String, com.transsion.shorttv.bean.OperateItem, int, boolean, android.content.Context, android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: private */
    public static final void i(ShortTvOpCustomView shortTvOpCustomView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<BannerData> items;
        BannerData bannerData;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        CustomData customData = shortTvOpCustomView.f65690b.getCustomData();
        if (customData != null && (items = customData.getItems()) != null && (bannerData = items.get(i11)) != null) {
            shortTvOpCustomView.l(bannerData);
            shortTvOpCustomView.k(bannerData, i11, shortTvOpCustomView.f65690b);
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
            i.a(operateItem, hashMap);
        }
        b.f75608a.a();
        hj.i.f61672a.D(this.f65689a, hashMap);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        if (r3 == null) goto L_0x0028;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void k(com.transsion.shorttv.bean.BannerData r6, int r7, com.transsion.shorttv.bean.OperateItem r8) {
        /*
            r5 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "event_type"
            java.lang.String r2 = "click_custom_item"
            r0.put(r1, r2)
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r2 = "sequence"
            r0.put(r2, r1)
            r1 = 0
            if (r6 == 0) goto L_0x0028
            java.lang.String r3 = r6.getOps()
            if (r3 == 0) goto L_0x0028
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r3 = r1
        L_0x0026:
            if (r3 != 0) goto L_0x0047
        L_0x0028:
            if (r6 == 0) goto L_0x0047
            com.transsion.shorttv.bean.Subject r3 = r6.getSubject()
            if (r3 == 0) goto L_0x0047
            java.lang.String r3 = r3.getOps()
            if (r3 == 0) goto L_0x0047
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r3 = r1
        L_0x003e:
            if (r3 == 0) goto L_0x0047
            java.lang.String r4 = "ops"
            r0.put(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f74408a
        L_0x0047:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r0.put(r2, r7)
            com.transsion.shorttv.bean.CustomData r7 = r8.getCustomData()
            if (r7 == 0) goto L_0x005c
            int r7 = r7.getRowCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
        L_0x005c:
            java.lang.String r7 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "rowCount"
            r0.put(r1, r7)
            if (r6 == 0) goto L_0x006a
            com.transsion.shorttv.utils.i.b(r6, r0)
        L_0x006a:
            com.transsion.shorttv.utils.i.a(r8, r0)
            ks.b r6 = ks.b.f75608a
            r6.a()
            hj.i r6 = hj.i.f61672a
            java.lang.String r7 = r5.f65689a
            r6.p(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvOpCustomView.k(com.transsion.shorttv.bean.BannerData, int, com.transsion.shorttv.bean.OperateItem):void");
    }

    private final void l(BannerData bannerData) {
        String deepLink = bannerData.getDeepLink();
        if (deepLink != null) {
            a aVar = a.f77579a;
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
        ShortTvOpCustomAdapter shortTvOpCustomAdapter = this.f65694f;
        if (shortTvOpCustomAdapter != null) {
            shortTvOpCustomAdapter.D1(operateItem);
        }
        this.f65693e.f75878c.setText(operateItem.getTitle());
        ShortTvOpCustomAdapter shortTvOpCustomAdapter2 = this.f65694f;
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
