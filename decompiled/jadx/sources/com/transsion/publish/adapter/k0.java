package com.transsion.publish.adapter;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$mipmap;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.ui.VideoPreviewActivity;
import ej.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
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

/* compiled from: source */
public final class k0 extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final Function1 f59280a;

    /* renamed from: b  reason: collision with root package name */
    private List f59281b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private FrameLayout.LayoutParams f59282c;

    /* renamed from: d  reason: collision with root package name */
    private List f59283d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private int f59284e = 1;

    /* renamed from: f  reason: collision with root package name */
    private int f59285f = 52428800;

    /* renamed from: g  reason: collision with root package name */
    private int f59286g = 1200000;

    /* renamed from: h  reason: collision with root package name */
    private int f59287h = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;

    public k0(Function1 function1) {
        Intrinsics.h(function1, "selectItem");
        this.f59280a = function1;
        int b11 = (y.b() - (a0.a(3.0f) * 5)) / 4;
        this.f59282c = new FrameLayout.LayoutParams(b11, b11);
    }

    private final void k(m0 m0Var, Function0 function0) {
        if (!n() || m0Var.g().getVisibility() != 0) {
            function0.invoke();
            return;
        }
        String string = Utils.a().getString(R$string.add_video_max_tips);
        Intrinsics.g(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.f59284e)}, 1));
        Intrinsics.g(format, "format(...)");
        h.f33286a.l(format);
    }

    private final String l(VsMediaInfo vsMediaInfo) {
        int i11 = 0;
        for (Object next : this.f59283d) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            if (Intrinsics.c(vsMediaInfo.getVideoPath(), ((VsMediaInfo) next).getVideoPath())) {
                return String.valueOf(i12);
            }
            i11 = i12;
        }
        return TmcConstants.COLD_OPEN_TYPE;
    }

    private final boolean n() {
        if (this.f59283d.size() >= this.f59284e) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit q(boolean z10, boolean z11, boolean z12, k0 k0Var, m0 m0Var, VsMediaInfo vsMediaInfo, View view) {
        Intrinsics.h(view, "it");
        if (z10) {
            b.f35468a.e("Exceeded video length, 20 mins Max");
            return Unit.f74408a;
        } else if (z11) {
            b.f35468a.e(Utils.a().getResources().getString(R$string.add_media_max_size_tips, new Object[]{50}));
            return Unit.f74408a;
        } else if (z12) {
            b.f35468a.e("video requires at least 3s");
            return Unit.f74408a;
        } else {
            k0Var.k(m0Var, new j0(m0Var, vsMediaInfo));
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r(m0 m0Var, VsMediaInfo vsMediaInfo) {
        VideoPreviewActivity.a aVar = VideoPreviewActivity.f59439f;
        Context context = m0Var.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        aVar.a(context, vsMediaInfo, 2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s(boolean z10, boolean z11, boolean z12, k0 k0Var, m0 m0Var, VsMediaInfo vsMediaInfo, View view) {
        Intrinsics.h(view, "it");
        if (z10) {
            b.f35468a.e("Exceeded video length, 20 mins Max");
            return Unit.f74408a;
        } else if (z11) {
            b.f35468a.e(Utils.a().getResources().getString(R$string.add_media_max_size_tips, new Object[]{50}));
            return Unit.f74408a;
        } else if (z12) {
            b.f35468a.e("video requires at least 3s");
            return Unit.f74408a;
        } else {
            k0Var.k(m0Var, new i0(vsMediaInfo, k0Var));
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t(VsMediaInfo vsMediaInfo, k0 k0Var) {
        if (vsMediaInfo.getEnableSelect()) {
            k0Var.z(vsMediaInfo);
        } else {
            k0Var.y(vsMediaInfo);
        }
        return Unit.f74408a;
    }

    private final void v(TextView textView, long j11) {
        if (j11 != 0) {
            if (2001 <= j11 && j11 < 3000) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
                String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{0, 2}, 2));
                Intrinsics.g(format, "format(...)");
                String format2 = String.format(format, Arrays.copyOf(new Object[0], 0));
                Intrinsics.g(format2, "format(...)");
                textView.setText(format2);
            } else if (4001 > j11 || j11 >= 5000) {
                int d11 = MathKt.d(((float) j11) / ((float) 1000));
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.f74635a;
                String format3 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(d11 / 60), Integer.valueOf(d11 % 60)}, 2));
                Intrinsics.g(format3, "format(...)");
                String format4 = String.format(format3, Arrays.copyOf(new Object[0], 0));
                Intrinsics.g(format4, "format(...)");
                textView.setText(format4);
            } else {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.f74635a;
                String format5 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{0, 4}, 2));
                Intrinsics.g(format5, "format(...)");
                String format6 = String.format(format5, Arrays.copyOf(new Object[0], 0));
                Intrinsics.g(format6, "format(...)");
                textView.setText(format6);
            }
        }
    }

    private final void w(VsMediaInfo vsMediaInfo) {
        VsMediaInfo vsMediaInfo2 = null;
        for (VsMediaInfo vsMediaInfo3 : this.f59283d) {
            if (TextUtils.equals(vsMediaInfo3.getVideoPath(), vsMediaInfo.getVideoPath())) {
                vsMediaInfo2 = vsMediaInfo3;
            }
        }
        if (this.f59283d.contains(vsMediaInfo)) {
            this.f59283d.remove(vsMediaInfo);
        }
        if (vsMediaInfo2 != null) {
            this.f59283d.remove(vsMediaInfo2);
        }
    }

    private final void y(VsMediaInfo vsMediaInfo) {
        w(vsMediaInfo);
        this.f59283d.add(vsMediaInfo);
        this.f59280a.invoke(Integer.valueOf(this.f59283d.size()));
        vsMediaInfo.setEnableSelect(true);
        int indexOf = this.f59281b.indexOf(vsMediaInfo);
        if (indexOf >= 0) {
            notifyItemChanged(indexOf, Boolean.TRUE);
        }
        if (n()) {
            notifyDataSetChanged();
        }
    }

    private final void z(VsMediaInfo vsMediaInfo) {
        boolean n11 = n();
        w(vsMediaInfo);
        this.f59280a.invoke(Integer.valueOf(this.f59283d.size()));
        vsMediaInfo.setEnableSelect(false);
        int indexOf = this.f59281b.indexOf(vsMediaInfo);
        if (indexOf >= 0) {
            notifyItemChanged(indexOf, Boolean.FALSE);
        }
        if (n11) {
            notifyDataSetChanged();
        }
    }

    public final void addData(List list) {
        Intrinsics.h(list, "data");
        int size = this.f59281b.size();
        this.f59281b.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public int getItemCount() {
        return this.f59281b.size();
    }

    public final List m() {
        return this.f59283d;
    }

    /* renamed from: o */
    public void onBindViewHolder(m0 m0Var, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        File file;
        m0 m0Var2 = m0Var;
        Intrinsics.h(m0Var2, "holder");
        VsMediaInfo vsMediaInfo = (VsMediaInfo) this.f59281b.get(i11);
        m0Var2.itemView.setLayoutParams(this.f59282c);
        v(m0Var.i(), vsMediaInfo.getVideoDuration());
        if (TextUtils.isEmpty(vsMediaInfo.getImagePath())) {
            String videoPath = vsMediaInfo.getVideoPath();
            if (videoPath != null) {
                file = new File(videoPath);
            } else {
                file = null;
            }
            if (file != null) {
                f.a aVar = f.f61182a;
                Context context = m0Var.f().getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(Uri.fromFile(file).toString()).i(R$mipmap.home_ic_default_res).d(m0Var.f());
            }
        } else {
            f.a aVar2 = f.f61182a;
            Context context2 = m0Var.f().getContext();
            Intrinsics.g(context2, "getContext(...)");
            aVar2.m(context2).g(vsMediaInfo.getImagePath()).i(R$mipmap.home_ic_default_res).d(m0Var.f());
        }
        if (vsMediaInfo.getVideoSize() >= ((long) this.f59285f)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (vsMediaInfo.getVideoDuration() >= ((long) this.f59286g)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (vsMediaInfo.getVideoDuration() < ((long) this.f59287h)) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!n()) {
            m0Var.g().setVisibility(8);
            if (vsMediaInfo.getEnableSelect()) {
                m0Var.j().setText(l(vsMediaInfo));
                m0Var.j().setBackgroundResource(R$drawable.bg_linear_r16);
            } else {
                m0Var.j().setText("");
                m0Var.j().setBackgroundResource(R$drawable.ic_select_number_bro);
            }
        } else if (vsMediaInfo.getEnableSelect()) {
            m0Var.g().setVisibility(8);
            m0Var.j().setText(l(vsMediaInfo));
            m0Var.j().setBackgroundResource(R$drawable.bg_linear_r16);
        } else {
            m0Var.g().setVisibility(0);
            m0Var.j().setText("");
            m0Var.j().setBackgroundResource(R$drawable.ic_select_number_bro);
        }
        if (z10 || z11 || z12) {
            m0Var.g().setVisibility(0);
        }
        View view = m0Var2.itemView;
        Intrinsics.g(view, "itemView");
        boolean z13 = z11;
        boolean z14 = z10;
        boolean z15 = z12;
        m0 m0Var3 = m0Var;
        VsMediaInfo vsMediaInfo2 = vsMediaInfo;
        c.c(view, 0, new g0(z13, z14, z15, this, m0Var3, vsMediaInfo2), 1, (Object) null);
        c.c(m0Var.h(), 0, new h0(z13, z14, z15, this, m0Var3, vsMediaInfo2), 1, (Object) null);
    }

    /* renamed from: p */
    public void onBindViewHolder(m0 m0Var, int i11, List list) {
        Intrinsics.h(m0Var, "holder");
        Intrinsics.h(list, "payloads");
        if (CollectionsKt.k0(list) instanceof Boolean) {
            VsMediaInfo vsMediaInfo = (VsMediaInfo) this.f59281b.get(i11);
            if (vsMediaInfo.getEnableSelect()) {
                m0Var.j().setText(l(vsMediaInfo));
                m0Var.j().setBackgroundResource(R$drawable.bg_linear_r16);
                return;
            }
            m0Var.j().setText("");
            m0Var.j().setBackgroundResource(R$drawable.ic_select_number_bro);
            return;
        }
        super.onBindViewHolder(m0Var, i11, list);
    }

    /* renamed from: u */
    public m0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.upload_select_video_item, (ViewGroup) null);
        Intrinsics.e(inflate);
        return new m0(inflate);
    }

    public final void x(VsMediaInfo vsMediaInfo) {
        Intrinsics.h(vsMediaInfo, "data");
        VsMediaInfo vsMediaInfo2 = vsMediaInfo;
        for (VsMediaInfo vsMediaInfo3 : this.f59281b) {
            if (TextUtils.equals(vsMediaInfo3.getVideoPath(), vsMediaInfo.getVideoPath())) {
                vsMediaInfo3.setEnableSelect(vsMediaInfo.getEnableSelect());
                vsMediaInfo2 = vsMediaInfo3;
            }
        }
        if (vsMediaInfo.getEnableSelect()) {
            y(vsMediaInfo2);
        } else {
            z(vsMediaInfo2);
        }
        notifyItemRangeChanged(0, this.f59281b.size(), Boolean.TRUE);
    }
}
