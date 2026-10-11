/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.app.Activity;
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
import com.transsion.publish.adapter.d0;
import com.transsion.publish.adapter.e0$a;
import com.transsion.publish.adapter.f0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.n;
import com.transsion.publish.ui.ClippingImageActivity;
import com.transsion.publish.ui.ClippingImageActivity$a;
import com.transsion.publish.ui.GalleryActivity;
import com.transsion.publish.ui.GalleryActivity$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import uh.b;
import uh.b$a;

public final class e0
extends RecyclerView$Adapter {
    private final Function1 a;
    private List b;
    private FrameLayout.LayoutParams c;
    private int d;
    private List e;
    private int f;
    private int g;
    private Activity h;
    private int i;

    public e0(Function1 object) {
        Intrinsics.h(object, "selectItem");
        this.a = object;
        object = new ArrayList();
        this.b = object;
        object = new ArrayList();
        this.e = object;
        this.f = 9;
        this.i = 10240;
        int n8 = y.b();
        int n9 = a0.a(3.0f) * 5;
        n9 = this.d = (n8 = (n8 - n9) / 4);
        this.c = object = new FrameLayout.LayoutParams(n9, n9);
    }

    public static /* synthetic */ void g(f0 f02, e0 e02, PhotoEntity photoEntity, int n8, View view) {
        e0.v(f02, e02, photoEntity, n8, view);
    }

    public static final /* synthetic */ void h(e0 e02, PhotoEntity photoEntity, f0 f02) {
        e02.m(photoEntity, f02);
    }

    public static final /* synthetic */ Activity i(e0 e02) {
        return e02.h;
    }

    public static final /* synthetic */ int j(e0 e02) {
        return e02.g;
    }

    public static final /* synthetic */ void k(e0 e02, PhotoEntity photoEntity, f0 f02, boolean bl) {
        e02.s(photoEntity, f02, bl);
    }

    public static final /* synthetic */ boolean l(e0 e02) {
        return e02.t();
    }

    private final void m(PhotoEntity object, f0 f02) {
        this.o((PhotoEntity)object);
        this.e.add(object);
        Object object2 = this.a;
        int n8 = this.e.size();
        Integer n9 = n8;
        object2.invoke(n9);
        boolean bl = true;
        ((PhotoEntity)object).setEnableSelect(bl);
        object2 = f02.h();
        object = this.p((PhotoEntity)object);
        ((TextView)object2).setText((CharSequence)object);
        object = f02.h();
        int n10 = R$drawable.bg_linear_r16;
        ((View)object).setBackgroundResource(n10);
        boolean bl2 = this.t();
        if (bl2) {
            this.notifyDataSetChanged();
        }
    }

    private final void o(PhotoEntity object) {
        boolean bl;
        Object object2 = ((Iterable)this.e).iterator();
        PhotoEntity photoEntity = null;
        while (bl = object2.hasNext()) {
            String string2;
            PhotoEntity photoEntity2 = (PhotoEntity)object2.next();
            String string3 = photoEntity2.getLocalPath();
            boolean bl2 = TextUtils.equals(string3, string2 = ((PhotoEntity)object).getLocalPath());
            if (!bl2) continue;
            photoEntity = photoEntity2;
        }
        object2 = this.e;
        boolean bl3 = object2.contains(object);
        if (bl3) {
            object2 = this.e;
            object2.remove(object);
        }
        if (photoEntity != null) {
            object = this.e;
            object.remove(photoEntity);
        }
    }

    private final String p(PhotoEntity photoEntity) {
        boolean bl;
        Iterator iterator = ((Iterable)this.e).iterator();
        int n8 = 0;
        String string2 = null;
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object = (PhotoEntity)object;
            string2 = photoEntity.getLocalPath();
            n8 = Intrinsics.c(string2, object = ((PhotoEntity)object).getLocalPath()) ? 1 : 0;
            if (n8 != 0) {
                return String.valueOf(n9);
            }
            n8 = n9;
        }
        return "-1";
    }

    private final void s(PhotoEntity object, f0 f02, boolean bl) {
        boolean bl2 = ((PhotoEntity)object).getEnableSelect();
        if (bl2) {
            this.o((PhotoEntity)object);
            Object object2 = this.a;
            int n8 = this.e.size();
            Integer n9 = n8;
            object2.invoke(n9);
            bl2 = false;
            ((PhotoEntity)object).setEnableSelect(false);
            object = f02.h();
            object2 = "";
            ((TextView)object).setText((CharSequence)object2);
            object = f02.h();
            int n10 = R$drawable.ic_select_number_bro;
            ((View)object).setBackgroundResource(n10);
            if (bl) {
                this.notifyDataSetChanged();
            }
        }
    }

    private final boolean t() {
        int n8;
        List list2 = this.e;
        int n9 = list2.size();
        if (n9 >= (n8 = this.f)) {
            n9 = 1;
        } else {
            n9 = 0;
            list2 = null;
        }
        return n9 != 0;
    }

    private static final void v(f0 object, e0 object2, PhotoEntity object3, int n8, View object4) {
        object4 = null;
        int n9 = 1;
        Object object5 = ((f0)object).i();
        int n10 = ((View)object5).getVisibility();
        if (n10 == 0) {
            int n11;
            object = ((e0)object2).h;
            if (object == null || (object = ((Context)object).getString(n11 = R$string.add_img_max_tips)) == null) {
                object = "";
            }
            object3 = StringCompanionObject.a;
            object2 = ((e0)object2).f;
            object3 = new Object[n9];
            object3[0] = object2;
            object2 = Arrays.copyOf(object3, n9);
            object = String.format((String)object, (Object[])object2);
            Intrinsics.g(object, "format(...)");
            com.tn.lib.widget.toast.core.h.a.l((CharSequence)object);
            return;
        }
        n10 = ((e0)object2).g;
        int n12 = 5;
        if (n10 != n12 && n10 != (n12 = 7)) {
            object3 = n.b.a();
            object4 = ((e0)object2).b;
            ((n)object3).f((List)object4);
            GalleryActivity$a galleryActivity$a = GalleryActivity.f;
            object5 = ((RecyclerView$b0)object).itemView.getContext();
            object = "getContext(...)";
            Intrinsics.g(object5, (String)object);
            List list2 = ((e0)object2).e;
            int n13 = 1;
            int n14 = ((e0)object2).f;
            int n15 = n8;
            galleryActivity$a.a((Context)object5, list2, n8, n13, n14);
        } else {
            long l8;
            long l9 = ((PhotoEntity)object3).getImageSize();
            long l10 = l9 - (l8 = (long)((e0)object2).i);
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 > 0) {
                object = uh.b.a;
                object2 = ((Context)Utils.a()).getResources();
                int n16 = R$string.add_media_max_size_tips;
                Integer n17 = 10;
                Object[] objectArray = new Object[n9];
                objectArray[0] = n17;
                object2 = ((Resources)object2).getString(n16, objectArray);
                ((b$a)object).e((CharSequence)object2);
                return;
            }
            String string2 = ((PhotoEntity)object3).getLocalPath();
            if (string2 != null && (object5 = ((e0)object2).h) != null) {
                ClippingImageActivity$a clippingImageActivity$a = ClippingImageActivity.j;
                int n18 = ((e0)object2).g;
                int n19 = 8;
                boolean bl = false;
                ClippingImageActivity$a.b(clippingImageActivity$a, (Activity)object5, string2, n18, null, n19, null);
            }
        }
    }

    public final void A(PhotoEntity photoEntity) {
        List list2;
        boolean bl;
        if (photoEntity != null && !(bl = (list2 = this.e).contains(photoEntity))) {
            list2 = this.e;
            list2.add(photoEntity);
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

    public final void n() {
        List list2 = this.e;
        if (list2 != null) {
            list2.clear();
        }
    }

    public final List q() {
        return this.b;
    }

    public final List r() {
        return this.e;
    }

    public void u(f0 f02, int n8) {
        int n9;
        Object object;
        Intrinsics.h(f02, "holder");
        PhotoEntity photoEntity = (PhotoEntity)this.b.get(n8);
        Object object2 = f02.itemView;
        Object object3 = this.c;
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
        object2 = photoEntity.getThumbPath();
        int n10 = TextUtils.isEmpty((CharSequence)object2);
        object3 = "getContext(...)";
        if (n10 != 0) {
            object2 = photoEntity.getLocalPath();
            if (object2 != null && (n10 = object2.length()) > 0) {
                object = photoEntity.getLocalPath();
                object2 = new File((String)object);
                object = ej.f.a;
                Context context = f02.f().getContext();
                Intrinsics.g(context, (String)object3);
                object3 = ((f$a)object).m(context);
                object2 = Uri.fromFile((File)object2).toString();
                object2 = ((f$b)object3).g((String)object2);
                n9 = R$mipmap.home_ic_default_res;
                object2 = ((f$b)object2).i(n9).j(0);
                n9 = this.d;
                object2 = ((f$b)object2).m(n9);
                n9 = this.d;
                object2 = ((f$b)object2).c(n9);
                object3 = f02.f();
                ((f$b)object2).d((ImageView)object3);
            }
        } else {
            object = photoEntity.getThumbPath();
            object2 = new File((String)object);
            object = ej.f.a;
            Context context = f02.f().getContext();
            Intrinsics.g(context, (String)object3);
            object3 = ((f$a)object).m(context);
            object2 = Uri.fromFile((File)object2).toString();
            object2 = ((f$b)object3).g((String)object2);
            n9 = R$mipmap.home_ic_default_res;
            object2 = ((f$b)object2).i(n9).j(0);
            n9 = this.d;
            object2 = ((f$b)object2).m(n9);
            n9 = this.d;
            object2 = ((f$b)object2).c(n9);
            object3 = f02.f();
            ((f$b)object2).d((ImageView)object3);
        }
        n10 = this.g;
        n9 = 8;
        if (n10 == 0) {
            n10 = this.t() ? 1 : 0;
            object = "";
            if (n10 != 0) {
                n10 = photoEntity.getEnableSelect() ? 1 : 0;
                if (n10 != 0) {
                    f02.i().setVisibility(n9);
                    object2 = f02.h();
                    object3 = this.p(photoEntity);
                    ((TextView)object2).setText((CharSequence)object3);
                    object2 = f02.h();
                    n9 = R$drawable.bg_linear_r16;
                    ((View)object2).setBackgroundResource(n9);
                } else {
                    f02.i().setVisibility(0);
                    f02.h().setText((CharSequence)object);
                    object2 = f02.h();
                    n9 = R$drawable.ic_select_number_bro;
                    ((View)object2).setBackgroundResource(n9);
                }
            } else {
                object2 = f02.i();
                ((View)object2).setVisibility(n9);
                n10 = photoEntity.getEnableSelect() ? 1 : 0;
                if (n10 != 0) {
                    object2 = f02.h();
                    object3 = this.p(photoEntity);
                    ((TextView)object2).setText((CharSequence)object3);
                    object2 = f02.h();
                    n9 = R$drawable.bg_linear_r16;
                    ((View)object2).setBackgroundResource(n9);
                } else {
                    f02.h().setText((CharSequence)object);
                    object2 = f02.h();
                    n9 = R$drawable.ic_select_number_bro;
                    ((View)object2).setBackgroundResource(n9);
                }
            }
        } else {
            f02.i().setVisibility(n9);
            object2 = f02.h();
            ((View)object2).setBackgroundResource(0);
        }
        object2 = f02.itemView;
        object3 = new d0(f02, this, photoEntity, n8);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        View view = f02.g();
        object2 = new e0$a(this, photoEntity, f02);
        view.setOnClickListener((View.OnClickListener)object2);
    }

    public f0 w(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = LayoutInflater.from(((View)object).getContext());
        n8 = R$layout.item_select_image;
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.e(object);
        f0 f02 = new f0((View)object);
        return f02;
    }

    public final void x() {
        Object object = this.b;
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                PhotoEntity photoEntity = (PhotoEntity)object.next();
                photoEntity.setEnableSelect(false);
            }
        }
    }

    public final void y(int n8, Activity activity) {
        Intrinsics.h(activity, "activity");
        this.g = n8;
        this.h = activity;
    }

    public final void z(int n8) {
        this.f = n8;
    }
}

