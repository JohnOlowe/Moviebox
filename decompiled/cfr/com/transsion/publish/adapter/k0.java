/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$mipmap;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.g0;
import com.transsion.publish.adapter.h0;
import com.transsion.publish.adapter.i0;
import com.transsion.publish.adapter.j0;
import com.transsion.publish.adapter.m0;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.ui.VideoPreviewActivity;
import com.transsion.publish.ui.VideoPreviewActivity$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import uh.b;
import uh.b$a;

public final class k0
extends RecyclerView$Adapter {
    private final Function1 a;
    private List b;
    private FrameLayout.LayoutParams c;
    private List d;
    private int e;
    private int f;
    private int g;
    private int h;

    public k0(Function1 arrayList) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.h(arrayList, "selectItem");
        this.a = arrayList;
        this.b = arrayList = new ArrayList();
        this.d = arrayList = new ArrayList();
        this.e = 1;
        this.f = 0x3200000;
        this.g = 1200000;
        this.h = 3000;
        int n8 = y.b();
        int n9 = a0.a(3.0f) * 5;
        n8 = (n8 - n9) / 4;
        this.c = layoutParams = new FrameLayout.LayoutParams(n8, n8);
    }

    public static /* synthetic */ Unit g(boolean bl, boolean bl2, boolean bl3, k0 k02, m0 m02, VsMediaInfo vsMediaInfo, View view) {
        return k0.q(bl, bl2, bl3, k02, m02, vsMediaInfo, view);
    }

    public static /* synthetic */ Unit h(VsMediaInfo vsMediaInfo, k0 k02) {
        return k0.t(vsMediaInfo, k02);
    }

    public static /* synthetic */ Unit i(m0 m02, VsMediaInfo vsMediaInfo) {
        return k0.r(m02, vsMediaInfo);
    }

    public static /* synthetic */ Unit j(boolean bl, boolean bl2, boolean bl3, k0 k02, m0 m02, VsMediaInfo vsMediaInfo, View view) {
        return k0.s(bl, bl2, bl3, k02, m02, vsMediaInfo, view);
    }

    private final void k(m0 object, Function0 objectArray) {
        int n8;
        int n9 = 1;
        boolean bl = this.n();
        if (bl && (n8 = ((View)(object = ((m0)object).g())).getVisibility()) == 0) {
            object = Utils.a();
            int n10 = R$string.add_video_max_tips;
            object = ((Context)object).getString(n10);
            Intrinsics.g(object, "getString(...)");
            objectArray = StringCompanionObject.a;
            objectArray = this.e;
            Object[] objectArray2 = new Object[n9];
            objectArray2[0] = objectArray;
            objectArray = Arrays.copyOf(objectArray2, n9);
            object = String.format((String)object, objectArray);
            Intrinsics.g(object, "format(...)");
            com.tn.lib.widget.toast.core.h.a.l((CharSequence)object);
            return;
        }
        objectArray.invoke();
    }

    private final String l(VsMediaInfo vsMediaInfo) {
        boolean bl;
        Iterator iterator = ((Iterable)this.d).iterator();
        int n8 = 0;
        String string2 = null;
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object = (VsMediaInfo)object;
            string2 = vsMediaInfo.getVideoPath();
            n8 = Intrinsics.c(string2, object = ((VsMediaInfo)object).getVideoPath()) ? 1 : 0;
            if (n8 != 0) {
                return String.valueOf(n9);
            }
            n8 = n9;
        }
        return "-1";
    }

    private final boolean n() {
        int n8;
        List list2 = this.d;
        int n9 = list2.size();
        if (n9 >= (n8 = this.e)) {
            n9 = 1;
        } else {
            n9 = 0;
            list2 = null;
        }
        return n9 != 0;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit q(boolean bl, boolean bl2, boolean bl3, k0 object, m0 objectArray, VsMediaInfo vsMediaInfo, View view) {
        void var5_6;
        Object[] objectArray2;
        Integer n8;
        void var6_7;
        String string2 = "it";
        Intrinsics.h(var6_7, string2);
        if (bl) {
            uh.b.a.e("Exceeded video length, 20 mins Max");
            return Unit.a;
        }
        if (bl2) {
            b$a j02 = uh.b.a;
            Object object2 = ((Context)Utils.a()).getResources();
            int n9 = R$string.add_media_max_size_tips;
            n8 = 50;
            objectArray2 = new Object[]{n8};
            object2 = ((Resources)object2).getString(n9, objectArray2);
            j02.e((CharSequence)object2);
            return Unit.a;
        }
        if (bl3) {
            uh.b.a.e("video requires at least 3s");
            return Unit.a;
        }
        j0 j02 = new j0((m0)objectArray2, (VsMediaInfo)var5_6);
        super.k((m0)objectArray2, j02);
        return Unit.a;
    }

    private static final Unit r(m0 object, VsMediaInfo vsMediaInfo) {
        VideoPreviewActivity$a videoPreviewActivity$a = VideoPreviewActivity.f;
        object = ((RecyclerView$b0)object).itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        videoPreviewActivity$a.a((Context)object, vsMediaInfo, 2);
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit s(boolean bl, boolean bl2, boolean bl3, k0 object, m0 objectArray, VsMediaInfo vsMediaInfo, View view) {
        void var5_6;
        Object[] objectArray2;
        Integer n8;
        void var6_7;
        String string2 = "it";
        Intrinsics.h(var6_7, string2);
        if (bl) {
            uh.b.a.e("Exceeded video length, 20 mins Max");
            return Unit.a;
        }
        if (bl2) {
            b$a i02 = uh.b.a;
            Object object2 = ((Context)Utils.a()).getResources();
            int n9 = R$string.add_media_max_size_tips;
            n8 = 50;
            objectArray2 = new Object[]{n8};
            object2 = ((Resources)object2).getString(n9, objectArray2);
            i02.e((CharSequence)object2);
            return Unit.a;
        }
        if (bl3) {
            uh.b.a.e("video requires at least 3s");
            return Unit.a;
        }
        i0 i02 = new i0((VsMediaInfo)var5_6, (k0)((Object)n8));
        super.k((m0)objectArray2, i02);
        return Unit.a;
    }

    private static final Unit t(VsMediaInfo vsMediaInfo, k0 k02) {
        boolean bl = vsMediaInfo.getEnableSelect();
        if (bl) {
            k02.z(vsMediaInfo);
        } else {
            k02.y(vsMediaInfo);
        }
        return Unit.a;
    }

    private final void v(TextView textView, long l8) {
        long l9;
        long l10;
        long l11;
        int n8 = 1;
        int n9 = 2;
        long l12 = 0L;
        long l13 = l8 - l12;
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 == false) {
            return;
        }
        l12 = 2001L;
        l14 = l12 == l8 ? 0 : (l12 < l8 ? -1 : 1);
        String string2 = "%02d:%02d";
        String string3 = "format(...)";
        if (l14 <= 0 && (l14 = (l11 = l8 - (l10 = 3000L)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) < 0) {
            Object object = StringCompanionObject.a;
            object = 0;
            Object[] objectArray = Integer.valueOf(n9);
            Object[] objectArray2 = new Object[n9];
            objectArray2[0] = object;
            objectArray2[n8] = objectArray;
            object = Arrays.copyOf(objectArray2, n9);
            object = String.format(string2, object);
            Intrinsics.g(object, string3);
            objectArray = Arrays.copyOf(new Object[0], 0);
            object = String.format((String)object, objectArray);
            Intrinsics.g(object, string3);
            textView.setText((CharSequence)object);
            return;
        }
        l10 = 4001L;
        long l15 = l10 - l8;
        l14 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l14 <= 0 && (l14 = (l9 = l8 - (l10 = 5000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            Object object = StringCompanionObject.a;
            object = 0;
            Object[] objectArray = Integer.valueOf(4);
            Object[] objectArray3 = new Object[n9];
            objectArray3[0] = object;
            objectArray3[n8] = objectArray;
            object = Arrays.copyOf(objectArray3, n9);
            object = String.format(string2, object);
            Intrinsics.g(object, string3);
            objectArray = Arrays.copyOf(new Object[0], 0);
            object = String.format((String)object, objectArray);
            Intrinsics.g(object, string3);
            textView.setText((CharSequence)object);
            return;
        }
        float f9 = l8;
        float f10 = 1000;
        int n10 = MathKt.d(f9 / f10);
        int n11 = n10 / 60;
        Object[] objectArray = StringCompanionObject.a;
        Object[] objectArray4 = Integer.valueOf(n11);
        Object object = Integer.valueOf(n10 %= 60);
        objectArray = new Object[n9];
        objectArray[0] = objectArray4;
        objectArray[n8] = object;
        object = Arrays.copyOf(objectArray, n9);
        object = String.format(string2, object);
        Intrinsics.g(object, string3);
        objectArray4 = Arrays.copyOf(new Object[0], 0);
        object = String.format((String)object, objectArray4);
        Intrinsics.g(object, string3);
        textView.setText((CharSequence)object);
    }

    private final void w(VsMediaInfo object) {
        boolean bl;
        Object object2 = ((Iterable)this.d).iterator();
        VsMediaInfo vsMediaInfo = null;
        while (bl = object2.hasNext()) {
            String string2;
            VsMediaInfo vsMediaInfo2 = (VsMediaInfo)object2.next();
            String string3 = vsMediaInfo2.getVideoPath();
            boolean bl2 = TextUtils.equals(string3, string2 = ((VsMediaInfo)object).getVideoPath());
            if (!bl2) continue;
            vsMediaInfo = vsMediaInfo2;
        }
        object2 = this.d;
        boolean bl3 = object2.contains(object);
        if (bl3) {
            object2 = this.d;
            object2.remove(object);
        }
        if (vsMediaInfo != null) {
            object = this.d;
            object.remove(vsMediaInfo);
        }
    }

    private final void y(VsMediaInfo vsMediaInfo) {
        this.w(vsMediaInfo);
        this.d.add(vsMediaInfo);
        Object object = this.a;
        int n8 = this.d.size();
        Integer n9 = n8;
        object.invoke(n9);
        boolean bl = true;
        vsMediaInfo.setEnableSelect(bl);
        object = this.b;
        int n10 = object.indexOf(vsMediaInfo);
        if (n10 >= 0) {
            object = Boolean.TRUE;
            this.notifyItemChanged(n10, object);
        }
        if ((n10 = (int)(this.n() ? 1 : 0)) != 0) {
            this.notifyDataSetChanged();
        }
    }

    private final void z(VsMediaInfo vsMediaInfo) {
        boolean bl = this.n();
        this.w(vsMediaInfo);
        Object object = this.a;
        int n8 = this.d.size();
        Integer n9 = n8;
        object.invoke(n9);
        vsMediaInfo.setEnableSelect(false);
        object = this.b;
        int n10 = object.indexOf(vsMediaInfo);
        if (n10 >= 0) {
            object = Boolean.FALSE;
            this.notifyItemChanged(n10, object);
        }
        if (bl) {
            this.notifyDataSetChanged();
        }
    }

    public final void addData(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = this.b.size();
        List list3 = this.b;
        Collection collection = list2;
        collection = list2;
        list3.addAll(collection);
        int n9 = list2.size();
        this.notifyItemRangeInserted(n8, n9);
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final List m() {
        return this.d;
    }

    public void o(m0 m02, int n8) {
        h0 h02;
        g0 g02;
        float f9;
        boolean bl;
        long l8;
        Object object;
        Object object2;
        k0 k02 = this;
        m0 m03 = m02;
        Intrinsics.h(m02, "holder");
        Object object3 = this.b;
        int bl2 = n8;
        Object object4 = object3 = object3.get(n8);
        object4 = (VsMediaInfo)object3;
        object3 = m02.itemView;
        Object object5 = this.c;
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object5);
        object3 = m02.i();
        long l9 = ((VsMediaInfo)object4).getVideoDuration();
        this.v((TextView)object3, l9);
        object3 = ((VsMediaInfo)object4).getImagePath();
        int n9 = TextUtils.isEmpty((CharSequence)object3);
        object5 = "getContext(...)";
        if (n9 != 0) {
            object3 = ((VsMediaInfo)object4).getVideoPath();
            object2 = object3 != null ? new File((String)object3) : null;
            if (object2 != null) {
                object3 = ej.f.a;
                object = m02.f().getContext();
                Intrinsics.g(object, (String)object5);
                object3 = ((f$a)object3).m((Context)object);
                object5 = Uri.fromFile((File)object2).toString();
                object3 = ((f$b)object3).g((String)object5);
                int n10 = R$mipmap.home_ic_default_res;
                object3 = ((f$b)object3).i(n10);
                object5 = m02.f();
                ((f$b)object3).d((ImageView)object5);
            }
        } else {
            object3 = ej.f.a;
            object2 = m02.f().getContext();
            Intrinsics.g(object2, (String)object5);
            object3 = ((f$a)object3).m((Context)object2);
            object5 = ((VsMediaInfo)object4).getImagePath();
            object3 = ((f$b)object3).g((String)object5);
            int n11 = R$mipmap.home_ic_default_res;
            object3 = ((f$b)object3).i(n11);
            object5 = m02.f();
            ((f$b)object3).d((ImageView)object5);
        }
        long l10 = ((VsMediaInfo)object4).getVideoSize();
        long l11 = k02.f;
        n9 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
        boolean bl3 = true;
        float f10 = Float.MIN_VALUE;
        object2 = null;
        boolean bl4 = n9 >= 0 ? bl3 : false;
        long l12 = ((VsMediaInfo)object4).getVideoDuration();
        long l13 = l12 - (l8 = (long)k02.g);
        n9 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n9 >= 0) {
            bl = bl3;
            f9 = f10;
        } else {
            bl = false;
            f9 = 0.0f;
        }
        l12 = ((VsMediaInfo)object4).getVideoDuration();
        l8 = k02.h;
        n9 = l12 == l8 ? 0 : (l12 < l8 ? -1 : 1);
        boolean bl5 = n9 < 0 ? bl3 : false;
        n9 = this.n() ? 1 : 0;
        object5 = "";
        int n12 = 8;
        if (n9 != 0) {
            n9 = ((VsMediaInfo)object4).getEnableSelect() ? 1 : 0;
            if (n9 != 0) {
                m02.g().setVisibility(n12);
                object3 = m02.j();
                object5 = k02.l((VsMediaInfo)object4);
                ((TextView)object3).setText((CharSequence)object5);
                object3 = m02.j();
                int n13 = R$drawable.bg_linear_r16;
                ((View)object3).setBackgroundResource(n13);
            } else {
                m02.g().setVisibility(0);
                m02.j().setText((CharSequence)object5);
                object3 = m02.j();
                int n14 = R$drawable.ic_select_number_bro;
                ((View)object3).setBackgroundResource(n14);
            }
        } else {
            object3 = m02.g();
            ((View)object3).setVisibility(n12);
            n9 = ((VsMediaInfo)object4).getEnableSelect() ? 1 : 0;
            if (n9 != 0) {
                object3 = m02.j();
                object5 = k02.l((VsMediaInfo)object4);
                ((TextView)object3).setText((CharSequence)object5);
                object3 = m02.j();
                int n15 = R$drawable.bg_linear_r16;
                ((View)object3).setBackgroundResource(n15);
            } else {
                m02.j().setText((CharSequence)object5);
                object3 = m02.j();
                int n16 = R$drawable.ic_select_number_bro;
                ((View)object3).setBackgroundResource(n16);
            }
        }
        if (bl4 || bl || bl5) {
            object3 = m02.g();
            ((View)object3).setVisibility(0);
        }
        View view = m03.itemView;
        Intrinsics.g(view, "itemView");
        object3 = g02;
        boolean bl6 = bl;
        f10 = f9;
        boolean bl7 = bl5;
        g02 = new g0(bl, bl4, bl5, this, m02, (VsMediaInfo)object4);
        jg.c.c(view, 0L, g02, 1, null);
        view = m02.h();
        object3 = h02;
        h02 = new h0(bl, bl4, bl5, this, m02, (VsMediaInfo)object4);
        object3 = view;
        object = h02;
        jg.c.c(view, 0L, h02, 1, null);
    }

    public void p(m0 object, int n8, List object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "payloads");
        Object object3 = CollectionsKt.k0((List)object2);
        boolean bl = object3 instanceof Boolean;
        if (bl) {
            object2 = this.b;
            Object object4 = (VsMediaInfo)object2.get(n8);
            boolean bl2 = ((VsMediaInfo)object4).getEnableSelect();
            if (bl2) {
                object2 = ((m0)object).j();
                object4 = this.l((VsMediaInfo)object4);
                ((TextView)object2).setText((CharSequence)object4);
                object = ((m0)object).j();
                n8 = R$drawable.bg_linear_r16;
                ((View)object).setBackgroundResource(n8);
            } else {
                object4 = ((m0)object).j();
                object2 = "";
                ((TextView)object4).setText((CharSequence)object2);
                object = ((m0)object).j();
                n8 = R$drawable.ic_select_number_bro;
                ((View)object).setBackgroundResource(n8);
            }
        } else {
            super.onBindViewHolder((RecyclerView$b0)object, n8, (List)object2);
        }
    }

    public m0 u(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = LayoutInflater.from(((View)object).getContext());
        n8 = R$layout.upload_select_video_item;
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.e(object);
        m0 m02 = new m0((View)object);
        return m02;
    }

    public final void x(VsMediaInfo vsMediaInfo) {
        boolean bl;
        Intrinsics.h(vsMediaInfo, "data");
        Object object = ((Iterable)this.b).iterator();
        VsMediaInfo vsMediaInfo2 = vsMediaInfo;
        while (bl = object.hasNext()) {
            String string2;
            VsMediaInfo vsMediaInfo3 = (VsMediaInfo)object.next();
            String string3 = vsMediaInfo3.getVideoPath();
            boolean bl2 = TextUtils.equals(string3, string2 = vsMediaInfo.getVideoPath());
            if (!bl2) continue;
            boolean bl3 = vsMediaInfo.getEnableSelect();
            vsMediaInfo3.setEnableSelect(bl3);
            vsMediaInfo2 = vsMediaInfo3;
        }
        int n8 = vsMediaInfo.getEnableSelect();
        if (n8 != 0) {
            this.y(vsMediaInfo2);
        } else {
            this.z(vsMediaInfo2);
        }
        n8 = this.b.size();
        object = Boolean.TRUE;
        this.notifyItemRangeChanged(0, n8, object);
    }
}

