/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import ak.g;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubCustomAdapter$convert$1;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Image;
import ej.f;
import ej.f$a;
import ej.f$b;
import hl.d;
import hl.d$a;
import il.b;
import java.util.Collection;
import java.util.Map;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SubCustomAdapter
extends BaseQuickAdapter {
    public static final int M = 8;
    private final OperateItem F;
    private final CustomData G;
    private final int H;
    private final boolean I;
    private final int J;
    private final int K;
    private final boolean L;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public SubCustomAdapter(int var1_1, OperateItem var2_2, CustomData var3_3, BannerData var4_4, int var5_5, boolean var6_6) {
        Intrinsics.h(var2_2, "operateItem");
        var7_7 = 0;
        var8_8 = null;
        var9_9 = 2;
        super(var1_1, null, var9_9, null);
        this.F = var2_2;
        this.G = var3_3;
        this.H = var5_5;
        this.I = var6_6;
        var1_1 = 1;
        var10_10 = 1.4E-45f;
        if (var3_3 != null) {
            var11_11 = var3_3.getRowCount();
        } else {
            var11_11 = var1_1;
            var12_12 = var10_10;
        }
        var11_11 = RangesKt.f(var11_11, var1_1);
        var5_5 = 0;
        var13_13 = 0.0f;
        if (!var6_6) {
            var9_9 = 0;
            var14_14 = null;
        }
        var11_11 += var9_9;
        var6_6 = y.e();
        var9_9 = y.c();
        var15_15 = RangesKt.i((int)var6_6, var9_9);
        var6_6 = a0.b(var15_15);
        if (var3_3 != null) {
            var14_14 = var3_3.getItems();
        } else {
            var9_9 = 0;
            var14_14 = null;
        }
        var14_14 = (Collection)var14_14;
        if (var14_14 == null || (var9_9 = (int)var14_14.isEmpty()) != 0) ** GOTO lbl-1000
        if (var3_3 != null && (var14_14 = var3_3.getItems()) != null && (var14_14 = (BannerData)var14_14.get(0)) != null) {
            var8_8 = var14_14.getContent();
        }
        if (var8_8 == null || (var7_7 = var8_8.length()) == 0) {
            var5_5 = var1_1;
            var13_13 = var10_10;
        } else if (var3_3 != null && (var3_3 = var3_3.getHiddenTitle()) != null) {
            var5_5 = (int)var3_3.booleanValue();
        }
        this.L = var5_5;
        var6_6 += -12;
        var16_16 = var11_11 * 8;
        var6_6 = var6_6 - var16_16 + -24;
        var17_17 = (float)var6_6;
        var5_5 = 1065353216;
        var13_13 = 1.0f;
        var17_17 *= var13_13;
        var12_12 = var11_11;
        this.J = var11_11 = a0.a(var17_17 /= var12_12);
        if (var4_4 != null && (var3_3 = var4_4.getImage()) != null && (var3_3 = var3_3.getHeight()) != null) {
            var16_16 = var3_3.intValue();
        } else {
            var16_16 = var1_1;
            var17_17 = var10_10;
        }
        var17_17 = (float)var16_16 * var13_13;
        if (var4_4 != null && (var4_4 = var4_4.getImage()) != null && (var4_4 = var4_4.getWidth()) != null) {
            var1_1 = var4_4.intValue();
        }
        var10_10 = var1_1;
        var17_17 /= var10_10;
        var10_10 = var11_11;
        this.K = var1_1 = (int)(var17_17 * var10_10);
    }

    public /* synthetic */ SubCustomAdapter(int n8, OperateItem operateItem, CustomData customData, BannerData bannerData, int n9, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_sub_operation_variable_item;
        }
        this(n8, operateItem, customData, bannerData, n9, bl);
    }

    private final void C1(BannerData object, int n8) {
        Object object2 = g.a;
        boolean bl = ((g)object2).b();
        if (bl) {
            object2 = d.c;
            int n9 = this.H;
            OperateItem operateItem = this.F;
            ((d$a)object2).a(n9, n8, operateItem, (BannerData)object);
        } else {
            object2 = new Object();
            String string2 = "browse_custom_item";
            object2.put("event_type", string2);
            String string3 = "sequence";
            Object object3 = String.valueOf(n8);
            object2.put(string3, object3);
            object3 = this.G;
            if (object3 != null) {
                n8 = ((CustomData)object3).getRowCount();
                object3 = n8;
            } else {
                n8 = 0;
                object3 = null;
            }
            object3 = String.valueOf(object3);
            object2.put("rowCount", object3);
            n8 = this.H;
            object3 = String.valueOf(n8);
            string3 = "tabId";
            object2.put(string3, object3);
            if (object != null) {
                b.c((BannerData)object, object2);
            }
            b.a(this.F, object2);
            object = a.a;
            object3 = SubTabFragment.u;
            int n10 = this.H;
            object3 = ((SubTabFragment$a)object3).a(n10);
            ((a)object).e((String)object3, (Map)object2);
        }
    }

    protected void B1(BaseViewHolder object, BannerData bannerData) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(bannerData, (String)object2);
        int n8 = this.J;
        int n9 = 10;
        if (n8 >= n9 && (n8 = this.K) >= n9) {
            int n10;
            n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
            n8 = this.getItemViewType(n8);
            this.z((BaseViewHolder)object, n8);
            n8 = R$id.sub_operation_variable_image;
            object2 = (ImageView)((BaseViewHolder)object).getView(n8);
            n9 = R$id.sub_operation_variable_item_title;
            object = (TextView)((BaseViewHolder)object).getView(n9);
            Object object3 = ((View)object2).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).width = n10 = this.J;
            object3 = ((View)object2).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n10 = this.K;
            n9 = this.J;
            ((TextView)object).setMaxWidth(n9);
            n9 = this.L ? 1 : 0;
            if (n9 != 0) {
                c.g((View)object);
            } else {
                c.k((View)object);
            }
            n9 = bannerData.getBuiltIn() ? 1 : 0;
            if (n9 != 0) {
                n0 n02 = o0.a(y0.b());
                n9 = 0;
                object3 = null;
                SubCustomAdapter$convert$1 subCustomAdapter$convert$1 = new SubCustomAdapter$convert$1(bannerData, (ImageView)object2, null);
                int n11 = 3;
                Object var11_12 = null;
                i.d(n02, null, null, subCustomAdapter$convert$1, n11, null);
            } else {
                object3 = f.a;
                Object object4 = this.getContext();
                object3 = ((f$a)object3).m((Context)object4);
                object4 = bannerData.getImage();
                Object object5 = "";
                if (object4 == null || (object4 = ((Image)object4).getUrl()) == null) {
                    object4 = object5;
                }
                object3 = ((f$b)object3).g((String)object4);
                object4 = bannerData.getImage();
                if (object4 != null && (object4 = ((Image)object4).getThumbnail()) != null) {
                    object5 = object4;
                }
                object3 = ((f$b)object3).l((String)object5);
                n10 = R$mipmap.ic_img_placeholder;
                object3 = ((f$b)object3).i(n10);
                ((f$b)object3).d((ImageView)object2);
            }
            object2 = bannerData.getContent();
            ((TextView)object).setText((CharSequence)object2);
            object = this.getData();
            int n12 = object.indexOf(bannerData);
            this.C1(bannerData, n12);
        }
    }
}

