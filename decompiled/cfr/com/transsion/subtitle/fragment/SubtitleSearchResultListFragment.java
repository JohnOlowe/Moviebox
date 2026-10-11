/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.view.DefaultView$ModelStyle;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.adapter.c;
import com.transsion.subtitle.bean.SubtitleSearchListBean;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment$a;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment$b;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment$c;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment$d;
import com.transsion.subtitle.fragment.i;
import com.transsion.subtitle.fragment.j;
import com.transsion.subtitle.fragment.k;
import com.transsion.subtitle.fragment.l;
import com.transsion.subtitle.fragment.m;
import com.transsion.subtitle.fragment.n;
import com.transsion.subtitle.fragment.o;
import com.transsion.subtitle.fragment.p;
import com.transsion.subtitle.fragment.q;
import com.transsion.subtitle.fragment.r;
import com.transsion.subtitle.fragment.s;
import com.transsion.subtitle.h;
import com.transsion.subtitle.h$a;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.view.SubtitleDialogLoadMoreView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import fu.b;
import hu.c$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;
import r6.f;
import uh.b$a;

public final class SubtitleSearchResultListFragment
extends LazyFragment
implements a,
hu.c {
    public static final SubtitleSearchResultListFragment$a r;
    private SubtitleDownloadViewModel a;
    private c b;
    private String c = "1";
    private String d;
    private i e;
    private String f = "";
    private List g;
    private DownloadBean h;
    private String i;
    private SubtitleLanguageMapBean j;
    private eu.a k;
    private Map l;
    private int m;
    private Function1 n;
    private Function0 o;
    private boolean p;
    private boolean q;

    static {
        SubtitleSearchResultListFragment$a subtitleSearchResultListFragment$a;
        r = subtitleSearchResultListFragment$a = new SubtitleSearchResultListFragment$a(null);
    }

    public SubtitleSearchResultListFragment() {
        Cloneable cloneable;
        this.g = cloneable = new Cloneable();
        this.l = cloneable;
        this.m = -1;
        this.q = true;
    }

    private static final void A0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, DefaultView defaultView, View view) {
        subtitleSearchResultListFragment.W0(true);
        subtitleSearchResultListFragment.loadData();
        defaultView.setVisibility(8);
    }

    private static final void B0(DefaultView object, View view) {
        object = Result.Companion;
        NetworkUtils.v();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
    }

    private final View C0(Context context) {
        int n8 = R$string.subtitle_load_failed;
        String string2 = context.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return SubtitleSearchResultListFragment.z0(this, context, string2, false, 4, null);
    }

    private final View D0(Context context) {
        int n8 = com.tn.lib.widget.R$string.no_network_title;
        String string2 = context.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return this.y0(context, string2, true);
    }

    /*
     * Unable to fully structure code
     */
    private final List F0(List var1_1) {
        block31: {
            var2_2 = this;
            if (var1_1 == null) {
                var3_3 = new ArrayList<E>();
                return var3_3;
            }
            var3_4 = new ArrayList<Object>();
            var4_5 = this.h;
            if (var4_5 != null) {
                var4_5 = var4_5.getSubjectId();
            } else {
                var5_6 = 0;
                var4_5 = null;
            }
            if (var4_5 == null || (var5_6 = var4_5.length()) == 0) ** GOTO lbl21
            var4_5 = var2_2.h;
            if (var4_5 != null) {
                var4_5 = var4_5.getSubjectId();
            } else {
                while (true) {
                    var5_6 = 0;
                    var4_5 = null;
                    break block31;
                    break;
                }
lbl21:
                // 1 sources

                if ((var4_5 = var2_2.h) == null) ** continue;
                var4_5 = var4_5.getResourceId();
            }
        }
        var6_7 = var2_2.a;
        var7_8 = var6_7 != null && (var6_7 = var6_7.m()) != null ? (var6_7 = (Map)var6_7.f()) : null;
        var6_7 = var2_2.h;
        var8_9 = 2;
        var9_10 = 2.8E-45f;
        var10_11 = 1;
        var11_12 = 1.4E-45f;
        if (var6_7 != null && (var12_13 = var6_7.isUGCVideo()) == var10_11) {
            var12_13 = 4;
            var13_14 = 5.6E-45f;
            var14_15 = var12_13;
        } else {
            var6_7 = var2_2.h;
            var14_15 = var6_7 != null && (var12_13 = (int)var6_7.isStream()) == var10_11 ? var8_9 : var10_11;
        }
        var6_7 = var1_1;
        var6_7 = var1_1;
        var15_16 = var6_7.iterator();
        while ((var12_13 = (int)var15_16.hasNext()) != 0) {
            block32: {
                var16_17 = var6_7 = var15_16.next();
                var16_17 = (SubtitleItem)var6_7;
                var6_7 = var16_17.getId();
                var17_18 = "";
                var18_19 = var6_7 == null ? var17_18 : var6_7;
                var6_7 = var2_2.h;
                if (var6_7 != null && (var6_7 = var6_7.getSubtitleResId()) != null) lbl-1000:
                // 2 sources

                {
                    while (true) {
                        var19_20 = var6_7;
                        break;
                    }
                } else {
                    var6_7 = var2_2.h;
                    if (var6_7 != null) {
                        var6_7 = var6_7.getPostIdNotNull();
                        ** continue;
                    }
                    var19_20 = var17_18;
                }
                var6_7 = var2_2.h;
                if (var6_7 != null && (var12_13 = (int)var6_7.isOutside()) == var10_11) {
                    var6_7 = var2_2.h;
                    if (var6_7 != null) {
                        var6_7 = var6_7.getPostIdNotNull();
lbl62:
                        // 3 sources

                        while (true) {
                            var20_21 = var6_7;
                            break block32;
                            break;
                        }
                    }
                    while (true) {
                        var20_21 = null;
                        break block32;
                        break;
                    }
                }
                var6_7 = var2_2.h;
                if (var6_7 != null && (var6_7 = var6_7.getPostId()) != null) ** GOTO lbl62
                if ((var6_7 = var2_2.h) == null) ** continue;
                var6_7 = var6_7.getResourceId();
                ** continue;
            }
            var6_7 = var16_17.getUrl();
            var21_22 = var6_7 == null ? var17_18 : var6_7;
            if (var7_8 == null || (var12_13 = (int)var7_8.containsKey(var6_7 = var16_17.getId())) != var10_11) ** GOTO lbl-1000
            var6_7 = var16_17.getId();
            if ((var6_7 = (eu.a)var7_8.get(var6_7)) != null && (var6_7 = var6_7.b()) != null && (var6_7 = var6_7.getPath()) != null) {
                var22_23 = var6_7;
            } else lbl-1000:
            // 2 sources

            {
                var22_23 = var17_18;
            }
            var23_24 = var16_17.getLan();
            var6_7 = var16_17.getLanName();
            var24_25 = var6_7 == null ? var17_18 : var6_7;
            var25_26 = var16_17.getName();
            var26_27 = var16_17.getSize();
            var6_7 = var16_17.getEpisode();
            var27_28 = var6_7 != null ? (var12_13 = var6_7.intValue()) : 0;
            var6_7 = var16_17.getSeason();
            var28_29 = var6_7 != null ? (var12_13 = var6_7.intValue()) : 0;
            var6_7 = var2_2.h;
            if (var6_7 != null && (var6_7 = var6_7.getSubjectName()) != null) {
                while (true) {
                    var29_30 = var6_7;
                    break;
                }
            } else {
                var6_7 = var2_2.h;
                if (var6_7 != null) {
                    var6_7 = var6_7.getName();
                } else {
                    var12_13 = 0;
                    var13_14 = 0.0f;
                    var6_7 = null;
                }
                if (var6_7 != null) ** continue;
                var29_30 = var17_18;
            }
            if (var7_8 == null || (var12_13 = (int)var7_8.containsKey(var6_7 = var16_17.getId())) != var10_11) ** GOTO lbl-1000
            var6_7 = var16_17.getId();
            if ((var6_7 = (eu.a)var7_8.get(var6_7)) != null && (var6_7 = var6_7.b()) != null) {
                var30_31 = var12_13 = var6_7.getStatus();
            } else lbl-1000:
            // 2 sources

            {
                var30_31 = 0;
            }
            var6_7 = var16_17.getType();
            var31_32 = var6_7 != null ? (var12_13 = var6_7.intValue()) : var8_9;
            var6_7 = var2_2.h;
            var32_33 = var6_7 != null ? (var6_7 = var6_7.getUgcVideoId()) : null;
            var6_7 = var2_2.h;
            var33_34 = var6_7 != null ? (var6_7 = var6_7.getUgcVideoCollectionId()) : null;
            var6_7 = var2_2.h;
            var34_35 = var6_7 != null ? (var6_7 = var6_7.getOps()) : null;
            var6_7 = var17_18;
            var35_36 = 7635328;
            var36_37 = var17_18;
            var17_18 = var18_19;
            var37_38 = var14_15;
            var10_11 = var31_32;
            var38_39 = var7_8;
            var7_8 = var20_21;
            var20_21 = var25_26;
            var25_26 = var4_5;
            var39_40 = var32_33;
            var32_33 = var33_34;
            var33_34 = var34_35;
            var6_7((String)var18_19, var14_15, (String)var19_20, var23_24, (String)var24_25, (String)var21_22, var26_27, null, null, var31_32, (String)var7_8, (String)var20_21, (String)var4_5, var27_28, var28_29, 0, (String)var29_30, var30_31, null, (String)var22_23, null, null, 0, (String)var39_40, (String)var32_33, (String)var34_35, var35_36, null);
            var6_7 = new eu.a((SubtitleDownloadTable)var36_37);
            var40_41 = var16_17.isOpenSubNewApi();
            if (var40_41) {
                var36_37 = var16_17.getFileId();
                var6_7.i((String)var36_37);
                var40_41 = true;
                var41_42 = 1.4E-45f;
                var6_7.j(var40_41);
            } else {
                var40_41 = true;
                var41_42 = 1.4E-45f;
            }
            var17_18 = var6_7.b().getId();
            var18_19 = var2_2.h;
            if (var18_19 != null) {
                var18_19 = var18_19.getSubtitleSelectId();
            } else {
                var37_38 = 0;
                var18_19 = null;
            }
            var42_43 = Intrinsics.c(var17_18, var18_19);
            var6_7.l(var42_43);
            var42_43 = var6_7.f();
            if (var42_43) {
                var17_18 = var2_2.l;
                var37_38 = -1;
                var18_19 = var37_38;
                var17_18.put(var6_7, var18_19);
            }
            var3_4.add(var6_7);
            var10_11 = (int)var40_41;
            var11_12 = var41_42;
            var7_8 = var38_39;
        }
        return var3_4;
    }

    private static final void G0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        subtitleSearchResultListFragment.K0();
    }

    private static final void H0(SubtitleSearchResultListFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.subtitle.bean.VideoSubtitleBean");
        object2 = (eu.a)object2;
        object3 = ((eu.a)object2).b();
        int n9 = ((SubtitleDownloadTable)object3).getStatus();
        int n10 = 2;
        if (n9 == n10) {
            return;
        }
        n9 = ((eu.a)object2).d() ? 1 : 0;
        if (n9 == 0 && (n9 = (int)(((SubtitleSearchResultListFragment)object).p ? 1 : 0)) != 0) {
            object = uh.b.a;
            int n11 = R$string.subtitle_is_downloading;
            ((b$a)object).d(n11);
            return;
        }
        n9 = ((eu.a)object2).f() ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        ((eu.a)object2).l(true);
        n9 = ((SubtitleSearchResultListFragment)object).m;
        if (n9 != n8) {
            Object object4;
            Object object5;
            boolean bl;
            object3 = ((SubtitleSearchResultListFragment)object).k;
            if (object3 != null) {
                bl = false;
                object5 = null;
                ((eu.a)object3).l(false);
            }
            if ((n9 = ((SubtitleSearchResultListFragment)object).m) >= 0 && (object5 = ((SubtitleSearchResultListFragment)object).b) != null) {
                object4 = ((SubtitleSearchResultListFragment)object).k;
                ((RecyclerView$Adapter)object5).notifyItemChanged(n9, object4);
            }
            if ((object3 = ((SubtitleSearchResultListFragment)object).d) == null) {
                object3 = "";
            }
            ((eu.a)object2).k((String)object3);
            ((SubtitleSearchResultListFragment)object).k = object2;
            ((SubtitleSearchResultListFragment)object).m = n8;
            object3 = ((SubtitleSearchResultListFragment)object).b;
            if (object3 != null) {
                ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object2);
            }
            object3 = lg.a.a;
            object5 = ((eu.a)object2).b().getName();
            int bl2 = ((eu.a)object2).b().getStatus();
            CharSequence charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("select item = ");
            ((StringBuilder)charSequence).append((String)object5);
            ((StringBuilder)charSequence).append(", position = ");
            ((StringBuilder)charSequence).append(n8);
            ((StringBuilder)charSequence).append("\uff0c status:");
            ((StringBuilder)charSequence).append(bl2);
            charSequence = ((StringBuilder)charSequence).toString();
            int n11 = 4;
            object4 = "ORSubtitle_search";
            object5 = object3;
            a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n11, null);
            bl = ((eu.a)object2).d();
            if (bl) {
                object = ((SubtitleSearchResultListFragment)object).n;
                if (object != null) {
                    object.invoke(object2);
                }
            } else {
                ((eu.a)object2).b().setStatus(n10);
                string2 = ((eu.a)object2).b().getId();
                object5 = ((eu.a)object2).b().getName();
                boolean bl3 = ((eu.a)object2).e();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("itemClick, resourceId:");
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append(", name:");
                ((StringBuilder)charSequence).append((String)object5);
                ((StringBuilder)charSequence).append(" index:");
                ((StringBuilder)charSequence).append(n8);
                ((StringBuilder)charSequence).append(", isOpenSubNewApi:");
                ((StringBuilder)charSequence).append(bl3);
                string2 = ((StringBuilder)charSequence).toString();
                charSequence = new String[]{string2};
                n11 = 4;
                object4 = "ORSubtitle_search";
                object5 = object3;
                a$a.r((a$a)object3, (String)object4, (String[])charSequence, false, n11, null);
                object3 = n8;
                Map map2 = ((SubtitleSearchResultListFragment)object).l;
                map2.put(object2, object3);
                super.x0((eu.a)object2);
            }
        } else {
            ((SubtitleSearchResultListFragment)object).m = -1;
            boolean bl = false;
            object2 = null;
            ((SubtitleSearchResultListFragment)object).k = null;
        }
    }

    private static final Unit I0(SubtitleSearchResultListFragment object, SubtitleSearchListBean object2) {
        int n8;
        boolean bl = false;
        ((SubtitleSearchResultListFragment)object).W0(false);
        Object object3 = ((SubtitleSearchResultListFragment)object).o;
        if (object3 != null) {
            object3.invoke();
        }
        int n9 = 2;
        int n10 = 1;
        n8 = object2 != null && (n8 = ((SubtitleSearchListBean)object2).getSearchType()) == n9 ? n10 : 0;
        ((SubtitleSearchResultListFragment)object).q = n8;
        if (object2 != null && (n8 = (int)(((SubtitleSearchListBean)object2).isRefresh() ? 1 : 0)) == n10) {
            n9 = ((SubtitleSearchListBean)object2).getSearchType();
            ((SubtitleSearchResultListFragment)object).R0(n10 != 0, n9);
        } else {
            ((SubtitleSearchResultListFragment)object).R0(false, n9);
        }
        if (object2 == null) {
            int n11;
            object2 = ((SubtitleSearchResultListFragment)object).b;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n11 = object2.size()) == 0) {
                object2 = nh.m.a;
                n11 = ((nh.m)object2).e() ? 1 : 0;
                if (n11 != 0) {
                    super.V0();
                } else {
                    super.X0();
                }
            } else {
                object2 = ((SubtitleSearchResultListFragment)object).b;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n11 = (int)(((f)object2).r() ? 1 : 0)) == n10 && (object2 = ((SubtitleSearchResultListFragment)object).b) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((f)object2).v();
                }
                if ((object = ((SubtitleSearchResultListFragment)object).b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    n11 = 0;
                    object2 = null;
                    r6.f.u((f)object, false, n10, null);
                }
            }
            return Unit.a;
        }
        object3 = ((SubtitleSearchListBean)object2).getPager();
        if (object3 == null || (object3 = ((Pager)object3).getNextPage()) == null) {
            object3 = "1";
        }
        ((SubtitleSearchResultListFragment)object).c = object3;
        object3 = ((SubtitleSearchListBean)object2).getItems();
        object3 = super.F0((List)object3);
        if ((object2 = ((SubtitleSearchListBean)object2).getPager()) != null && (object2 = ((Pager)object2).getHasMore()) != null) {
            bl = (Boolean)object2;
        }
        super.Z0((List)object3, bl);
        return Unit.a;
    }

    private static final Unit J0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, eu.a a9) {
        if (a9 != null) {
            int n8;
            Object object = a9.b().getUrl();
            if (object != null && (n8 = object.length()) != 0) {
                subtitleSearchResultListFragment.x0(a9);
            } else {
                object = a9.b();
                int n9 = 6;
                ((SubtitleDownloadTable)object).setStatus(n9);
                subtitleSearchResultListFragment.Y0(a9);
            }
        }
        return Unit.a;
    }

    private final void K0() {
        int n8;
        int n9;
        boolean n92 = this.q;
        if (n92) {
            return;
        }
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (n9 = ((f)object).r()) == (n8 = 1)) {
            return;
        }
        object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
            if ((object = (b)this.getMViewBinding()) != null && (object = ((b)object).d) != null) {
                n n10 = new n(this);
                long l8 = 300L;
                ((View)object).postDelayed(n10, l8);
            }
        } else {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            object = (b)this.getMViewBinding();
            if (object != null && (object = ((b)object).d) != null) {
                o o8 = new o(this);
                long l9 = 500L;
                ((View)object).postDelayed(o8, l9);
            }
        }
    }

    private static final void L0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        subtitleSearchResultListFragment.loadMore();
    }

    private static final void M0(SubtitleSearchResultListFragment object) {
        object = ((SubtitleSearchResultListFragment)object).b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void N0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable object) {
        block5: {
            String string2;
            String string3;
            Object object2;
            Object object3;
            Object object4;
            block6: {
                boolean bl2;
                block4: {
                    boolean bl;
                    object4 = subtitleSearchResultListFragment.b;
                    if (object4 == null || (object4 = ((BaseQuickAdapter)object4).getData()) == null) break block5;
                    object4 = ((Iterable)object4).iterator();
                    do {
                        bl2 = object4.hasNext();
                        string2 = null;
                        if (!bl2) break block4;
                        object3 = object2 = object4.next();
                    } while (!(bl = Intrinsics.c(object3 = ((eu.a)object2).b().getId(), string3 = ((SubtitleDownloadTable)object).getId())));
                    break block6;
                }
                bl2 = false;
                object2 = null;
            }
            object2 = (eu.a)object2;
            if (object2 != null) {
                boolean bl;
                ((eu.a)object2).h((SubtitleDownloadTable)object);
                object = lg.a.a;
                object4 = com.transsion.baselib.report.a.a.a();
                object3 = subtitleSearchResultListFragment.h;
                if (object3 != null) {
                    string2 = ((DownloadBean)object3).getTotalTitleName();
                }
                object3 = ((eu.a)object2).b();
                int n8 = ((SubtitleDownloadTable)object3).getType();
                string3 = ((eu.a)object2).b().getSubtitleName();
                String string4 = ((eu.a)object2).b().getLan();
                StringBuilder stringBuilder = new StringBuilder();
                String string5 = "\u641c\u7d22\u5b57\u5e55\u4e0b\u8f7d\u6210\u529f\uff0cname = ";
                stringBuilder.append(string5);
                stringBuilder.append(string2);
                stringBuilder.append(", subtype = ");
                stringBuilder.append(n8);
                stringBuilder.append(", download subtitleName = ");
                stringBuilder.append(string3);
                stringBuilder.append(", lan = ");
                stringBuilder.append(string4);
                stringBuilder.append("~");
                string2 = stringBuilder.toString();
                boolean bl2 = true;
                ((a$a)object).c((String)object4, string2, bl2);
                object = subtitleSearchResultListFragment.b;
                Intrinsics.e(object);
                object = ((BaseQuickAdapter)object).getData();
                int n9 = object.indexOf(object2);
                int n10 = subtitleSearchResultListFragment.m;
                if (n9 != n10) {
                    bl = false;
                    object3 = null;
                }
                ((eu.a)object2).l(bl);
                subtitleSearchResultListFragment.Y0((eu.a)object2);
            }
        }
    }

    private static final void O0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable object) {
        subtitleSearchResultListFragment.m = -1;
        String string2 = null;
        subtitleSearchResultListFragment.k = null;
        Object object2 = subtitleSearchResultListFragment.b;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            String string3;
            Object object3;
            Object object4;
            block4: {
                boolean bl2;
                object2 = ((Iterable)object2).iterator();
                while (bl2 = object2.hasNext()) {
                    object3 = object4 = object2.next();
                    object3 = ((eu.a)object4).b().getId();
                    boolean bl = Intrinsics.c(object3, string3 = ((SubtitleDownloadTable)object).getId());
                    if (!bl) continue;
                    break block4;
                }
                bl2 = false;
                object4 = null;
            }
            object4 = (eu.a)object4;
            if (object4 != null) {
                ((eu.a)object4).h((SubtitleDownloadTable)object);
                object = lg.a.a;
                object2 = com.transsion.baselib.report.a.a.a();
                object3 = subtitleSearchResultListFragment.h;
                if (object3 != null) {
                    string2 = ((DownloadBean)object3).getTotalTitleName();
                }
                object3 = ((eu.a)object4).b();
                int n8 = ((SubtitleDownloadTable)object3).getType();
                string3 = ((eu.a)object4).b().getSubtitleName();
                String string4 = ((eu.a)object4).b().getLan();
                String string5 = ((eu.a)object4).b().getUrl();
                StringBuilder stringBuilder = new StringBuilder();
                String string6 = "\u641c\u7d22\u5b57\u5e55\u4e0b\u8f7d\u5931\u8d25TnT\uff0cname = ";
                stringBuilder.append(string6);
                stringBuilder.append(string2);
                stringBuilder.append(", subtype = ");
                stringBuilder.append(n8);
                stringBuilder.append(", download subtitleName = ");
                stringBuilder.append(string3);
                stringBuilder.append(", lan = ");
                stringBuilder.append(string4);
                stringBuilder.append("~ , url\uff1a");
                stringBuilder.append(string5);
                string2 = stringBuilder.toString();
                boolean bl = true;
                ((a$a)object).x((String)object2, string2, bl);
                subtitleSearchResultListFragment.Y0((eu.a)object4);
            }
        }
    }

    private final void P0() {
        boolean bl;
        Object object;
        this.c = "1";
        Object object2 = this.b;
        if (object2 != null) {
            object = CollectionsKt.l();
            ((BaseQuickAdapter)object2).n1((Collection)object);
        }
        if (!(bl = ((nh.m)(object2 = nh.m.a)).e())) {
            this.X0();
        } else {
            bl = true;
            this.W0(bl);
            object = this.a;
            if (object != null) {
                i i8 = this.e;
                String string2 = this.f;
                List list2 = this.g;
                DownloadBean downloadBean = this.h;
                String string3 = this.c;
                int n8 = 32;
                SubtitleDownloadViewModel.u((SubtitleDownloadViewModel)object, i8, string2, list2, downloadBean, string3, 0, n8, null);
            }
        }
    }

    private final void R0(boolean n8, int n9) {
        Object object;
        DownloadBean downloadBean;
        String string2 = this.d;
        if (string2 != null && (downloadBean = this.h) != null && (object = this.j) != null && (object = ((SubtitleLanguageMapBean)object).getLan()) != null) {
            LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
            Object object2 = n8 != 0 ? "1" : "0";
            String string3 = "result";
            linkedHashMap.put(string3, object2);
            String string4 = String.valueOf(n9);
            linkedHashMap.put("type", string4);
            linkedHashMap.put("lan", object);
            object2 = downloadBean.getResourceId();
            string4 = "";
            if (object2 == null) {
                object2 = string4;
            }
            object = "resource_id";
            linkedHashMap.put(object, object2);
            object2 = downloadBean.getSubjectId();
            if (object2 != null) {
                string4 = object2;
            }
            object2 = "subject_id";
            linkedHashMap.put(object2, string4);
            n8 = downloadBean.getEp();
            if (n8 > 0) {
                n8 = downloadBean.getEp();
                object2 = String.valueOf(n8);
                string4 = "ep";
                linkedHashMap.put(string4, object2);
            }
            if ((n8 = downloadBean.getSe()) > 0) {
                n8 = downloadBean.getSe();
                object2 = String.valueOf(n8);
                string4 = "se";
                linkedHashMap.put(string4, object2);
            }
            object2 = hj.i.a;
            string4 = "subtitle_search";
            ((hj.i)object2).s(string2, string4, linkedHashMap);
        }
    }

    private final void S0(DownloadBean object, SubtitleLanguageMapBean subtitleLanguageMapBean, String string2) {
        this.h = object;
        this.i = string2;
        if (subtitleLanguageMapBean != null) {
            this.j = subtitleLanguageMapBean;
            this.f = object = subtitleLanguageMapBean.getLan();
            object = this.g;
            object.add(subtitleLanguageMapBean);
        }
    }

    private final void V0() {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "ORSubtitle_search";
        String string3 = "showFail~";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        this.W0(false);
        object2 = this.b;
        if (object2 != null) {
            object = this.C0((Context)object);
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private final void W0(boolean n8) {
        Object object = (b)this.getMViewBinding();
        if (object != null && (object = ((b)object).c) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    private final void X0() {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "ORSubtitle_search";
        String string3 = "showNotNet~";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        this.W0(false);
        object2 = this.b;
        if (object2 != null) {
            object = this.D0((Context)object);
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private final void Y0(eu.a a9) {
        c c9;
        boolean bl;
        int n8;
        Object object = this.b;
        if (object != null && (n8 = (object = ((BaseQuickAdapter)object).getData()).indexOf(a9)) >= 0 && (bl = this.isAdded()) && (c9 = this.b) != null) {
            c9.notifyItemChanged(n8, a9);
        }
    }

    private final void Z0(List object, boolean bl) {
        block24: {
            boolean bl2;
            Object object2;
            int n8;
            block23: {
                int n9;
                boolean n92 = object.isEmpty();
                n8 = 1;
                if (n92) {
                    int n11;
                    object = this.b;
                    if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n11 = object.size()) == 0) {
                        object = nh.m.a;
                        n11 = ((nh.m)object).e() ? 1 : 0;
                        if (n11 != 0) {
                            this.showEmpty();
                        } else {
                            this.X0();
                        }
                    }
                    if ((object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        r6.f.u((f)object, false, n8, null);
                    }
                    return;
                }
                object2 = this.b;
                if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null || (n9 = object2.isEmpty()) != n8) break block23;
                object2 = this.b;
                if (object2 != null) {
                    object = (Collection)object;
                    ((BaseQuickAdapter)object2).n1((Collection)object);
                }
                if (bl) {
                    int n12;
                    object = this.b;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (n12 = ((f)object).r()) == n8 && (object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        ((f)object).s();
                    }
                } else {
                    object = this.b;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        r6.f.u((f)object, false, n8, null);
                    }
                }
                break block24;
            }
            object2 = this.b;
            if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                object2 = CollectionsKt.l();
            }
            object = (Iterable)object;
            ArrayList arrayList = new ArrayList();
            object = object.iterator();
            block0: while (bl2 = object.hasNext()) {
                Object e9;
                block26: {
                    Object object3;
                    boolean bl3;
                    Object object4;
                    Object object5;
                    block25: {
                        e9 = object.next();
                        object5 = e9;
                        object5 = (eu.a)e9;
                        object4 = object2;
                        object4 = (Iterable)object2;
                        bl3 = object4 instanceof Collection;
                        if (!bl3) break block25;
                        object3 = object4;
                        object3 = (Collection)object4;
                        bl3 = object3.isEmpty();
                        if (bl3) break block26;
                    }
                    object4 = ((Iterable)object4).iterator();
                    while (bl3 = object4.hasNext()) {
                        object3 = (eu.a)object4.next();
                        String string2 = ((eu.a)object5).b().getUrl();
                        bl3 = Intrinsics.c(string2, object3 = ((eu.a)object3).b().getUrl());
                        if (!bl3) continue;
                        continue block0;
                    }
                }
                arrayList.add(e9);
            }
            int n10 = arrayList.isEmpty();
            if (n10 != 0) {
                a$a.f(lg.a.a, "ORSubtitle_search", "\u5168\u90e8\u53bb\u91cd\u4e86~", false, 4, null);
                return;
            }
            object = this.b;
            if (object != null) {
                ((BaseQuickAdapter)object).q(arrayList);
            }
            if (bl) {
                object = this.b;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (n10 = ((f)object).r()) == n8 && (object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).s();
                }
            } else {
                object = this.b;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    r6.f.u((f)object, false, n8, null);
                }
            }
        }
    }

    private final View getEmptyView(Context context) {
        int n8 = R$string.subtitle_no_subtitles_found;
        String string2 = context.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return SubtitleSearchResultListFragment.z0(this, context, string2, false, 4, null);
    }

    public static /* synthetic */ void k0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, DefaultView defaultView, View view) {
        SubtitleSearchResultListFragment.A0(subtitleSearchResultListFragment, defaultView, view);
    }

    public static /* synthetic */ void l0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        SubtitleSearchResultListFragment.M0(subtitleSearchResultListFragment);
    }

    private final void loadData() {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (!bl) {
            this.X0();
        } else {
            SubtitleDownloadViewModel subtitleDownloadViewModel = this.a;
            if (subtitleDownloadViewModel != null) {
                i i8 = this.e;
                String string2 = this.f;
                List list2 = this.g;
                DownloadBean downloadBean = this.h;
                String string3 = this.c;
                int n8 = 32;
                SubtitleDownloadViewModel.u(subtitleDownloadViewModel, i8, string2, list2, downloadBean, string3, 0, n8, null);
            }
        }
    }

    private final void loadMore() {
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.a;
        if (subtitleDownloadViewModel != null) {
            i i8 = this.e;
            String string2 = this.f;
            List list2 = this.g;
            DownloadBean downloadBean = this.h;
            String string3 = this.c;
            int n8 = 32;
            SubtitleDownloadViewModel.u(subtitleDownloadViewModel, i8, string2, list2, downloadBean, string3, 0, n8, null);
        }
    }

    public static /* synthetic */ void m0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        SubtitleSearchResultListFragment.N0(subtitleSearchResultListFragment, subtitleDownloadTable);
    }

    public static /* synthetic */ void n0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        SubtitleSearchResultListFragment.G0(subtitleSearchResultListFragment);
    }

    public static /* synthetic */ void o0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        SubtitleSearchResultListFragment.L0(subtitleSearchResultListFragment);
    }

    public static /* synthetic */ Unit p0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, eu.a a9) {
        return SubtitleSearchResultListFragment.J0(subtitleSearchResultListFragment, a9);
    }

    public static /* synthetic */ void q0(DefaultView defaultView, View view) {
        SubtitleSearchResultListFragment.B0(defaultView, view);
    }

    public static /* synthetic */ Unit r0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleSearchListBean subtitleSearchListBean) {
        return SubtitleSearchResultListFragment.I0(subtitleSearchResultListFragment, subtitleSearchListBean);
    }

    public static /* synthetic */ void s0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubtitleSearchResultListFragment.H0(subtitleSearchResultListFragment, baseQuickAdapter, view, n8);
    }

    private final void showEmpty() {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "ORSubtitle_search";
        String string3 = "showEmpty~";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        this.W0(false);
        object2 = this.b;
        if (object2 != null) {
            object = this.getEmptyView((Context)object);
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    public static /* synthetic */ void t0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        SubtitleSearchResultListFragment.O0(subtitleSearchResultListFragment, subtitleDownloadTable);
    }

    public static final /* synthetic */ void u0(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        subtitleSearchResultListFragment.K0();
    }

    public static final /* synthetic */ void v0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, DownloadBean downloadBean, SubtitleLanguageMapBean subtitleLanguageMapBean, String string2) {
        subtitleSearchResultListFragment.S0(downloadBean, subtitleLanguageMapBean, string2);
    }

    private final void w0() {
        h$a h$a = com.transsion.subtitle.h.a;
        h$a.b().b(this);
        h$a.b().d(this);
    }

    private final void x0(eu.a a9) {
        Object object;
        int n8 = a9.e();
        boolean bl = true;
        if (n8 != 0 && ((object = a9.b().getUrl()) == null || (n8 = object.length()) == 0)) {
            object = lg.a.a;
            String string2 = com.transsion.baselib.report.a.a.a();
            String string3 = "\u641c\u7d22\u4e0b\u8f7d\u5b57\u5e55\uff0c\u662fopensubtitle \u65b0api\uff0c\u9700\u8981\u5148\u8bf7\u6c42\u624d\u80fd\u4e0b\u8f7d";
            ((a$a)object).c(string2, string3, bl);
            object = this.a;
            if (object != null) {
                ((SubtitleDownloadViewModel)object).k(a9);
            }
            return;
        }
        this.p = bl;
        object = lg.a.a;
        String string4 = com.transsion.baselib.report.a.a.a();
        Object object2 = this.h;
        object2 = object2 != null ? ((DownloadBean)object2).getTotalTitleName() : null;
        int n9 = a9.b().getType();
        String string5 = a9.b().getSubtitleName();
        String string6 = a9.b().getId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u641c\u7d22\u4e0b\u8f7d\u5b57\u5e55\uff0cname = ");
        stringBuilder.append((String)object2);
        stringBuilder.append(", subtype = ");
        stringBuilder.append(n9);
        stringBuilder.append(", download subtitleName = ");
        stringBuilder.append(string5);
        stringBuilder.append(", subResourceId = ");
        stringBuilder.append(string6);
        stringBuilder.append("~");
        object2 = stringBuilder.toString();
        ((a$a)object).c(string4, (String)object2, bl);
        a9.b().setSetImmediately(bl);
        com.transsion.subtitle.h.a.b().j(a9);
    }

    private final View y0(Context object, String object2, boolean n8) {
        Object object3 = DefaultView$ModelStyle.MODEL_STYLE_NIGHT;
        DefaultView defaultView = new DefaultView((Context)object, (DefaultView$ModelStyle)((Object)object3));
        object3 = DefaultView$DefaultViewStyle.STYLE_DES_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object3));
        defaultView.setDescText((CharSequence)object2);
        object2 = DefaultView$DefaultViewStyle.STYLE_NO_IMAGE;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object2));
        object2 = null;
        defaultView.setBtnVisibility(0);
        int n9 = com.transsion.baseui.R$string.retry_text;
        object3 = ((Context)object).getString(n9);
        String string2 = "getString(...)";
        Intrinsics.g(object3, string2);
        defaultView.setBtnText((CharSequence)object3);
        n9 = 8;
        defaultView.setTipOperationVisibility(n9);
        Object object4 = Utils.a();
        int n10 = R$drawable.post_detail_shape_subtitle_empty_btn_bg;
        object4 = androidx.core.content.b.getDrawable((Context)object4, n10);
        defaultView.setBtnBg((Drawable)object4);
        int n11 = -1;
        defaultView.setBtnTextColor(n11);
        defaultView.setBackgroundColor(0);
        p p8 = new p(this, defaultView);
        defaultView.setBtnClickListener(p8);
        n8 = n8 != 0 ? 0 : n9;
        defaultView.setLeftBtnVisibility(n8);
        n8 = com.tn.lib.widget.R$string.go_to_setting;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        defaultView.setLeftBtnText((CharSequence)object);
        object = Utils.a();
        n8 = R$drawable.post_detail_shape_subtitle_empty_btn_bg;
        object = androidx.core.content.b.getDrawable((Context)object, n8);
        defaultView.setLeftBtnBg((Drawable)object);
        defaultView.setLeftBtnTextColor(n11);
        object = new q(defaultView);
        defaultView.setLeftBtnClickListener((View.OnClickListener)object);
        defaultView.setTitleViewVisibility(n9);
        int n12 = a0.a(16.0f);
        n8 = a0.a(30.0f);
        defaultView.setPadding(n12, n8, n12, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    static /* synthetic */ View z0(SubtitleSearchResultListFragment subtitleSearchResultListFragment, Context context, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        return subtitleSearchResultListFragment.y0(context, string2, bl);
    }

    public b E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = fu.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void J(boolean bl, DownloadBean downloadBean) {
        c$a.a(this, bl, downloadBean);
    }

    public final void Q0(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            i i8;
            int n9;
            this.i = string2;
            DownloadBean downloadBean = this.h;
            int n10 = 0;
            if (downloadBean != null) {
                n9 = downloadBean.getSe();
            } else {
                n9 = 0;
                downloadBean = null;
            }
            DownloadBean downloadBean2 = this.h;
            if (downloadBean2 != null) {
                n10 = downloadBean2.getEp();
            }
            this.e = i8 = new i(string2, n9, n10);
            this.P0();
        }
    }

    public final void T0(Function0 function0) {
        this.o = function0;
    }

    public final void U0(Function1 function1) {
        this.n = function1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(eu.a a9) {
        Intrinsics.h(a9, "bean");
        Iterator iterator = this.l.entrySet().iterator();
        while (true) {
            Throwable throwable2;
            Object object;
            Object object2;
            block6: {
                Object object3;
                int n8;
                if ((n8 = iterator.hasNext()) == 0) {
                    return;
                }
                object2 = iterator.next();
                object = (eu.a)object2.getKey();
                object2 = (Number)object2.getValue();
                n8 = ((Number)object2).intValue();
                Object object4 = a9.b().getId();
                boolean bl = Intrinsics.c(object4, object3 = ((eu.a)object).b().getId());
                if (bl) continue;
                object4 = lg.a.a;
                object3 = ((eu.a)object).b().getId();
                String string2 = ((eu.a)object).b().getName();
                CharSequence charSequence = new StringBuilder();
                charSequence.append("subtitleSelected, resourceId = ");
                charSequence.append((String)object3);
                charSequence.append(", name = ");
                charSequence.append(string2);
                charSequence = charSequence.toString();
                int n9 = 4;
                string2 = "ORSubtitle_search";
                object3 = object4;
                a$a.v((a$a)object4, string2, (String)charSequence, false, n9, null);
                try {
                    object3 = Result.Companion;
                    object3 = null;
                    ((eu.a)object).l(false);
                    if (n8 < 0) {
                        object2 = this.b;
                        n8 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(object) : -1;
                    }
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                string2 = "ORSubtitle_search";
                object3 = new StringBuilder();
                charSequence = "subtitleSelected2, index = ";
                ((StringBuilder)object3).append((String)charSequence);
                ((StringBuilder)object3).append(n8);
                charSequence = ((StringBuilder)object3).toString();
                n9 = 4;
                object3 = object4;
                a$a.v((a$a)object4, string2, (String)charSequence, false, n9, null);
                if (n8 >= 0 && (object4 = this.b) != null) {
                    ((RecyclerView$Adapter)object4).notifyItemChanged(n8, object);
                }
                object2 = Unit.a;
                Result.constructor-impl(object2);
                continue;
            }
            object = Result.Companion;
            object2 = ResultKt.a(throwable2);
            Result.constructor-impl(object2);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object = new ArrayList();
        int n8 = 1;
        Object object2 = new c(n8 != 0, (List)object);
        object = ((BaseQuickAdapter)object2).h0();
        SubtitleDialogLoadMoreView subtitleDialogLoadMoreView = new SubtitleDialogLoadMoreView();
        ((f)object).C(subtitleDialogLoadMoreView);
        ((BaseQuickAdapter)object2).h0().z(n8 != 0);
        ((BaseQuickAdapter)object2).h0().y(n8 != 0);
        object = ((BaseQuickAdapter)object2).h0();
        n8 = 2;
        ((f)object).E(n8);
        object = ((BaseQuickAdapter)object2).h0();
        Object object3 = new l(this);
        ((f)object).D((p6.f)object3);
        object = new SubtitleSearchResultListFragment$c();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object);
        object = new m(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.b = object2;
        object2 = (b)this.getMViewBinding();
        if (object2 != null && (object2 = ((b)object2).d) != null) {
            object = this.b;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
            object3 = ((View)object2).getContext();
            object = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
    }

    public void initViewData(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initViewData((View)object, (Bundle)object2);
        object = (b)this.getMViewBinding();
        if (object != null && (object = ((b)object).d) != null) {
            object2 = new SubtitleSearchResultListFragment$b(this);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        }
    }

    public void initViewModel() {
        int n8;
        Object object;
        int n9;
        Object object2 = new v0(this);
        object2 = (SubtitleDownloadViewModel)((v0)object2).a(SubtitleDownloadViewModel.class);
        Object object3 = this.h;
        if (object3 != null && (object3 = ((DownloadBean)object3).getSubtitleResId()) != null) {
            ((SubtitleDownloadViewModel)object2).g((String)object3);
        }
        this.a = object2;
        object3 = this.i;
        if (object3 != null && (n9 = object3.length()) != 0) {
            object3 = this.i;
            Intrinsics.e(object3);
        } else {
            object3 = SubtitleSearchHelper.c.a();
            object = this.h;
            object3 = ((SubtitleSearchHelper)object3).e((DownloadBean)object);
        }
        object = this.h;
        int n10 = 0;
        if (object != null) {
            n8 = ((DownloadBean)object).getSe();
        } else {
            n8 = 0;
            object = null;
        }
        DownloadBean downloadBean = this.h;
        if (downloadBean != null) {
            n10 = downloadBean.getEp();
        }
        this.e = object2 = new i((String)object3, n8, n10);
        object2 = this.a;
        if (object2 != null && (object2 = ((SubtitleDownloadViewModel)object2).o()) != null) {
            object3 = new j(this);
            object = new SubtitleSearchResultListFragment$d((Function1)object3);
            ((LiveData)object2).j(this, (c0)object);
        }
        if ((object2 = this.a) != null && (object2 = ((SubtitleDownloadViewModel)object2).l()) != null) {
            object3 = new k(this);
            object = new SubtitleSearchResultListFragment$d((Function1)object3);
            ((LiveData)object2).j(this, (c0)object);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void lazyLoadData() {
        this.w0();
        this.W0(true);
        this.loadData();
    }

    public void loadDefaultData() {
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.p = false;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null) {
            r r8 = new r(this, subtitleDownloadTable);
            fragmentActivity.runOnUiThread(r8);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        h$a h$a = com.transsion.subtitle.h.a;
        h$a.b().c(this);
        h$a.b().f(this);
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
    }

    public void onFail(Exception object, SubtitleDownloadTable subtitleDownloadTable) {
        Object object2 = "e";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.p = false;
        object = this.getActivity();
        if (object != null) {
            object2 = new s(this, subtitleDownloadTable);
            ((Activity)object).runOnUiThread((Runnable)object2);
        }
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.a(this, subtitleDownloadTable);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.b(this, subtitleDownloadTable);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object != null) {
            object2 = "KEY_PAGE_NAME";
            string2 = "";
            this.d = object = ((BaseBundle)object).getString((String)object2, string2);
        }
    }

    public void retryLoadData() {
        this.W0(true);
        this.loadData();
    }
}

