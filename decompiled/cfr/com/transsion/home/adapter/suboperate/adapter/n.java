/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.n$a;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class n
extends BaseQuickAdapter {
    public static final n$a L;
    public static final int M = 0;
    public static final int N = 100;
    private OperateItem F;
    private final int G;
    private final boolean H;
    private final int I;
    private final int J;
    private int K;

    static {
        n$a n$a;
        L = n$a = new n$a(null);
        M = 8;
    }

    public n(int n8, OperateItem operateItem, int n9, boolean bl) {
        Intrinsics.h(operateItem, "operateItem");
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = operateItem;
        this.G = n9;
        this.H = bl;
        float f9 = 28.0f;
        this.K = n8 = a0.a(f9);
        if (bl) {
            n8 = 4;
            f9 = 5.6E-45f;
        } else {
            n8 = 3;
            f9 = 4.2E-45f;
        }
        int n11 = y.e();
        n9 = y.c();
        n11 = a0.b(RangesKt.i(n11, n9)) + -12;
        n9 = n8 * 8;
        float f10 = (float)(n11 - n9 + -24) * 1.0f;
        f9 = n8;
        this.I = n8 = a0.a(f10 / f9);
        this.J = n8 = (int)((float)n8 * 1.39f);
    }

    public /* synthetic */ n(int n8, OperateItem operateItem, int n9, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = R$layout.item_sub_post_list_card;
        }
        if ((n10 &= 8) != 0) {
            bl = false;
        }
        this(n8, operateItem, n9, bl);
    }

    private final boolean C1(BffCommonOpData object) {
        int n8;
        int n9;
        if ((object = ((BffCommonOpData)object).getPostType()) != null && (n9 = ((Integer)object).intValue()) == (n8 = 4)) {
            n9 = 1;
        } else {
            n9 = 0;
            object = null;
        }
        return n9 != 0;
    }

    private final void D1(BffCommonOpData object, int n8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "browse_post_list_item";
        hashMap.put("event_type", string2);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        n8 = this.G;
        object2 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, (String)object2);
        if (object != null) {
            b.d((BffCommonOpData)object, hashMap);
        }
        b.a(this.F, hashMap);
        object = a.a;
        object2 = SubTabFragment.u;
        int n9 = this.G;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).e((String)object2, hashMap);
    }

    protected void B1(BaseViewHolder object, BffCommonOpData object2) {
        Intrinsics.h(object, "holder");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = this.I;
        int n9 = 10;
        if (n8 >= n9 && (n8 = this.J) >= n9) {
            Object object4;
            n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
            n8 = this.P(n8);
            n9 = 100;
            Object object5 = "";
            if (n8 == n9) {
                n8 = this.J;
                n9 = this.K;
                n8 += n9;
                n9 = R$id.main_op_movie_rank_image;
                if ((object = (ImageView)((BaseViewHolder)object).getViewOrNull(n9)) != null) {
                    object2 = ((BffCommonOpData)object2).getImage();
                    Object object6 = f.a;
                    Object object7 = this.getContext();
                    object6 = ((f$a)object6).m((Context)object7);
                    if (object2 == null || (object7 = ((Cover)object2).getUrl()) == null) {
                        object7 = object5;
                    }
                    object6 = ((f$b)object6).g((String)object7);
                    if (object2 != null && (object2 = ((Cover)object2).getThumbnail()) != null) {
                        object5 = object2;
                    }
                    object2 = ((f$b)object6).l((String)object5);
                    n9 = this.I;
                    object2 = ((f$b)object2).m(n9).c(n8);
                    ((f$b)object2).d((ImageView)object);
                }
                return;
            }
            n8 = R$id.postTitle;
            object3 = (TextView)((BaseViewHolder)object).getView(n8);
            n9 = R$id.videoPlay;
            Object object8 = ((BaseViewHolder)object).getView(n9);
            int n10 = this.C1((BffCommonOpData)object2);
            if (n10 != 0) {
                n10 = 0;
                object4 = null;
            } else {
                n10 = 8;
            }
            ((View)object8).setVisibility(n10);
            n9 = R$id.postCover;
            object = (ImageView)((BaseViewHolder)object).getView(n9);
            object8 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object8).width = n10 = this.I;
            object8 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object8).height = n10 = this.J;
            n9 = this.I;
            ((TextView)object3).setMaxWidth(n9);
            object8 = ((BffCommonOpData)object2).getImage();
            object4 = f.a;
            Object object9 = this.getContext();
            object4 = ((f$a)object4).m((Context)object9);
            if (object8 == null || (object9 = ((Cover)object8).getUrl()) == null) {
                object9 = object5;
            }
            object4 = ((f$b)object4).g((String)object9);
            if (object8 != null && (object8 = ((Cover)object8).getThumbnail()) != null) {
                object5 = object8;
            }
            object8 = ((f$b)object4).l((String)object5);
            int n11 = this.I;
            object8 = ((f$b)object8).m(n11);
            n11 = this.J;
            object8 = ((f$b)object8).c(n11);
            ((f$b)object8).d((ImageView)object);
            object = ((BffCommonOpData)object2).getContent();
            ((TextView)object3).setText((CharSequence)object);
            object = this.getData();
            int n12 = object.indexOf(object2);
            this.D1((BffCommonOpData)object2, n12);
        }
    }

    public final void E1(OperateItem operateItem) {
        Intrinsics.h(operateItem, "newOperateItem");
        this.F = operateItem;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected int P(int n8) {
        boolean bl;
        Object object = (BffCommonOpData)this.f0(n8);
        int n9 = this.getItemCount() + -1;
        if (n8 != n9) return super.P(n8);
        if (object != null) {
            object = ((BffCommonOpData)object).getId();
        } else {
            bl = false;
            object = null;
        }
        String string2 = "0";
        bl = Intrinsics.c(object, string2);
        if (!bl) return super.P(n8);
        return 100;
    }

    public void onAttachedToRecyclerView(RecyclerView view) {
        int n8;
        Intrinsics.h(view, "recyclerView");
        super.onAttachedToRecyclerView((RecyclerView)view);
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n9 = R$layout.item_sub_post_list_card;
        view = layoutInflater.inflate(n9, (ViewGroup)view, false);
        int n10 = R$id.postTitle;
        view = view.findViewById(n10);
        n10 = View.MeasureSpec.makeMeasureSpec(this.I, 0x40000000);
        n9 = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(n10, n9);
        this.K = n8 = view.getMeasuredHeight();
    }

    protected BaseViewHolder y0(ViewGroup object, int n8) {
        Object object2 = "parent";
        Intrinsics.h(object, (String)object2);
        int n9 = 100;
        if (n8 == n9) {
            int n10;
            Object object3 = LayoutInflater.from(((View)object).getContext());
            n9 = R$layout.item_main_operation_movie_rank_more;
            boolean bl = false;
            ViewGroup.LayoutParams layoutParams = null;
            object = ((LayoutInflater)object3).inflate(n9, (ViewGroup)object, false);
            n8 = this.J;
            n9 = this.K;
            n8 += n9;
            n9 = R$id.main_op_movie_rank_image;
            object2 = ((View)object).findViewById(n9);
            if (object2 != null) {
                layoutParams = ((View)object2).getLayoutParams();
                layoutParams.width = n10 = this.I;
                object2 = ((View)object2).getLayoutParams();
                ((ViewGroup.LayoutParams)object2).height = n8;
            }
            if ((object2 = ((View)object).findViewById(n9 = R$id.main_op_movie_rank_more_mask)) != null) {
                layoutParams = ((View)object2).getLayoutParams();
                layoutParams.width = n10 = this.I;
                object2 = ((View)object2).getLayoutParams();
                ((ViewGroup.LayoutParams)object2).height = n8;
            }
            Intrinsics.e(object);
            object3 = new BaseViewHolder((View)object);
            return object3;
        }
        Object object4 = (ImageView)((BaseViewHolder)(object = super.y0((ViewGroup)object, n8))).getViewOrNull(n8 = R$id.postCover);
        if (object4 != null) {
            int n11;
            object2 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n11 = this.I;
            object4 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object4).height = n9 = this.J;
        }
        return object;
    }
}

