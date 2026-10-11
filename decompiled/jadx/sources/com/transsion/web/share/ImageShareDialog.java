package com.transsion.web.share;

import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.web.R$id;
import com.transsion.web.R$layout;
import com.transsion.web.R$string;
import com.transsion.web.api.WebConstants;
import hj.i;
import ig.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kr.p;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003&'(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/transsion/web/share/ImageShareDialog;", "Lcom/transsion/baseui/dialog/BaseDialogFragment;", "Lux/b;", "<init>", "()V", "", "packageName", "backUpName", "", "q0", "(Ljava/lang/String;Ljava/lang/String;)V", "", "result", "pageName", "t0", "(ZLjava/lang/String;)V", "backUpPackageName", "m0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/transsion/web/share/ImageShareDialog$c;", "n0", "()Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "initView", "c0", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroid/net/Uri;", "e", "Landroid/net/Uri;", "imageUri", "f", "a", "c", "b", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ImageShareDialog extends BaseDialogFragment<ux.b> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f70200f = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private Uri f70201e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ImageShareDialog a(Uri uri) {
            Intrinsics.h(uri, "imageUrl");
            ImageShareDialog imageShareDialog = new ImageShareDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("imageUrl", uri);
            imageShareDialog.setArguments(bundle);
            return imageShareDialog;
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/web/share/ImageShareDialog$b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/web/share/ImageShareDialog$c;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/web/share/ImageShareDialog$c;)V", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class b extends BaseQuickAdapter {
        public b() {
            super(R$layout.item_share, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, c cVar) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_share);
            textView.setText(cVar.a());
            textView.setCompoundDrawablesWithIntrinsicBounds(0, cVar.c(), 0, 0);
        }
    }

    public ImageShareDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    private final String m0(String str, String str2) {
        if (str != null && com.transsion.baseui.util.a.f52697a.c(getContext(), str)) {
            return str;
        }
        if (str2 == null || !com.transsion.baseui.util.a.f52697a.c(getContext(), str2)) {
            return null;
        }
        return str2;
    }

    private final List n0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c(R$mipmap.player_ic_whatsapp, R$string.whatsapp, "whatsup", "com.whatsapp", (String) null, 16, (DefaultConstructorMarker) null));
        arrayList.add(new c(R$mipmap.player_ic_telegram, R$string.telegram, "Telegram", "org.telegram.messenger", "org.telegram.messenger.web"));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void o0(ImageShareDialog imageShareDialog, View view) {
        imageShareDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void p0(List list, ImageShareDialog imageShareDialog, b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        c cVar = (c) list.get(i11);
        imageShareDialog.q0(cVar.d(), cVar.b());
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", bVar.getContext().getString(cVar.a()));
        i iVar = i.f61672a;
        hashMap.put(EventConstants.KEY_SOURCE, iVar.i());
        iVar.p("web_share_panel", hashMap);
        imageShareDialog.dismiss();
    }

    private final void q0(String str, String str2) {
        String m02 = m0(str, str2);
        if (Intrinsics.c(str, "org.telegram.messenger")) {
            p pVar = p.f75606a;
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            pVar.b(requireActivity, this.f70201e, new c(this, m02));
        } else if (Intrinsics.c(str, "com.whatsapp")) {
            p pVar2 = p.f75606a;
            FragmentActivity requireActivity2 = requireActivity();
            Intrinsics.g(requireActivity2, "requireActivity(...)");
            pVar2.a(requireActivity2, m02, this.f70201e, new d(this, m02));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r0(ImageShareDialog imageShareDialog, String str, boolean z10) {
        imageShareDialog.t0(z10, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s0(ImageShareDialog imageShareDialog, String str, boolean z10) {
        imageShareDialog.t0(z10, str);
        return Unit.f74408a;
    }

    private final void t0(boolean z10, String str) {
        if (z10) {
            return;
        }
        if (str == null || str.length() == 0) {
            h.f33286a.k(R$string.web_app_not_exist);
        } else {
            h.f33286a.k(R$string.share_failed_tips);
        }
    }

    public void initView() {
        Uri uri;
        Bundle arguments = getArguments();
        if (arguments != null) {
            uri = (Uri) arguments.getParcelable("imageUrl");
        } else {
            uri = null;
        }
        this.f70201e = uri;
        ShapeableImageView shapeableImageView = ((ux.b) getMViewBinding()).f77382c;
        Intrinsics.g(shapeableImageView, "ivShare");
        yp.a.a(shapeableImageView, this.f70201e, 4.0f);
        ((ux.b) getMViewBinding()).f77381b.setOnClickListener(new a(this));
        RecyclerView recyclerView = ((ux.b) getMViewBinding()).f77383d;
        recyclerView.addItemDecoration(new d(a0.a(16.0f)));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        List n02 = n0();
        b bVar = new b();
        bVar.q1(n02);
        bVar.w1(new b(n02, this, bVar));
        recyclerView.setAdapter(bVar);
    }

    public hj.b newLogViewConfig() {
        return new hj.b("share_panel", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = a0.a(287.0f);
            attributes.width = -1;
            window.setGravity(80);
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                dialog2.setCanceledOnTouchOutside(Z());
            }
            window.setAttributes(attributes);
        }
    }

    /* compiled from: source */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f70202a;

        /* renamed from: b  reason: collision with root package name */
        private final int f70203b;

        /* renamed from: c  reason: collision with root package name */
        private final String f70204c;

        /* renamed from: d  reason: collision with root package name */
        private final String f70205d;

        /* renamed from: e  reason: collision with root package name */
        private final String f70206e;

        public c(int i11, int i12, String str, String str2, String str3) {
            Intrinsics.h(str, "txt");
            Intrinsics.h(str2, "packageName");
            this.f70202a = i11;
            this.f70203b = i12;
            this.f70204c = str;
            this.f70205d = str2;
            this.f70206e = str3;
        }

        public final int a() {
            return this.f70203b;
        }

        public final String b() {
            return this.f70206e;
        }

        public final int c() {
            return this.f70202a;
        }

        public final String d() {
            return this.f70205d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f70202a == cVar.f70202a && this.f70203b == cVar.f70203b && Intrinsics.c(this.f70204c, cVar.f70204c) && Intrinsics.c(this.f70205d, cVar.f70205d) && Intrinsics.c(this.f70206e, cVar.f70206e)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = ((((((this.f70202a * 31) + this.f70203b) * 31) + this.f70204c.hashCode()) * 31) + this.f70205d.hashCode()) * 31;
            String str = this.f70206e;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            return hashCode + i11;
        }

        public String toString() {
            int i11 = this.f70202a;
            int i12 = this.f70203b;
            String str = this.f70204c;
            String str2 = this.f70205d;
            String str3 = this.f70206e;
            return "ShareItem(iconRes=" + i11 + ", appNameRes=" + i12 + ", txt=" + str + ", packageName=" + str2 + ", backPackageName=" + str3 + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(int i11, int i12, String str, String str2, String str3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, i12, str, str2, (i13 & 16) != 0 ? null : str3);
        }
    }

    public void c0() {
    }
}
