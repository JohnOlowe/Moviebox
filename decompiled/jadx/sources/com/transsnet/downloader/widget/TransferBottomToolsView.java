package com.transsnet.downloader.widget;

import ak.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.c;
import com.transsion.transfer.itransfer.ITransferApi;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.TransferMainFragment;
import com.transsnet.downloader.util.DownloadTransferUtils;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import py.k1;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 Q2\u00020\u0001:\u0001;B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u000eJ\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000eJ\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0016¢\u0006\u0004\b%\u0010\u0019J\u0015\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000eJ\u0015\u0010/\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b/\u0010!J\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u000eJ\u0015\u00101\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b1\u0010!J\u001f\u00103\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u00102\u001a\u00020\t¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b5\u0010\u0019J\u001d\u00108\u001a\u00020\f2\u0006\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u001e¢\u0006\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010\u001aR\u0016\u0010F\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010$\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010H¨\u0006R"}, d2 = {"Lcom/transsnet/downloader/widget/TransferBottomToolsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "F", "()V", "u", "count", "setSendSize", "(I)V", "J", "N", "O", "", "show", "setSendLoadingVisibility", "(Z)V", "I", "()Z", "M", "setLeftUIVisibility", "", "status", "Q", "(Ljava/lang/String;)V", "L", "K", "isDownloadTab", "setPageStatus", "Lcom/transsnet/downloader/fragment/TransferMainFragment;", "fragment", "setParentFragment", "(Lcom/transsnet/downloader/fragment/TransferMainFragment;)V", "Lhv/b;", "listener", "setBehaviorListener", "(Lhv/b;)V", "onPageNotVisible", "changeStatus", "clearSelectStatus", "setLeftIconStatus", "sendingCount", "setSendIconStatus", "(Ljava/lang/String;I)V", "showConnectUI", "connect", "clientPhoneName", "showConnectContent", "(ZLjava/lang/String;)V", "Lpy/k1;", "a", "Lpy/k1;", "viewBinding", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "b", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "c", "transferTabIndex", "d", "Ljava/lang/String;", "curLeftStatus", "e", "Z", "f", "Lhv/b;", "behaviorListener", "g", "Lcom/transsnet/downloader/fragment/TransferMainFragment;", "parentFragment", "h", "isPhoneConnected", "Companion", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TransferBottomToolsView extends ConstraintLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String LEFT_STATUS_CLOSE = "icon_status_close";
    public static final String LEFT_STATUS_SEND = "icon_status_send";
    public static final String SEND_STATUS_NONE = "SEND_STATUS_NONE";
    public static final String SEND_STATUS_NONE_FAIL = "SEND_STATUS_NONE_FAIL";
    public static final String SEND_STATUS_SENDING = "SEND_STATUS_SENDING";
    public static final String SEND_STATUS_SENDING_FAIL = "SEND_STATUS_SENDING_FAIL";
    public static final String STATUS_DEFAULT = "status_default";
    public static final String STATUS_SEND = "status_send";
    public static final String TAG = "Transfer_d";

    /* renamed from: a  reason: collision with root package name */
    private final k1 f72115a;

    /* renamed from: b  reason: collision with root package name */
    private final DownloadViewModel f72116b;

    /* renamed from: c  reason: collision with root package name */
    private int f72117c;

    /* renamed from: d  reason: collision with root package name */
    private String f72118d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f72119e;

    /* renamed from: f  reason: collision with root package name */
    private hv.b f72120f;

    /* renamed from: g  reason: collision with root package name */
    private TransferMainFragment f72121g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f72122h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72123a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72123a = function1;
        }

        public final Function a() {
            return this.f72123a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f72123a.invoke(obj);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TransferBottomToolsView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void A(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.N();
    }

    /* access modifiers changed from: private */
    public static final void B(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.N();
    }

    /* access modifiers changed from: private */
    public static final void C(TransferBottomToolsView transferBottomToolsView, View view) {
        if (!c.f52699a.a(transferBottomToolsView.f72115a.f76528x.hashCode(), 2000)) {
            transferBottomToolsView.O();
        }
    }

    /* access modifiers changed from: private */
    public static final void D(TransferBottomToolsView transferBottomToolsView, View view) {
        if (!c.f52699a.a(transferBottomToolsView.f72115a.f76529y.hashCode(), 2000)) {
            transferBottomToolsView.O();
        }
    }

    /* access modifiers changed from: private */
    public static final void E(TransferBottomToolsView transferBottomToolsView, View view) {
        if (!c.f52699a.a(transferBottomToolsView.f72115a.f76527w.hashCode(), 2000)) {
            transferBottomToolsView.M();
        }
    }

    private final void F() {
        b0 h02 = this.f72116b.h0();
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        h02.j((FragmentActivity) context, new b(new e0(this)));
        b0 k02 = this.f72116b.k0();
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        k02.j((FragmentActivity) context2, new b(new f0(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit G(TransferBottomToolsView transferBottomToolsView, Integer num) {
        Intrinsics.e(num);
        transferBottomToolsView.setSendSize(num.intValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H(TransferBottomToolsView transferBottomToolsView, Integer num) {
        Intrinsics.e(num);
        transferBottomToolsView.f72117c = num.intValue();
        return Unit.f74408a;
    }

    private final boolean I() {
        ProgressBar progressBar = this.f72115a.f76516l;
        Intrinsics.g(progressBar, "pbLoading");
        if (progressBar.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private final void J() {
        N();
        changeStatus(STATUS_DEFAULT);
    }

    private final void K() {
        hv.b bVar = this.f72120f;
        if (bVar != null) {
            bVar.c();
        }
    }

    private final void L() {
        hv.b bVar;
        if (!this.f72119e && (bVar = this.f72120f) != null) {
            bVar.a();
        }
    }

    private final void M() {
        ITransferApi iTransferApi = (ITransferApi) TheRouter.d(ITransferApi.class, new Object[0]);
        if (iTransferApi != null) {
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            iTransferApi.b((u) context);
        }
    }

    private final void N() {
        clearSelectStatus();
    }

    private final void O() {
        List list;
        if (I()) {
            lg.a.f27369a.x(TAG, "onSendClick, isSendLoading-------", true);
            uh.b.f35468a.d(R$string.download_transfer_sending);
            return;
        }
        b0 f02 = this.f72116b.f0(this.f72117c);
        Integer num = null;
        if (f02 != null) {
            list = (List) f02.f();
        } else {
            list = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        }
        aVar.c(TAG, "onSendClick, size:" + num, true);
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            setSendLoadingVisibility(true);
        }
        long currentTimeMillis = System.currentTimeMillis();
        DownloadTransferUtils downloadTransferUtils = DownloadTransferUtils.f71875a;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        downloadTransferUtils.e(context, list, new g0(this, currentTimeMillis));
    }

    /* access modifiers changed from: private */
    public static final Unit P(TransferBottomToolsView transferBottomToolsView, long j11, List list) {
        Intrinsics.h(list, "fileDataList");
        transferBottomToolsView.setSendLoadingVisibility(false);
        a.C0299a aVar = lg.a.f27369a;
        long currentTimeMillis = System.currentTimeMillis() - j11;
        aVar.u(TAG, "transform data duration:" + currentTimeMillis, true);
        boolean z10 = transferBottomToolsView.f72119e;
        int size = list.size();
        aVar.c(TAG, "onSendClick--2, isDownloadTab:" + z10 + ", size:" + size + ",data:" + list, true);
        if (transferBottomToolsView.f72119e) {
            mv.b.f76017a.j(list);
            ITransferApi iTransferApi = (ITransferApi) TheRouter.d(ITransferApi.class, new Object[0]);
            if (iTransferApi != null) {
                Context context = transferBottomToolsView.getContext();
                Intrinsics.f(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                iTransferApi.a((u) context);
            }
        } else {
            mv.b.f76017a.a(list);
            hv.b bVar = transferBottomToolsView.f72120f;
            if (bVar != null) {
                bVar.b();
            }
        }
        transferBottomToolsView.clearSelectStatus();
        return Unit.f74408a;
    }

    private final void Q(String str) {
        if (Intrinsics.c(str, LEFT_STATUS_CLOSE)) {
            AppCompatTextView appCompatTextView = this.f72115a.f76518n;
            Intrinsics.g(appCompatTextView, "tvClose");
            jg.c.k(appCompatTextView);
            AppCompatImageView appCompatImageView = this.f72115a.f76512h;
            Intrinsics.g(appCompatImageView, "ivClose");
            jg.c.k(appCompatImageView);
            Group group = this.f72115a.f76509e;
            Intrinsics.g(group, "groupList");
            jg.c.g(group);
            return;
        }
        AppCompatTextView appCompatTextView2 = this.f72115a.f76518n;
        Intrinsics.g(appCompatTextView2, "tvClose");
        jg.c.h(appCompatTextView2);
        AppCompatImageView appCompatImageView2 = this.f72115a.f76512h;
        Intrinsics.g(appCompatImageView2, "ivClose");
        jg.c.h(appCompatImageView2);
        Group group2 = this.f72115a.f76509e;
        Intrinsics.g(group2, "groupList");
        jg.c.k(group2);
    }

    private final void setLeftUIVisibility(boolean z10) {
        if (!z10) {
            AppCompatTextView appCompatTextView = this.f72115a.f76518n;
            Intrinsics.g(appCompatTextView, "tvClose");
            jg.c.g(appCompatTextView);
            AppCompatImageView appCompatImageView = this.f72115a.f76512h;
            Intrinsics.g(appCompatImageView, "ivClose");
            jg.c.g(appCompatImageView);
            Group group = this.f72115a.f76509e;
            Intrinsics.g(group, "groupList");
            jg.c.g(group);
            return;
        }
        Q(this.f72118d);
    }

    public static /* synthetic */ void setSendIconStatus$default(TransferBottomToolsView transferBottomToolsView, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        transferBottomToolsView.setSendIconStatus(str, i11);
    }

    private final void setSendLoadingVisibility(boolean z10) {
        int i11;
        ProgressBar progressBar = this.f72115a.f76516l;
        Intrinsics.g(progressBar, "pbLoading");
        int i12 = 8;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        progressBar.setVisibility(i11);
        AppCompatTextView appCompatTextView = this.f72115a.f76521q;
        Intrinsics.g(appCompatTextView, "tvSend");
        if (!z10) {
            i12 = 0;
        }
        appCompatTextView.setVisibility(i12);
    }

    private final void setSendSize(int i11) {
        Object obj;
        String string = Utils.a().getString(R$string.download_transfer_btn_send);
        Intrinsics.g(string, "getString(...)");
        AppCompatTextView appCompatTextView = this.f72115a.f76521q;
        if (i11 > 0) {
            if (i11 > 99) {
                obj = "99+";
            } else {
                obj = Integer.valueOf(i11);
            }
            string = string + " (" + obj + ")";
        }
        appCompatTextView.setText(string);
    }

    private final void u() {
        this.f72115a.f76525u.setOnClickListener(new d0(this));
        this.f72115a.f76518n.setOnClickListener(new h0(this));
        this.f72115a.f76512h.setOnClickListener(new i0(this));
        this.f72115a.f76520p.setOnClickListener(new j0(this));
        this.f72115a.f76513i.setOnClickListener(new k0(this));
        this.f72115a.f76528x.setOnClickListener(new l0(this));
        this.f72115a.f76529y.setOnClickListener(new m0(this));
        this.f72115a.f76527w.setOnClickListener(new n0(this));
        this.f72115a.f76514j.setOnClickListener(new o0(this));
        this.f72115a.f76524t.setOnClickListener(new p0(this));
    }

    /* access modifiers changed from: private */
    public static final void v(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.L();
    }

    /* access modifiers changed from: private */
    public static final void w(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.L();
    }

    /* access modifiers changed from: private */
    public static final void x(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.K();
    }

    /* access modifiers changed from: private */
    public static final void y(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.J();
    }

    /* access modifiers changed from: private */
    public static final void z(TransferBottomToolsView transferBottomToolsView, View view) {
        transferBottomToolsView.J();
    }

    public final void changeStatus(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_STATUS);
        if (Intrinsics.c(str, STATUS_SEND)) {
            Group group = this.f72115a.f76510f;
            Intrinsics.g(group, "groupSend");
            jg.c.k(group);
            setLeftUIVisibility(true);
            Group group2 = this.f72115a.f76508d;
            Intrinsics.g(group2, "groupDef");
            jg.c.g(group2);
            return;
        }
        Group group3 = this.f72115a.f76508d;
        Intrinsics.g(group3, "groupDef");
        jg.c.k(group3);
        Group group4 = this.f72115a.f76510f;
        Intrinsics.g(group4, "groupSend");
        jg.c.g(group4);
        setLeftUIVisibility(false);
    }

    public final void clearSelectStatus() {
        for (Map.Entry value : this.f72116b.g0().entrySet()) {
            ((b0) value.getValue()).q(new ArrayList());
        }
        this.f72116b.e0().q(Boolean.TRUE);
        this.f72116b.c0().q(Boolean.FALSE);
        this.f72116b.h0().q(0);
    }

    public final void setBehaviorListener(hv.b bVar) {
        this.f72120f = bVar;
    }

    public final void setLeftIconStatus(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_STATUS);
        if (!Intrinsics.c(this.f72118d, str)) {
            this.f72118d = str;
            Group group = this.f72115a.f76510f;
            Intrinsics.g(group, "groupSend");
            if (group.getVisibility() == 0) {
                Q(str);
            }
        }
    }

    public final void setPageStatus(boolean z10) {
        this.f72119e = z10;
    }

    public final void setParentFragment(TransferMainFragment transferMainFragment) {
        Intrinsics.h(transferMainFragment, "fragment");
        this.f72121g = transferMainFragment;
    }

    public final void setSendIconStatus(String str, int i11) {
        int i12;
        Intrinsics.h(str, NotificationCompat.CATEGORY_STATUS);
        int hashCode = str.hashCode();
        if (hashCode != -562350193) {
            String str2 = "99+";
            if (hashCode != -344681223) {
                if (hashCode == 695846276 && str.equals(SEND_STATUS_SENDING)) {
                    AppCompatTextView appCompatTextView = this.f72115a.f76523s;
                    if (i11 <= 99) {
                        str2 = String.valueOf(i11);
                    }
                    appCompatTextView.setText(str2);
                    appCompatTextView.setTextColor(androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.text_01));
                    RequestManager with = Glide.with(getContext());
                    if (x.f50116a.a()) {
                        i12 = R$mipmap.ic_transfer_send_ing_dark;
                    } else {
                        i12 = R$mipmap.ic_transfer_send_ing;
                    }
                    Intrinsics.e(with.load(Integer.valueOf(i12)).into((ImageView) this.f72115a.f76514j));
                    return;
                }
            } else if (str.equals(SEND_STATUS_SENDING_FAIL)) {
                AppCompatTextView appCompatTextView2 = this.f72115a.f76523s;
                if (i11 <= 99) {
                    str2 = String.valueOf(i11);
                }
                appCompatTextView2.setText(str2);
                appCompatTextView2.setTextColor(androidx.core.content.b.getColor(appCompatTextView2.getContext(), R$color.error_red));
                Intrinsics.e(Glide.with(getContext()).load(Integer.valueOf(R$mipmap.ic_transfer_send_ing_error)).into((ImageView) this.f72115a.f76514j));
                return;
            }
        } else if (str.equals(SEND_STATUS_NONE_FAIL)) {
            this.f72115a.f76523s.setText("");
            this.f72115a.f76514j.setImageResource(R$drawable.ic_transfer_send_none_error);
            return;
        }
        this.f72115a.f76523s.setText("");
        this.f72115a.f76514j.setImageResource(R$drawable.ic_transfer_send_none);
    }

    public final void showConnectContent(boolean z10, String str) {
        int i11;
        int i12;
        Intrinsics.h(str, "clientPhoneName");
        if (str.length() == 0) {
            str = "Phone";
        }
        this.f72122h = z10;
        if (z10) {
            i11 = R$string.download_transfer_connect_to;
        } else {
            i11 = R$string.download_transfer_disconnect_to;
        }
        try {
            this.f72115a.f76526v.setText(getContext().getString(i11, new Object[]{str}));
        } catch (Throwable unused) {
            AppCompatTextView appCompatTextView = this.f72115a.f76526v;
            String string = getContext().getString(i11);
            Intrinsics.g(string, "getString(...)");
            String str2 = str;
            appCompatTextView.setText(StringsKt.Q(StringsKt.Q(string, "s%", str2, false, 4, (Object) null), "%1$s", str2, false, 4, (Object) null));
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "showConnectContent, connect:" + z10 + " 连接的手机名:" + str, false, 4, (Object) null);
        if (z10) {
            i12 = com.transsion.transfer.R$mipmap.transfer_ic_link;
        } else {
            i12 = com.transsion.transfer.R$mipmap.transfer_ic_unlink;
        }
        this.f72115a.f76515k.setImageResource(i12);
    }

    public final void showConnectUI(boolean z10) {
        int i11;
        Group group = this.f72115a.f76511g;
        Intrinsics.g(group, "groupTopConnect");
        int i12 = 8;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        group.setVisibility(i11);
        AppCompatTextView appCompatTextView = this.f72115a.f76525u;
        Intrinsics.g(appCompatTextView, "tvTopDisconnect");
        if (z10) {
            i12 = 0;
        }
        appCompatTextView.setVisibility(i12);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TransferBottomToolsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransferBottomToolsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f72118d = LEFT_STATUS_CLOSE;
        this.f72119e = true;
        View.inflate(getContext(), R$layout.view_transfer_bottom_tools, this);
        k1 a11 = k1.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72115a = a11;
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f72116b = (DownloadViewModel) new v0((y0) (FragmentActivity) context2).a(DownloadViewModel.class);
        F();
        u();
        this.f72122h = true;
    }

    public final void onPageNotVisible() {
    }
}
