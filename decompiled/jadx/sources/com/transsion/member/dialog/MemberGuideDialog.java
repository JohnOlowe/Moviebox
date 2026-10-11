package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.member.R$layout;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberRights;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.R$string;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/transsion/member/dialog/MemberGuideDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Lcom/transsion/memberapi/MemberCheckResult;", "memberCheckResult", "", "q0", "(Lcom/transsion/memberapi/MemberCheckResult;)Ljava/lang/String;", "", "initView", "s0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lzm/b;", "callback", "r0", "(Lzm/b;)V", "Lcom/transsion/memberapi/MemberSource;", "memberSource", "w0", "(Lcom/transsion/memberapi/MemberSource;)V", "v0", "(Lcom/transsion/memberapi/MemberCheckResult;)V", "c", "Lcom/transsion/memberapi/MemberCheckResult;", "mMemberCheckResult", "d", "Lzm/b;", "mCallback", "", "e", "Z", "isPayMemberSuccess", "Lwm/c;", "f", "Lwm/c;", "bind", "g", "Lcom/transsion/memberapi/MemberSource;", "source", "h", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberGuideDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f55370h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f55371i = 8;

    /* renamed from: c  reason: collision with root package name */
    private MemberCheckResult f55372c;

    /* renamed from: d  reason: collision with root package name */
    private zm.b f55373d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f55374e;

    /* renamed from: f  reason: collision with root package name */
    private wm.c f55375f;

    /* renamed from: g  reason: collision with root package name */
    private MemberSource f55376g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {
        b() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                return;
            }
            if (childAdapterPosition == 0) {
                rect.top = a0.a(24.0f);
                rect.bottom = a0.a(16.0f);
            } else if (childAdapterPosition != adapter.getItemCount() - 1) {
                rect.bottom = a0.a(16.0f);
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.bottom = a0.a(24.0f);
            }
        }
    }

    /* compiled from: source */
    public static final class c implements zm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberGuideDialog f55377a;

        c(MemberGuideDialog memberGuideDialog) {
            this.f55377a = memberGuideDialog;
        }

        public void a() {
            this.f55377a.f55374e = false;
            com.transsion.member.a aVar = com.transsion.member.a.f55325a;
            String classTag = this.f55377a.getClassTag();
            aVar.a(classTag + " --> startMemberPage --> onFailed() --> isPayMemberSuccess = false");
            if (this.f55377a.isAdded() && !this.f55377a.isDetached()) {
                this.f55377a.dismissAllowingStateLoss();
            }
        }

        public void onSuccess() {
            this.f55377a.f55374e = true;
            com.transsion.member.a aVar = com.transsion.member.a.f55325a;
            String classTag = this.f55377a.getClassTag();
            aVar.a(classTag + " --> startMemberPage --> onSuccess() --> isPayMemberSuccess = true");
            if (this.f55377a.isAdded() && !this.f55377a.isDetached()) {
                this.f55377a.dismissAllowingStateLoss();
            }
        }
    }

    public MemberGuideDialog() {
        super(R$layout.dialog_fragment_member_guide_layout);
    }

    private final void initView() {
        boolean z10;
        TextView textView;
        TextView textView2;
        RecyclerView recyclerView;
        List<MemberRights> list;
        TextView textView3;
        String str = q0(this.f55372c) + getString(R$string.member_guide_dialog_get_per);
        wm.c cVar = this.f55375f;
        if (!(cVar == null || (textView3 = cVar.f64033i) == null)) {
            textView3.setText(str);
        }
        wm.c cVar2 = this.f55375f;
        if (!(cVar2 == null || (recyclerView = cVar2.f64031g) == null)) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            MemberCheckResult memberCheckResult = this.f55372c;
            if (memberCheckResult != null) {
                list = memberCheckResult.getMemberRights();
            } else {
                list = null;
            }
            recyclerView.setAdapter(new l(list));
            recyclerView.addItemDecoration(new b());
        }
        int i11 = 0;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        } else {
            z10 = false;
        }
        wm.c cVar3 = this.f55375f;
        if (!(cVar3 == null || (textView2 = cVar3.f64033i) == null)) {
            if (!z10) {
                i11 = 8;
            }
            textView2.setVisibility(i11);
        }
        wm.c cVar4 = this.f55375f;
        if (cVar4 != null && (textView = cVar4.f64034j) != null) {
            textView.setText(textView.getResources().getString(com.transsion.member.R$string.member_guide_dialog_title));
        }
    }

    private final String q0(MemberCheckResult memberCheckResult) {
        String str;
        String str2 = null;
        if (memberCheckResult != null) {
            str = memberCheckResult.getMemberPrice();
        } else {
            str = null;
        }
        if (memberCheckResult != null) {
            str2 = memberCheckResult.getCurrency();
        }
        return str + " " + str2 + " ";
    }

    private final void s0() {
        AppCompatImageView appCompatImageView;
        View view;
        wm.c cVar = this.f55375f;
        if (!(cVar == null || (view = cVar.f64035k) == null)) {
            view.setOnClickListener(new j(this));
        }
        wm.c cVar2 = this.f55375f;
        if (cVar2 != null && (appCompatImageView = cVar2.f64029e) != null) {
            appCompatImageView.setOnClickListener(new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(MemberGuideDialog memberGuideDialog, View view) {
        IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0]);
        if (iInterceptReportApi != null) {
            iInterceptReportApi.d();
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.c(iMemberApi, memberGuideDialog.getActivity(), memberGuideDialog.f55376g, new c(memberGuideDialog), false, (String) null, 24, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(MemberGuideDialog memberGuideDialog, View view) {
        IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0]);
        if (iInterceptReportApi != null) {
            iInterceptReportApi.a();
        }
        if (memberGuideDialog.isAdded() && !memberGuideDialog.isDetached()) {
            memberGuideDialog.dismissAllowingStateLoss();
        }
    }

    public void onCreate(Bundle bundle) {
        MemberSource memberSource;
        MemberCheckResult memberCheckResult;
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        com.transsion.member.a aVar = com.transsion.member.a.f55325a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onCreate()");
        if (!(bundle == null || (memberCheckResult = (MemberCheckResult) bundle.getParcelable("mMemberCheckResult")) == null)) {
            this.f55372c = memberCheckResult;
        }
        if (bundle != null && (memberSource = (MemberSource) bundle.getParcelable(EventConstants.KEY_SOURCE)) != null) {
            this.f55376g = memberSource;
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.f55374e) {
            zm.b bVar = this.f55373d;
            if (bVar != null) {
                bVar.onSuccess();
                return;
            }
            return;
        }
        zm.b bVar2 = this.f55373d;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("mMemberCheckResult", this.f55372c);
        bundle.putParcelable(EventConstants.KEY_SOURCE, this.f55376g);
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
        IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0]);
        if (iInterceptReportApi != null) {
            iInterceptReportApi.c();
        }
        this.f55375f = wm.c.a(view);
        initView();
        s0();
    }

    public final void r0(zm.b bVar) {
        Intrinsics.h(bVar, "callback");
        this.f55373d = bVar;
    }

    public final void v0(MemberCheckResult memberCheckResult) {
        this.f55372c = memberCheckResult;
    }

    public final void w0(MemberSource memberSource) {
        this.f55376g = memberSource;
    }
}
