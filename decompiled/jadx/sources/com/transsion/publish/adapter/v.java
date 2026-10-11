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
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.ui.SelectVideoActivity;
import com.transsion.publish.ui.VideoPreviewActivity;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class v extends RecyclerView.Adapter {

    /* renamed from: e  reason: collision with root package name */
    public static final a f59318e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private List f59319a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout.LayoutParams f59320b;

    /* renamed from: c  reason: collision with root package name */
    private int f59321c = ((y.b() - (a0.a(3.0f) * 5)) / 4);

    /* renamed from: d  reason: collision with root package name */
    private boolean f59322d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public v() {
        int i11 = this.f59321c;
        this.f59320b = new FrameLayout.LayoutParams(i11, i11);
    }

    private final void j(l0 l0Var, VsMediaInfo vsMediaInfo) {
        TextView i11 = l0Var.i();
        if (i11 != null) {
            i11.setVisibility(4);
        }
        View f11 = l0Var.f();
        if (f11 != null) {
            f11.setOnClickListener(new u(l0Var));
        }
    }

    /* access modifiers changed from: private */
    public static final void k(l0 l0Var, View view) {
        Intent intent = new Intent(l0Var.itemView.getContext(), SelectVideoActivity.class);
        intent.setFlags(ASTNode.DEOP);
        l0Var.itemView.getContext().startActivity(intent);
    }

    private final void o(l0 l0Var, VsMediaInfo vsMediaInfo, int i11) {
        l0Var.itemView.setOnClickListener(new s(l0Var, vsMediaInfo));
        View g11 = l0Var.g();
        if (g11 != null) {
            g11.setOnClickListener(new t(this));
        }
        if (TextUtils.isEmpty(vsMediaInfo.getImagePath())) {
            File file = new File(vsMediaInfo.getVideoPath());
            ImageView h11 = l0Var.h();
            if (h11 != null) {
                f.a aVar = f.f61182a;
                Context context = l0Var.itemView.getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(Uri.fromFile(file).toString()).i(R$drawable.upload_error_cover).j(4).d(h11);
                return;
            }
            return;
        }
        ImageView h12 = l0Var.h();
        if (h12 != null) {
            f.a aVar2 = f.f61182a;
            Context context2 = l0Var.itemView.getContext();
            Intrinsics.g(context2, "getContext(...)");
            aVar2.m(context2).g(vsMediaInfo.getImagePath()).i(R$drawable.upload_error_cover).j(4).d(h12);
        }
    }

    /* access modifiers changed from: private */
    public static final void p(l0 l0Var, VsMediaInfo vsMediaInfo, View view) {
        VideoPreviewActivity.a aVar = VideoPreviewActivity.f59439f;
        Context context = l0Var.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        aVar.a(context, vsMediaInfo, 1);
    }

    /* access modifiers changed from: private */
    public static final void q(v vVar, View view) {
        if (!vVar.f59322d) {
            vVar.f59322d = false;
            fp.a aVar = new fp.a();
            aVar.o(1);
            aVar.n(2);
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
            vVar.notifyDataSetChanged();
            vVar.f59322d = false;
        }
    }

    public int getItemCount() {
        return this.f59319a.size();
    }

    public int getItemViewType(int i11) {
        if (((VsMediaInfo) this.f59319a.get(i11)).isAdd()) {
            return 2;
        }
        return 1;
    }

    public final List l() {
        ArrayList arrayList = new ArrayList();
        List<VsMediaInfo> list = this.f59319a;
        if (list != null) {
            for (VsMediaInfo vsMediaInfo : list) {
                if (!vsMediaInfo.isAdd()) {
                    arrayList.add(vsMediaInfo);
                }
            }
        }
        return arrayList;
    }

    public final List m() {
        return this.f59319a;
    }

    public final boolean n() {
        List list = this.f59319a;
        if (list == null || !list.isEmpty()) {
            return false;
        }
        return true;
    }

    /* renamed from: r */
    public void onBindViewHolder(l0 l0Var, int i11) {
        Intrinsics.h(l0Var, "holder");
        VsMediaInfo vsMediaInfo = (VsMediaInfo) this.f59319a.get(i11);
        if (vsMediaInfo.isAdd()) {
            j(l0Var, vsMediaInfo);
        } else {
            o(l0Var, vsMediaInfo, i11);
        }
    }

    /* renamed from: s */
    public l0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 1) {
            return new l0(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_video, (ViewGroup) null));
        }
        if (i11 != 2) {
            return new l0((View) null);
        }
        return new l0(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_publish_add_video, (ViewGroup) null));
    }

    public final void setData(List list) {
        Intrinsics.h(list, "data");
        this.f59319a.clear();
        this.f59319a.addAll(list);
        notifyDataSetChanged();
    }

    public final void t() {
        List list = this.f59319a;
        if (list != null) {
            list.clear();
        }
        notifyDataSetChanged();
    }
}
