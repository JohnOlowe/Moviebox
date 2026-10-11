/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.m;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.hisavana.sdk.common.util.n0;
import com.transsion.member.R$color;
import com.transsion.member.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.adapter.d;
import com.transsion.member.adapter.e$a;
import com.transsion.member.adapter.e$b;
import com.transsion.member.widget.StrokeLinearLayout;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import dk.a;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lg.a$a;

public final class e
extends BaseQuickAdapter {
    public static final e$a N;
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    public static final long R = 3600000L;
    public static final long S = 1000L;
    public static final int T = 12;
    private MemberPriceItem F;
    private Function4 G;
    private Function1 H;
    private int I;
    private int J;
    private List K;
    private final Map L;
    private final Map M;

    static {
        e$a e$a;
        N = e$a = new e$a(null);
        O = 8;
    }

    public e(List linkedHashMap) {
        Intrinsics.h(linkedHashMap, "dataList");
        int n8 = R$layout.item_sku_new;
        super(n8, (List)((Object)linkedHashMap));
        this.J = 1;
        this.L = linkedHashMap = new LinkedHashMap();
        this.M = linkedHashMap = new LinkedHashMap();
    }

    public static /* synthetic */ void B1(e e9, BaseViewHolder baseViewHolder, SkuPromotionItem skuPromotionItem, String string2, MemberPriceItem memberPriceItem, View view) {
        e.F1(e9, baseViewHolder, skuPromotionItem, string2, memberPriceItem, view);
    }

    public static final /* synthetic */ void C1(e e9, SkuPromotionItem skuPromotionItem) {
        e9.G1(skuPromotionItem);
    }

    public static final /* synthetic */ void D1(e e9, long l8, TextView textView) {
        e9.N1(l8, textView);
    }

    private static final void F1(e object, BaseViewHolder object2, SkuPromotionItem skuPromotionItem, String string2, MemberPriceItem memberPriceItem, View view) {
        boolean bl;
        a$a a$a = lg.a.a;
        Object object3 = "Should buy now";
        int n8 = 0;
        int n9 = 2;
        a$a.g(a$a, (String)object3, false, n9, null);
        int n10 = ((e)object).I;
        int n11 = ((RecyclerView$b0)object2).getAdapterPosition();
        ((e)object).I = n11;
        if (n10 != n11) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n10);
        }
        n11 = ((e)object).I;
        ((RecyclerView$Adapter)object).notifyItemChanged(n11);
        n11 = 1;
        if (skuPromotionItem != null) {
            n10 = n11;
        } else {
            n10 = 0;
            a$a = null;
        }
        if (n10 == 0 || !(bl = Intrinsics.c(string2 = ((e)object).M.get(string2), object3 = Boolean.TRUE))) {
            n8 = n11;
        }
        if ((object = ((e)object).G) != null) {
            if (n10 == 0 || n8) {
                skuPromotionItem = null;
            }
            object2 = n8 != 0;
            Intrinsics.e(view);
            object.invoke(memberPriceItem, skuPromotionItem, object2, view);
        }
    }

    private final void G1(SkuPromotionItem skuPromotionItem) {
        Boolean bl;
        Object object;
        boolean bl2;
        Object object2 = skuPromotionItem.getSku();
        if (object2 == null || (object2 = ((SkuPromotionSku)object2).getSkuId()) == null) {
            object2 = "";
        }
        if (!(bl2 = Intrinsics.c(object = this.M.get(object2), bl = Boolean.TRUE))) {
            return;
        }
        object = this.M;
        bl = Boolean.FALSE;
        object.put((Object)object2, (Boolean)bl);
        object2 = this.H;
        if (object2 != null) {
            object2.invoke(skuPromotionItem);
        }
    }

    private final boolean H1(TextView object, SkuPromotionItem skuPromotionItem) {
        Boolean bl;
        boolean bl2;
        Object object2;
        Object object3 = skuPromotionItem.getSku();
        if (object3 == null || (object3 = ((SkuPromotionSku)object3).getSkuId()) == null) {
            object3 = "";
        }
        if ((object2 = (CountDownTimer)this.L.get(object3)) != null) {
            ((CountDownTimer)object2).cancel();
        }
        this.L.remove(object3);
        object2 = skuPromotionItem.getPromotionContent();
        e$b e$b = null;
        int n8 = object2 != null && (object2 = ((SkuPromotionContent)object2).getCountdownHours()) != null ? RangesKt.f((Integer)object2, 0) : 12;
        Object object4 = com.transsion.member.promotion.m.a;
        long l8 = ((com.transsion.member.promotion.m)object4).a();
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 <= 0) {
            this.N1(l9, (TextView)object);
            this.G1(skuPromotionItem);
            return false;
        }
        long l11 = n8;
        long l12 = 3600000L;
        l8 += (l11 *= l12);
        l11 = System.currentTimeMillis();
        long l13 = RangesKt.g(l8 -= l11, l9);
        object2 = this.M.get(object3);
        object4 = Boolean.TRUE;
        n8 = Intrinsics.c(object2, object4) ? 1 : 0;
        object4 = this.M;
        long l14 = l13 == l9 ? 0 : (l13 < l9 ? -1 : 1);
        boolean bl3 = true;
        if (l14 > 0) {
            bl2 = bl3;
        } else {
            bl2 = false;
            bl = null;
        }
        bl = bl2;
        object4.put(object3, bl);
        this.N1(l13, (TextView)object);
        if (l14 == false) {
            if (n8 != 0 && (object = this.H) != null) {
                object.invoke(skuPromotionItem);
            }
            return false;
        }
        object2 = this.L;
        e$b = new e$b(l13, this, (TextView)object, skuPromotionItem);
        object = e$b.start();
        object2.put(object3, object);
        return bl3;
    }

    private final void N1(long l8, TextView textView) {
        l8 = (l8 + 999L) / 1000L;
        long l9 = 3600L;
        long l10 = RangesKt.j(l8 / l9, 99);
        l9 = l8 % l9;
        long l11 = 60;
        Context context = textView.getContext();
        int n8 = R$string.member_page_ends_in;
        Long l12 = l10;
        Long l13 = l9 /= l11;
        Object object = Long.valueOf(l8 %= l11);
        int n9 = 3;
        Object[] objectArray = new Object[n9];
        objectArray[0] = l12;
        int n10 = 1;
        objectArray[n10] = l13;
        objectArray[2] = object;
        object = Arrays.copyOf(objectArray, n9);
        object = String.format("%02d:%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        Object[] objectArray2 = new Object[n10];
        objectArray2[0] = object;
        object = context.getString(n8, objectArray2);
        textView.setText((CharSequence)object);
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void E1(BaseViewHolder baseViewHolder, MemberPriceItem memberPriceItem) {
        float f9;
        int n8;
        int n9;
        int n10;
        Object object;
        int n11;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        View view;
        Object object7;
        int n12;
        Object object8;
        int n13;
        Object object9;
        int n14;
        MemberPriceItem memberPriceItem2;
        BaseViewHolder baseViewHolder2;
        e e9;
        block30: {
            e9 = this;
            baseViewHolder2 = baseViewHolder;
            memberPriceItem2 = memberPriceItem;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(memberPriceItem, "item");
            n14 = R$id.price;
            object9 = (AppCompatTextView)baseViewHolder.getView(n14);
            n13 = R$id.tv_per_month_price;
            object8 = (AppCompatTextView)baseViewHolder.getView(n13);
            n12 = R$id.hot_container;
            object7 = baseViewHolder.getView(n12);
            view = object7;
            view = (LinearLayout)object7;
            n12 = R$id.tv_count_down;
            object7 = (AppCompatTextView)baseViewHolder.getView(n12);
            object6 = this.K;
            if (object6 == null) {
                boolean bl = false;
                object5 = null;
            } else {
                boolean bl;
                object6 = ((Iterable)object6).iterator();
                while (bl = object6.hasNext()) {
                    boolean bl2;
                    object4 = object5 = object6.next();
                    object4 = ((SkuPromotionItem)object5).getSku();
                    if (object4 != null) {
                        object4 = ((SkuPromotionSku)object4).getSkuId();
                    } else {
                        bl2 = false;
                        object4 = null;
                    }
                    if (!(bl2 = Intrinsics.c(object4, object3 = memberPriceItem.getSkuId()))) continue;
                    break block30;
                }
                bl = false;
                object5 = null;
            }
        }
        object6 = "";
        if (object5 == null || (object4 = ((SkuPromotionItem)object5).getSku()) == null || (object4 = ((SkuPromotionSku)object4).getSkuId()) == null) {
            object4 = object6;
        }
        object3 = lg.a.a;
        if (object5 != null && (object2 = ((SkuPromotionItem)object5).getSku()) != null) {
            object2 = ((SkuPromotionSku)object2).getSkuId();
        } else {
            n11 = 0;
            object2 = null;
        }
        Object object10 = memberPriceItem.getSkuId();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "matchedPromotion skuId -> ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append(", current item skuId -> ");
        stringBuilder.append((String)object10);
        object10 = stringBuilder.toString();
        int n15 = 4;
        object2 = "liyang";
        int n16 = 0;
        stringBuilder = null;
        a$a.f((a$a)object3, (String)object2, (String)object10, false, n15, null);
        object3 = " / Mon";
        if (object5 != null) {
            boolean bl = e9.H1((TextView)object7, (SkuPromotionItem)object5);
            object2 = memberPriceItem.getCurrencySymbol();
            Object object11 = bl ? memberPriceItem.getDiscountPrice() : memberPriceItem.getPrice();
            object10 = object11 = String.valueOf(object11);
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append((String)object11);
            object2 = stringBuilder.toString();
            object = new SpannableStringBuilder((CharSequence)object2);
            n16 = 1;
            object2 = new AbsoluteSizeSpan(14, n16 != 0);
            Object object12 = object6;
            n10 = 0;
            object6 = null;
            int n17 = 33;
            ((SpannableStringBuilder)object).setSpan(object2, 0, n16, n17);
            ((TextView)object9).setText((CharSequence)object);
            if (bl) {
                object6 = memberPriceItem.getCurrencySymbol();
                object = memberPriceItem.getPrice();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object6);
                ((StringBuilder)object3).append(object);
                object6 = ((StringBuilder)object3).toString();
            } else {
                object6 = memberPriceItem.getPriceUnit();
                if (object6 == null) {
                    n9 = 0;
                    object = null;
                    object6 = 0;
                }
                if ((n9 = ((Number)object6).intValue()) != 0) {
                    object = memberPriceItem.getCurrencySymbol();
                    object6 = object6.toString();
                    object2 = new BigDecimal((String)object6);
                    object6 = n0.a((BigDecimal)object2).toPlainString();
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append((String)object);
                    ((StringBuilder)object2).append((String)object6);
                    ((StringBuilder)object2).append((String)object3);
                    object6 = ((StringBuilder)object2).toString();
                } else {
                    n10 = 8;
                    ((View)object8).setVisibility(n10);
                    object6 = object12;
                }
            }
            ((TextView)object8).setText((CharSequence)object6);
            object6 = ((TextView)object8).getPaint();
            ((Paint)object6).setStrikeThruText(bl);
            if (bl) {
                n10 = 0;
                object6 = null;
            } else {
                n10 = 8;
            }
            view.setVisibility(n10);
            if (bl) {
                object6 = this.getContext();
                n9 = e9.J;
                n8 = 1;
                n9 = n9 == n8 ? com.tn.lib.widget.R$drawable.bg_member_basic_hot_icon : com.tn.lib.widget.R$drawable.bg_member_pro_hot_icon;
                object6 = ((Context)object6).getDrawable(n9);
                view.setBackground((Drawable)object6);
                n10 = R$id.tv_hot_content;
                object6 = (TextView)baseViewHolder2.getView(n10);
                object = memberPriceItem.getDiscountRate();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append(object);
                ((StringBuilder)object3).append("% OFF");
                object = ((StringBuilder)object3).toString();
                ((TextView)object6).setText((CharSequence)object);
                object6 = null;
                ((View)object7).setVisibility(0);
                n10 = e9.J;
                n9 = 2;
                if (n10 == n9) {
                    n10 = 1;
                } else {
                    n10 = 0;
                    object6 = null;
                }
                object = this.getContext();
                n8 = n10 != 0 ? com.tn.lib.widget.R$drawable.bg_member_pro_count_down : com.tn.lib.widget.R$drawable.bg_member_basic_count_down;
                object = ((Context)object).getDrawable(n8);
                ((View)object7).setBackground((Drawable)object);
                object = this.getContext();
                n10 = n10 != 0 ? R$color.member_pro_count_down_color : R$color.member_basic_count_down_color;
                n10 = ((Context)object).getColor(n10);
                ((TextView)object7).setTextColor(n10);
            } else {
                n10 = 8;
                ((View)object7).setVisibility(n10);
            }
            n9 = 0;
            object = null;
        } else {
            object = memberPriceItem.getCurrencySymbol();
            object2 = memberPriceItem.getPrice();
            object10 = new StringBuilder();
            ((StringBuilder)object10).append((String)object);
            ((StringBuilder)object10).append(object2);
            object = ((StringBuilder)object10).toString();
            object6 = new SpannableStringBuilder((CharSequence)object);
            int n18 = 1;
            object = new AbsoluteSizeSpan(14, n18 != 0);
            n11 = 33;
            n16 = 0;
            stringBuilder = null;
            ((SpannableStringBuilder)object6).setSpan(object, 0, n18, n11);
            ((TextView)object9).setText((CharSequence)object6);
            object6 = memberPriceItem.getPriceUnit();
            if (object6 == null) {
                object6 = 0;
            }
            object = ((TextView)object8).getPaint();
            ((Paint)object).setStrikeThruText(false);
            n9 = ((Number)object6).intValue();
            if (n9 != 0) {
                object = memberPriceItem.getCurrencySymbol();
                object6 = object6.toString();
                object2 = new BigDecimal((String)object6);
                object6 = n0.a((BigDecimal)object2).toPlainString();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append((String)object6);
                ((StringBuilder)object2).append((String)object3);
                object6 = ((StringBuilder)object2).toString();
                n9 = 0;
                object = null;
                ((View)object8).setVisibility(0);
                ((TextView)object8).setText((CharSequence)object6);
                n10 = 8;
            } else {
                n10 = 8;
                n9 = 0;
                object = null;
                ((View)object8).setVisibility(n10);
            }
            view.setVisibility(n10);
            ((View)object7).setVisibility(n10);
        }
        n8 = 24;
        n11 = 1;
        m.h((TextView)object9, 11, n8, n11, 2);
        object7 = Utils.a();
        n10 = com.tn.lib.widget.R$color.white;
        n12 = ((Context)object7).getColor(n10);
        ((TextView)object9).setTextColor(n12);
        object9 = Utils.a();
        n12 = com.tn.lib.widget.R$color.white_60;
        n14 = ((Context)object9).getColor(n12);
        ((TextView)object8).setTextColor(n14);
        n14 = R$id.title;
        object2 = object9 = baseViewHolder2.getView(n14);
        object2 = (AppCompatTextView)object9;
        object9 = memberPriceItem.getDescription();
        ((TextView)object2).setText((CharSequence)object9);
        object9 = Utils.a();
        n13 = com.tn.lib.widget.R$color.white_80;
        n14 = ((Context)object9).getColor(n13);
        ((TextView)object2).setTextColor(n14);
        n14 = R$id.sku_new_root;
        object10 = object9 = baseViewHolder2.getView(n14);
        object10 = (StrokeLinearLayout)object9;
        n14 = baseViewHolder.getAdapterPosition();
        n13 = e9.I;
        if (n14 == n13) {
            n9 = 1;
        }
        ((View)object10).setSelected(n9 != 0);
        n14 = ((View)object10).isSelected() ? 1 : 0;
        if (n14 != 0) {
            f9 = a.b(2);
            n14 = 1;
        } else {
            n14 = 1;
            n13 = a.b(n14);
            f9 = n13;
        }
        ((StrokeLinearLayout)object10).setStrokeWidth(f9);
        n13 = e9.J;
        n14 = n13 == n14 ? R$drawable.bg_sku_basic_item_selector : R$drawable.bg_sku_item_selector;
        ((View)object10).setBackgroundResource(n14);
        object9 = object;
        object8 = this;
        baseViewHolder2 = baseViewHolder;
        object7 = object5;
        object6 = object4;
        object5 = memberPriceItem;
        object = new d(this, baseViewHolder, (SkuPromotionItem)object7, (String)object4, memberPriceItem);
        ((View)object10).setOnClickListener((View.OnClickListener)object);
        n14 = view.getVisibility();
        n14 = n14 == 0 ? a.b(5) : a.b(n8);
        object8 = ((View)object2).getLayoutParams();
        boolean bl = object8 instanceof LinearLayout.LayoutParams;
        if (bl) {
            object = object8;
            object = (LinearLayout.LayoutParams)object8;
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null) {
            ((LinearLayout.LayoutParams)object).topMargin = n14;
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        }
        e9.F = memberPriceItem2;
    }

    public final void I1(Function4 function4) {
        Intrinsics.h(function4, "clickCallback");
        this.G = function4;
    }

    public final void J1(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.H = function1;
    }

    public final void K1(int n8) {
        this.I = n8;
    }

    public final void L1(int n8) {
        this.J = n8;
    }

    public final void M1(List list2) {
        this.K = list2;
    }

    public int getItemCount() {
        return this.getData().size();
    }
}

