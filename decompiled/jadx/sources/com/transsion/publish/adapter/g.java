package com.transsion.publish.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.n;
import com.transsion.publish.ui.GalleryActivity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g extends RecyclerView.Adapter {

    /* renamed from: e  reason: collision with root package name */
    public static final a f59251e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private List f59252a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout.LayoutParams f59253b;

    /* renamed from: c  reason: collision with root package name */
    private int f59254c = ((y.b() - (a0.a(3.0f) * 5)) / 4);

    /* renamed from: d  reason: collision with root package name */
    private boolean f59255d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g() {
        int i11 = this.f59254c;
        this.f59253b = new FrameLayout.LayoutParams(i11, i11);
    }

    private final void j(c cVar, PhotoEntity photoEntity) {
        if (getItemCount() == 0) {
            TextView i11 = cVar.i();
            if (i11 != null) {
                i11.setText("0/9");
            }
        } else {
            List<PhotoEntity> list = this.f59252a;
            boolean z10 = false;
            if (list != null) {
                for (PhotoEntity isAdd : list) {
                    if (isAdd.isAdd()) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                TextView i12 = cVar.i();
                if (i12 != null) {
                    i12.setText((getItemCount() - 1) + "/9");
                }
            } else {
                TextView i13 = cVar.i();
                if (i13 != null) {
                    i13.setText(getItemCount() + "/9");
                }
            }
        }
        View f11 = cVar.f();
        if (f11 != null) {
            f11.setOnClickListener(new f(cVar, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void k(c cVar, g gVar, View view) {
        Context context;
        View f11 = cVar.f();
        if (f11 != null && (context = f11.getContext()) != null) {
            SelectImageActivity.f59382q.a(context, 0, 9 - gVar.l().size(), new ArrayList());
        }
    }

    private final void o(c cVar, PhotoEntity photoEntity, int i11) {
        ImageView h11 = cVar.h();
        if (h11 != null) {
            ((RequestBuilder) Glide.with(cVar.itemView.getContext()).load(photoEntity.getLocalPath()).placeholder(R$drawable.upload_error_cover)).into(h11);
        }
        cVar.itemView.setOnClickListener(new d(this, cVar, i11));
        View g11 = cVar.g();
        if (g11 != null) {
            g11.setOnClickListener(new e(this, photoEntity));
        }
    }

    /* access modifiers changed from: private */
    public static final void p(g gVar, c cVar, int i11, View view) {
        List l11 = gVar.l();
        n.f59343b.a().f(l11);
        GalleryActivity.a aVar = GalleryActivity.f59368f;
        Context context = cVar.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        aVar.a(context, l11, i11, 2, 9);
    }

    /* access modifiers changed from: private */
    public static final void q(g gVar, PhotoEntity photoEntity, View view) {
        if (!gVar.f59255d) {
            gVar.f59255d = false;
            gVar.t(photoEntity);
            gVar.f59255d = false;
        }
    }

    private final void t(PhotoEntity photoEntity) {
        this.f59252a.remove(photoEntity);
        fp.a aVar = new fp.a();
        boolean z10 = false;
        aVar.o(0);
        aVar.n(2);
        Class<fp.a> cls = fp.a.class;
        Class cls2 = FlowEventBus.class;
        if (this.f59252a.size() == 0 || (this.f59252a.size() == 1 && ((PhotoEntity) this.f59252a.get(0)).isAdd())) {
            List list = this.f59252a;
            if (list != null) {
                list.clear();
            }
            notifyDataSetChanged();
            String name = cls.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name, aVar, 0);
            return;
        }
        if (this.f59252a.size() == 8) {
            for (PhotoEntity isAdd : this.f59252a) {
                if (isAdd.isAdd()) {
                    z10 = true;
                }
            }
            if (!z10) {
                PhotoEntity photoEntity2 = new PhotoEntity();
                photoEntity2.setAdd(true);
                this.f59252a.add(photoEntity2);
            }
        }
        String name2 = cls.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name2, aVar, 0);
        notifyDataSetChanged();
    }

    public final void addData(List list) {
        Intrinsics.h(list, "data");
        int size = this.f59252a.size();
        this.f59252a.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public int getItemCount() {
        return this.f59252a.size();
    }

    public int getItemViewType(int i11) {
        if (((PhotoEntity) this.f59252a.get(i11)).isAdd()) {
            return 2;
        }
        return 1;
    }

    public final List l() {
        ArrayList arrayList = new ArrayList();
        for (PhotoEntity photoEntity : this.f59252a) {
            if (!photoEntity.isAdd()) {
                arrayList.add(photoEntity);
            }
        }
        return arrayList;
    }

    public final List m() {
        return this.f59252a;
    }

    public final boolean n() {
        List list = this.f59252a;
        if (list == null || !list.isEmpty()) {
            return false;
        }
        return true;
    }

    /* renamed from: r */
    public void onBindViewHolder(c cVar, int i11) {
        Intrinsics.h(cVar, "holder");
        PhotoEntity photoEntity = (PhotoEntity) this.f59252a.get(i11);
        if (photoEntity.isAdd()) {
            j(cVar, photoEntity);
        } else {
            o(cVar, photoEntity, i11);
        }
    }

    /* renamed from: s */
    public c onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 1) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_image, (ViewGroup) null));
        }
        if (i11 != 2) {
            return new c((View) null);
        }
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_add_image, (ViewGroup) null));
    }

    public final void setData(List list) {
        Intrinsics.h(list, "data");
        this.f59252a.clear();
        this.f59252a.addAll(list);
        notifyDataSetChanged();
    }

    public final void u() {
        List list = this.f59252a;
        if (list != null) {
            list.clear();
        }
        notifyDataSetChanged();
    }
}
