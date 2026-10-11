package com.transsion.postdetail.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.postdetail.bean.ReportReason;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import so.x;

/* compiled from: source */
public final class h extends RecyclerView.Adapter {

    /* renamed from: d  reason: collision with root package name */
    public static final a f58289d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final List f58290a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f58291b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f58292c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public final class b extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final x f58293a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f58294b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(h hVar, x xVar) {
            super(xVar.getRoot());
            Intrinsics.h(xVar, "binding");
            this.f58294b = hVar;
            this.f58293a = xVar;
        }

        public final x f() {
            return this.f58293a;
        }
    }

    public h(List list) {
        Intrinsics.h(list, "reasons");
        this.f58290a = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.postdetail.bean.ReportReason} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void k(com.transsion.postdetail.ui.adapter.h r2, int r3, so.x r4, android.view.View r5) {
        /*
            java.lang.Integer r5 = r2.f58291b
            r0 = 0
            if (r5 != 0) goto L_0x0006
            goto L_0x000e
        L_0x0006:
            int r1 = r5.intValue()
            if (r1 != r3) goto L_0x000e
            r1 = r0
            goto L_0x0012
        L_0x000e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
        L_0x0012:
            r2.f58291b = r1
            androidx.appcompat.widget.AppCompatCheckBox r4 = r4.f63597b
            if (r1 != 0) goto L_0x0019
            goto L_0x0021
        L_0x0019:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x0021
            r1 = 1
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            r4.setSelected(r1)
            if (r5 == 0) goto L_0x0032
            int r4 = r5.intValue()
            if (r4 == r3) goto L_0x0032
            java.lang.String r3 = "selection_changed"
            r2.notifyItemChanged(r4, r3)
        L_0x0032:
            kotlin.jvm.functions.Function1 r3 = r2.f58292c
            if (r3 == 0) goto L_0x004a
            java.lang.Integer r4 = r2.f58291b
            if (r4 == 0) goto L_0x0047
            int r4 = r4.intValue()
            java.util.List r2 = r2.f58290a
            java.lang.Object r2 = r2.get(r4)
            r0 = r2
            com.transsion.postdetail.bean.ReportReason r0 = (com.transsion.postdetail.bean.ReportReason) r0
        L_0x0047:
            r3.invoke(r0)
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.adapter.h.k(com.transsion.postdetail.ui.adapter.h, int, so.x, android.view.View):void");
    }

    public int getItemCount() {
        return this.f58290a.size();
    }

    public final Integer h() {
        return this.f58291b;
    }

    /* renamed from: i */
    public void onBindViewHolder(b bVar, int i11) {
        boolean z10;
        Intrinsics.h(bVar, "holder");
        ReportReason reportReason = (ReportReason) this.f58290a.get(i11);
        Integer num = this.f58291b;
        if (num != null && num.intValue() == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        x f11 = bVar.f();
        f11.f63598c.setText(reportReason.getTitle());
        f11.f63597b.setSelected(z10);
        if (i11 == this.f58290a.size() - 1) {
            f11.getRoot().setBackgroundResource(R$drawable.bg_radius_bottom_6_color_white_6p);
        } else if (i11 == 0) {
            f11.getRoot().setBackgroundResource(R$drawable.bg_radius_top_6_color_white_6p);
        } else {
            f11.getRoot().setBackgroundResource(R$color.white_6);
        }
        f11.getRoot().setOnClickListener(new g(this, i11, f11));
    }

    /* renamed from: j */
    public void onBindViewHolder(b bVar, int i11, List list) {
        boolean z10;
        Intrinsics.h(bVar, "holder");
        Intrinsics.h(list, "payloads");
        if (list.isEmpty()) {
            super.onBindViewHolder(bVar, i11, list);
            return;
        }
        AppCompatCheckBox appCompatCheckBox = bVar.f().f63597b;
        Integer num = this.f58291b;
        if (num != null && num.intValue() == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        appCompatCheckBox.setSelected(z10);
    }

    /* renamed from: l */
    public b onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        x c11 = x.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new b(this, c11);
    }

    public final void m(Function1 function1) {
        this.f58292c = function1;
    }
}
