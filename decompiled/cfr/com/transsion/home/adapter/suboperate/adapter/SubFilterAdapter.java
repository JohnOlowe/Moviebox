/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.h;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.adapter.suboperate.adapter.SubFilterAdapter$a;
import com.transsion.home.adapter.suboperate.adapter.SubFilterAdapter$convert$1;
import com.transsion.home.adapter.suboperate.adapter.k;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SubFilterAdapter
extends BaseQuickAdapter {
    public static final SubFilterAdapter$a J;
    public static final int K = 0;
    public static final int L = 23;
    public static final int M = 3;
    public static final int N = 0;
    public static final int O = 1;
    private final Integer F;
    private final OperateItem G;
    private final int H;
    private final int I;

    static {
        SubFilterAdapter$a subFilterAdapter$a;
        J = subFilterAdapter$a = new SubFilterAdapter$a(null);
        K = 8;
    }

    public SubFilterAdapter(int n8, Integer n9, OperateItem operateItem, boolean bl) {
        float f9;
        Intrinsics.h(operateItem, "operateItem");
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = n9;
        this.G = operateItem;
        if (bl) {
            n8 = 6;
            f9 = 8.4E-45f;
        } else {
            n8 = 3;
            f9 = 4.2E-45f;
        }
        int n11 = y.e();
        int n12 = y.c();
        n11 = a0.b(Math.min(n11, n12)) + -12;
        n12 = n8 * 8;
        float f10 = (float)(n11 - n12 + -12) * 1.0f;
        f9 = n8;
        this.H = n8 = a0.a(f10 / f9);
        this.I = n8 = a0.a(40.0f);
    }

    public /* synthetic */ SubFilterAdapter(int n8, Integer n9, OperateItem operateItem, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_sub_operation_filter_item;
        }
        this(n8, n9, operateItem, bl);
    }

    public static /* synthetic */ void B1(FilterItem filterItem, SubFilterAdapter subFilterAdapter, View view) {
        SubFilterAdapter.D1(filterItem, subFilterAdapter, view);
    }

    private static final void D1(FilterItem filterItem, SubFilterAdapter subFilterAdapter, View object) {
        object = com.transsion.baselib.helper.b.a;
        Uri uri = Uri.parse(filterItem.getDeepLink());
        if ((object = ((com.transsion.baselib.helper.b)object).g(uri)) != null) {
            ak.k.o((Uri)object);
        }
        int n8 = subFilterAdapter.getData().indexOf(filterItem);
        subFilterAdapter.G1(filterItem, n8);
    }

    private final GradientDrawable E1(String object) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        int n8 = 4;
        int n9 = Color.parseColor(StringsKt.Q((String)object, "#", "#ff", false, n8, null));
        int n10 = Color.parseColor(StringsKt.Q((String)object, "#", "#ff", false, n8, null));
        int n11 = Color.parseColor(StringsKt.Q((String)object, "#", "#00", false, 4, null));
        object = new int[]{n9, n10, n11};
        gradientDrawable.setColors((int[])object);
        object = GradientDrawable.Orientation.LEFT_RIGHT;
        gradientDrawable.setOrientation((GradientDrawable.Orientation)((Object)object));
        return gradientDrawable;
    }

    private final void F1(FilterItem object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = "event_type";
        String string2 = "browse_filter";
        hashMap.put((String)object2, string2);
        if (object == null || (object = ((FilterItem)object).getTitle()) == null) {
            object = "";
        }
        hashMap.put("title", object);
        Object object3 = String.valueOf(n8);
        hashMap.put("sequence", object3);
        object = String.valueOf(this.F);
        hashMap.put("tabId", object);
        b.a(this.G, hashMap);
        object = a.a;
        object3 = SubTabFragment.u;
        object2 = this.F;
        int n9 = object2 != null ? (Integer)object2 : 1;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((a)object).e((String)object3, hashMap);
    }

    private final void G1(FilterItem object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = "event_type";
        String string2 = "click_filter";
        hashMap.put((String)object2, string2);
        if (object == null || (object = ((FilterItem)object).getTitle()) == null) {
            object = "";
        }
        hashMap.put("title", object);
        Object object3 = String.valueOf(n8);
        hashMap.put("sequence", object3);
        object = String.valueOf(this.F);
        hashMap.put("tabId", object);
        b.a(this.G, hashMap);
        object = a.a;
        object3 = SubTabFragment.u;
        object2 = this.F;
        int n9 = object2 != null ? (Integer)object2 : 1;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((a)object).f((String)object3, hashMap);
    }

    protected void C1(BaseViewHolder object, FilterItem filterItem) {
        Object object2;
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(filterItem, "item");
        int n9 = R$id.sub_operation_filter_title;
        Object object3 = (TnTextView)((BaseViewHolder)object).getView(n9);
        Object object4 = ((View)object3).getLayoutParams();
        int n10 = object4 instanceof ConstraintLayout$b;
        int n11 = 0;
        Object object5 = null;
        if (n10 != 0) {
            object4 = (ConstraintLayout$b)object4;
        } else {
            n8 = 0;
            object4 = null;
        }
        n10 = filterItem.isAll();
        int n12 = 4;
        if (n10 != 0) {
            n10 = 17;
            float f9 = 2.4E-44f;
            ((TextView)object3).setGravity(n10);
            ((View)object3).setTextAlignment(n12);
            if (object4 != null) {
                n10 = 0;
                f9 = 0.0f;
                object2 = null;
                ((ViewGroup.MarginLayoutParams)object4).setMarginStart(0);
            }
        } else {
            ((TextView)object3).setGravity(8388627);
            n10 = 5;
            float f10 = 7.0E-45f;
            ((View)object3).setTextAlignment(n10);
            if (object4 != null) {
                f10 = 8.0f;
                n10 = a0.a(f10);
                ((ViewGroup.MarginLayoutParams)object4).setMarginStart(n10);
            }
        }
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object4);
        n8 = filterItem.isAll();
        if (n8 == 0) {
            object4 = filterItem.getTitle();
            object2 = "";
            if (object4 == null) {
                object4 = object2;
            }
            ((TextView)object3).setText((CharSequence)object4);
            n8 = h.a(R$color.white_80);
            ((TextView)object3).setTextColor(n8);
            n9 = R$id.sub_operation_filter_icon;
            object3 = (ImageView)((BaseViewHolder)object).getView(n9);
            n8 = filterItem.getBuiltIn() ? 1 : 0;
            if (n8 != 0) {
                object4 = y0.b();
                n0 n02 = o0.a((CoroutineContext)object4);
                SubFilterAdapter$convert$1 subFilterAdapter$convert$1 = new SubFilterAdapter$convert$1(filterItem, (ImageView)object3, null);
                int n13 = 3;
                i.d(n02, null, null, subFilterAdapter$convert$1, n13, null);
            } else {
                object4 = f.a;
                object5 = this.getContext();
                object4 = ((f$a)object4).m((Context)object5);
                object5 = filterItem.getImage();
                if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                    object5 = object2;
                }
                object4 = ((f$b)object4).g((String)object5);
                object5 = filterItem.getImage();
                if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                    object2 = object5;
                }
                object4 = ((f$b)object4).l((String)object2);
                n10 = this.H;
                object4 = ((f$b)object4).m(n10);
                n10 = this.I;
                object4 = ((f$b)object4).c(n10);
                ((f$b)object4).d((ImageView)object3);
            }
        } else {
            n8 = R$string.all;
            ((TnTextView)object3).setTextById(n8);
            n8 = R$id.sub_operation_filter_icon;
            object4 = (ImageView)((BaseViewHolder)object).getView(n8);
            object2 = this.F;
            if (!(object2 != null && (n10 = ((Integer)object2).intValue()) == (n11 = 23) || (object2 = this.F) != null && (n10 = ((Integer)object2).intValue()) == (n11 = 3))) {
                n9 = R$mipmap.bg_op_filter_all;
                ((ImageView)object4).setImageResource(n9);
            } else {
                n10 = R$mipmap.bg_op_filter_kids;
                ((ImageView)object4).setImageResource(n10);
                ((View)object3).setVisibility(n12);
            }
        }
        object = ((RecyclerView$b0)object).itemView;
        object3 = new k(filterItem, this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        int n14 = this.getData().indexOf(filterItem);
        this.F1(filterItem, n14);
    }

    public int getItemViewType(int n8) {
        FilterItem filterItem = (FilterItem)CollectionsKt.l0(this.getData(), n8);
        int n9 = 0;
        int n10 = 1;
        if (filterItem != null && (n8 = (int)(filterItem.isAll() ? 1 : 0)) == n10) {
            n9 = n10;
        }
        return n9 ^ 1;
    }

    public BaseViewHolder z0(ViewGroup object, int n8) {
        int n9;
        Intrinsics.h(object, "parent");
        object = super.z0((ViewGroup)object, n8);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView$b0)object).itemView.getLayoutParams();
        if (n8 == 0) {
            float f9 = 40.0f;
            n8 = a0.a(f9);
        } else {
            n8 = this.H;
        }
        layoutParams.width = n8;
        ViewGroup.LayoutParams layoutParams2 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        layoutParams2.height = n9 = this.I;
        return object;
    }
}

