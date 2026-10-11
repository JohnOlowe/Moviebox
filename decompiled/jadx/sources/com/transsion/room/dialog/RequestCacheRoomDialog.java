package com.transsion.room.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import bq.k;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.material.bottomsheet.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.push.PushConstants;
import com.transsion.room.R$layout;
import dq.b;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0003R \u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/transsion/room/dialog/RequestCacheRoomDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "p0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function0;", "call", "t0", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "", "map", "s0", "(Ljava/util/Map;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "onDestroyView", "c", "Lkotlin/jvm/functions/Function0;", "dismissListener", "d", "callback", "Lbq/k;", "e", "Lbq/k;", "viewBinding", "", "f", "Z", "isReport", "g", "a", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RequestCacheRoomDialog extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f60239g = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private Function0 f60240c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f60241d;

    /* renamed from: e  reason: collision with root package name */
    private k f60242e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f60243f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RequestCacheRoomDialog a() {
            return new RequestCacheRoomDialog();
        }

        private a() {
        }
    }

    public RequestCacheRoomDialog() {
        super(R$layout.dialog_request_cache_room_list);
    }

    private final void p0(View view) {
        String str;
        AppCompatImageView appCompatImageView;
        View view2;
        k kVar;
        AppCompatTextView appCompatTextView;
        String value;
        ConfigBean c11 = f.f2508c.a().c("room_cache_dialog_desc", true);
        this.f60242e = k.a(view);
        String str2 = null;
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (!(str == null || str.length() == 0 || (kVar = this.f60242e) == null || (appCompatTextView = kVar.f50523f) == null)) {
            if (!(c11 == null || (value = c11.getValue()) == null)) {
                str2 = value.toString();
            }
            appCompatTextView.setText(str2);
        }
        k kVar2 = this.f60242e;
        if (!(kVar2 == null || (view2 = kVar2.f50519b) == null)) {
            view2.setOnClickListener(new dq.a(this));
        }
        k kVar3 = this.f60242e;
        if (kVar3 != null && (appCompatImageView = kVar3.f50520c) != null) {
            appCompatImageView.setOnClickListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(RequestCacheRoomDialog requestCacheRoomDialog, View view) {
        Function0 function0 = requestCacheRoomDialog.f60241d;
        if (function0 != null) {
            function0.invoke();
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "allow");
        requestCacheRoomDialog.s0(hashMap);
        requestCacheRoomDialog.f60243f = true;
        requestCacheRoomDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(RequestCacheRoomDialog requestCacheRoomDialog, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "back");
        requestCacheRoomDialog.s0(hashMap);
        requestCacheRoomDialog.f60243f = true;
        requestCacheRoomDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        c cVar = new c(requireContext, getTheme());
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
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onDestroyView() {
        super.onDestroyView();
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "others");
        s0(hashMap);
        this.f60243f = false;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f60240c;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        p0(view);
    }

    public final void s0(Map map) {
        Intrinsics.h(map, "map");
        if (!this.f60243f) {
            i.f61672a.p("request_room_cache", map);
        }
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, str);
        HashMap hashMap = new HashMap();
        hashMap.put(EventConstants.KEY_ACTION, PushConstants.PUSH_SERVICE_TYPE_SHOW);
        i.f61672a.D("request_room_cache", hashMap);
    }

    public final void t0(Function0 function0) {
        Intrinsics.h(function0, "call");
        this.f60241d = function0;
    }
}
