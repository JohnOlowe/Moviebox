package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.os.d;
import androidx.lifecycle.c0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.e;
import com.transsion.transfer.impl.f;
import com.transsion.transfer.impl.h;
import com.transsion.transfer.impl.i;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import com.transsnet.downloader.widget.TransferSelectSeriesListView;
import iv.h;
import java.util.ArrayList;
import java.util.List;
import jg.c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import py.l0;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001d\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001nB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0006J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0006J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u0010\u0016J7\u0010<\u001a\u00020\u00072\u0006\u00105\u001a\u0002002\u0006\u00106\u001a\u0002002\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J/\u0010>\u001a\u00020\u00072\u0006\u00105\u001a\u0002002\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00072\u0006\u00105\u001a\u000200H\u0016¢\u0006\u0004\b@\u00103J%\u0010D\u001a\u00020\u00072\u0006\u00105\u001a\u0002002\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0016¢\u0006\u0004\bD\u0010EJA\u0010H\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\u0006\u0010F\u001a\u0002092\b\u0010G\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00072\u0006\u00106\u001a\u000200H\u0016¢\u0006\u0004\bJ\u00103J'\u0010K\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u0012H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0007H\u0016¢\u0006\u0004\bP\u0010\u0006J\u000f\u0010Q\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010\u0006J\u0017\u0010R\u001a\u00020\u00072\u0006\u00105\u001a\u000200H\u0016¢\u0006\u0004\bR\u00103J\u0017\u0010S\u001a\u00020\u00072\u0006\u00105\u001a\u000200H\u0016¢\u0006\u0004\bS\u00103R\u0018\u0010V\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u0002008\u0002XD¢\u0006\u0006\n\u0004\bS\u0010WR\u0016\u0010Z\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010YR\u0016\u0010[\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010WR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u0002000A8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010YR\u0014\u0010g\u001a\u00020d8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010W¨\u0006o"}, d2 = {"Lcom/transsnet/downloader/fragment/TransferInnerMainFragment;", "Lcom/transsnet/downloader/fragment/TransferMainFragment;", "Lcom/transsion/transfer/impl/i;", "Lcom/transsion/transfer/impl/f;", "Lhv/a;", "<init>", "()V", "", "initViewModel", "b1", "d1", "X0", "V0", "i1", "W0", "f1", "e1", "a1", "", "transmittingCount", "failCount", "g1", "(II)V", "Landroid/view/LayoutInflater;", "inflater", "Lpy/l0;", "E0", "(Landroid/view/LayoutInflater;)Lpy/l0;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "", "hidden", "onHiddenChanged", "(Z)V", "onStop", "onResume", "Lhv/b;", "listener", "v", "(Lhv/b;)V", "L", "c", "", "name", "C", "(Ljava/lang/String;)V", "N", "clientIp", "remoteFilePath", "Lcom/transsion/transfer/impl/TaskState;", "state", "", "downloadedLength", "totalLength", "K", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/transfer/impl/TaskState;JJ)V", "h", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "p", "", "Lcom/transsion/transfer/impl/entity/FileData;", "files", "n", "(Ljava/lang/String;Ljava/util/List;)V", "timeCost", "error", "I", "(Ljava/lang/String;Lcom/transsion/transfer/impl/TaskState;JJJLjava/lang/String;)V", "o", "B", "(Ljava/lang/String;JJ)V", "cmdNo", "j", "(I)V", "M", "onDestroy", "d", "m", "l", "Lhv/b;", "behaviorListener", "Ljava/lang/String;", "logMsgTag", "Z", "isDeviceConnect", "deviceName", "Ljava/util/List;", "clientNames", "Lcom/transsion/transfer/impl/h;", "q", "Lcom/transsion/transfer/impl/h;", "transferServer", "r", "isServerConnected", "com/transsnet/downloader/fragment/TransferInnerMainFragment$serverConnectListener$1", "s", "Lcom/transsnet/downloader/fragment/TransferInnerMainFragment$serverConnectListener$1;", "serverConnectListener", "Lcom/transsion/transfer/impl/e;", "t", "Lcom/transsion/transfer/impl/e;", "transferClient", "u", "curServerInfo", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TransferInnerMainFragment extends TransferMainFragment implements i, f, hv.a {

    /* renamed from: v  reason: collision with root package name */
    public static final a f71151v = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private hv.b f71152l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final String f71153m = "内部";

    /* renamed from: n  reason: collision with root package name */
    private boolean f71154n;

    /* renamed from: o  reason: collision with root package name */
    private String f71155o = "";

    /* renamed from: p  reason: collision with root package name */
    private final List f71156p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private h f71157q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f71158r;

    /* renamed from: s  reason: collision with root package name */
    private final TransferInnerMainFragment$serverConnectListener$1 f71159s = new TransferInnerMainFragment$serverConnectListener$1(this);
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public e f71160t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f71161u = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransferInnerMainFragment a() {
            TransferInnerMainFragment transferInnerMainFragment = new TransferInnerMainFragment();
            transferInnerMainFragment.setArguments(d.a());
            return transferInnerMainFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71162a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71162a = function1;
        }

        public final Function a() {
            return this.f71162a;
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
            this.f71162a.invoke(obj);
        }
    }

    private final void V0() {
        TransferBottomToolsView transferBottomToolsView;
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.clearSelectStatus();
        }
    }

    private final void W0() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71153m;
        a.C0299a.f(aVar, TransferBottomToolsView.TAG, str + " TransferMainFragment, 已连接，初始化客户端", false, 4, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            e i11 = TransferClient.f67800t.i();
            this.f71160t = i11;
            if (i11.h()) {
                String str2 = this.f71153m;
                a.C0299a.f(aVar, TransferBottomToolsView.TAG, str2 + "  TransferMainFragment, 初始化客户端，hasConnected true", false, 4, (Object) null);
                i11.k(this);
                e1();
                f1();
            } else {
                a1();
            }
            Result.m1constructorimpl(i11);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void X0() {
        if (getContext() != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.v(aVar, TransferBottomToolsView.TAG, this.f71153m + " initTransferServer", false, 4, (Object) null);
            h.a aVar2 = iv.h.f74115s;
            Context context = getContext();
            Intrinsics.e(context);
            com.transsion.transfer.impl.h b11 = aVar2.b(context);
            this.f71157q = b11;
            b11.a(this);
            b11.b(this.f71159s);
            boolean isEmpty = b11.c().isEmpty();
            boolean z10 = !isEmpty;
            a.C0299a.f(aVar, TransferBottomToolsView.TAG, this.f71153m + " --initTransferServer， isConnect：" + z10, false, 4, (Object) null);
            this.f71158r = z10;
            if (!isEmpty) {
                b1();
            } else {
                d1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(TransferInnerMainFragment transferInnerMainFragment, String str) {
        TransferBottomToolsView transferBottomToolsView;
        l0 l0Var = (l0) transferInnerMainFragment.getMViewBinding();
        if (!(l0Var == null || (transferBottomToolsView = l0Var.f76547d) == null)) {
            Intrinsics.e(str);
            transferBottomToolsView.changeStatus(str);
        }
        if (Intrinsics.c(str, TransferBottomToolsView.STATUS_DEFAULT)) {
            transferInnerMainFragment.j0().h0().q(0);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(TransferInnerMainFragment transferInnerMainFragment, Boolean bool) {
        TransferSelectSeriesListView transferSelectSeriesListView;
        int i11;
        l0 l0Var = (l0) transferInnerMainFragment.getMViewBinding();
        if (!(l0Var == null || (transferSelectSeriesListView = l0Var.f76548e) == null)) {
            Intrinsics.e(bool);
            if (bool.booleanValue()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            transferSelectSeriesListView.setVisibility(i11);
        }
        return Unit.f74408a;
    }

    private final void a1() {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new TransferInnerMainFragment$onClientDisconnect$1(this, (Continuation<? super TransferInnerMainFragment$onClientDisconnect$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void b1() {
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        this.f71156p.clear();
        l0 l0Var = (l0) getMViewBinding();
        if (!(l0Var == null || (transferBottomToolsView3 = l0Var.f76547d) == null)) {
            transferBottomToolsView3.showConnectUI(true);
        }
        l0 l0Var2 = (l0) getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView2 = l0Var2.f76547d) == null)) {
            transferBottomToolsView2.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_SEND);
        }
        l0 l0Var3 = (l0) getMViewBinding();
        if (!(l0Var3 == null || (transferBottomToolsView = l0Var3.f76547d) == null)) {
            transferBottomToolsView.postDelayed(new h7(this), 1000);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71153m;
        a.C0299a.v(aVar, TransferBottomToolsView.TAG, str + " TransferConnect ,连接成功", false, 4, (Object) null);
        V0();
    }

    /* access modifiers changed from: private */
    public static final void c1(TransferInnerMainFragment transferInnerMainFragment) {
        transferInnerMainFragment.i1();
    }

    /* access modifiers changed from: private */
    public final void d1() {
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        l0 l0Var = (l0) getMViewBinding();
        if (!(l0Var == null || (transferBottomToolsView4 = l0Var.f76547d) == null)) {
            transferBottomToolsView4.showConnectUI(true);
        }
        l0 l0Var2 = (l0) getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView3 = l0Var2.f76547d) == null)) {
            transferBottomToolsView3.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_CLOSE);
        }
        l0 l0Var3 = (l0) getMViewBinding();
        if (!(l0Var3 == null || (transferBottomToolsView2 = l0Var3.f76547d) == null)) {
            String str = (String) CollectionsKt.k0(this.f71156p);
            if (str == null) {
                str = "";
            }
            transferBottomToolsView2.showConnectContent(false, str);
        }
        l0 l0Var4 = (l0) getMViewBinding();
        if (l0Var4 != null && (transferBottomToolsView = l0Var4.f76547d) != null) {
            TransferBottomToolsView.setSendIconStatus$default(transferBottomToolsView, TransferBottomToolsView.SEND_STATUS_NONE, 0, 2, (Object) null);
        }
    }

    private final void e1() {
        String str;
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        e eVar = this.f71160t;
        if (eVar == null || (str = eVar.j()) == null) {
            str = "";
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f71153m;
        a.C0299a.f(aVar, TransferBottomToolsView.TAG, str2 + "  TransferMainFragment, 客户端，updateTransferConnectStatus，serverInfo:" + str, false, 4, (Object) null);
        if (str.length() > 0) {
            this.f71161u = str;
            l0 l0Var = (l0) getMViewBinding();
            if (!(l0Var == null || (transferBottomToolsView4 = l0Var.f76547d) == null)) {
                transferBottomToolsView4.changeStatus(TransferBottomToolsView.STATUS_SEND);
            }
            l0 l0Var2 = (l0) getMViewBinding();
            if (!(l0Var2 == null || (transferBottomToolsView3 = l0Var2.f76547d) == null)) {
                transferBottomToolsView3.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_SEND);
            }
            l0 l0Var3 = (l0) getMViewBinding();
            if (!(l0Var3 == null || (transferBottomToolsView2 = l0Var3.f76547d) == null)) {
                transferBottomToolsView2.showConnectUI(true);
            }
            l0 l0Var4 = (l0) getMViewBinding();
            if (l0Var4 != null && (transferBottomToolsView = l0Var4.f76547d) != null) {
                transferBottomToolsView.showConnectContent(true, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void f1() {
        mv.a aVar = mv.a.f76015a;
        int size = aVar.g().size();
        int size2 = aVar.f().size();
        int size3 = aVar.e().size();
        a.C0299a aVar2 = lg.a.f27369a;
        String str = this.f71153m;
        a.C0299a.v(aVar2, TransferBottomToolsView.TAG, str + "  onTaskStateChange 客户端 waitingCount:" + size + ",transferCount:" + size2, false, 4, (Object) null);
        g1(size + size2, size3);
    }

    /* access modifiers changed from: private */
    public final void g1(int i11, int i12) {
        TransferBottomToolsView transferBottomToolsView;
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.post(new i7(this, i11, i12));
        }
    }

    /* access modifiers changed from: private */
    public static final void h1(TransferInnerMainFragment transferInnerMainFragment, int i11, int i12) {
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        a.C0299a aVar = lg.a.f27369a;
        String str = transferInnerMainFragment.f71153m;
        a.C0299a.v(aVar, TransferBottomToolsView.TAG, str + " onTaskStateChange, transmittingCount：" + i11 + ",failCount:" + i12 + " ", false, 4, (Object) null);
        if (i11 > 0) {
            if (i12 == 0) {
                l0 l0Var = (l0) transferInnerMainFragment.getMViewBinding();
                if (l0Var != null && (transferBottomToolsView4 = l0Var.f76547d) != null) {
                    transferBottomToolsView4.setSendIconStatus(TransferBottomToolsView.SEND_STATUS_SENDING, i11);
                    return;
                }
                return;
            }
            l0 l0Var2 = (l0) transferInnerMainFragment.getMViewBinding();
            if (l0Var2 != null && (transferBottomToolsView3 = l0Var2.f76547d) != null) {
                transferBottomToolsView3.setSendIconStatus(TransferBottomToolsView.SEND_STATUS_SENDING_FAIL, i11);
            }
        } else if (i12 > 0) {
            l0 l0Var3 = (l0) transferInnerMainFragment.getMViewBinding();
            if (l0Var3 != null && (transferBottomToolsView2 = l0Var3.f76547d) != null) {
                TransferBottomToolsView.setSendIconStatus$default(transferBottomToolsView2, TransferBottomToolsView.SEND_STATUS_NONE_FAIL, 0, 2, (Object) null);
            }
        } else {
            l0 l0Var4 = (l0) transferInnerMainFragment.getMViewBinding();
            if (l0Var4 != null && (transferBottomToolsView = l0Var4.f76547d) != null) {
                TransferBottomToolsView.setSendIconStatus$default(transferBottomToolsView, TransferBottomToolsView.SEND_STATUS_NONE, 0, 2, (Object) null);
            }
        }
    }

    private final void i1() {
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        if (this.f71156p.isEmpty() && this.f71158r) {
            com.transsion.transfer.impl.h hVar = this.f71157q;
            if (hVar != null) {
                this.f71156p.addAll(hVar.i());
            }
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f71153m;
            List list = this.f71156p;
            a.C0299a.f(aVar, TransferBottomToolsView.TAG, str + " updateTransferServerNameInfo ," + list, false, 4, (Object) null);
            l0 l0Var = (l0) getMViewBinding();
            if (!(l0Var == null || (transferBottomToolsView2 = l0Var.f76547d) == null)) {
                transferBottomToolsView2.showConnectUI(true);
            }
            l0 l0Var2 = (l0) getMViewBinding();
            if (l0Var2 != null && (transferBottomToolsView = l0Var2.f76547d) != null) {
                String str2 = (String) CollectionsKt.k0(this.f71156p);
                if (str2 == null) {
                    str2 = "";
                }
                transferBottomToolsView.showConnectContent(true, str2);
            }
        }
    }

    private final void initViewModel() {
        j0().a0().j(this, new b(new f7(this)));
        k0().N();
        j0().c0().j(this, new b(new g7(this)));
    }

    public void B(String str, long j11, long j12) {
        Intrinsics.h(str, "remoteFilePath");
    }

    public void C(String str) {
        TransferBottomToolsView transferBottomToolsView;
        Intrinsics.h(str, "name");
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f71153m;
        a.C0299a.v(aVar, TransferBottomToolsView.TAG, str2 + " ====== setDeviceInfo ,连接成功setDeviceInfo ,连接成功:" + str, false, 4, (Object) null);
        this.f71155o = str;
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.showConnectContent(this.f71154n, str);
        }
    }

    /* renamed from: E0 */
    public l0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l0 c11 = l0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void I(String str, TaskState taskState, long j11, long j12, long j13, String str2) {
        Intrinsics.h(str, "remoteFilePath");
        Intrinsics.h(taskState, "state");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new TransferInnerMainFragment$onTaskStateChange$3(taskState, this, (Continuation<? super TransferInnerMainFragment$onTaskStateChange$3>) null), 3, (Object) null);
    }

    public void K(String str, String str2, TaskState taskState, long j11, long j12) {
        com.transsion.transfer.impl.h hVar;
        Intrinsics.h(str, "clientIp");
        Intrinsics.h(str2, "remoteFilePath");
        Intrinsics.h(taskState, "state");
        if (this.f71156p.isEmpty() && (hVar = this.f71157q) != null) {
            this.f71156p.addAll(hVar.i());
        }
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new TransferInnerMainFragment$onTaskStateChange$2(this, taskState, (Continuation<? super TransferInnerMainFragment$onTaskStateChange$2>) null), 3, (Object) null);
    }

    public void L() {
        l0 l0Var;
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        this.f71154n = true;
        l0 l0Var2 = (l0) getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView4 = l0Var2.f76547d) == null)) {
            transferBottomToolsView4.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_SEND);
        }
        l0 l0Var3 = (l0) getMViewBinding();
        if (!(l0Var3 == null || (transferBottomToolsView3 = l0Var3.f76547d) == null)) {
            TransferBottomToolsView.setSendIconStatus$default(transferBottomToolsView3, TransferBottomToolsView.SEND_STATUS_NONE, 0, 2, (Object) null);
        }
        l0 l0Var4 = (l0) getMViewBinding();
        if (!(l0Var4 == null || (transferBottomToolsView2 = l0Var4.f76547d) == null)) {
            transferBottomToolsView2.showConnectUI(true);
        }
        if (!(this.f71155o.length() <= 0 || (l0Var = (l0) getMViewBinding()) == null || (transferBottomToolsView = l0Var.f76547d) == null)) {
            transferBottomToolsView.showConnectContent(true, this.f71155o);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71153m;
        String str2 = this.f71155o;
        a.C0299a.r(aVar, TransferBottomToolsView.TAG, new String[]{str + " ====== onConnect ,连接成功" + str2}, false, 4, (Object) null);
        if (isAdded() && !isDetached() && !isRemoving()) {
            V0();
        }
    }

    public void M() {
        a1();
    }

    public void N(int i11, int i12) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new TransferInnerMainFragment$onStatusChange$1(this, i11, i12, (Continuation<? super TransferInnerMainFragment$onStatusChange$1>) null), 3, (Object) null);
        if (isAdded() && !isDetached() && !isRemoving()) {
            k0().S();
        }
    }

    public void c() {
        TransferBottomToolsView transferBottomToolsView;
        l0 l0Var;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        this.f71154n = false;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71153m;
        String str2 = this.f71155o;
        a.C0299a.r(aVar, TransferBottomToolsView.TAG, new String[]{str + " ====== onDisconnect onDisconnect: " + str2}, false, 4, (Object) null);
        l0 l0Var2 = (l0) getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView4 = l0Var2.f76547d) == null)) {
            transferBottomToolsView4.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_CLOSE);
        }
        l0 l0Var3 = (l0) getMViewBinding();
        if (!(l0Var3 == null || (transferBottomToolsView3 = l0Var3.f76547d) == null)) {
            transferBottomToolsView3.showConnectUI(true);
        }
        if (!(this.f71155o.length() <= 0 || (l0Var = (l0) getMViewBinding()) == null || (transferBottomToolsView2 = l0Var.f76547d) == null)) {
            transferBottomToolsView2.showConnectContent(false, this.f71155o);
        }
        l0 l0Var4 = (l0) getMViewBinding();
        if (l0Var4 != null && (transferBottomToolsView = l0Var4.f76547d) != null) {
            TransferBottomToolsView.setSendIconStatus$default(transferBottomToolsView, TransferBottomToolsView.SEND_STATUS_NONE, 0, 2, (Object) null);
        }
    }

    public void d(String str) {
        Intrinsics.h(str, "clientIp");
    }

    public void h(String str, String str2, long j11, long j12) {
        Intrinsics.h(str, "clientIp");
        Intrinsics.h(str2, "remoteFilePath");
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        initViewModel();
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71153m;
        a.C0299a.r(aVar, TransferBottomToolsView.TAG, new String[]{str + " TransferMainFragment, initData，内部 监听"}, false, 4, (Object) null);
        X0();
        W0();
    }

    public void initView(View view, Bundle bundle) {
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        AppCompatImageView appCompatImageView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        l0 l0Var = (l0) getMViewBinding();
        if (!(l0Var == null || (appCompatImageView = l0Var.f76549f) == null)) {
            c.e(appCompatImageView);
        }
        l0 l0Var2 = (l0) getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView3 = l0Var2.f76547d) == null)) {
            transferBottomToolsView3.setPageStatus(false);
        }
        l0 l0Var3 = (l0) getMViewBinding();
        if (!(l0Var3 == null || (transferBottomToolsView2 = l0Var3.f76547d) == null)) {
            transferBottomToolsView2.setParentFragment(this);
        }
        l0 l0Var4 = (l0) getMViewBinding();
        if (l0Var4 != null && (transferBottomToolsView = l0Var4.f76547d) != null) {
            transferBottomToolsView.setBehaviorListener(this.f71152l);
        }
    }

    public void m(String str) {
        Intrinsics.h(str, "clientIp");
    }

    public void n(String str, List list) {
        Intrinsics.h(str, "clientIp");
        Intrinsics.h(list, "files");
    }

    public void o(String str) {
        Intrinsics.h(str, "remoteFilePath");
    }

    public void onDestroy() {
        super.onDestroy();
        com.transsion.transfer.impl.h hVar = this.f71157q;
        if (hVar != null) {
            hVar.g(this);
        }
        com.transsion.transfer.impl.h hVar2 = this.f71157q;
        if (hVar2 != null) {
            hVar2.h(this.f71159s);
        }
        e eVar = this.f71160t;
        if (eVar != null) {
            eVar.g(this);
        }
    }

    public void onHiddenChanged(boolean z10) {
        TransferBottomToolsView transferBottomToolsView;
        super.onHiddenChanged(z10);
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.onPageNotVisible();
        }
    }

    public void onResume() {
        super.onResume();
        i1();
    }

    public void onStop() {
        TransferBottomToolsView transferBottomToolsView;
        super.onStop();
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.onPageNotVisible();
        }
    }

    public void p(String str) {
        Intrinsics.h(str, "clientIp");
    }

    public void v(hv.b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f71152l = bVar;
    }

    public void lazyLoadData() {
    }

    public void j(int i11) {
    }
}
