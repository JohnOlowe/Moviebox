/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.SwitchButton$d;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.a;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment$a;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment$onComplete$1;
import com.transsion.subtitle.fragment.t;
import com.transsion.subtitle.fragment.u;
import com.transsion.subtitle.fragment.v;
import com.transsion.subtitle.fragment.w;
import com.transsion.subtitle.fragment.x;
import com.transsion.subtitle.fragment.y;
import com.transsion.subtitle.fragment.z;
import com.transsion.subtitle.h;
import com.transsion.subtitle.h$a;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle_download.a$a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import fu.g;
import hu.c;
import hu.c$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import n0.d;
import nh.m;

public final class SubtitleSelectListFragment
extends SubtitleBaseFragment
implements com.transsion.subtitle_download.a,
c {
    public static final SubtitleSelectListFragment$a o;
    private View g;
    private hu.b h;
    private List i;
    private DownloadBean j;
    private com.transsion.subtitle.adapter.b k;
    private boolean l;
    private boolean m;
    private boolean n;

    static {
        SubtitleSelectListFragment$a subtitleSelectListFragment$a;
        o = subtitleSelectListFragment$a = new SubtitleSelectListFragment$a(null);
    }

    public SubtitleSelectListFragment() {
        ArrayList arrayList;
        this.i = arrayList = new ArrayList();
        this.m = true;
    }

    private final void A0(boolean bl) {
        if (bl) {
            this.O0();
        } else {
            this.o0();
        }
    }

    private final void B0(eu.a a9) {
        eu.a a10;
        Iterator iterator = this.k;
        eu.a a11 = null;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            a10 = null;
            while (bl = iterator.hasNext()) {
                String string2;
                String string3;
                eu.a a12 = (eu.a)iterator.next();
                boolean bl2 = a12.f();
                if (bl2 && (bl2 = TextUtils.equals(string3 = "1st", string2 = a12.a()))) {
                    a11 = a12;
                    continue;
                }
                bl2 = a12.f();
                if (!bl2 || !(bl2 = TextUtils.equals(string3 = "2nd", string2 = a12.a()))) continue;
                a10 = a12;
            }
        } else {
            a10 = null;
        }
        this.H0(a11, a10, a9);
    }

    private final void C0(eu.a iterator, int n8) {
        int n9;
        Object object;
        boolean bl;
        String string2;
        int n10;
        boolean n102 = ((eu.a)((Object)iterator)).f();
        Object object2 = "";
        String string3 = "1st";
        String string4 = "2nd";
        int n11 = 0;
        if (n102) {
            ((eu.a)((Object)iterator)).l(false);
            ((eu.a)((Object)iterator)).g((String)object2);
            com.transsion.subtitle.adapter.b b9 = this.k;
            if (b9 != null) {
                b9.notifyItemChanged(n8, iterator);
            }
            if ((iterator = this.k) != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
                iterator = ((Iterable)((Object)iterator)).iterator();
                while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                    boolean bl2;
                    Object object3 = iterator.next();
                    int n12 = n11 + 1;
                    if (n11 < 0) {
                        CollectionsKt.u();
                    }
                    if (bl2 = TextUtils.equals((CharSequence)(object2 = ((eu.a)(object3 = (eu.a)object3)).a()), string4)) {
                        ((eu.a)object3).g(string3);
                        object2 = this.k;
                        if (object2 != null) {
                            ((RecyclerView$Adapter)object2).notifyItemChanged(n11, object3);
                        }
                    }
                    n11 = n12;
                }
            }
            this.B0(null);
            return;
        }
        Object object4 = this.k;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
            object4 = ((Iterable)object4).iterator();
            n10 = 0;
            string2 = null;
            while (bl = object4.hasNext()) {
                object = ((eu.a)object4.next()).a();
                bl = TextUtils.isEmpty((CharSequence)object);
                if (bl) continue;
                ++n10;
            }
        } else {
            n10 = 0;
            string2 = null;
        }
        if (n10 >= (n9 = 2) && (object4 = this.k) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
            object4 = ((Iterable)object4).iterator();
            n10 = 0;
            string2 = null;
            while (bl = object4.hasNext()) {
                Object object5;
                boolean bl3;
                object = object4.next();
                int n13 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if (bl3 = TextUtils.equals((CharSequence)(object5 = ((eu.a)(object = (eu.a)object)).a()), string4)) {
                    ((eu.a)object).l(false);
                    ((eu.a)object).g((String)object2);
                    object5 = this.k;
                    if (object5 != null) {
                        ((RecyclerView$Adapter)object5).notifyItemChanged(n10, object);
                    }
                }
                n10 = n13;
            }
        }
        int n14 = 1;
        ((eu.a)((Object)iterator)).l(n14 != 0);
        object2 = this.k;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            object2 = ((Iterable)object2).iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                string2 = ((eu.a)object2.next()).a();
                n10 = TextUtils.equals(string2, string3) ? 1 : 0;
                if (n10 == 0) continue;
                n11 = n14;
            }
        }
        if (n11 != 0) {
            ((eu.a)((Object)iterator)).g(string4);
        } else {
            ((eu.a)((Object)iterator)).g(string3);
        }
        object4 = this.k;
        if (object4 != null) {
            ((RecyclerView$Adapter)object4).notifyItemChanged(n8, iterator);
        }
        this.B0((eu.a)((Object)iterator));
    }

    private static final void D0(SubtitleSelectListFragment subtitleSelectListFragment, SubtitleDownloadTable object) {
        block4: {
            String string2;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block5: {
                boolean bl;
                block3: {
                    boolean bl2;
                    object5 = subtitleSelectListFragment.k;
                    if (object5 == null || (object5 = ((BaseQuickAdapter)object5).getData()) == null) break block4;
                    object5 = ((Iterable)object5).iterator();
                    do {
                        bl = object5.hasNext();
                        string2 = null;
                        if (!bl) break block3;
                        object3 = object5.next();
                        object4 = object3;
                    } while (!(bl2 = Intrinsics.c(object4 = ((eu.a)object3).b().getId(), object2 = ((SubtitleDownloadTable)object).getId())));
                    break block5;
                }
                bl = false;
                object3 = null;
            }
            object3 = (eu.a)object3;
            if (object3 != null) {
                ((eu.a)object3).h((SubtitleDownloadTable)object);
                object5 = a.a;
                object4 = SubtitleSelectListFragment.class.getSimpleName();
                object2 = subtitleSelectListFragment.j;
                object2 = object2 != null ? ((DownloadBean)object2).getTotalTitleName() : null;
                Object object6 = subtitleSelectListFragment.j;
                if (object6 != null) {
                    string2 = ((DownloadBean)object6).getResourceId();
                }
                object6 = ((eu.a)object3).b().getName();
                String string3 = ((eu.a)object3).b().getLan();
                int n8 = ((SubtitleDownloadTable)object).getStatus();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object4);
                stringBuilder.append(" --> onFail() --> \u5185\u7f6e\u5b57\u5e55\u70b9\u51fb\u4e0b\u8f7d\u5931\u8d25TnT\uff0cname = ");
                stringBuilder.append((String)object2);
                object4 = ", videoResourceId = ";
                stringBuilder.append((String)object4);
                stringBuilder.append(string2);
                stringBuilder.append(",\" + \" download subtitleName = ");
                stringBuilder.append((String)object6);
                stringBuilder.append(", lan = ");
                stringBuilder.append(string3);
                string2 = "\uff0c status:";
                stringBuilder.append(string2);
                stringBuilder.append(n8);
                stringBuilder.append("~");
                object = stringBuilder.toString();
                ((a)object5).a((String)object);
                subtitleSelectListFragment.P0((eu.a)object3);
            }
        }
    }

    private final void E0(eu.a a9, eu.a a10) {
        Object object = this.k;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            int n8 = 0;
            while (bl = object.hasNext()) {
                Object object2;
                Object object3;
                boolean bl2;
                Object object4 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if (bl2 = Intrinsics.c(object3 = ((eu.a)(object4 = (eu.a)object4)).b().getId(), object2 = a9 != null && (object2 = a9.b()) != null ? ((SubtitleDownloadTable)object2).getId() : null)) {
                    bl2 = true;
                    ((eu.a)object4).l(bl2);
                    object3 = this.k;
                    if (object3 != null) {
                        ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object4);
                    }
                } else {
                    ((eu.a)object4).l(false);
                    object3 = this.k;
                    if (object3 != null) {
                        ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object4);
                    }
                }
                n8 = n9;
            }
        }
        this.H0(a9, null, a10);
    }

    private final void F0(eu.a object, int n8) {
        n8 = ((eu.a)object).f() ? 1 : 0;
        if (n8 != 0) {
            object = a.a;
            String string2 = SubtitleSelectListFragment.class.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> setSubtitle() --> \u5355\u5b57\u5e55 --> \u5df2\u7ecf\u9009\u4e2d\u7684\u5c31\u4e0d\u5728\u91cd\u590d\u8bbe\u7f6e\u4e86");
            string2 = stringBuilder.toString();
            ((a)object).a(string2);
            return;
        }
        this.E0((eu.a)object, (eu.a)object);
    }

    private final void G0(int n8) {
        boolean bl = this.m;
        if (!bl) {
            return;
        }
        eu.a a9 = (eu.a)this.i.get(n8);
        boolean bl2 = a9.d();
        if (bl2) {
            this.M0(a9, n8);
        } else {
            SubtitleDownloadTable subtitleDownloadTable = a9.b();
            boolean bl3 = true;
            subtitleDownloadTable.setSetImmediately(bl3);
            this.p0(n8, a9);
        }
    }

    private final void H0(eu.a a9, eu.a a10, eu.a a11) {
        hu.b b9;
        if ((a9 != null || a10 != null) && (b9 = this.h) != null) {
            int n8;
            Object object = this.getContext();
            if (object == null || (object = ((Context)object).getString(n8 = R$string.subtitle_switch_toast)) == null) {
                object = "";
            }
            b9.c((String)object);
        }
        if ((b9 = this.h) != null) {
            boolean bl = this.n;
            b9.k(a9, a10, bl, a11);
        }
    }

    private final void I0(boolean bl) {
        Object object;
        int n8;
        Object object2 = (g)this.getMViewBinding();
        int n9 = 0;
        Object object3 = null;
        if (object2 != null) {
            object2 = ((g)object2).k;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.N0(bl, (AppCompatTextView)object2);
        object2 = (g)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((g)object2).j;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.N0(bl, (AppCompatTextView)object2);
        object2 = (g)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((g)object2).i;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.N0(bl, (AppCompatTextView)object2);
        object2 = (g)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((g)object2).b;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.L0(bl, (AppCompatImageView)object2);
        object2 = (g)this.getMViewBinding();
        if (object2 != null) {
            object3 = ((g)object2).c;
        }
        this.L0(bl, (AppCompatImageView)object3);
        object2 = Utils.a();
        n9 = R$color.brand_new_gradient_start;
        n8 = b.getColor((Context)object2, n9);
        object3 = Utils.a();
        int n10 = R$color.brand_new_gradient_end;
        n9 = b.getColor((Context)object3, n10);
        Object object4 = Utils.a();
        int n11 = R$color.common_white;
        n10 = b.getColor((Context)object4, n11);
        if (!bl) {
            object2 = (g)this.getMViewBinding();
            if (object2 != null && (object2 = ((g)object2).g) != null && (n8 = (int)(((SwitchButton)object2).isChecked() ? 1 : 0)) == (n9 = 1)) {
                object2 = Utils.a();
                n9 = R$color.brand_new_gradient_start_50;
                n8 = b.getColor((Context)object2, n9);
                object3 = Utils.a();
                n10 = R$color.brand_new_gradient_end_50;
                n9 = b.getColor((Context)object3, n10);
                object4 = Utils.a();
                n11 = R$color.white_50;
                n10 = b.getColor((Context)object4, n11);
            } else {
                object2 = Utils.a();
                n9 = R$color.brand_new_gradient_start;
                n8 = b.getColor((Context)object2, n9);
                object3 = Utils.a();
                n10 = R$color.brand_new_gradient_end;
                n9 = b.getColor((Context)object3, n10);
                object4 = Utils.a();
                n11 = R$color.white_50;
                n10 = b.getColor((Context)object4, n11);
            }
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).g) != null) {
            object4 = n10;
            ((SwitchButton)object).setGradientColors(n8, n9, (Integer)object4);
            ((SwitchButton)object).setEnable(bl);
        }
        if ((object2 = this.k) != null) {
            ((com.transsion.subtitle.adapter.b)object2).G1(bl);
        }
        if (bl) {
            View view = this.g;
            if (view != null && (view = (TextView)view.findViewById(n8 = R$id.tvText)) != null) {
                object2 = Utils.a();
                n9 = R$color.white;
                n8 = b.getColor((Context)object2, n9);
                ((TextView)view).setTextColor(n8);
            }
            if ((view = this.g) != null && (view = (ImageView)view.findViewById(n8 = R$id.ivImage)) != null) {
                n8 = R$drawable.subtitle_arrow_left_white;
                ((ImageView)view).setImageResource(n8);
            }
        } else {
            View view = this.g;
            if (view != null && (view = (TextView)view.findViewById(n8 = R$id.tvText)) != null) {
                object2 = Utils.a();
                n9 = R$color.white_40;
                n8 = b.getColor((Context)object2, n9);
                ((TextView)view).setTextColor(n8);
            }
            if ((view = this.g) != null && (view = (ImageView)view.findViewById(n8 = R$id.ivImage)) != null) {
                n8 = R$drawable.subtitle_arrow_left_white_2;
                ((ImageView)view).setImageResource(n8);
            }
        }
    }

    private final void K0(List object, boolean bl, DownloadBean object2) {
        Object object3;
        this.j = object2;
        this.i.clear();
        object2 = this.i;
        Object object4 = object;
        object4 = (Collection)object;
        object2.addAll(object4);
        object2 = this.i;
        int n8 = object2.size();
        object4 = "";
        String string2 = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            object3 = (eu.a)this.i.get(i8);
            boolean bl2 = ((eu.a)object3).f();
            if (!bl2) continue;
            object4 = ((eu.a)object3).b().getName();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("\u83b7\u53d6\u9009\u4e2d\u7684\u90a3\u4e2a -- index = ");
            ((StringBuilder)object3).append(i8);
            String string3 = " -- name = ";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((String)object4);
            object4 = ((StringBuilder)object3).toString();
        }
        object2 = a.a;
        string2 = SubtitleSelectListFragment.class.getSimpleName();
        int n9 = object.size();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(" --> setData() --> isLand = ");
        ((StringBuilder)object3).append(bl);
        ((StringBuilder)object3).append(" --> list = ");
        ((StringBuilder)object3).append(n9);
        ((StringBuilder)object3).append(" --> tag = ");
        ((StringBuilder)object3).append((String)object4);
        object = ((StringBuilder)object3).toString();
        ((a)object2).a((String)object);
    }

    /*
     * WARNING - void declaration
     */
    private final void L0(boolean bl, AppCompatImageView appCompatImageView) {
        Drawable drawable2;
        void var2_3;
        if (var2_3 != null && (drawable2 = var2_3.getDrawable()) != null) {
            int n8 = this.r0(bl);
            a1.a.n(drawable2, n8);
            var2_3.setImageDrawable(drawable2);
        }
    }

    private final void M0(eu.a a9, int n8) {
        boolean bl = this.n;
        if (bl) {
            this.C0(a9, n8);
        } else {
            this.F0(a9, n8);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void N0(boolean bl, AppCompatTextView appCompatTextView) {
        void var2_3;
        if (var2_3 != null) {
            int n8 = this.r0(bl);
            var2_3.setTextColor(n8);
        }
    }

    private final void O0() {
        int n8;
        Object object;
        eu.a a9;
        int n9;
        boolean bl;
        Iterator iterator = this.k;
        String string2 = "1st";
        boolean bl2 = true;
        int n10 = 0;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            bl = false;
            n9 = 0;
            a9 = null;
            object = null;
            while ((n8 = iterator.hasNext()) != 0) {
                Object object2 = iterator.next();
                int n11 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if ((n9 = (int)(((eu.a)(object2 = (eu.a)object2)).f() ? 1 : 0)) != 0) {
                    ((eu.a)object2).g(string2);
                    bl = bl2;
                    object = object2;
                }
                n9 = n11;
            }
        } else {
            bl = false;
            object = null;
        }
        if (!bl && (iterator = this.k) != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = iterator.hasNext()) != 0) {
                a9 = (eu.a)iterator.next();
                n8 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if ((n10 = (int)((a9 = (eu.a)a9).d() ? 1 : 0)) != 0 && !bl) {
                    a9.l(bl2);
                    a9.g(string2);
                    bl = bl2;
                    object = a9;
                }
                n10 = n8;
            }
        }
        this.n0((eu.a)object);
        this.B0(null);
    }

    private final void P0(eu.a a9) {
        boolean bl;
        int n8;
        Object object = this.k;
        if (object != null && (n8 = (object = ((BaseQuickAdapter)object).getData()).indexOf(a9)) >= 0 && (bl = this.isAdded())) {
            Object object2 = a.a;
            String string2 = SubtitleSelectListFragment.class.getSimpleName();
            SubtitleDownloadTable subtitleDownloadTable = a9.b();
            int n9 = subtitleDownloadTable.getStatus();
            String string3 = a9.b().getName();
            boolean bl2 = a9.f();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> updateDownloadStatus() --> updateDownloadStatus index:");
            stringBuilder.append(n8);
            stringBuilder.append(", status:");
            stringBuilder.append(n9);
            stringBuilder.append(",name:");
            stringBuilder.append(string3);
            stringBuilder.append(",isSelect:");
            stringBuilder.append(bl2);
            string2 = stringBuilder.toString();
            ((a)object2).a(string2);
            object2 = this.k;
            if (object2 != null) {
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8, a9);
            }
        }
    }

    public static /* synthetic */ void f0(SubtitleSelectListFragment subtitleSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubtitleSelectListFragment.y0(subtitleSelectListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void g0(SubtitleSelectListFragment subtitleSelectListFragment, View view) {
        SubtitleSelectListFragment.z0(subtitleSelectListFragment, view);
    }

    public static /* synthetic */ void h0(SubtitleSelectListFragment subtitleSelectListFragment, SwitchButton switchButton, boolean bl) {
        SubtitleSelectListFragment.u0(subtitleSelectListFragment, switchButton, bl);
    }

    public static /* synthetic */ void i0(SubtitleSelectListFragment subtitleSelectListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        SubtitleSelectListFragment.D0(subtitleSelectListFragment, subtitleDownloadTable);
    }

    public static /* synthetic */ void j0(SubtitleSelectListFragment subtitleSelectListFragment, View view) {
        SubtitleSelectListFragment.w0(subtitleSelectListFragment, view);
    }

    public static /* synthetic */ void k0(SubtitleSelectListFragment subtitleSelectListFragment, SwitchButton switchButton, boolean bl) {
        SubtitleSelectListFragment.x0(subtitleSelectListFragment, switchButton, bl);
    }

    public static /* synthetic */ void l0(SubtitleSelectListFragment subtitleSelectListFragment, View view) {
        SubtitleSelectListFragment.v0(subtitleSelectListFragment, view);
    }

    public static final /* synthetic */ void m0(SubtitleSelectListFragment subtitleSelectListFragment, List list2, boolean bl, DownloadBean downloadBean) {
        subtitleSelectListFragment.K0(list2, bl, downloadBean);
    }

    private final void n0(eu.a object) {
        block13: {
            Object object2;
            int n8;
            Object object3;
            Object object4;
            block11: {
                boolean bl;
                block12: {
                    Object object5;
                    boolean bl2;
                    object4 = this.q0();
                    bl = false;
                    object3 = null;
                    if (object != null && (object = ((eu.a)object).b()) != null) {
                        object = ((SubtitleDownloadTable)object).getId();
                    } else {
                        bl2 = false;
                        object = null;
                    }
                    if (object4 != null && (object5 = ((eu.a)object4).b()) != null) {
                        object5 = ((SubtitleDownloadTable)object5).getId();
                    } else {
                        n8 = 0;
                        object5 = null;
                    }
                    bl2 = TextUtils.equals((CharSequence)object, (CharSequence)object5);
                    n8 = 0;
                    object5 = null;
                    object2 = SubtitleSelectListFragment.class;
                    if (bl2 || object4 == null) break block11;
                    bl2 = ((eu.a)object4).d();
                    if (!bl2) break block12;
                    bl2 = ((eu.a)object4).f();
                    if (bl2) break block13;
                    ((eu.a)object4).g("2nd");
                    bl2 = true;
                    ((eu.a)object4).l(bl2);
                    object = a.a;
                    object3 = ((Class)object2).getSimpleName();
                    object4 = ((eu.a)object4).b().getName();
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append((String)object3);
                    object3 = " --> autoShowNdSubtitle() --> 2nd \u5df2\u4e0b\u8f7d\uff0c\u81ea\u52a8\u8bbe\u7f6e --> name = ";
                    ((StringBuilder)object5).append((String)object3);
                    ((StringBuilder)object5).append((String)object4);
                    object4 = ((StringBuilder)object5).toString();
                    ((a)object).a((String)object4);
                    break block13;
                }
                object = this.k;
                if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block13;
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object3 = object.next();
                    int n9 = n8 + 1;
                    if (n8 < 0) {
                        CollectionsKt.u();
                    }
                    if (bl = Intrinsics.c(object4, object3 = (eu.a)object3)) {
                        object = a.a;
                        object3 = ((Class)object2).getSimpleName();
                        object2 = ((eu.a)object4).b().getName();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object3);
                        stringBuilder.append(" --> autoShowNdSubtitle() --> \u6ca1\u6709\u4e0b\u8f7d\uff0c\u81ea\u52a8\u4e0b\u8f7d --> index = ");
                        stringBuilder.append(n8);
                        stringBuilder.append(" --> name = ");
                        stringBuilder.append((String)object2);
                        object3 = stringBuilder.toString();
                        ((a)object).a((String)object3);
                        this.p0(n8, (eu.a)object4);
                        return;
                    }
                    n8 = n9;
                }
                break block13;
            }
            object = this.k;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                boolean bl;
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    Object object6;
                    Object object7 = object.next();
                    int n10 = n8 + 1;
                    if (n8 < 0) {
                        CollectionsKt.u();
                    }
                    object7 = (eu.a)object7;
                    String string2 = ((eu.a)object7).b().getId();
                    object6 = object4 != null && (object6 = ((eu.a)object4).b()) != null ? ((SubtitleDownloadTable)object6).getId() : null;
                    boolean bl3 = TextUtils.equals(string2, (CharSequence)object6);
                    if (!bl3 && !(bl3 = ((eu.a)object7).f())) {
                        this.p0(n8, (eu.a)object7);
                        object = a.a;
                        object4 = ((Class)object2).getSimpleName();
                        object3 = new StringBuilder();
                        ((StringBuilder)object3).append((String)object4);
                        ((StringBuilder)object3).append(" --> autoShowNdSubtitle() --> \u5982\u679c\u6309\u7167\u89c4\u5219\u83b7\u53d6\u5230\u76842nd\u548c1st\u662f\u540c\u4e00\u4e2a\uff0c\u90a3\u5c31\u9ed8\u8ba4\u4e0b\u8f7d\u4e00\u4e2a\u4f5c\u4e3a2nd");
                        object4 = ((StringBuilder)object3).toString();
                        ((a)object).a((String)object4);
                        return;
                    }
                    n8 = n10;
                }
            }
        }
    }

    private final void o0() {
        eu.a a9;
        Object object = this.k;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            boolean bl2 = false;
            a9 = null;
            while (bl = object.hasNext()) {
                eu.a a10 = (eu.a)object.next();
                boolean bl3 = a10.f();
                if (!bl3) continue;
                String string2 = "2nd";
                String string3 = a10.a();
                bl3 = TextUtils.equals(string2, string3);
                string3 = "";
                if (bl3) {
                    bl3 = false;
                    string2 = null;
                    a10.l(false);
                    a10.g(string3);
                    if (a9 != null) continue;
                } else {
                    string2 = "1st";
                    String string4 = a10.a();
                    bl3 = TextUtils.equals(string2, string4);
                    if (!bl3) continue;
                    bl2 = true;
                    a10.l(bl2);
                    a10.g(string3);
                }
                a9 = a10;
            }
        } else {
            boolean bl = false;
            a9 = null;
        }
        this.E0(a9, null);
    }

    private final void p0(int n8, eu.a a9) {
        boolean bl = this.l;
        if (bl) {
            com.tn.lib.widget.toast.core.h h9 = com.tn.lib.widget.toast.core.h.a;
            int n9 = R$string.subtitle_is_downloading;
            h9.k(n9);
            return;
        }
        Object object = nh.m.a;
        bl = ((m)object).e();
        if (!bl) {
            com.tn.lib.widget.toast.core.h h10 = com.tn.lib.widget.toast.core.h.a;
            int n10 = com.transsion.baseui.R$string.base_network_fail;
            h10.k(n10);
            return;
        }
        object = a9.b();
        int n11 = 2;
        ((SubtitleDownloadTable)object).setStatus(n11);
        this.l = bl = true;
        object = this.k;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, a9);
        }
        a a10 = a.a;
        object = SubtitleSelectListFragment.class.getSimpleName();
        Object object2 = this.j;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getTotalTitleName();
        } else {
            n11 = 0;
            object2 = null;
        }
        int n12 = a9.b().getType();
        String string2 = a9.b().getSubtitleName();
        String string3 = a9.b().getResourceId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> downloadSubtitle() --> \u5185\u7f6e\u5b57\u5e55\u5217\u8868\uff0c\u4e0b\u8f7d\u5b57\u5e55\uff0cname = ");
        stringBuilder.append((String)object2);
        stringBuilder.append(", subtype = ");
        stringBuilder.append(n12);
        stringBuilder.append(",\" + \" download subtitleName = ");
        stringBuilder.append(string2);
        stringBuilder.append(", subResourceId = ");
        stringBuilder.append(string3);
        stringBuilder.append("~");
        object = stringBuilder.toString();
        a10.a((String)object);
        com.transsion.subtitle.h.a.b().h(a9);
    }

    private final eu.a q0() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Iterator iterator = this.k;
        Object object5 = null;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            object4 = null;
            object3 = null;
            object2 = null;
            object = null;
            int n8 = 0;
            while (bl = iterator.hasNext()) {
                int n9;
                Object object6 = iterator.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if ((n9 = ((eu.a)(object6 = (eu.a)object6)).f()) == 0) {
                    int n11;
                    String string2;
                    Object object7 = ((eu.a)object6).b().getLan();
                    n9 = TextUtils.equals((CharSequence)object7, string2 = "en");
                    if (n9 != 0) {
                        object4 = object6;
                    }
                    if ((n9 = TextUtils.equals((CharSequence)(object7 = com.transsion.baselib.report.launch.b.a.b().getString("k_language_short_name", null)), string2 = ((eu.a)object6).b().getLan())) != 0) {
                        object3 = object6;
                    }
                    object7 = (n9 = Build.VERSION.SDK_INT) >= (n11 = 24) ? d.a(androidx.appcompat.app.h.a(((Context)Utils.a()).getResources().getConfiguration()), 0) : ((Context)Utils.a()).getResources().getConfiguration().locale;
                    n9 = TextUtils.equals((CharSequence)(object7 = ((Locale)object7).getLanguage()), string2 = ((eu.a)object6).b().getLan()) ? 1 : 0;
                    if (n9 != 0) {
                        object2 = object6;
                    }
                    if (n8 == 0) {
                        object = object6;
                    }
                }
                n8 = n10;
            }
        } else {
            object4 = null;
            object3 = null;
            object2 = null;
            object = null;
        }
        if (object4 != null) {
            object5 = object4;
        } else if (object3 != null) {
            object5 = object3;
        } else if (object2 != null) {
            object5 = object2;
        } else if (object != null) {
            object5 = object;
        }
        return object5;
    }

    /*
     * WARNING - void declaration
     */
    private final int r0(boolean bl) {
        void var1_4;
        if (bl) {
            Application application = Utils.a();
            int n8 = R$color.white;
            int n9 = b.getColor(application, n8);
        } else {
            Application application = Utils.a();
            int n10 = R$color.white_40;
            int n11 = b.getColor(application, n10);
        }
        return (int)var1_4;
    }

    private final boolean t0() {
        Object object;
        Iterator iterator = this.k;
        boolean bl = false;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl2;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl2 = iterator.hasNext()) {
                object = (eu.a)iterator.next();
                bl2 = ((eu.a)object).f();
                if (!bl2) continue;
                bl = true;
            }
        }
        if (!bl && (iterator = this.h) != null) {
            int n8;
            object = this.getContext();
            if (object == null || (object = ((Context)object).getString(n8 = R$string.subtitle_please_select_subtitles)) == null) {
                object = "";
            }
            iterator.c((String)object);
        }
        return bl;
    }

    private static final void u0(SubtitleSelectListFragment object, SwitchButton object2, boolean bl) {
        ((SubtitleSelectListFragment)object).n = bl;
        object2 = ((SubtitleSelectListFragment)object).h;
        if (object2 != null) {
            object2.f(bl);
        }
        ((SubtitleSelectListFragment)object).A0(bl);
        object = ((SubtitleSelectListFragment)object).k;
        if (object != null) {
            ((com.transsion.subtitle.adapter.b)object).F1(bl);
        }
    }

    private static final void v0(SubtitleSelectListFragment object, View object2) {
        boolean bl = ((SubtitleSelectListFragment)object).m;
        if (!bl) {
            return;
        }
        bl = ((SubtitleSelectListFragment)object).t0();
        if (bl && (object = ((SubtitleBaseFragment)object).b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
            object2 = "SUBTITLE_OPTIONS";
            ((b0)object).q(object2);
        }
    }

    private static final void w0(SubtitleSelectListFragment object, View object2) {
        boolean bl = ((SubtitleSelectListFragment)object).m;
        if (!bl) {
            return;
        }
        bl = ((SubtitleSelectListFragment)object).t0();
        if (bl && (object = ((SubtitleBaseFragment)object).b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
            object2 = "SUBTITLE_SYNC_ADJUST";
            ((b0)object).q(object2);
        }
    }

    private static final void x0(SubtitleSelectListFragment subtitleSelectListFragment, SwitchButton object, boolean bl) {
        subtitleSelectListFragment.m = bl;
        object = subtitleSelectListFragment.h;
        if (object != null) {
            object.b(bl);
        }
        subtitleSelectListFragment.I0(bl);
    }

    private static final void y0(SubtitleSelectListFragment subtitleSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, string2);
        Intrinsics.h(view, string2);
        subtitleSelectListFragment.G0(n8);
    }

    private static final void z0(SubtitleSelectListFragment object, View object2) {
        boolean bl = ((SubtitleSelectListFragment)object).m;
        if (!bl) {
            return;
        }
        object2 = ((SubtitleBaseFragment)object).b0();
        if (object2 != null && (object2 = ((SubtitleDownloadViewModel)object2).n()) != null) {
            Object object3 = SubtitleSearchHelper.c.a();
            DownloadBean downloadBean = ((SubtitleSelectListFragment)object).j;
            object3 = ((SubtitleSearchHelper)object3).e(downloadBean);
            ((b0)object2).q(object3);
        }
        if ((object = ((SubtitleBaseFragment)object).b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
            object2 = "DOWNLOAD_SUBTITLE";
            ((b0)object).q(object2);
        }
    }

    public void J(boolean bl, DownloadBean downloadBean) {
        c$a.a(this, bl, downloadBean);
    }

    public final void J0(hu.b b9) {
        boolean bl;
        this.h = b9;
        boolean bl2 = b9 != null ? b9.l() : true;
        this.m = bl2;
        if (b9 != null) {
            bl = b9.g();
        } else {
            bl = false;
            b9 = null;
        }
        this.n = bl;
    }

    public void g(eu.a a9) {
        Intrinsics.h(a9, "bean");
    }

    public void initListener() {
        boolean bl;
        Object object;
        super.initListener();
        Object object2 = (g)this.getMViewBinding();
        if (object2 != null && (object2 = ((g)object2).d) != null) {
            object = new t(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).e) != null) {
            object = new u(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).h) != null) {
            bl = this.m;
            ((SwitchButton)object2).setChecked(bl);
            bl = this.m;
            this.I0(bl);
            object = new v(this);
            ((SwitchButton)object2).setOnCheckedChangeListener((SwitchButton$d)object);
        }
        if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).g) != null) {
            bl = this.n;
            ((SwitchButton)object2).setChecked(bl);
            object = new w(this);
            ((SwitchButton)object2).setOnCheckedChangeListener((SwitchButton$d)object);
        }
    }

    public void initView(View object, Bundle object2) {
        View view;
        Intrinsics.h(object, "view");
        object2 = this.i;
        object = new com.transsion.subtitle.adapter.b((List)object2);
        object2 = new x(this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        int n8 = this.m;
        ((com.transsion.subtitle.adapter.b)object).G1(n8 != 0);
        n8 = this.n;
        ((com.transsion.subtitle.adapter.b)object).F1(n8 != 0);
        this.k = object;
        object = LayoutInflater.from(this.getContext());
        n8 = R$layout.footer_download_other_subtitle_layout;
        Object object3 = null;
        this.g = object = ((LayoutInflater)object).inflate(n8, null);
        if (object != null) {
            object2 = new y(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((view = this.g) != null && (object3 = this.k) != null) {
            int n9 = 6;
            BaseQuickAdapter.u((BaseQuickAdapter)object3, view, 0, 0, n9, null);
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).f) != null) {
            object3 = ((View)object).getContext();
            object2 = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.k;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public void lazyLoadData() {
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        this.l = false;
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        SubtitleSelectListFragment$onComplete$1 subtitleSelectListFragment$onComplete$1 = new SubtitleSelectListFragment$onComplete$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, subtitleSelectListFragment$onComplete$1, 3, null);
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception object, SubtitleDownloadTable subtitleDownloadTable) {
        Object object2 = "e";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.l = false;
        object = this.getActivity();
        if (object != null) {
            object2 = new z(this, subtitleDownloadTable);
            ((Activity)object).runOnUiThread((Runnable)object2);
        }
    }

    public void onHiddenChanged(boolean bl) {
        Object object;
        super.onHiddenChanged(bl);
        if (!bl && (object = this.h) != null && (object = object.j()) != null) {
            Object object2 = a.a;
            String string2 = SubtitleSelectListFragment.class.getSimpleName();
            int n8 = object.size();
            Object object3 = this.k;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                int n9 = object3.size();
                object3 = n9;
            } else {
                boolean bl2 = false;
                object3 = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> onHiddenChanged(hidden = false) --> \u5237\u65b0\u754c\u9762 --> newSize = ");
            stringBuilder.append(n8);
            stringBuilder.append(" --> oldSize = ");
            stringBuilder.append(object3);
            string2 = stringBuilder.toString();
            ((a)object2).a(string2);
            this.i.clear();
            object2 = this.i;
            object = (Collection)object;
            object2.addAll(object);
            object = this.k;
            if (object != null) {
                object2 = this.i;
                ((BaseQuickAdapter)object).n1((Collection)object2);
            }
        }
    }

    public void onPause() {
        super.onPause();
        h$a h$a = com.transsion.subtitle.h.a;
        h$a.b().c(this);
        h$a.b().f(this);
    }

    public void onResume() {
        super.onResume();
        h$a h$a = com.transsion.subtitle.h.a;
        h$a.b().b(this);
        h$a.b().d(this);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        a$a.a(this, subtitleDownloadTable);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a$a.b(this, subtitleDownloadTable);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.e0("dialog_subtitle_select");
    }

    public g s0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = fu.g.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

