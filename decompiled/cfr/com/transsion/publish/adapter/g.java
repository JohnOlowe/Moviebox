/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.adapter.c;
import com.transsion.publish.adapter.d;
import com.transsion.publish.adapter.e;
import com.transsion.publish.adapter.f;
import com.transsion.publish.adapter.g$a;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.n;
import com.transsion.publish.ui.GalleryActivity;
import com.transsion.publish.ui.GalleryActivity$a;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.publish.ui.SelectImageActivity$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import fp.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class g
extends RecyclerView$Adapter {
    public static final g$a e;
    private List a;
    private FrameLayout.LayoutParams b;
    private int c;
    private boolean d;

    static {
        g$a g$a;
        e = g$a = new g$a(null);
    }

    public g() {
        Object object = new ArrayList();
        this.a = object;
        int n8 = y.b();
        int n9 = a0.a(3.0f) * 5;
        n9 = this.c = (n8 = (n8 - n9) / 4);
        this.b = object = new FrameLayout.LayoutParams(n9, n9);
    }

    public static /* synthetic */ void g(g g9, PhotoEntity photoEntity, View view) {
        g.q(g9, photoEntity, view);
    }

    public static /* synthetic */ void h(g g9, c c9, int n8, View view) {
        g.p(g9, c9, n8, view);
    }

    public static /* synthetic */ void i(c c9, g g9, View view) {
        g.k(c9, g9, view);
    }

    private final void j(c c9, PhotoEntity object) {
        Object object2;
        int n8 = this.getItemCount();
        if (n8 == 0) {
            object = c9.i();
            if (object != null) {
                object2 = "0/9";
                ((TextView)object).setText((CharSequence)object2);
            }
        } else {
            Serializable serializable;
            int n9;
            object = this.a;
            int n10 = 1;
            int n11 = 0;
            TextView textView = null;
            if (object != null) {
                object = ((Iterable)object).iterator();
                while ((n9 = object.hasNext()) != 0) {
                    serializable = (PhotoEntity)object.next();
                    n9 = ((PhotoEntity)serializable).isAdd() ? 1 : 0;
                    if (n9 == 0) continue;
                    n11 = n10;
                }
            }
            object = "/9";
            if (n11 != 0) {
                textView = c9.i();
                if (textView != null) {
                    n9 = this.getItemCount() - n10;
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append(n9);
                    ((StringBuilder)object2).append((String)object);
                    object = ((StringBuilder)object2).toString();
                    textView.setText((CharSequence)object);
                }
            } else {
                object2 = c9.i();
                if (object2 != null) {
                    n11 = this.getItemCount();
                    serializable = new StringBuilder();
                    ((StringBuilder)serializable).append(n11);
                    ((StringBuilder)serializable).append((String)object);
                    object = ((StringBuilder)serializable).toString();
                    ((TextView)object2).setText((CharSequence)object);
                }
            }
        }
        if ((object = c9.f()) != null) {
            object2 = new f(c9, this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void k(c object, g object2, View object3) {
        if ((object = ((c)object).f()) != null && (object = ((View)object).getContext()) != null) {
            object3 = SelectImageActivity.q;
            object2 = ((g)object2).l();
            int n8 = object2.size();
            n8 = 9 - n8;
            ArrayList arrayList = new ArrayList();
            ((SelectImageActivity$a)object3).a((Context)object, 0, n8, arrayList);
        }
    }

    private final void o(c object, PhotoEntity photoEntity, int n8) {
        Object object2;
        View view = ((c)object).h();
        if (view != null) {
            object2 = Glide.with(((RecyclerView$b0)object).itemView.getContext());
            String string2 = photoEntity.getLocalPath();
            object2 = ((RequestManager)object2).load(string2);
            int n9 = R$drawable.upload_error_cover;
            object2 = (RequestBuilder)((BaseRequestOptions)object2).placeholder(n9);
            ((RequestBuilder)object2).into((ImageView)view);
        }
        view = ((RecyclerView$b0)object).itemView;
        object2 = new d(this, (c)object, n8);
        view.setOnClickListener((View.OnClickListener)object2);
        object = ((c)object).g();
        if (object != null) {
            e e9 = new e(this, photoEntity);
            ((View)object).setOnClickListener(e9);
        }
    }

    private static final void p(g g9, c c9, int n8, View view) {
        List list2 = g9.l();
        n.b.a().f(list2);
        GalleryActivity$a galleryActivity$a = GalleryActivity.f;
        Context context = c9.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        galleryActivity$a.a(context, list2, n8, 2, 9);
    }

    private static final void q(g g9, PhotoEntity photoEntity, View view) {
        boolean bl = g9.d;
        if (bl) {
            return;
        }
        g9.d = false;
        g9.t(photoEntity);
        g9.d = false;
    }

    private final void t(PhotoEntity object) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        this.a.remove(object);
        object = new a();
        boolean bl22 = false;
        Object object2 = null;
        Object object3 = 0;
        ((a)object).o((Integer)object3);
        object3 = 2;
        ((a)object).n((Integer)object3);
        object3 = this.a;
        int bl32 = object3.size();
        String string2 = "getName(...)";
        Class<a> clazz = a.class;
        Class<FlowEventBus> clazz2 = FlowEventBus.class;
        long l8 = 0L;
        if (!(bl32 == 0 || (bl3 = (object3 = this.a).size()) == (bl2 = true) && (bl = ((PhotoEntity)(object3 = (PhotoEntity)this.a.get(0))).isAdd()))) {
            int n8;
            object3 = this.a;
            int n9 = object3.size();
            if (n9 == (n8 = 8)) {
                object3 = ((Iterable)this.a).iterator();
                while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                    PhotoEntity photoEntity = (PhotoEntity)object3.next();
                    n8 = photoEntity.isAdd() ? 1 : 0;
                    if (n8 == 0) continue;
                    bl22 = bl2;
                }
                if (!bl22) {
                    object2 = new PhotoEntity();
                    ((PhotoEntity)object2).setAdd(bl2);
                    object3 = this.a;
                    object3.add(object2);
                }
            }
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(clazz2);
            object3 = clazz.getName();
            Intrinsics.g(object3, string2);
            ((FlowEventBus)object2).postEvent((String)object3, object, l8);
            this.notifyDataSetChanged();
            return;
        }
        object2 = this.a;
        if (object2 != null) {
            object2.clear();
        }
        this.notifyDataSetChanged();
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(clazz2);
        object3 = clazz.getName();
        Intrinsics.g(object3, string2);
        ((FlowEventBus)object2).postEvent((String)object3, object, l8);
    }

    public final void addData(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = this.a.size();
        List list3 = this.a;
        Collection collection = list2;
        collection = list2;
        list3.addAll(collection);
        int n9 = list2.size();
        this.notifyItemRangeInserted(n8, n9);
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int n8) {
        List list2 = this.a;
        PhotoEntity photoEntity = (PhotoEntity)list2.get(n8);
        if ((n8 = (int)(photoEntity.isAdd() ? 1 : 0)) != 0) {
            return 2;
        }
        return 1;
    }

    public final List l() {
        boolean bl;
        ArrayList<PhotoEntity> arrayList = new ArrayList<PhotoEntity>();
        Iterator iterator = ((Iterable)this.a).iterator();
        while (bl = iterator.hasNext()) {
            PhotoEntity photoEntity = (PhotoEntity)iterator.next();
            boolean bl2 = photoEntity.isAdd();
            if (bl2) continue;
            arrayList.add(photoEntity);
        }
        return arrayList;
    }

    public final List m() {
        return this.a;
    }

    public final boolean n() {
        boolean bl;
        boolean bl2;
        Collection collection = this.a;
        boolean bl3 = false;
        if (collection != null && (bl2 = (collection = (Collection)collection).isEmpty()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    public void r(c c9, int n8) {
        Intrinsics.h(c9, "holder");
        PhotoEntity photoEntity = (PhotoEntity)this.a.get(n8);
        boolean bl = photoEntity.isAdd();
        if (bl) {
            this.j(c9, photoEntity);
        } else {
            this.o(c9, photoEntity, n8);
        }
    }

    public c s(ViewGroup object, int n8) {
        String string2 = "parent";
        Intrinsics.h(object, string2);
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                object = new c(null);
                return object;
            }
            object = LayoutInflater.from(((View)object).getContext());
            n8 = R$layout.item_publish_add_image;
            object = ((LayoutInflater)object).inflate(n8, null);
            c c9 = new c((View)object);
            return c9;
        }
        object = LayoutInflater.from(((View)object).getContext());
        n8 = R$layout.item_publish_image;
        object = ((LayoutInflater)object).inflate(n8, null);
        c c10 = new c((View)object);
        return c10;
    }

    public final void setData(List collection) {
        Intrinsics.h(collection, "data");
        this.a.clear();
        List list2 = this.a;
        collection = collection;
        list2.addAll(collection);
        this.notifyDataSetChanged();
    }

    public final void u() {
        List list2 = this.a;
        if (list2 != null) {
            list2.clear();
        }
        this.notifyDataSetChanged();
    }
}

