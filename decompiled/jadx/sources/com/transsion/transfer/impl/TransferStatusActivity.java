package com.transsion.transfer.impl;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.activity.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.i;
import com.therouter.TheRouter;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$mipmap;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.view.TabTitleView;
import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.create.WifiCreateManager;
import com.transsion.transfer.wifi.ui.TransferDisconnectTipsDialog;
import com.transsion.transfer.wifi.util.WifiUtils;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005*\u00014\u0018\u0000 K2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0006\u0010\u0018R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u001d\u00103\u001a\u0004\u0018\u00010&8FX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0002¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020C0G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006L"}, d2 = {"Lcom/transsion/transfer/impl/TransferStatusActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lgv/b;", "<init>", "()V", "", "initView", "q1", "m1", "N0", "initData", "a1", "W0", "", "connected", "", "deviceName", "P0", "(ZLjava/lang/String;)V", "s1", "V0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isTranslucent", "()Z", "isStatusDark", "U0", "()Lgv/b;", "Lcom/transsion/transfer/impl/TransferReceivedFragment;", "a", "Lcom/transsion/transfer/impl/TransferReceivedFragment;", "receivedFragment", "Lcom/transsion/transfer/impl/TransferSentFragment;", "b", "Lcom/transsion/transfer/impl/TransferSentFragment;", "sentFragment", "Lhv/a;", "c", "Lhv/a;", "selectFragment", "d", "Z", "isSelectFragmentShown", "e", "needServerAsClientFetchList", "f", "Lkotlin/Lazy;", "T0", "()Lhv/a;", "transferSelectFragment", "com/transsion/transfer/impl/TransferStatusActivity$g", "g", "R0", "()Lcom/transsion/transfer/impl/TransferStatusActivity$g;", "serverFileHandler", "Lcom/transsion/transfer/impl/k;", "h", "S0", "()Lcom/transsion/transfer/impl/k;", "serverViewModel", "Lcom/transsion/transfer/impl/ClientViewModel;", "i", "Q0", "()Lcom/transsion/transfer/impl/ClientViewModel;", "clientViewModel", "", "j", "I", "selectTabIndex", "", "k", "[Ljava/lang/Integer;", "tabs", "l", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TransferStatusActivity extends BaseActivity<gv.b> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f67769l = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static final String f67770m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static boolean f67771n;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public TransferReceivedFragment f67772a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public TransferSentFragment f67773b;

    /* renamed from: c  reason: collision with root package name */
    private hv.a f67774c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f67775d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f67776e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f67777f = LazyKt.b(new l0());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f67778g = LazyKt.b(new m0(this));

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f67779h = LazyKt.b(new n0(this));

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f67780i = LazyKt.b(new o0(this));
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f67781j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final Integer[] f67782k = {Integer.valueOf(R$string.transfer_tab_received), Integer.valueOf(R$string.transfer_tab_sent)};

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return TransferStatusActivity.f67770m;
        }

        public final void b(Context context) {
            Intrinsics.h(context, "context");
            TransferStatusActivity.f67771n = false;
            context.startActivity(new Intent(context, TransferStatusActivity.class));
        }

        public final void c(Context context) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, TransferStatusActivity.class);
            TransferStatusActivity.f67771n = true;
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferStatusActivity f67783a;

        b(TransferStatusActivity transferStatusActivity) {
            this.f67783a = transferStatusActivity;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            ((gv.b) this.f67783a.getMViewBinding()).f73696f.onPageScrollStateChanged(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            ((gv.b) this.f67783a.getMViewBinding()).f73696f.onPageScrolled(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            ((gv.b) this.f67783a.getMViewBinding()).f73696f.onPageSelected(i11);
            this.f67783a.f67781j = i11;
            if (i11 == 0) {
                TransferReceivedFragment A0 = this.f67783a.f67772a;
                if (A0 != null) {
                    A0.u0();
                    return;
                }
                return;
            }
            TransferSentFragment B0 = this.f67783a.f67773b;
            if (B0 != null) {
                B0.p0();
            }
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferStatusActivity f67787a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(TransferStatusActivity transferStatusActivity) {
            super((FragmentActivity) transferStatusActivity);
            this.f67787a = transferStatusActivity;
        }

        public Fragment createFragment(int i11) {
            if (i11 == 0) {
                TransferReceivedFragment a11 = TransferReceivedFragment.f67759d.a();
                this.f67787a.f67772a = a11;
                return a11;
            } else if (i11 != 1) {
                TransferSentFragment a12 = TransferSentFragment.f67764d.a();
                this.f67787a.f67773b = a12;
                return a12;
            } else {
                TransferSentFragment a13 = TransferSentFragment.f67764d.a();
                this.f67787a.f67773b = a13;
                return a13;
            }
        }

        public int getItemCount() {
            return this.f67787a.f67782k.length;
        }
    }

    /* compiled from: source */
    public static final class e extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferStatusActivity f67788a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(TransferStatusActivity transferStatusActivity) {
            super(true);
            this.f67788a = transferStatusActivity;
        }

        public void handleOnBackPressed() {
            if (this.f67788a.f67775d) {
                this.f67788a.V0();
            } else if (this.f67788a.S0().j() || this.f67788a.Q0().x()) {
                this.f67788a.q1();
            } else {
                this.f67788a.m1();
                this.f67788a.finish();
            }
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f67789a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f67789a = function1;
        }

        public final Function a() {
            return this.f67789a;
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
            this.f67789a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class g implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferStatusActivity f67790a;

        g(TransferStatusActivity transferStatusActivity) {
            this.f67790a = transferStatusActivity;
        }

        /* access modifiers changed from: private */
        public static final void d(TransferStatusActivity transferStatusActivity, String str) {
            TransferStatusActivity.f67769l.a();
            transferStatusActivity.P0(true, str);
        }

        public void a(String str, String str2) {
            Intrinsics.h(str, "clientIp");
            Intrinsics.h(str2, "clientDeviceName");
            ((gv.b) this.f67790a.getMViewBinding()).getRoot().post(new t0(this.f67790a, str2));
        }

        public String b() {
            String str = Build.MODEL;
            Intrinsics.g(str, "MODEL");
            return str;
        }
    }

    /* compiled from: source */
    public static final class h implements hv.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TransferStatusActivity f67791a;

        h(TransferStatusActivity transferStatusActivity) {
            this.f67791a = transferStatusActivity;
        }

        public void a() {
            this.f67791a.V0();
            TransferSentFragment B0 = this.f67791a.f67773b;
            if (B0 != null) {
                B0.p0();
            }
        }

        public void b() {
            this.f67791a.V0();
            this.f67791a.S0().z(1);
            ((gv.b) this.f67791a.getMViewBinding()).f73703m.setCurrentItem(1, true);
            TransferSentFragment B0 = this.f67791a.f67773b;
            if (B0 != null) {
                B0.p0();
            }
        }

        public void c() {
            this.f67791a.q1();
        }
    }

    static {
        String name = TransferStatusActivity.class.getName();
        Intrinsics.g(name, "getName(...)");
        f67770m = name;
    }

    private final void N0() {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setFollowTouch(true);
        commonNavigator.setAdapter(new c(this));
        ((gv.b) getMViewBinding()).f73696f.setNavigator(commonNavigator);
        ((gv.b) getMViewBinding()).f73703m.registerOnPageChangeCallback(new b(this));
        ((gv.b) getMViewBinding()).f73703m.setCurrentItem(this.f67781j, false);
    }

    /* access modifiers changed from: private */
    public static final ClientViewModel O0(TransferStatusActivity transferStatusActivity) {
        return (ClientViewModel) new v0((y0) transferStatusActivity).a(ClientViewModel.class);
    }

    /* access modifiers changed from: private */
    public final void P0(boolean z10, String str) {
        String str2;
        String str3;
        if (z10) {
            hv.a aVar = this.f67774c;
            if (aVar != null) {
                aVar.L();
            }
            ((gv.b) getMViewBinding()).f73701k.setImageResource(R$mipmap.transfer_ic_link);
            ((gv.b) getMViewBinding()).f73699i.setText(getString(R$string.transfer_disconnect));
            if (((gv.b) getMViewBinding()).f73700j.getTag() == null) {
                str3 = str;
            } else {
                str3 = ((gv.b) getMViewBinding()).f73700j.getTag().toString();
            }
            ((gv.b) getMViewBinding()).f73700j.setText(getString(R$string.transfer_state_connect_tips, new Object[]{str3}));
            if (str.length() > 0) {
                ((gv.b) getMViewBinding()).f73700j.setTag(str);
                return;
            }
            return;
        }
        hv.a aVar2 = this.f67774c;
        if (aVar2 != null) {
            aVar2.c();
        }
        ((gv.b) getMViewBinding()).f73701k.setImageResource(R$mipmap.transfer_ic_unlink);
        ((gv.b) getMViewBinding()).f73699i.setText("");
        if (((gv.b) getMViewBinding()).f73700j.getTag() == null) {
            str2 = str;
        } else {
            str2 = ((gv.b) getMViewBinding()).f73700j.getTag().toString();
        }
        ((gv.b) getMViewBinding()).f73700j.setText(getString(R$string.transfer_state_disconnect_tips, new Object[]{str2}));
        if (str.length() > 0) {
            ((gv.b) getMViewBinding()).f73700j.setTag(str);
        }
    }

    /* access modifiers changed from: private */
    public final ClientViewModel Q0() {
        return (ClientViewModel) this.f67780i.getValue();
    }

    private final g R0() {
        return (g) this.f67778g.getValue();
    }

    /* access modifiers changed from: private */
    public final k S0() {
        return (k) this.f67779h.getValue();
    }

    /* access modifiers changed from: private */
    public final void V0() {
        hv.a aVar = this.f67774c;
        if (aVar != null) {
            this.f67775d = false;
            getSupportFragmentManager().p().p((Fragment) aVar).l();
        }
    }

    private final void W0() {
        String str = "";
        if (!Q0().x() || Q0().p() == null) {
            if (!f67771n) {
                String p11 = Q0().p();
                if (p11 != null) {
                    str = p11;
                }
                P0(false, str);
            }
            Q0().q().j(this, new f(new r0(this)));
        } else {
            ((gv.b) getMViewBinding()).f73700j.setText(Q0().p());
            hv.a aVar = this.f67774c;
            if (aVar != null) {
                String p12 = Q0().p();
                if (p12 == null) {
                    p12 = str;
                }
                aVar.C(p12);
            }
            String p13 = Q0().p();
            if (p13 != null) {
                str = p13;
            }
            P0(true, str);
        }
        Q0().o().j(this, new f(new s0(this)));
        Q0().n().j(this, new f(new a0(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit X0(TransferStatusActivity transferStatusActivity, String str) {
        if (str == null) {
            return Unit.f74408a;
        }
        ((gv.b) transferStatusActivity.getMViewBinding()).f73700j.setText(str);
        hv.a aVar = transferStatusActivity.f67774c;
        String str2 = "";
        if (aVar != null) {
            String p11 = transferStatusActivity.Q0().p();
            if (p11 == null) {
                p11 = str2;
            }
            aVar.C(p11);
        }
        String p12 = transferStatusActivity.Q0().p();
        if (p12 != null) {
            str2 = p12;
        }
        transferStatusActivity.P0(true, str2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(TransferStatusActivity transferStatusActivity, Boolean bool) {
        boolean z10;
        if (bool.booleanValue() || transferStatusActivity.S0().j()) {
            z10 = true;
        } else {
            z10 = false;
        }
        String p11 = transferStatusActivity.Q0().p();
        if (p11 == null) {
            p11 = "";
        }
        transferStatusActivity.P0(z10, p11);
        if (bool.booleanValue()) {
            transferStatusActivity.Q0().s(true);
        } else {
            TransferReceivedFragment transferReceivedFragment = transferStatusActivity.f67772a;
            if (transferReceivedFragment != null) {
                transferReceivedFragment.t0();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(TransferStatusActivity transferStatusActivity, Integer num) {
        if (num != null && num.intValue() == 1) {
            ((gv.b) transferStatusActivity.getMViewBinding()).f73703m.setCurrentItem(0, true);
            kv.b.f75613a.k(TransferClient.f67800t.k());
            TransferReceivedFragment transferReceivedFragment = transferStatusActivity.f67772a;
            if (transferReceivedFragment != null) {
                transferReceivedFragment.m0();
            }
        }
        return Unit.f74408a;
    }

    private final void a1() {
        boolean z10;
        if (f67771n) {
            String p11 = S0().p();
            if (p11 == null || p11.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = !z10;
            hv.a aVar = this.f67774c;
            String str = "";
            if (aVar != null) {
                String p12 = S0().p();
                if (p12 == null) {
                    p12 = str;
                }
                aVar.C(p12);
            }
            String p13 = S0().p();
            if (p13 != null) {
                str = p13;
            }
            P0(z11, str);
        }
        S0().k().j(this, new f(new b0(this)));
        S0().o().j(this, new f(new c0(this)));
        S0().n().j(this, new f(new d0(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit b1(TransferStatusActivity transferStatusActivity, String str) {
        String str2;
        ((gv.b) transferStatusActivity.getMViewBinding()).f73700j.setText(str);
        hv.a aVar = transferStatusActivity.f67774c;
        if (aVar != null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            aVar.C(str2);
        }
        Intrinsics.e(str);
        transferStatusActivity.P0(true, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(TransferStatusActivity transferStatusActivity, Pair pair) {
        boolean booleanValue = ((Boolean) pair.getSecond()).booleanValue();
        String p11 = transferStatusActivity.S0().p();
        if (p11 == null) {
            p11 = "";
        }
        transferStatusActivity.P0(booleanValue, p11);
        if (transferStatusActivity.f67776e) {
            transferStatusActivity.f67776e = false;
            if (((Boolean) pair.getSecond()).booleanValue()) {
                transferStatusActivity.s1();
            } else {
                transferStatusActivity.m1();
                transferStatusActivity.finish();
            }
        } else if (!((Boolean) pair.getSecond()).booleanValue()) {
            TransferReceivedFragment transferReceivedFragment = transferStatusActivity.f67772a;
            if (transferReceivedFragment != null) {
                transferReceivedFragment.t0();
            }
            TransferReceivedFragment transferReceivedFragment2 = transferStatusActivity.f67772a;
            if (transferReceivedFragment2 != null) {
                transferReceivedFragment2.t0();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(TransferStatusActivity transferStatusActivity, String str) {
        TransferClient.a aVar = TransferClient.f67800t;
        Intrinsics.e(str);
        TransferClient.a.m(aVar, str, WifiUtils.f68095a.l(), (String) null, new f0(transferStatusActivity), 4, (Object) null);
        kv.b.f75613a.t(aVar.k());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(TransferStatusActivity transferStatusActivity) {
        ((gv.b) transferStatusActivity.getMViewBinding()).getRoot().post(new h0(transferStatusActivity));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f1(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.W0();
        transferStatusActivity.Q0().k(new i0(transferStatusActivity));
        transferStatusActivity.Q0().s(true);
    }

    /* access modifiers changed from: private */
    public static final Unit g1(TransferStatusActivity transferStatusActivity, boolean z10, String str) {
        Intrinsics.h(str, "error");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("initServerVM: getClientOpenServerEventSource connect res:");
        sb2.append(z10);
        if (!z10) {
            transferStatusActivity.Q0().k(new j0());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h1(boolean z10, String str) {
        Intrinsics.h(str, "autoError");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("initServerVM: getClientOpenServerEventSource auto retry connect res:");
        sb2.append(z10);
        sb2.append(", autoError:");
        sb2.append(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void i1(TransferStatusActivity transferStatusActivity, View view) {
        if (f67771n) {
            if (transferStatusActivity.S0().j()) {
                kv.b.f75613a.u(transferStatusActivity.S0().t());
                transferStatusActivity.s1();
                return;
            }
            transferStatusActivity.m1();
            transferStatusActivity.finish();
        } else if (!transferStatusActivity.Q0().x()) {
            transferStatusActivity.m1();
            transferStatusActivity.finish();
        } else {
            if (!transferStatusActivity.S0().y()) {
                transferStatusActivity.S0().A();
            }
            if (transferStatusActivity.S0().m().isEmpty()) {
                transferStatusActivity.Q0().z(new p0(transferStatusActivity));
            } else {
                transferStatusActivity.s1();
            }
        }
    }

    private final void initData() {
        a1();
        W0();
        ((gv.b) getMViewBinding()).f73703m.setCurrentItem(f67771n ? 1 : 0);
        if (f67771n) {
            List l11 = S0().l();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("initData: clientIps:");
            sb2.append(l11);
            List m11 = S0().m();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("initData: clientNames:");
            sb3.append(m11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit j1(TransferStatusActivity transferStatusActivity, boolean z10) {
        kv.b.f75613a.l(TransferClient.f67800t.k());
        if (transferStatusActivity.S0().m().isEmpty()) {
            transferStatusActivity.f67776e = true;
        } else {
            ((gv.b) transferStatusActivity.getMViewBinding()).getRoot().post(new g0(transferStatusActivity));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void k1(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.s1();
    }

    /* access modifiers changed from: private */
    public static final void l1(TransferStatusActivity transferStatusActivity, View view) {
        transferStatusActivity.q1();
    }

    /* access modifiers changed from: private */
    public final void m1() {
        mv.b.f76017a.b();
        mv.a.f76015a.b();
        S0().C();
        iv.h.f74115s.a();
        av.c cVar = av.c.f64458a;
        cVar.j();
        cVar.i();
        Q0().B(new q0());
    }

    /* access modifiers changed from: private */
    public static final Unit n1() {
        WifiCreateManager.f68017a.j();
        av.c cVar = av.c.f64458a;
        cVar.f();
        WifiConnectionManager.f67967a.s();
        cVar.e();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final g o1(TransferStatusActivity transferStatusActivity) {
        return new g(transferStatusActivity);
    }

    /* access modifiers changed from: private */
    public static final k p1(TransferStatusActivity transferStatusActivity) {
        k kVar = (k) new v0((y0) transferStatusActivity).a(k.class);
        kVar.B(transferStatusActivity.R0());
        kVar.z(1);
        return kVar;
    }

    /* access modifiers changed from: private */
    public final void q1() {
        TransferDisconnectTipsDialog transferDisconnectTipsDialog = new TransferDisconnectTipsDialog();
        transferDisconnectTipsDialog.r0(new e0(this));
        transferDisconnectTipsDialog.k0(this, "transfer_disconnect_tips_dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit r1(TransferStatusActivity transferStatusActivity, boolean z10) {
        if (z10) {
            if (f67771n) {
                kv.b.f75613a.p(transferStatusActivity.S0().t());
            } else {
                kv.b.f75613a.f(TransferClient.f67800t.k());
            }
            transferStatusActivity.m1();
            transferStatusActivity.finish();
        }
        return Unit.f74408a;
    }

    private final void s1() {
        Fragment k02 = getSupportFragmentManager().k0("TransferSelectFragment");
        if (k02 == null) {
            hv.a T0 = T0();
            if (T0 != null) {
                T0.v(new h(this));
            }
            Intrinsics.f(T0, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            k02 = (Fragment) T0;
        }
        hv.a aVar = (hv.a) k02;
        this.f67774c = aVar;
        if (aVar != null) {
            aVar.N(Q0().w() + S0().w(), Q0().r() + S0().s());
        }
        this.f67775d = true;
        if (k02.isAdded()) {
            getSupportFragmentManager().p().y(k02).l();
        } else {
            getSupportFragmentManager().p().c(R$id.fl_select_page_container, k02, "TransferSelectFragment").l();
        }
    }

    /* access modifiers changed from: private */
    public static final hv.a t1() {
        Fragment fragment;
        IDownloadApiProvider iDownloadApiProvider = (IDownloadApiProvider) TheRouter.d(IDownloadApiProvider.class, new Object[0]);
        if (iDownloadApiProvider != null) {
            fragment = iDownloadApiProvider.a();
        } else {
            fragment = null;
        }
        Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.transfer.impl.listener.ITransferSelectView");
        return (hv.a) fragment;
    }

    public final hv.a T0() {
        return (hv.a) this.f67777f.getValue();
    }

    /* renamed from: U0 */
    public gv.b getViewBinding() {
        gv.b c11 = gv.b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        super.initView(bundle);
        initView();
        initData();
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String l11 = WifiUtils.f68095a.l();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onCreate: ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        sb2.append(l11);
        ImageView imageView = ((gv.b) getMViewBinding()).f73702l;
        Intrinsics.g(imageView, "vTopBg");
        jg.c.e(imageView);
        getWindow().addFlags(128);
        getOnBackPressedDispatcher().i(this, new e(this));
    }

    private final void initView() {
        ((gv.b) getMViewBinding()).f73703m.setAdapter(new d(this));
        N0();
        ((gv.b) getMViewBinding()).f73697g.setOnClickListener(new z(this));
        ((gv.b) getMViewBinding()).f73699i.setOnClickListener(new k0(this));
    }

    /* compiled from: source */
    public static final class c extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TransferStatusActivity f67784b;

        c(TransferStatusActivity transferStatusActivity) {
            this.f67784b = transferStatusActivity;
        }

        public int a() {
            return this.f67784b.f67782k.length;
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
            gradientLinePagerIndicator.setMode(2);
            gradientLinePagerIndicator.setLineHeight((float) i.e(3.0f));
            gradientLinePagerIndicator.setLineWidth((float) i.e(24.0f));
            gradientLinePagerIndicator.setRoundRadius((float) i.e(2.0f));
            gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            gradientLinePagerIndicator.setColors(androidx.core.content.b.getColor(context, R$color.main_gradient_start), androidx.core.content.b.getColor(context, R$color.main_gradient_center), androidx.core.content.b.getColor(context, R$color.main_gradient_end));
            return gradientLinePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            TabTitleView tabTitleView = new TabTitleView(context);
            TransferStatusActivity transferStatusActivity = this.f67784b;
            tabTitleView.setTextById(transferStatusActivity.f67782k[i11].intValue());
            tabTitleView.setOnClickListener(new a(transferStatusActivity, i11));
            return tabTitleView;
        }

        /* compiled from: source */
        public static final class a extends com.transsion.baseui.util.f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ TransferStatusActivity f67785e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f67786f;

            a(TransferStatusActivity transferStatusActivity, int i11) {
                this.f67785e = transferStatusActivity;
                this.f67786f = i11;
            }

            public void d(View view) {
                ((gv.b) this.f67785e.getMViewBinding()).f73703m.setCurrentItem(this.f67786f, true);
            }

            public void c(View view) {
            }
        }
    }
}
