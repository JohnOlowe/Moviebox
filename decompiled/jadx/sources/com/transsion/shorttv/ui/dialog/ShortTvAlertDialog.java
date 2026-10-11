package com.transsion.shorttv.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv.base.dialog.BaseViewBindingDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ms.r;

@SourceDebugExtension
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R.\u0010\u001d\u001a\u001c\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00020\u00178VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/transsion/shorttv/ui/dialog/ShortTvAlertDialog;", "Lcom/transsion/shorttv/base/dialog/BaseViewBindingDialog;", "Lms/r;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "primaryAction", "d", "secondaryAction", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "l0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "e", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvAlertDialog extends BaseViewBindingDialog<r> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f65417e = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Function0 f65418c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public Function0 f65419d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ShortTvAlertDialog b(a aVar, String str, String str2, String str3, Function0 function0, String str4, Function0 function02, int i11, Object obj) {
            Function0 function03;
            String str5;
            Function0 function04;
            if ((i11 & 8) != 0) {
                function03 = null;
            } else {
                function03 = function0;
            }
            if ((i11 & 16) != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if ((i11 & 32) != 0) {
                function04 = null;
            } else {
                function04 = function02;
            }
            return aVar.a(str, str2, str3, function03, str5, function04);
        }

        public final ShortTvAlertDialog a(String str, String str2, String str3, Function0 function0, String str4, Function0 function02) {
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.h(str2, "message");
            Intrinsics.h(str3, "primaryBtnText");
            ShortTvAlertDialog shortTvAlertDialog = new ShortTvAlertDialog();
            Bundle bundle = new Bundle();
            bundle.putString(CampaignEx.JSON_KEY_TITLE, str);
            bundle.putString("message", str2);
            bundle.putString("primary_btn_text", str3);
            if (!(str4 == null || str4.length() == 0)) {
                bundle.putString("secondary_btn_text", str4);
            }
            shortTvAlertDialog.setArguments(bundle);
            shortTvAlertDialog.f65418c = function0;
            shortTvAlertDialog.f65419d = function02;
            return shortTvAlertDialog;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(ShortTvAlertDialog shortTvAlertDialog, View view) {
        shortTvAlertDialog.dismissAllowingStateLoss();
        Function0 function0 = shortTvAlertDialog.f65418c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(ShortTvAlertDialog shortTvAlertDialog, View view) {
        shortTvAlertDialog.dismissAllowingStateLoss();
        Function0 function0 = shortTvAlertDialog.f65419d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public Function3 l0() {
        return ShortTvAlertDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, 0);
        setCancelable(false);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(2);
            window.setDimAmount(0.5f);
            window.setGravity(17);
        }
        return onCreateDialog;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Bundle arguments;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        r rVar = (r) m0();
        if (rVar != null && (arguments = getArguments()) != null) {
            rVar.f75910e.setText(arguments.getString(CampaignEx.JSON_KEY_TITLE, ""));
            rVar.f75909d.setText(arguments.getString("message", ""));
            rVar.f75907b.setText(arguments.getString("primary_btn_text", ""));
            rVar.f75907b.setOnClickListener(new a(this));
            String string = arguments.getString("secondary_btn_text");
            if (string != null && string.length() != 0) {
                rVar.f75908c.setVisibility(0);
                rVar.f75908c.setText(string);
                rVar.f75908c.setOnClickListener(new b(this));
            }
        }
    }
}
