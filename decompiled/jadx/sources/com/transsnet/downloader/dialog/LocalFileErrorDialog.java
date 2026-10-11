package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.w;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentManager;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLTextView;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$style;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import py.m;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010!\u001a\u00020\u00062!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0003R \u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R3\u00100\u001a\u001f\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/transsnet/downloader/dialog/LocalFileErrorDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "q0", "(Landroid/view/View;)V", "", "", "map", "u0", "(Ljava/util/Map;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "call", "v0", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "onDestroyView", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "dismissListener", "ok", "d", "Lkotlin/jvm/functions/Function1;", "callback", "Lpy/m;", "e", "Lpy/m;", "viewBinding", "", "f", "Z", "isReport", "g", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalFileErrorDialog extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f70782g = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private Function0 f70783c;

    /* renamed from: d  reason: collision with root package name */
    private Function1 f70784d;

    /* renamed from: e  reason: collision with root package name */
    private m f70785e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f70786f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public LocalFileErrorDialog() {
        super(R$layout.dialog_local_file_error);
    }

    private final void q0(View view) {
        AppCompatImageView appCompatImageView;
        BLTextView bLTextView;
        View view2;
        m a11 = m.a(view);
        this.f70785e = a11;
        if (!(a11 == null || (view2 = a11.f76559c) == null)) {
            view2.setOnClickListener(new d0(this));
        }
        m mVar = this.f70785e;
        if (!(mVar == null || (bLTextView = mVar.f76558b) == null)) {
            bLTextView.setOnClickListener(new e0(this));
        }
        m mVar2 = this.f70785e;
        if (mVar2 != null && (appCompatImageView = mVar2.f76560d) != null) {
            appCompatImageView.setOnClickListener(new f0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(LocalFileErrorDialog localFileErrorDialog, View view) {
        Function1 function1 = localFileErrorDialog.f70784d;
        if (function1 != null) {
            function1.invoke(1);
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "download");
        localFileErrorDialog.u0(hashMap);
        localFileErrorDialog.f70786f = true;
        localFileErrorDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void s0(LocalFileErrorDialog localFileErrorDialog, View view) {
        Function1 function1 = localFileErrorDialog.f70784d;
        if (function1 != null) {
            function1.invoke(2);
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, RequestParameters.SUBRESOURCE_DELETE);
        localFileErrorDialog.u0(hashMap);
        localFileErrorDialog.f70786f = true;
        localFileErrorDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void t0(LocalFileErrorDialog localFileErrorDialog, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "close");
        localFileErrorDialog.u0(hashMap);
        localFileErrorDialog.f70786f = true;
        localFileErrorDialog.dismissAllowingStateLoss();
    }

    private final void u0(Map map) {
        if (!this.f70786f) {
            i.f61672a.p("local_file_do_not_exist", map);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        w wVar = new w(requireContext, getTheme());
        Window window = wVar.getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        wVar.setCancelable(false);
        wVar.setCanceledOnTouchOutside(false);
        return wVar;
    }

    public void onDestroyView() {
        super.onDestroyView();
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "others");
        u0(hashMap);
        this.f70786f = false;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f70783c;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        q0(view);
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, str);
        i.f61672a.D("local_file_do_not_exist", new HashMap());
    }

    public final void v0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.f70784d = function1;
    }
}
