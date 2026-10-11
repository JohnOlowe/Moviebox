package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.indicator.CircleIndicator;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.util.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import py.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/transsnet/downloader/dialog/TransferGuideDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpy/o;", "c", "Lpy/o;", "bind", "", "", "d", "[Ljava/lang/Integer;", "imageIds", "e", "descIds", "f", "a", "b", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TransferGuideDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f70792f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public o f70793c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Integer[] f70794d = {Integer.valueOf(R$mipmap.image_transfer_tips_step1), Integer.valueOf(R$mipmap.image_transfer_tips_step2), Integer.valueOf(R$mipmap.image_transfer_tips_step3)};
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Integer[] f70795e = {Integer.valueOf(R$string.download_tab_transfer_tips_desc_1), Integer.valueOf(R$string.download_tab_transfer_tips_desc_2), Integer.valueOf(R$string.download_tab_transfer_tips_desc_3)};

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return f0.f71907a.c();
        }

        public final TransferGuideDialog b() {
            TransferGuideDialog transferGuideDialog = new TransferGuideDialog();
            transferGuideDialog.setArguments(new Bundle());
            return transferGuideDialog;
        }

        public final void c() {
            f0.f71907a.e(true);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        private final Integer[] f70796a;

        /* compiled from: source */
        public static final class a extends RecyclerView.b0 {

            /* renamed from: a  reason: collision with root package name */
            private final ImageView f70797a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(view);
                Intrinsics.h(view, "itemView");
                View findViewById = view.findViewById(R$id.f2164iv);
                Intrinsics.g(findViewById, "findViewById(...)");
                this.f70797a = (ImageView) findViewById;
            }

            public final ImageView f() {
                return this.f70797a;
            }
        }

        public b(Integer[] numArr) {
            Intrinsics.h(numArr, "dataList");
            this.f70796a = numArr;
        }

        /* renamed from: g */
        public void onBindViewHolder(a aVar, int i11) {
            Intrinsics.h(aVar, "holder");
            Integer num = this.f70796a[i11];
            num.intValue();
            Glide.with((View) aVar.f()).load(num).into(aVar.f());
        }

        public int getItemCount() {
            return this.f70796a.length;
        }

        /* renamed from: h */
        public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
            Intrinsics.h(viewGroup, "parent");
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_transfer_tips_dialog_item, viewGroup, false);
            Intrinsics.g(inflate, "inflate(...)");
            return new a(inflate);
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferGuideDialog f70798a;

        c(TransferGuideDialog transferGuideDialog) {
            this.f70798a = transferGuideDialog;
        }

        public void onPageSelected(int i11) {
            CircleIndicator circleIndicator;
            TextView textView;
            TextView textView2;
            TextView textView3;
            super.onPageSelected(i11);
            o q02 = this.f70798a.f70793c;
            if (!(q02 == null || (textView3 = q02.f76575b) == null)) {
                TransferGuideDialog transferGuideDialog = this.f70798a;
                textView3.setText(transferGuideDialog.getString(transferGuideDialog.f70795e[i11].intValue()));
            }
            if (i11 == this.f70798a.f70794d.length - 1) {
                o q03 = this.f70798a.f70793c;
                if (!(q03 == null || (textView2 = q03.f76579f) == null)) {
                    textView2.setText(this.f70798a.getString(R$string.download_tab_transfer_tips_get));
                }
            } else {
                o q04 = this.f70798a.f70793c;
                if (!(q04 == null || (textView = q04.f76579f) == null)) {
                    textView.setText(this.f70798a.getString(R$string.download_tab_transfer_tips_next));
                }
            }
            o q05 = this.f70798a.f70793c;
            if (q05 != null && (circleIndicator = q05.f76577d) != null) {
                circleIndicator.onPageSelected(i11 % this.f70798a.f70794d.length);
            }
        }
    }

    public TransferGuideDialog() {
        super(R$layout.dialog_transfer_tips_layout);
    }

    private final void initView() {
        CircleIndicator circleIndicator;
        CircleIndicator circleIndicator2;
        com.tn.lib.view.indicator.a indicatorConfig;
        AppCompatImageView appCompatImageView;
        TextView textView;
        ViewPager2 viewPager2;
        o oVar = this.f70793c;
        if (!(oVar == null || (viewPager2 = oVar.f76576c) == null)) {
            viewPager2.registerOnPageChangeCallback(new c(this));
            viewPager2.setAdapter(new b(this.f70794d));
            viewPager2.setCurrentItem(0);
        }
        o oVar2 = this.f70793c;
        if (!(oVar2 == null || (textView = oVar2.f76579f) == null)) {
            textView.setOnClickListener(new i0(this));
        }
        o oVar3 = this.f70793c;
        if (!(oVar3 == null || (appCompatImageView = oVar3.f76578e) == null)) {
            appCompatImageView.setOnClickListener(new j0(this));
        }
        o oVar4 = this.f70793c;
        if (!(oVar4 == null || (circleIndicator2 = oVar4.f76577d) == null || (indicatorConfig = circleIndicator2.getIndicatorConfig()) == null)) {
            indicatorConfig.s(Color.parseColor("#10A84D"));
            indicatorConfig.q(Color.parseColor("#66FFFFFF"));
            indicatorConfig.r(a0.a(8.0f));
            indicatorConfig.t(a0.a(8.0f));
            indicatorConfig.n(this.f70794d.length);
        }
        o oVar5 = this.f70793c;
        if (oVar5 != null && (circleIndicator = oVar5.f76577d) != null) {
            circleIndicator.post(new k0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(TransferGuideDialog transferGuideDialog, View view) {
        int i11;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        o oVar = transferGuideDialog.f70793c;
        if (oVar == null || (viewPager22 = oVar.f76576c) == null) {
            i11 = 0;
        } else {
            i11 = viewPager22.getCurrentItem();
        }
        if (i11 == transferGuideDialog.f70794d.length - 1) {
            transferGuideDialog.dismissAllowingStateLoss();
            return;
        }
        int i12 = i11 + 1;
        o oVar2 = transferGuideDialog.f70793c;
        if (oVar2 != null && (viewPager2 = oVar2.f76576c) != null) {
            viewPager2.setCurrentItem(i12);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(TransferGuideDialog transferGuideDialog, View view) {
        transferGuideDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void v0(TransferGuideDialog transferGuideDialog) {
        CircleIndicator circleIndicator;
        o oVar = transferGuideDialog.f70793c;
        if (oVar != null && (circleIndicator = oVar.f76577d) != null) {
            circleIndicator.requestLayout();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(true);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            dialog4.setCanceledOnTouchOutside(false);
        }
        this.f70793c = o.a(view);
        initView();
    }
}
