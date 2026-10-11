package com.transsion.publish.adapter;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.android.gms.gcm.Task;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$mipmap;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.n;
import com.transsion.publish.ui.ClippingImageActivity;
import com.transsion.publish.ui.GalleryActivity;
import ej.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import uh.b;

/* compiled from: source */
public final class e0 extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final Function1 f59233a;

    /* renamed from: b  reason: collision with root package name */
    private List f59234b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private FrameLayout.LayoutParams f59235c;

    /* renamed from: d  reason: collision with root package name */
    private int f59236d = ((y.b() - (a0.a(3.0f) * 5)) / 4);

    /* renamed from: e  reason: collision with root package name */
    private List f59237e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private int f59238f = 9;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f59239g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Activity f59240h;

    /* renamed from: i  reason: collision with root package name */
    private int f59241i = Task.EXTRAS_LIMIT_BYTES;

    /* compiled from: source */
    public static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e0 f59242a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PhotoEntity f59243b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f0 f59244c;

        a(e0 e0Var, PhotoEntity photoEntity, f0 f0Var) {
            this.f59242a = e0Var;
            this.f59243b = photoEntity;
            this.f59244c = f0Var;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
            r8 = r7.f59242a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onClick(android.view.View r8) {
            /*
                r7 = this;
                com.transsion.baseui.util.c r0 = com.transsion.baseui.util.c.f52699a
                if (r8 == 0) goto L_0x0009
                int r8 = r8.getId()
                goto L_0x000a
            L_0x0009:
                r8 = 0
            L_0x000a:
                r1 = 500(0x1f4, double:2.47E-321)
                boolean r8 = r0.a(r8, r1)
                if (r8 == 0) goto L_0x0013
                return
            L_0x0013:
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                int r8 = r8.f59239g
                r0 = 5
                if (r8 == r0) goto L_0x0055
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                int r8 = r8.f59239g
                r0 = 7
                if (r8 != r0) goto L_0x0026
                goto L_0x0055
            L_0x0026:
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                boolean r8 = r8.t()
                r0 = 1
                if (r8 == 0) goto L_0x0039
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                com.transsion.publish.api.PhotoEntity r1 = r7.f59243b
                com.transsion.publish.adapter.f0 r2 = r7.f59244c
                r8.s(r1, r2, r0)
                return
            L_0x0039:
                com.transsion.publish.api.PhotoEntity r8 = r7.f59243b
                boolean r8 = r8.getEnableSelect()
                if (r8 == 0) goto L_0x004b
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                com.transsion.publish.api.PhotoEntity r1 = r7.f59243b
                com.transsion.publish.adapter.f0 r2 = r7.f59244c
                r8.s(r1, r2, r0)
                goto L_0x0054
            L_0x004b:
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                com.transsion.publish.api.PhotoEntity r0 = r7.f59243b
                com.transsion.publish.adapter.f0 r1 = r7.f59244c
                r8.m(r0, r1)
            L_0x0054:
                return
            L_0x0055:
                com.transsion.publish.api.PhotoEntity r8 = r7.f59243b
                java.lang.String r2 = r8.getLocalPath()
                if (r2 == 0) goto L_0x0072
                com.transsion.publish.adapter.e0 r8 = r7.f59242a
                android.app.Activity r1 = r8.f59240h
                if (r1 == 0) goto L_0x0072
                com.transsion.publish.ui.ClippingImageActivity$a r0 = com.transsion.publish.ui.ClippingImageActivity.f59349j
                int r3 = r8.f59239g
                r5 = 8
                r6 = 0
                r4 = 0
                com.transsion.publish.ui.ClippingImageActivity.a.b(r0, r1, r2, r3, r4, r5, r6)
            L_0x0072:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.adapter.e0.a.onClick(android.view.View):void");
        }
    }

    public e0(Function1 function1) {
        Intrinsics.h(function1, "selectItem");
        this.f59233a = function1;
        int i11 = this.f59236d;
        this.f59235c = new FrameLayout.LayoutParams(i11, i11);
    }

    /* access modifiers changed from: private */
    public final void m(PhotoEntity photoEntity, f0 f0Var) {
        o(photoEntity);
        this.f59237e.add(photoEntity);
        this.f59233a.invoke(Integer.valueOf(this.f59237e.size()));
        photoEntity.setEnableSelect(true);
        f0Var.h().setText(p(photoEntity));
        f0Var.h().setBackgroundResource(R$drawable.bg_linear_r16);
        if (t()) {
            notifyDataSetChanged();
        }
    }

    private final void o(PhotoEntity photoEntity) {
        PhotoEntity photoEntity2 = null;
        for (PhotoEntity photoEntity3 : this.f59237e) {
            if (TextUtils.equals(photoEntity3.getLocalPath(), photoEntity.getLocalPath())) {
                photoEntity2 = photoEntity3;
            }
        }
        if (this.f59237e.contains(photoEntity)) {
            this.f59237e.remove(photoEntity);
        }
        if (photoEntity2 != null) {
            this.f59237e.remove(photoEntity2);
        }
    }

    private final String p(PhotoEntity photoEntity) {
        int i11 = 0;
        for (Object next : this.f59237e) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            if (Intrinsics.c(photoEntity.getLocalPath(), ((PhotoEntity) next).getLocalPath())) {
                return String.valueOf(i12);
            }
            i11 = i12;
        }
        return TmcConstants.COLD_OPEN_TYPE;
    }

    /* access modifiers changed from: private */
    public final void s(PhotoEntity photoEntity, f0 f0Var, boolean z10) {
        if (photoEntity.getEnableSelect()) {
            o(photoEntity);
            this.f59233a.invoke(Integer.valueOf(this.f59237e.size()));
            photoEntity.setEnableSelect(false);
            f0Var.h().setText("");
            f0Var.h().setBackgroundResource(R$drawable.ic_select_number_bro);
            if (z10) {
                notifyDataSetChanged();
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean t() {
        if (this.f59237e.size() >= this.f59238f) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void v(f0 f0Var, e0 e0Var, PhotoEntity photoEntity, int i11, View view) {
        Activity activity;
        String str;
        if (f0Var.i().getVisibility() == 0) {
            Activity activity2 = e0Var.f59240h;
            if (activity2 == null || (str = activity2.getString(R$string.add_img_max_tips)) == null) {
                str = "";
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(e0Var.f59238f)}, 1));
            Intrinsics.g(format, "format(...)");
            h.f33286a.l(format);
            return;
        }
        int i12 = e0Var.f59239g;
        if (i12 != 5 && i12 != 7) {
            n.f59343b.a().f(e0Var.f59234b);
            GalleryActivity.a aVar = GalleryActivity.f59368f;
            Context context = f0Var.itemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.a(context, e0Var.f59237e, i11, 1, e0Var.f59238f);
        } else if (photoEntity.getImageSize() > ((long) e0Var.f59241i)) {
            b.f35468a.e(Utils.a().getResources().getString(R$string.add_media_max_size_tips, new Object[]{10}));
        } else {
            String localPath = photoEntity.getLocalPath();
            if (localPath != null && (activity = e0Var.f59240h) != null) {
                ClippingImageActivity.a.b(ClippingImageActivity.f59349j, activity, localPath, e0Var.f59239g, (androidx.activity.result.b) null, 8, (Object) null);
            }
        }
    }

    public final void A(PhotoEntity photoEntity) {
        if (photoEntity != null && !this.f59237e.contains(photoEntity)) {
            this.f59237e.add(photoEntity);
        }
    }

    public final void addData(List list) {
        Intrinsics.h(list, "data");
        int size = this.f59234b.size();
        this.f59234b.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public int getItemCount() {
        return this.f59234b.size();
    }

    public final void n() {
        List list = this.f59237e;
        if (list != null) {
            list.clear();
        }
    }

    public final List q() {
        return this.f59234b;
    }

    public final List r() {
        return this.f59237e;
    }

    /* renamed from: u */
    public void onBindViewHolder(f0 f0Var, int i11) {
        Intrinsics.h(f0Var, "holder");
        PhotoEntity photoEntity = (PhotoEntity) this.f59234b.get(i11);
        f0Var.itemView.setLayoutParams(this.f59235c);
        if (TextUtils.isEmpty(photoEntity.getThumbPath())) {
            String localPath = photoEntity.getLocalPath();
            if (localPath != null && localPath.length() > 0) {
                File file = new File(photoEntity.getLocalPath());
                f.a aVar = f.f61182a;
                Context context = f0Var.f().getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(Uri.fromFile(file).toString()).i(R$mipmap.home_ic_default_res).j(0).m(this.f59236d).c(this.f59236d).d(f0Var.f());
            }
        } else {
            File file2 = new File(photoEntity.getThumbPath());
            f.a aVar2 = f.f61182a;
            Context context2 = f0Var.f().getContext();
            Intrinsics.g(context2, "getContext(...)");
            aVar2.m(context2).g(Uri.fromFile(file2).toString()).i(R$mipmap.home_ic_default_res).j(0).m(this.f59236d).c(this.f59236d).d(f0Var.f());
        }
        if (this.f59239g != 0) {
            f0Var.i().setVisibility(8);
            f0Var.h().setBackgroundResource(0);
        } else if (!t()) {
            f0Var.i().setVisibility(8);
            if (photoEntity.getEnableSelect()) {
                f0Var.h().setText(p(photoEntity));
                f0Var.h().setBackgroundResource(R$drawable.bg_linear_r16);
            } else {
                f0Var.h().setText("");
                f0Var.h().setBackgroundResource(R$drawable.ic_select_number_bro);
            }
        } else if (photoEntity.getEnableSelect()) {
            f0Var.i().setVisibility(8);
            f0Var.h().setText(p(photoEntity));
            f0Var.h().setBackgroundResource(R$drawable.bg_linear_r16);
        } else {
            f0Var.i().setVisibility(0);
            f0Var.h().setText("");
            f0Var.h().setBackgroundResource(R$drawable.ic_select_number_bro);
        }
        f0Var.itemView.setOnClickListener(new d0(f0Var, this, photoEntity, i11));
        f0Var.g().setOnClickListener(new a(this, photoEntity, f0Var));
    }

    /* renamed from: w */
    public f0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_select_image, (ViewGroup) null);
        Intrinsics.e(inflate);
        return new f0(inflate);
    }

    public final void x() {
        List<PhotoEntity> list = this.f59234b;
        if (list != null) {
            for (PhotoEntity enableSelect : list) {
                enableSelect.setEnableSelect(false);
            }
        }
    }

    public final void y(int i11, Activity activity) {
        Intrinsics.h(activity, "activity");
        this.f59239g = i11;
        this.f59240h = activity;
    }

    public final void z(int i11) {
        this.f59238f = i11;
    }
}
