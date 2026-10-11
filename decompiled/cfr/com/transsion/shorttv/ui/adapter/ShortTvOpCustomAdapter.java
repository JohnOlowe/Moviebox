/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import as.b$a;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.adapter.ShortTvOpCustomAdapter$convert$1;
import com.transsion.shorttv.utils.i;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ks.b;

public final class ShortTvOpCustomAdapter
extends BaseQuickAdapter {
    private final String F;
    private final CustomData G;
    private final boolean H;
    private final int I;
    private final int J;
    private final boolean K;
    private OperateItem L;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public ShortTvOpCustomAdapter(int var1_1, String var2_2, CustomData var3_3, BannerData var4_4, boolean var5_5) {
        Intrinsics.h(var2_2, "pageName");
        var6_6 = 0;
        var7_7 = null;
        var8_8 = 2;
        super(var1_1, null, var8_8, null);
        this.F = var2_2;
        this.G = var3_3;
        this.H = var5_5;
        var1_1 = 1;
        var9_9 = 1.4E-45f;
        if (var3_3 != null) {
            var10_10 = var3_3.getRowCount();
        } else {
            var10_10 = var1_1;
            var11_11 = var9_9;
        }
        var10_10 = RangesKt.f(var10_10, var1_1);
        var12_12 = 0;
        if (!var5_5) {
            var8_8 = 0;
            var13_13 = null;
        }
        var10_10 += var8_8;
        var5_5 = y.e();
        var8_8 = y.c();
        var14_14 = RangesKt.i((int)var5_5, var8_8);
        var5_5 = a0.b(var14_14);
        if (var3_3 != null) {
            var13_13 = var3_3.getItems();
        } else {
            var8_8 = 0;
            var13_13 = null;
        }
        var13_13 = (Collection)var13_13;
        if (var13_13 == null || (var8_8 = (int)var13_13.isEmpty()) != 0) ** GOTO lbl-1000
        if (var3_3 != null && (var13_13 = var3_3.getItems()) != null && (var13_13 = (BannerData)var13_13.get(0)) != null) {
            var7_7 = var13_13.getContent();
        }
        if (var7_7 == null || (var6_6 = var7_7.length()) == 0) {
            var12_12 = var1_1;
        } else if (var3_3 != null && (var3_3 = var3_3.getHiddenTitle()) != null) {
            var12_12 = var3_3.booleanValue();
        }
        this.K = var12_12;
        var15_15 = var10_10 * 8;
        var16_16 = (var5_5 += -12) - var15_15 + -12;
        var5_5 = 1065353216;
        var14_14 = 1.0f;
        var16_16 *= var14_14;
        var11_11 = var10_10;
        this.I = var10_10 = a0.a(var16_16 /= var11_11);
        if (var4_4 != null && (var3_3 = var4_4.getImage()) != null && (var3_3 = var3_3.getHeight()) != null) {
            var15_15 = var3_3.intValue();
        } else {
            var15_15 = var1_1;
            var16_16 = var9_9;
        }
        var16_16 = (float)var15_15 * var14_14;
        if (var4_4 != null && (var4_4 = var4_4.getImage()) != null && (var4_4 = var4_4.getWidth()) != null) {
            var1_1 = var4_4.intValue();
        }
        var9_9 = var1_1;
        var16_16 /= var9_9;
        var9_9 = var10_10;
        this.J = var1_1 = (int)(var16_16 * var9_9);
    }

    public /* synthetic */ ShortTvOpCustomAdapter(int n8, String string2, CustomData customData, BannerData bannerData, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.short_tv_op_custom_item;
        }
        this(n8, string2, customData, bannerData, bl);
    }

    private final void C1(BannerData object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "browse_custom_item";
        hashMap.put("event_type", string2);
        String string3 = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(string3, object2);
        if (object != null && (object2 = ((BannerData)object).getOps()) != null) {
            string3 = "ops";
            hashMap.put(string3, object2);
        }
        if ((object2 = this.G) != null) {
            n8 = ((CustomData)object2).getRowCount();
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string3 = "rowCount";
        hashMap.put(string3, object2);
        if (object != null) {
            i.b((BannerData)object, hashMap);
        }
        if ((object = this.L) != null) {
            i.a((OperateItem)object, hashMap);
        }
        b.a.a();
        object = hj.i.a;
        object2 = this.F;
        ((hj.i)object).D((String)object2, hashMap);
    }

    protected void B1(BaseViewHolder baseViewHolder, BannerData bannerData) {
        ShortTvOpCustomAdapter shortTvOpCustomAdapter = this;
        Object object = baseViewHolder;
        BannerData bannerData2 = bannerData;
        Intrinsics.h(baseViewHolder, "holder");
        Object object2 = "item";
        Intrinsics.h(bannerData, (String)object2);
        int n8 = this.I;
        int n9 = 10;
        if (n8 >= n9 && (n8 = this.J) >= n9) {
            n8 = baseViewHolder.getBindingAdapterPosition();
            n8 = this.getItemViewType(n8);
            this.z(baseViewHolder, n8);
            n8 = R$id.sub_operation_variable_image;
            Object object3 = object2 = baseViewHolder.getView(n8);
            object3 = (ImageView)object2;
            n8 = R$id.sub_operation_variable_item_title;
            object = (TextView)baseViewHolder.getView(n8);
            object2 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n9 = this.I;
            object2 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).height = n9 = this.J;
            n8 = this.I;
            ((TextView)object).setMaxWidth(n8);
            n8 = this.K ? 1 : 0;
            if (n8 != 0) {
                yr.b.b((View)object);
            } else {
                yr.b.e((View)object);
            }
            n8 = bannerData.getBuiltIn() ? 1 : 0;
            if (n8 != 0) {
                n0 n02 = o0.a(y0.b());
                n8 = 0;
                object2 = null;
                ShortTvOpCustomAdapter$convert$1 shortTvOpCustomAdapter$convert$1 = new ShortTvOpCustomAdapter$convert$1(bannerData2, (ImageView)object3, null);
                int n10 = 3;
                Object var13_15 = null;
                kotlinx.coroutines.i.d(n02, null, null, shortTvOpCustomAdapter$convert$1, n10, null);
            } else {
                Object object4;
                b$a b$a = as.b.a;
                Context context = this.getContext();
                object2 = bannerData.getImage();
                Object object5 = "";
                if (object2 == null || (object2 = ((Image)object2).getUrl()) == null) {
                    object2 = object5;
                }
                Object object6 = (object4 = bannerData.getImage()) != null && (object4 = ((Image)object4).getThumbnail()) != null ? object4 : object5;
                int n11 = 8120;
                object4 = null;
                Object var11_13 = null;
                object5 = object2;
                b$a.m(b$a, context, (ImageView)object3, (String)object2, 0, 0, false, (String)object6, false, false, false, false, false, 0, n11, null);
            }
            object2 = bannerData.getContent();
            ((TextView)object).setText((CharSequence)object2);
            object = this.getData();
            int n12 = object.indexOf(bannerData2);
            shortTvOpCustomAdapter.C1(bannerData2, n12);
        }
    }

    public final void D1(OperateItem operateItem) {
        Intrinsics.h(operateItem, "item");
        this.L = operateItem;
    }
}

