package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager.widget.ViewPager;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.o0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.n;
import com.transsion.publish.view.FixedViewPager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hp.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0019\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0014¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010\u0018J\u000f\u0010)\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010\u0018J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:¨\u0006?"}, d2 = {"Lcom/transsion/publish/ui/GalleryActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/c;", "<init>", "()V", "", "initView", "Lcom/transsion/publish/api/PhotoEntity;", "photoEntity", "w0", "(Lcom/transsion/publish/api/PhotoEntity;)V", "y0", "v0", "initData", "r0", "info", "", "refresh", "t0", "(Lcom/transsion/publish/api/PhotoEntity;Z)V", "l0", "x0", "z0", "u0", "()Z", "", "position", "k0", "(I)V", "", "m0", "(Lcom/transsion/publish/api/PhotoEntity;)Ljava/lang/String;", "j0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "n0", "()Lhp/c;", "onDestroy", "isTranslucent", "isStatusDark", "isChangeStatusBar", "onBackPressed", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "Ljava/util/List;", "photos", "b", "select", "Lcom/transsion/publish/adapter/o0;", "c", "Lcom/transsion/publish/adapter/o0;", "travelsGalleryAdapter", "d", "I", "from", "e", "limit", "f", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GalleryActivity extends BaseActivity<c> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f59368f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private List f59369a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private List f59370b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private o0 f59371c;

    /* renamed from: d  reason: collision with root package name */
    private int f59372d;

    /* renamed from: e  reason: collision with root package name */
    private int f59373e = 1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, List list, int i11, int i12, int i13) {
            Intrinsics.h(context, "context");
            Intrinsics.h(list, "select");
            Intent intent = new Intent(context, GalleryActivity.class);
            intent.setFlags(ASTNode.DEOP);
            intent.putExtra("select", (Serializable) list);
            intent.putExtra("index", i11);
            intent.putExtra("from", i12);
            intent.putExtra("key_list", i13);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final void initData() {
        r0();
    }

    private final void initView() {
        ((c) getMViewBinding()).f61898d.setOnClickListener(new f0(this));
        ((c) getMViewBinding()).f61903i.setOnClickListener(new g0(this));
        TextView textView = ((c) getMViewBinding()).f61901g;
        Intrinsics.g(textView, "confirmTV");
        jg.c.c(textView, 0, new h0(this), 1, (Object) null);
    }

    private final void j0() {
        boolean z10;
        int i11;
        TextView textView = ((c) getMViewBinding()).f61904j;
        Intrinsics.g(textView, "selectNumTV");
        if (this.f59370b.size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        ((c) getMViewBinding()).f61904j.setText(getString(R$string.image_select_num_tips, new Object[]{Integer.valueOf(this.f59370b.size()), Integer.valueOf(this.f59373e)}));
    }

    /* access modifiers changed from: private */
    public final void k0(int i11) {
        try {
            int i12 = this.f59372d;
            if (2 == i12) {
                int i13 = i11 + 1;
                if (i13 > this.f59369a.size()) {
                    TextView textView = ((c) getMViewBinding()).f61905k;
                    int size = this.f59369a.size();
                    textView.setText(i11 + "/" + size);
                    return;
                }
                TextView textView2 = ((c) getMViewBinding()).f61905k;
                int size2 = this.f59369a.size();
                textView2.setText(i13 + "/" + size2);
            } else if (3 != i12) {
                PhotoEntity photoEntity = (PhotoEntity) this.f59369a.get(i11);
                if (photoEntity.getEnableSelect()) {
                    ((c) getMViewBinding()).f61906l.setText(m0(photoEntity));
                    ((c) getMViewBinding()).f61906l.setBackgroundResource(R$drawable.bg_linear_r16);
                    return;
                }
                ((c) getMViewBinding()).f61906l.setText("");
                ((c) getMViewBinding()).f61906l.setBackgroundResource(R$drawable.ic_select_number_bro);
            } else if (((PhotoEntity) this.f59369a.get(i11)).getEnableSelect()) {
                ((c) getMViewBinding()).f61906l.setText("1");
                ((c) getMViewBinding()).f61906l.setBackgroundResource(R$drawable.bg_linear_r16);
            } else {
                ((c) getMViewBinding()).f61906l.setText("");
                ((c) getMViewBinding()).f61906l.setBackgroundResource(R$drawable.ic_select_number_bro);
            }
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message != null) {
                a.C0299a.f(lg.a.f27369a, "checkStatus", message, false, 4, (Object) null);
            }
        }
    }

    private final void l0(PhotoEntity photoEntity) {
        if (!photoEntity.getEnableSelect()) {
            this.f59370b.add(photoEntity);
            photoEntity.setEnableSelect(true);
        }
        ((c) getMViewBinding()).f61906l.setText(m0(photoEntity));
        ((c) getMViewBinding()).f61906l.setBackgroundResource(R$drawable.bg_linear_r16);
        z0();
        j0();
    }

    private final String m0(PhotoEntity photoEntity) {
        int i11 = 0;
        for (Object next : this.f59370b) {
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
    public static final void o0(GalleryActivity galleryActivity, View view) {
        galleryActivity.z0();
        galleryActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void p0(GalleryActivity galleryActivity, View view) {
        int currentItem = ((c) galleryActivity.getMViewBinding()).f61908n.getCurrentItem();
        if (!galleryActivity.f59369a.isEmpty() && currentItem <= galleryActivity.f59369a.size()) {
            PhotoEntity photoEntity = (PhotoEntity) galleryActivity.f59369a.get(currentItem);
            try {
                int i11 = galleryActivity.f59372d;
                if (i11 == 1) {
                    galleryActivity.v0(photoEntity);
                } else if (i11 == 2) {
                    galleryActivity.w0(photoEntity);
                } else if (i11 == 3) {
                    galleryActivity.y0(photoEntity);
                }
            } catch (Exception e11) {
                a.C0299a aVar = lg.a.f27369a;
                String message = e11.getMessage();
                a.C0299a.g(aVar, "ext:" + message, false, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit q0(GalleryActivity galleryActivity, View view) {
        Intrinsics.h(view, "it");
        PreviewMediaConfirmEvent previewMediaConfirmEvent = new PreviewMediaConfirmEvent(0, 1, (DefaultConstructorMarker) null);
        String name = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, previewMediaConfirmEvent, 0);
        galleryActivity.finish();
        return Unit.f74408a;
    }

    private final void r0() {
        List list;
        ProgressBar progressBar = ((c) getMViewBinding()).f61900f;
        Intrinsics.g(progressBar, "clipLoading");
        jg.c.k(progressBar);
        if (getIntent().hasExtra("list")) {
            Serializable serializableExtra = getIntent().getSerializableExtra("list");
            Intrinsics.f(serializableExtra, "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.publish.api.PhotoEntity>");
            list = TypeIntrinsics.c(serializableExtra);
        } else {
            list = n.f59343b.a().e();
        }
        this.f59369a = list;
        if (getIntent().hasExtra("select")) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra("select");
            Intrinsics.f(serializableExtra2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.publish.api.PhotoEntity>");
            this.f59370b = TypeIntrinsics.c(serializableExtra2);
        }
        this.f59372d = getIntent().getIntExtra("from", 1);
        this.f59373e = getIntent().getIntExtra("key_list", 1);
        int intExtra = getIntent().getIntExtra("index", 0);
        this.f59371c = new o0(this.f59369a);
        ((c) getMViewBinding()).f61908n.setAdapter(this.f59371c);
        ProgressBar progressBar2 = ((c) getMViewBinding()).f61900f;
        Intrinsics.g(progressBar2, "clipLoading");
        jg.c.g(progressBar2);
        ((c) getMViewBinding()).f61908n.addOnPageChangeListener(new b(this));
        ((c) getMViewBinding()).f61908n.setCurrentItem(intExtra);
        int i11 = this.f59372d;
        if (2 == i11) {
            ((c) getMViewBinding()).f61905k.getVisibility();
            ImageView imageView = ((c) getMViewBinding()).f61902h;
            Intrinsics.g(imageView, "ivDelete");
            jg.c.k(imageView);
            LinearLayout linearLayout = ((c) getMViewBinding()).f61903i;
            Intrinsics.g(linearLayout, "llSelect");
            jg.c.g(linearLayout);
            Group group = ((c) getMViewBinding()).f61896b;
            Intrinsics.g(group, "bottomGroup");
            jg.c.g(group);
            ((c) getMViewBinding()).f61902h.setOnClickListener(new e0(this));
        } else if (4 == i11) {
            ((c) getMViewBinding()).f61905k.getVisibility();
            ImageView imageView2 = ((c) getMViewBinding()).f61902h;
            Intrinsics.g(imageView2, "ivDelete");
            jg.c.g(imageView2);
            LinearLayout linearLayout2 = ((c) getMViewBinding()).f61903i;
            Intrinsics.g(linearLayout2, "llSelect");
            jg.c.g(linearLayout2);
            Group group2 = ((c) getMViewBinding()).f61896b;
            Intrinsics.g(group2, "bottomGroup");
            jg.c.g(group2);
        } else {
            j0();
            Group group3 = ((c) getMViewBinding()).f61896b;
            Intrinsics.g(group3, "bottomGroup");
            jg.c.k(group3);
            TextView textView = ((c) getMViewBinding()).f61905k;
            Intrinsics.g(textView, "tvNum");
            jg.c.g(textView);
            ImageView imageView3 = ((c) getMViewBinding()).f61902h;
            Intrinsics.g(imageView3, "ivDelete");
            jg.c.g(imageView3);
        }
        k0(intExtra);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(GalleryActivity galleryActivity, View view) {
        int currentItem = ((c) galleryActivity.getMViewBinding()).f61908n.getCurrentItem();
        if (!galleryActivity.f59369a.isEmpty() && currentItem <= galleryActivity.f59369a.size()) {
            try {
                galleryActivity.w0((PhotoEntity) galleryActivity.f59369a.get(currentItem));
            } catch (Exception e11) {
                a.C0299a aVar = lg.a.f27369a;
                String message = e11.getMessage();
                a.C0299a.g(aVar, "ext:" + message, false, 2, (Object) null);
            }
        }
    }

    private final void t0(PhotoEntity photoEntity, boolean z10) {
        if (photoEntity.getEnableSelect()) {
            x0(photoEntity);
            photoEntity.setEnableSelect(false);
            ((c) getMViewBinding()).f61906l.setText("");
            ((c) getMViewBinding()).f61906l.setBackgroundResource(R$drawable.ic_select_number_bro);
        }
    }

    private final boolean u0() {
        if (this.f59370b.size() >= this.f59373e) {
            return true;
        }
        return false;
    }

    private final void v0(PhotoEntity photoEntity) {
        if (u0()) {
            if (!photoEntity.getEnableSelect()) {
                h.f33286a.l(getString(R$string.add_img_max_tips, new Object[]{Integer.valueOf(this.f59373e)}));
                return;
            }
            t0(photoEntity, true);
        } else if (photoEntity.getEnableSelect()) {
            t0(photoEntity, false);
        } else {
            l0(photoEntity);
        }
    }

    private final void w0(PhotoEntity photoEntity) {
        if (photoEntity.getEnableSelect()) {
            PhotoEntity photoEntity2 = null;
            int i11 = 0;
            int i12 = 0;
            for (Object next : this.f59369a) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                PhotoEntity photoEntity3 = (PhotoEntity) next;
                if (TextUtils.equals(photoEntity3.getLocalPath(), photoEntity.getLocalPath())) {
                    i12 = i11;
                    photoEntity2 = photoEntity3;
                }
                i11 = i13;
            }
            if (photoEntity2 != null) {
                this.f59369a.remove(photoEntity2);
                o0 o0Var = this.f59371c;
                if (o0Var != null) {
                    o0Var.c(this.f59369a);
                }
                x0(photoEntity);
                if (this.f59369a.isEmpty()) {
                    z0();
                    finish();
                    return;
                }
                FixedViewPager fixedViewPager = ((c) getMViewBinding()).f61908n;
                Intrinsics.g(fixedViewPager, "vp");
                if (i12 > fixedViewPager.getChildCount()) {
                    ((c) getMViewBinding()).f61908n.setCurrentItem(0, false);
                } else {
                    ((c) getMViewBinding()).f61908n.setCurrentItem(i12, false);
                }
                k0(i12);
            }
        }
    }

    private final void x0(PhotoEntity photoEntity) {
        PhotoEntity photoEntity2 = null;
        for (PhotoEntity photoEntity3 : this.f59370b) {
            if (TextUtils.equals(photoEntity3.getLocalPath(), photoEntity.getLocalPath())) {
                photoEntity3.setEnableSelect(false);
                photoEntity2 = photoEntity3;
            }
        }
        if (photoEntity2 != null) {
            this.f59370b.remove(photoEntity2);
        }
        z0();
        j0();
    }

    private final void y0(PhotoEntity photoEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(photoEntity);
        BigImageBean bigImageBean = new BigImageBean();
        bigImageBean.setFrom(Integer.valueOf(this.f59372d));
        bigImageBean.setSelect(arrayList);
        Class<BigImageBean> cls = BigImageBean.class;
        Class cls2 = FlowEventBus.class;
        if (photoEntity.getEnableSelect()) {
            photoEntity.setEnableSelect(false);
            bigImageBean.setOperator(2);
            String name = cls.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name, bigImageBean, 0);
            return;
        }
        photoEntity.setEnableSelect(true);
        bigImageBean.setOperator(1);
        String name2 = cls.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name2, bigImageBean, 0);
        finish();
    }

    private final void z0() {
        BigImageBean bigImageBean = new BigImageBean();
        bigImageBean.setFrom(Integer.valueOf(this.f59372d));
        bigImageBean.setSelect(this.f59370b);
        bigImageBean.setOperator(1);
        String name = BigImageBean.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, bigImageBean, 0);
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* renamed from: n0 */
    public c getViewBinding() {
        c c11 = c.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("gallery_page", false, 2, (DefaultConstructorMarker) null);
    }

    public void onBackPressed() {
        super.onBackPressed();
        z0();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        ProgressBar progressBar = ((c) getMViewBinding()).f61900f;
        Intrinsics.g(progressBar, "clipLoading");
        jg.c.g(progressBar);
    }

    /* compiled from: source */
    public static final class b implements ViewPager.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GalleryActivity f59374a;

        b(GalleryActivity galleryActivity) {
            this.f59374a = galleryActivity;
        }

        public void onPageSelected(int i11) {
            this.f59374a.k0(i11);
        }

        public void onPageScrollStateChanged(int i11) {
        }

        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
