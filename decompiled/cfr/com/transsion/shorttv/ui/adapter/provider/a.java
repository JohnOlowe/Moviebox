/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.ShortTvItemType$a;
import com.transsion.shorttv.ui.adapter.provider.a$a;
import com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv.ui.widget.ShortTvCategoryView;
import com.transsion.shorttv.ui.widget.ShortTvOpAppointmentView;
import com.transsion.shorttv.ui.widget.ShortTvOpCustomView;
import com.transsion.shorttv.ui.widget.ShortTvOpRankingView;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseItemProvider {
    private final String e;

    public a(String string2) {
        Intrinsics.h(string2, "pageName");
        this.e = string2;
    }

    private final boolean z(View view, ShortTvItemType shortTvItemType) {
        boolean bl;
        int n8;
        if (shortTvItemType == null) {
            n8 = -1;
        } else {
            int[] nArray = a$a.a;
            n8 = shortTvItemType.ordinal();
            n8 = nArray[n8];
        }
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                n9 = 3;
                if (n8 != n9) {
                    n9 = 4;
                    if (n8 != n9) {
                        n9 = 5;
                        if (n8 != n9) {
                            bl = false;
                            view = null;
                        } else {
                            bl = view instanceof ShortTvCategoryView;
                        }
                    } else {
                        bl = view instanceof ShortTVDiscoverHeaderView;
                    }
                } else {
                    bl = view instanceof ShortTvOpRankingView;
                }
            } else {
                bl = view instanceof ShortTvOpCustomView;
            }
        } else {
            bl = view instanceof ShortTvOpAppointmentView;
        }
        return bl;
    }

    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.layout_view_container;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public void y(BaseViewHolder object, xs.a object2) {
        void var10_18;
        block19: {
            void var17_41;
            block20: {
                ShortTvOpAppointmentView shortTvOpAppointmentView;
                int n8;
                Object object3;
                Context context;
                OperateItem operateItem;
                Object object4;
                block15: {
                    ShortTvOpCustomView shortTvOpCustomView;
                    block16: {
                        ShortTvOpRankingView shortTvOpRankingView;
                        block17: {
                            ShortTVDiscoverHeaderView shortTVDiscoverHeaderView;
                            block18: {
                                Object object5;
                                boolean bl;
                                int n9;
                                int n10;
                                int n11;
                                int n12;
                                int n13;
                                block8: {
                                    void var10_15;
                                    block13: {
                                        void var17_36;
                                        block14: {
                                            ShortTvOpAppointmentView shortTvOpAppointmentView2;
                                            block9: {
                                                ShortTvOpCustomView shortTvOpCustomView2;
                                                block10: {
                                                    ShortTvOpRankingView shortTvOpRankingView2;
                                                    block11: {
                                                        ShortTVDiscoverHeaderView shortTVDiscoverHeaderView2;
                                                        block12: {
                                                            Object object6;
                                                            Intrinsics.h(object, "helper");
                                                            Intrinsics.h(object2, "item");
                                                            n13 = R$id.root;
                                                            object = (FrameLayout)((BaseViewHolder)object).getView(n13);
                                                            object4 = ((xs.a)object2).e();
                                                            if (object4 != null) {
                                                                boolean bl2;
                                                                object4 = ((xs.a)object2).e().getParent();
                                                                if (object4 != null && (bl2 = object4 instanceof ViewGroup)) {
                                                                    object4 = (ViewGroup)object4;
                                                                    View view = ((xs.a)object2).e();
                                                                    ((ViewGroup)object4).removeView(view);
                                                                }
                                                                ((ViewGroup)object).removeAllViews();
                                                                object2 = ((xs.a)object2).e();
                                                                ((ViewGroup)object).addView((View)object2);
                                                                return;
                                                            }
                                                            operateItem = ((xs.a)object2).a();
                                                            if (operateItem == null) {
                                                                return;
                                                            }
                                                            context = this.k();
                                                            object4 = ShortTvItemType.Companion;
                                                            object3 = operateItem.getType();
                                                            if (object3 == null) {
                                                                object3 = "";
                                                            }
                                                            object4 = ((ShortTvItemType$a)object4).a((String)object3);
                                                            boolean bl3 = false;
                                                            object3 = ((ViewGroup)object).getChildAt(0);
                                                            n8 = 0;
                                                            Object var10_12 = null;
                                                            n12 = 5;
                                                            n11 = 4;
                                                            n10 = 3;
                                                            n9 = 2;
                                                            bl = true;
                                                            int n14 = -1;
                                                            if (object3 == null || !(bl3 = this.z((View)object3, (ShortTvItemType)((Object)object4)))) break block8;
                                                            ((ViewGroup)object).removeAllViews();
                                                            if (object4 != null) {
                                                                object3 = a$a.a;
                                                                n13 = ((Enum)object4).ordinal();
                                                                object6 = object3[n13];
                                                            }
                                                            if (object6 == bl) break block9;
                                                            if (object6 == n9) break block10;
                                                            if (object6 == n10) break block11;
                                                            if (object6 == n11) break block12;
                                                            if (object6 == n12) {
                                                                ShortTvCategoryView shortTvCategoryView = new ShortTvCategoryView(context);
                                                            }
                                                            break block13;
                                                        }
                                                        object3 = this.e;
                                                        n8 = ((xs.a)object2).c();
                                                        boolean bl4 = ((xs.a)object2).f();
                                                        object4 = shortTVDiscoverHeaderView2;
                                                        shortTVDiscoverHeaderView2 = new ShortTVDiscoverHeaderView((String)object3, operateItem, n8, bl4, context);
                                                        break block14;
                                                    }
                                                    object3 = this.e;
                                                    n8 = ((xs.a)object2).c();
                                                    boolean bl5 = ((xs.a)object2).f();
                                                    object4 = shortTvOpRankingView2;
                                                    shortTvOpRankingView2 = new ShortTvOpRankingView((String)object3, operateItem, n8, bl5, context);
                                                    break block14;
                                                }
                                                object3 = this.e;
                                                n8 = ((xs.a)object2).c();
                                                boolean bl6 = ((xs.a)object2).f();
                                                object4 = shortTvOpCustomView2;
                                                shortTvOpCustomView2 = new ShortTvOpCustomView((String)object3, operateItem, n8, bl6, context);
                                                break block14;
                                            }
                                            object3 = this.e;
                                            n8 = ((xs.a)object2).c();
                                            boolean bl7 = ((xs.a)object2).f();
                                            object4 = shortTvOpAppointmentView2;
                                            shortTvOpAppointmentView2 = new ShortTvOpAppointmentView((String)object3, operateItem, n8, bl7, context);
                                        }
                                        void var10_14 = var17_36;
                                    }
                                    if (var10_15 == null) return;
                                    ((ViewGroup)object).addView((View)var10_15);
                                    return;
                                }
                                ((ViewGroup)object).removeAllViews();
                                if (object4 != null) {
                                    object3 = a$a.a;
                                    n13 = ((Enum)object4).ordinal();
                                    object5 = object3[n13];
                                }
                                if (object5 == bl) break block15;
                                if (object5 == n9) break block16;
                                if (object5 == n10) break block17;
                                if (object5 == n11) break block18;
                                if (object5 == n12) {
                                    ShortTvCategoryView shortTvCategoryView = new ShortTvCategoryView(context);
                                }
                                break block19;
                            }
                            object3 = this.e;
                            n8 = ((xs.a)object2).c();
                            boolean bl = ((xs.a)object2).f();
                            object4 = shortTVDiscoverHeaderView;
                            shortTVDiscoverHeaderView = new ShortTVDiscoverHeaderView((String)object3, operateItem, n8, bl, context);
                            break block20;
                        }
                        object3 = this.e;
                        n8 = ((xs.a)object2).c();
                        boolean bl = ((xs.a)object2).f();
                        object4 = shortTvOpRankingView;
                        shortTvOpRankingView = new ShortTvOpRankingView((String)object3, operateItem, n8, bl, context);
                        break block20;
                    }
                    object3 = this.e;
                    n8 = ((xs.a)object2).c();
                    boolean bl = ((xs.a)object2).f();
                    object4 = shortTvOpCustomView;
                    shortTvOpCustomView = new ShortTvOpCustomView((String)object3, operateItem, n8, bl, context);
                    break block20;
                }
                object3 = this.e;
                n8 = ((xs.a)object2).c();
                boolean bl = ((xs.a)object2).f();
                object4 = shortTvOpAppointmentView;
                shortTvOpAppointmentView = new ShortTvOpAppointmentView((String)object3, operateItem, n8, bl, context);
            }
            void var10_17 = var17_41;
        }
        if (var10_18 == null) return;
        ((ViewGroup)object).addView((View)var10_18);
    }
}

