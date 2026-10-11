package com.transsion.moviedetail.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.os.d;
import bg.c;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebPageIdentity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0003J!\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/transsion/moviedetail/fragment/ResourceDetectorDialogFragment;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "p0", "()I", "Landroid/view/View;", "view", "", "r0", "(Landroid/view/View;)V", "", "original", "Landroid/text/SpannableString;", "q0", "(Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onResume", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/transsion/moviedetailapi/bean/ResourceDetectors;", "c", "Lcom/transsion/moviedetailapi/bean/ResourceDetectors;", "mResourceDetector", "d", "Ljava/lang/String;", "mTitle", "e", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ResourceDetectorDialogFragment extends BaseDialog {

    /* renamed from: e  reason: collision with root package name */
    public static final a f55941e = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private ResourceDetectors f55942c;

    /* renamed from: d  reason: collision with root package name */
    private String f55943d = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ResourceDetectorDialogFragment a(String str, ResourceDetectors resourceDetectors) {
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.h(resourceDetectors, "resourceDetectors");
            ResourceDetectorDialogFragment resourceDetectorDialogFragment = new ResourceDetectorDialogFragment();
            resourceDetectorDialogFragment.setArguments(d.b(TuplesKt.a("arguments_resource_detectors_title", str), TuplesKt.a("arguments_resource_detectors", resourceDetectors)));
            return resourceDetectorDialogFragment;
        }

        private a() {
        }
    }

    public ResourceDetectorDialogFragment() {
        super(R$layout.dialog_resource_detector_layout);
    }

    private final int p0() {
        int i11 = getResources().getDisplayMetrics().heightPixels;
        return i11 - (i11 / 3);
    }

    private final SpannableString q0(String str) {
        SpannableString spannableString = new SpannableString(str);
        if (!StringsKt.c0(str, "etc", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.Companion;
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#1FBDFF")), 0, spannableString.length(), 17);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            return spannableString;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#1FBDFF")), 0, StringsKt.o0(str, "etc", 0, false, 6, (Object) null), 17);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th3));
        }
        return spannableString;
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r0(android.view.View r10) {
        /*
            r9 = this;
            int r0 = com.transsion.moviedetail.R$id.ivClose
            android.view.View r0 = r10.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            com.transsion.moviedetail.fragment.g0 r1 = new com.transsion.moviedetail.fragment.g0
            r1.<init>(r9)
            r0.setOnClickListener(r1)
            int r0 = com.transsion.moviedetail.R$id.tvTitle
            android.view.View r0 = r10.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r9.f55943d
            r0.setText(r1)
            int r0 = com.transsion.moviedetail.R$id.tvUrl
            android.view.View r0 = r10.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r0 == 0) goto L_0x0035
            com.transsion.moviedetailapi.bean.ResourceDetectors r2 = r9.f55942c
            if (r2 == 0) goto L_0x0031
            java.lang.String r2 = r2.getResourceLink()
            goto L_0x0032
        L_0x0031:
            r2 = r1
        L_0x0032:
            r0.setText(r2)
        L_0x0035:
            int r0 = com.transsion.moviedetail.R$id.tvSourceData
            android.view.View r0 = r10.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x005b
            com.transsion.moviedetailapi.bean.ResourceDetectors r3 = r9.f55942c
            if (r3 == 0) goto L_0x004b
            java.lang.String r3 = r3.getSource()
            if (r3 != 0) goto L_0x004c
        L_0x004b:
            r3 = r2
        L_0x004c:
            android.text.SpannableString r3 = r9.q0(r3)
            r0.setText(r3)
            com.transsion.moviedetail.fragment.h0 r3 = new com.transsion.moviedetail.fragment.h0
            r3.<init>(r9)
            r0.setOnClickListener(r3)
        L_0x005b:
            int r0 = com.transsion.moviedetail.R$id.tvSizeData
            android.view.View r0 = r10.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3 = 0
            if (r0 == 0) goto L_0x009f
            com.transsion.moviedetailapi.bean.ResourceDetectors r5 = r9.f55942c
            if (r5 == 0) goto L_0x0089
            java.lang.Integer r5 = r5.getType()
            if (r5 != 0) goto L_0x0072
            goto L_0x0089
        L_0x0072:
            int r5 = r5.intValue()
            if (r5 != 0) goto L_0x0089
            com.transsion.moviedetailapi.bean.ResourceDetectors r5 = r9.f55942c
            if (r5 == 0) goto L_0x0087
            java.lang.Long r5 = r5.getTotalSize()
            if (r5 == 0) goto L_0x0087
            long r5 = r5.longValue()
            goto L_0x0097
        L_0x0087:
            r5 = r3
            goto L_0x0097
        L_0x0089:
            com.transsion.moviedetailapi.bean.ResourceDetectors r5 = r9.f55942c
            if (r5 == 0) goto L_0x0087
            java.lang.Long r5 = r5.getFirstSize()
            if (r5 == 0) goto L_0x0087
            long r5 = r5.longValue()
        L_0x0097:
            r7 = 1
            java.lang.String r5 = oh.b.a(r5, r7)
            r0.setText(r5)
        L_0x009f:
            int r0 = com.transsion.moviedetail.R$id.tvDateData
            android.view.View r0 = r10.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L_0x00e6
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x00be }
            com.transsion.moviedetailapi.bean.ResourceDetectors r5 = r9.f55942c     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x00c0
            java.lang.String r5 = r5.getUploadTime()     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x00c0
            long r3 = java.lang.Long.parseLong(r5)     // Catch:{ all -> 0x00be }
            r5 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r5     // Catch:{ all -> 0x00be }
            long r3 = r3 * r5
            goto L_0x00c0
        L_0x00be:
            r3 = move-exception
            goto L_0x00d9
        L_0x00c0:
            java.util.Date r3 = com.blankj.utilcode.util.c0.g(r3)     // Catch:{ all -> 0x00be }
            java.lang.String r4 = "yyyy-MM-dd"
            java.lang.String r3 = com.blankj.utilcode.util.c0.b(r3, r4)     // Catch:{ all -> 0x00be }
            java.lang.String r4 = "date2String(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)     // Catch:{ all -> 0x00be }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00d5 }
            kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x00d5 }
            goto L_0x00e3
        L_0x00d5:
            r2 = move-exception
            r8 = r3
            r3 = r2
            r2 = r8
        L_0x00d9:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.a(r3)
            kotlin.Result.m1constructorimpl(r3)
            r3 = r2
        L_0x00e3:
            r0.setText(r3)
        L_0x00e6:
            int r0 = com.transsion.moviedetail.R$id.tvUploadedBy
            android.view.View r10 = r10.findViewById(r0)
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0119
            android.content.Context r0 = r10.getContext()
            int r2 = com.transsion.baseui.R$string.base_ui_uploaded_by
            java.lang.String r0 = r0.getString(r2)
            com.transsion.moviedetailapi.bean.ResourceDetectors r2 = r9.f55942c
            if (r2 == 0) goto L_0x0102
            java.lang.String r1 = r2.getUploadBy()
        L_0x0102:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            r10.setText(r0)
        L_0x0119:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment.r0(android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final void s0(ResourceDetectorDialogFragment resourceDetectorDialogFragment, View view) {
        resourceDetectorDialogFragment.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void t0(ResourceDetectorDialogFragment resourceDetectorDialogFragment, View view) {
        String str;
        Navigator c11 = TheRouter.c(WebPageIdentity.WEB_VIEW);
        ResourceDetectors resourceDetectors = resourceDetectorDialogFragment.f55942c;
        if (resourceDetectors != null) {
            str = resourceDetectors.getResourceLink();
        } else {
            str = null;
        }
        Navigator.x(c11.K("url", str).z(WebConstants.FIELD_LOAD_URL_ONLY, true), resourceDetectorDialogFragment.requireContext(), (c) null, 2, (Object) null);
        resourceDetectorDialogFragment.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f55942c = (ResourceDetectors) arguments.getSerializable("arguments_resource_detectors");
            this.f55943d = arguments.getString("arguments_resource_detectors_title");
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = p0();
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onResume() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(-1, -2);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setGravity(80);
            }
        }
        super.onResume();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        r0(view);
    }
}
