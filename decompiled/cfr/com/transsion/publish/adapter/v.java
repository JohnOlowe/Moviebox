/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.adapter.l0;
import com.transsion.publish.adapter.s;
import com.transsion.publish.adapter.t;
import com.transsion.publish.adapter.u;
import com.transsion.publish.adapter.v$a;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.ui.SelectVideoActivity;
import com.transsion.publish.ui.VideoPreviewActivity;
import com.transsion.publish.ui.VideoPreviewActivity$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import ej.f$b;
import fp.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class v
extends RecyclerView$Adapter {
    public static final v$a e;
    private List a;
    private FrameLayout.LayoutParams b;
    private int c;
    private boolean d;

    static {
        v$a v$a;
        e = v$a = new v$a(null);
    }

    public v() {
        Object object = new ArrayList();
        this.a = object;
        int n8 = y.b();
        int n9 = a0.a(3.0f) * 5;
        n9 = this.c = (n8 = (n8 - n9) / 4);
        this.b = object = new FrameLayout.LayoutParams(n9, n9);
    }

    public static /* synthetic */ void g(l0 l02, VsMediaInfo vsMediaInfo, View view) {
        v.p(l02, vsMediaInfo, view);
    }

    public static /* synthetic */ void h(v v8, View view) {
        v.q(v8, view);
    }

    public static /* synthetic */ void i(l0 l02, View view) {
        v.k(l02, view);
    }

    private final void j(l0 l02, VsMediaInfo object) {
        object = l02.i();
        if (object != null) {
            int n8 = 4;
            ((View)object).setVisibility(n8);
        }
        if ((object = l02.f()) != null) {
            u u8 = new u(l02);
            ((View)object).setOnClickListener(u8);
        }
    }

    private static final void k(l0 l02, View object) {
        Context context = l02.itemView.getContext();
        object = new Intent(context, SelectVideoActivity.class);
        ((Intent)object).setFlags(0x10000000);
        l02.itemView.getContext().startActivity((Intent)object);
    }

    private final void o(l0 object, VsMediaInfo object2, int n8) {
        Object object3 = ((RecyclerView$b0)object).itemView;
        View.OnClickListener onClickListener = new s((l0)object, (VsMediaInfo)object2);
        ((View)object3).setOnClickListener(onClickListener);
        object3 = ((l0)object).g();
        if (object3 != null) {
            onClickListener = new t(this);
            ((View)object3).setOnClickListener(onClickListener);
        }
        object3 = ((VsMediaInfo)object2).getImagePath();
        n8 = TextUtils.isEmpty((CharSequence)object3) ? 1 : 0;
        int n9 = 4;
        String string2 = "getContext(...)";
        if (n8 != 0) {
            object2 = ((VsMediaInfo)object2).getVideoPath();
            object3 = new File((String)object2);
            object2 = ((l0)object).h();
            if (object2 != null) {
                f$a f$a = f.a;
                object = ((RecyclerView$b0)object).itemView.getContext();
                Intrinsics.g(object, string2);
                object = f$a.m((Context)object);
                object3 = Uri.fromFile((File)object3).toString();
                object = ((f$b)object).g((String)object3);
                n8 = R$drawable.upload_error_cover;
                object = ((f$b)object).i(n8).j(n9);
                ((f$b)object).d((ImageView)object2);
            }
        } else {
            object3 = ((l0)object).h();
            if (object3 != null) {
                f$a f$a = f.a;
                object = ((RecyclerView$b0)object).itemView.getContext();
                Intrinsics.g(object, string2);
                object = f$a.m((Context)object);
                object2 = ((VsMediaInfo)object2).getImagePath();
                object = ((f$b)object).g((String)object2);
                int n10 = R$drawable.upload_error_cover;
                object = ((f$b)object).i(n10).j(n9);
                ((f$b)object).d((ImageView)object3);
            }
        }
    }

    private static final void p(l0 object, VsMediaInfo vsMediaInfo, View object2) {
        object2 = VideoPreviewActivity.f;
        object = ((RecyclerView$b0)object).itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        ((VideoPreviewActivity$a)object2).a((Context)object, vsMediaInfo, 1);
    }

    private static final void q(v v8, View view) {
        boolean bl = v8.d;
        if (bl) {
            return;
        }
        v8.d = false;
        a a9 = new a();
        Object object = 1;
        a9.o((Integer)object);
        object = 2;
        a9.n((Integer)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object).postEvent(string2, a9, 0L);
        v8.notifyDataSetChanged();
        v8.d = false;
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int n8) {
        List list2 = this.a;
        VsMediaInfo vsMediaInfo = (VsMediaInfo)list2.get(n8);
        if ((n8 = (int)(vsMediaInfo.isAdd() ? 1 : 0)) != 0) {
            return 2;
        }
        return 1;
    }

    public final List l() {
        ArrayList<VsMediaInfo> arrayList = new ArrayList<VsMediaInfo>();
        Object object = this.a;
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                VsMediaInfo vsMediaInfo = (VsMediaInfo)object.next();
                boolean bl2 = vsMediaInfo.isAdd();
                if (bl2) continue;
                arrayList.add(vsMediaInfo);
            }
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

    public void r(l0 l02, int n8) {
        Intrinsics.h(l02, "holder");
        VsMediaInfo vsMediaInfo = (VsMediaInfo)this.a.get(n8);
        boolean bl = vsMediaInfo.isAdd();
        if (bl) {
            this.j(l02, vsMediaInfo);
        } else {
            this.o(l02, vsMediaInfo, n8);
        }
    }

    public l0 s(ViewGroup object, int n8) {
        String string2 = "parent";
        Intrinsics.h(object, string2);
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                object = new l0(null);
                return object;
            }
            object = LayoutInflater.from(((View)object).getContext());
            n8 = R$layout.item_publish_add_video;
            object = ((LayoutInflater)object).inflate(n8, null);
            l0 l02 = new l0((View)object);
            return l02;
        }
        object = LayoutInflater.from(((View)object).getContext());
        n8 = R$layout.item_publish_video;
        object = ((LayoutInflater)object).inflate(n8, null);
        l0 l03 = new l0((View)object);
        return l03;
    }

    public final void setData(List collection) {
        Intrinsics.h(collection, "data");
        this.a.clear();
        List list2 = this.a;
        collection = collection;
        list2.addAll(collection);
        this.notifyDataSetChanged();
    }

    public final void t() {
        List list2 = this.a;
        if (list2 != null) {
            list2.clear();
        }
        this.notifyDataSetChanged();
    }
}

