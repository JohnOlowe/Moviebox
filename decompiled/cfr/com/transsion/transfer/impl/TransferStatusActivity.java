/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import ak.x;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$mipmap;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.TransferReceivedFragment;
import com.transsion.transfer.impl.TransferSentFragment;
import com.transsion.transfer.impl.TransferStatusActivity$a;
import com.transsion.transfer.impl.TransferStatusActivity$b;
import com.transsion.transfer.impl.TransferStatusActivity$c;
import com.transsion.transfer.impl.TransferStatusActivity$d;
import com.transsion.transfer.impl.TransferStatusActivity$e;
import com.transsion.transfer.impl.TransferStatusActivity$f;
import com.transsion.transfer.impl.TransferStatusActivity$g;
import com.transsion.transfer.impl.TransferStatusActivity$h;
import com.transsion.transfer.impl.a0;
import com.transsion.transfer.impl.b0;
import com.transsion.transfer.impl.c0;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.d0;
import com.transsion.transfer.impl.e0;
import com.transsion.transfer.impl.f0;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.g0;
import com.transsion.transfer.impl.h0;
import com.transsion.transfer.impl.i0;
import com.transsion.transfer.impl.j0;
import com.transsion.transfer.impl.k;
import com.transsion.transfer.impl.k0;
import com.transsion.transfer.impl.l0;
import com.transsion.transfer.impl.m0;
import com.transsion.transfer.impl.n0;
import com.transsion.transfer.impl.o0;
import com.transsion.transfer.impl.p0;
import com.transsion.transfer.impl.q0;
import com.transsion.transfer.impl.r0;
import com.transsion.transfer.impl.s0;
import com.transsion.transfer.impl.z;
import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.create.WifiCreateManager;
import com.transsion.transfer.wifi.ui.TransferDisconnectTipsDialog;
import com.transsion.transfer.wifi.util.WifiUtils;
import iv.h;
import j00.a;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kv.b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

public final class TransferStatusActivity
extends BaseActivity {
    public static final TransferStatusActivity$a l;
    private static final String m;
    private static boolean n;
    private TransferReceivedFragment a;
    private TransferSentFragment b;
    private hv.a c;
    private boolean d;
    private boolean e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private int j;
    private final Integer[] k;

    static {
        Object object = new TransferStatusActivity$a(null);
        l = object;
        object = TransferStatusActivity.class.getName();
        Intrinsics.g(object, "getName(...)");
        m = object;
    }

    public TransferStatusActivity() {
        Object object = new l0();
        this.f = object = LazyKt.b((Function0)object);
        object = new m0(this);
        this.g = object = LazyKt.b((Function0)object);
        object = new n0(this);
        this.h = object = LazyKt.b((Function0)object);
        object = new o0(this);
        this.i = object = LazyKt.b((Function0)object);
        object = R$string.transfer_tab_received;
        Integer n8 = R$string.transfer_tab_sent;
        Integer[] integerArray = new Integer[]{object, n8};
        this.k = integerArray;
    }

    public static final /* synthetic */ TransferReceivedFragment A0(TransferStatusActivity transferStatusActivity) {
        return transferStatusActivity.a;
    }

    public static final /* synthetic */ TransferSentFragment B0(TransferStatusActivity transferStatusActivity) {
        return transferStatusActivity.b;
    }

    public static final /* synthetic */ k C0(TransferStatusActivity transferStatusActivity) {
        return transferStatusActivity.S0();
    }

    public static final /* synthetic */ String D0() {
        return m;
    }

    public static final /* synthetic */ Integer[] E0(TransferStatusActivity transferStatusActivity) {
        return transferStatusActivity.k;
    }

    public static final /* synthetic */ void F0(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.V0();
    }

    public static final /* synthetic */ boolean G0(TransferStatusActivity transferStatusActivity) {
        return transferStatusActivity.d;
    }

    public static final /* synthetic */ void H0(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.m1();
    }

    public static final /* synthetic */ void I0(TransferStatusActivity transferStatusActivity, TransferReceivedFragment transferReceivedFragment) {
        transferStatusActivity.a = transferReceivedFragment;
    }

    public static final /* synthetic */ void J0(TransferStatusActivity transferStatusActivity, int n8) {
        transferStatusActivity.j = n8;
    }

    public static final /* synthetic */ void K0(TransferStatusActivity transferStatusActivity, TransferSentFragment transferSentFragment) {
        transferStatusActivity.b = transferSentFragment;
    }

    public static final /* synthetic */ void L0(boolean bl) {
        n = bl;
    }

    public static final /* synthetic */ void M0(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.q1();
    }

    private final void N0() {
        ViewGroup viewGroup = new CommonNavigator(this);
        ((CommonNavigator)viewGroup).setFollowTouch(true);
        Object object = new TransferStatusActivity$c(this);
        ((CommonNavigator)viewGroup).setAdapter((a)object);
        ((gv.b)this.getMViewBinding()).f.setNavigator((h00.a)((Object)viewGroup));
        viewGroup = ((gv.b)this.getMViewBinding()).m;
        object = new TransferStatusActivity$b(this);
        ((ViewPager2)viewGroup).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        viewGroup = ((gv.b)this.getMViewBinding()).m;
        int n8 = this.j;
        ((ViewPager2)viewGroup).setCurrentItem(n8, false);
    }

    private static final ClientViewModel O0(TransferStatusActivity transferStatusActivity) {
        v0 v02 = new v0(transferStatusActivity);
        return (ClientViewModel)v02.a(ClientViewModel.class);
    }

    private final void P0(boolean n8, String string2) {
        int n9 = 1;
        if (n8 != 0) {
            Object object = this.c;
            if (object != null) {
                object.L();
            }
            object = ((gv.b)this.getMViewBinding()).k;
            int n10 = R$mipmap.transfer_ic_link;
            ((AppCompatImageView)object).setImageResource(n10);
            object = ((gv.b)this.getMViewBinding()).i;
            n10 = R$string.transfer_disconnect;
            Object object2 = this.getString(n10);
            ((TextView)object).setText((CharSequence)object2);
            object = ((gv.b)this.getMViewBinding()).j.getTag();
            object = object == null ? string2 : ((gv.b)this.getMViewBinding()).j.getTag().toString();
            object2 = ((gv.b)this.getMViewBinding()).j;
            int n11 = R$string.transfer_state_connect_tips;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = this.getString(n11, objectArray);
            ((TextView)object2).setText((CharSequence)object);
            n8 = string2.length();
            if (n8 > 0) {
                object = ((gv.b)this.getMViewBinding()).j;
                ((View)object).setTag(string2);
            }
        } else {
            Object object = this.c;
            if (object != null) {
                object.c();
            }
            object = ((gv.b)this.getMViewBinding()).k;
            int n12 = R$mipmap.transfer_ic_unlink;
            ((AppCompatImageView)object).setImageResource(n12);
            object = ((gv.b)this.getMViewBinding()).i;
            Object object3 = "";
            ((TextView)object).setText((CharSequence)object3);
            object = ((gv.b)this.getMViewBinding()).j.getTag();
            object = object == null ? string2 : ((gv.b)this.getMViewBinding()).j.getTag().toString();
            object3 = ((gv.b)this.getMViewBinding()).j;
            int n13 = R$string.transfer_state_disconnect_tips;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = this.getString(n13, objectArray);
            ((TextView)object3).setText((CharSequence)object);
            n8 = string2.length();
            if (n8 > 0) {
                object = ((gv.b)this.getMViewBinding()).j;
                ((View)object).setTag(string2);
            }
        }
    }

    private final ClientViewModel Q0() {
        return (ClientViewModel)this.i.getValue();
    }

    private final TransferStatusActivity$g R0() {
        return (TransferStatusActivity$g)this.g.getValue();
    }

    private final k S0() {
        return (k)this.h.getValue();
    }

    private final void V0() {
        Object object = this.c;
        if (object != null) {
            this.d = false;
            w w8 = this.getSupportFragmentManager().p();
            object = (Fragment)object;
            object = w8.p((Fragment)object);
            ((w)object).l();
        }
    }

    private final void W0() {
        Object object;
        Object object2 = this.Q0();
        boolean bl = ((ClientViewModel)object2).x();
        Object object3 = "";
        if (bl && (object2 = this.Q0().p()) != null) {
            object2 = ((gv.b)this.getMViewBinding()).j;
            object = this.Q0().p();
            ((TextView)object2).setText((CharSequence)object);
            object2 = this.c;
            if (object2 != null) {
                object = this.Q0().p();
                if (object == null) {
                    object = object3;
                }
                object2.C((String)object);
            }
            if ((object2 = this.Q0().p()) != null) {
                object3 = object2;
            }
            bl = true;
            this.P0(bl, (String)object3);
        } else {
            bl = n;
            if (!bl) {
                object2 = this.Q0().p();
                if (object2 != null) {
                    object3 = object2;
                }
                bl = false;
                object2 = null;
                this.P0(false, (String)object3);
            }
            object2 = this.Q0().q();
            object3 = new r0(this);
            object = new TransferStatusActivity$f((Function1)object3);
            ((LiveData)object2).j(this, (androidx.lifecycle.c0)object);
        }
        object2 = this.Q0().o();
        object3 = new s0(this);
        object = new TransferStatusActivity$f((Function1)object3);
        ((LiveData)object2).j(this, (androidx.lifecycle.c0)object);
        object2 = this.Q0().n();
        object3 = new a0(this);
        object = new TransferStatusActivity$f((Function1)object3);
        ((LiveData)object2).j(this, (androidx.lifecycle.c0)object);
    }

    private static final Unit X0(TransferStatusActivity transferStatusActivity, String object) {
        if (object == null) {
            return Unit.a;
        }
        ((gv.b)transferStatusActivity.getMViewBinding()).j.setText((CharSequence)object);
        object = transferStatusActivity.c;
        Object object2 = "";
        if (object != null) {
            String string2 = transferStatusActivity.Q0().p();
            if (string2 == null) {
                string2 = object2;
            }
            object.C(string2);
        }
        if ((object = transferStatusActivity.Q0().p()) != null) {
            object2 = object;
        }
        transferStatusActivity.P0(true, (String)object2);
        return Unit.a;
    }

    private static final Unit Y0(TransferStatusActivity object, Boolean bl) {
        k k8;
        boolean bl2 = bl;
        boolean bl3 = true;
        if (!bl2 && !(bl2 = (k8 = ((TransferStatusActivity)object).S0()).j())) {
            bl2 = false;
            k8 = null;
        } else {
            bl2 = bl3;
        }
        String string2 = ((TransferStatusActivity)object).Q0().p();
        if (string2 == null) {
            string2 = "";
        }
        ((TransferStatusActivity)object).P0(bl2, string2);
        boolean bl4 = bl;
        if (bl4) {
            object = ((TransferStatusActivity)object).Q0();
            ((ClientViewModel)object).s(bl3);
        } else {
            object = ((TransferStatusActivity)object).a;
            if (object != null) {
                ((TransferReceivedFragment)object).t0();
            }
        }
        return Unit.a;
    }

    private static final Unit Z0(TransferStatusActivity e9, Integer object) {
        boolean bl;
        boolean bl2;
        if (object != null && (bl2 = ((Integer)object).intValue()) == (bl = true)) {
            ((gv.b)((BaseCommonActivity)e9).getMViewBinding()).m.setCurrentItem(0, bl);
            object = kv.b.a;
            String string2 = TransferClient.t.k();
            ((b)object).k(string2);
            e9 = ((TransferStatusActivity)e9).a;
            if (e9 != null) {
                ((TransferReceivedFragment)e9).m0();
            }
        }
        return Unit.a;
    }

    private final void a1() {
        Object object;
        Object object2;
        Object object3;
        boolean bl = n;
        if (bl) {
            object3 = this.S0().p();
            boolean bl2 = true;
            if (object3 != null && (bl = object3.length())) {
                bl = false;
                object3 = null;
            } else {
                bl = bl2;
            }
            bl ^= bl2;
            object2 = this.c;
            object = "";
            if (object2 != null) {
                Object object4 = this.S0().p();
                if (object4 == null) {
                    object4 = object;
                }
                object2.C((String)object4);
            }
            if ((object2 = this.S0().p()) != null) {
                object = object2;
            }
            this.P0(bl, (String)object);
        }
        object3 = this.S0().k();
        object2 = new b0(this);
        object = new TransferStatusActivity$f((Function1)object2);
        ((LiveData)object3).j(this, (androidx.lifecycle.c0)object);
        object3 = this.S0().o();
        object2 = new c0(this);
        object = new TransferStatusActivity$f((Function1)object2);
        ((LiveData)object3).j(this, (androidx.lifecycle.c0)object);
        object3 = this.S0().n();
        object2 = new d0(this);
        object = new TransferStatusActivity$f((Function1)object2);
        ((LiveData)object3).j(this, (androidx.lifecycle.c0)object);
    }

    private static final Unit b1(TransferStatusActivity transferStatusActivity, String string2) {
        ((gv.b)transferStatusActivity.getMViewBinding()).j.setText(string2);
        hv.a a9 = transferStatusActivity.c;
        if (a9 != null) {
            String string3 = string2 == null ? "" : string2;
            a9.C(string3);
        }
        Intrinsics.e(string2);
        transferStatusActivity.P0(true, string2);
        return Unit.a;
    }

    private static final Unit c1(TransferStatusActivity e9, Pair object) {
        Boolean bl = (Boolean)((Pair)object).getSecond();
        boolean bl2 = bl;
        String string2 = ((TransferStatusActivity)e9).S0().p();
        if (string2 == null) {
            string2 = "";
        }
        ((TransferStatusActivity)e9).P0(bl2, string2);
        bl2 = ((TransferStatusActivity)e9).e;
        if (bl2) {
            bl2 = false;
            bl = null;
            ((TransferStatusActivity)e9).e = false;
            boolean bl3 = (Boolean)(object = (Boolean)((Pair)object).getSecond());
            if (bl3) {
                ((TransferStatusActivity)e9).s1();
            } else {
                ((TransferStatusActivity)e9).m1();
                ((BaseCommonActivity)e9).finish();
            }
        } else {
            boolean bl4 = (Boolean)(object = (Boolean)((Pair)object).getSecond());
            if (!bl4) {
                object = ((TransferStatusActivity)e9).a;
                if (object != null) {
                    ((TransferReceivedFragment)object).t0();
                }
                if ((e9 = ((TransferStatusActivity)e9).a) != null) {
                    ((TransferReceivedFragment)e9).t0();
                }
            }
        }
        return Unit.a;
    }

    private static final Unit d1(TransferStatusActivity object, String string2) {
        TransferClient$a transferClient$a = TransferClient.t;
        Intrinsics.e(string2);
        String string3 = WifiUtils.a.l();
        f0 f02 = new f0((TransferStatusActivity)object);
        TransferClient$a.m(transferClient$a, string2, string3, null, f02, 4, null);
        object = kv.b.a;
        string2 = transferClient$a.k();
        ((b)object).t(string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit e0(boolean bl, String string2) {
        return TransferStatusActivity.h1(bl, string2);
    }

    private static final Unit e1(TransferStatusActivity transferStatusActivity) {
        ConstraintLayout constraintLayout = ((gv.b)transferStatusActivity.getMViewBinding()).b();
        h0 h02 = new h0(transferStatusActivity);
        constraintLayout.post(h02);
        return Unit.a;
    }

    public static /* synthetic */ k f0(TransferStatusActivity transferStatusActivity) {
        return TransferStatusActivity.p1(transferStatusActivity);
    }

    private static final void f1(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.W0();
        ClientViewModel clientViewModel = transferStatusActivity.Q0();
        i0 i02 = new i0(transferStatusActivity);
        clientViewModel.k(i02);
        transferStatusActivity.Q0().s(true);
    }

    public static /* synthetic */ void g0(TransferStatusActivity transferStatusActivity) {
        TransferStatusActivity.f1(transferStatusActivity);
    }

    private static final Unit g1(TransferStatusActivity object, boolean bl, String charSequence) {
        Intrinsics.h(charSequence, "error");
        charSequence = new StringBuilder();
        String string2 = "initServerVM: getClientOpenServerEventSource connect res:";
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(bl);
        if (!bl) {
            object = ((TransferStatusActivity)object).Q0();
            j0 j02 = new j0();
            ((ClientViewModel)object).k(j02);
        }
        return Unit.a;
    }

    public static /* synthetic */ void h0(TransferStatusActivity transferStatusActivity, View view) {
        TransferStatusActivity.l1(transferStatusActivity, view);
    }

    private static final Unit h1(boolean bl, String string2) {
        Intrinsics.h(string2, "autoError");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initServerVM: getClientOpenServerEventSource auto retry connect res:");
        stringBuilder.append(bl);
        stringBuilder.append(", autoError:");
        stringBuilder.append(string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit i0(TransferStatusActivity transferStatusActivity, String string2) {
        return TransferStatusActivity.d1(transferStatusActivity, string2);
    }

    private static final void i1(TransferStatusActivity transferStatusActivity, View object) {
        boolean bl = n;
        if (bl) {
            object = transferStatusActivity.S0();
            bl = ((k)object).j();
            if (bl) {
                object = kv.b.a;
                String string2 = transferStatusActivity.S0().t();
                ((b)object).u(string2);
                transferStatusActivity.s1();
            } else {
                transferStatusActivity.m1();
                transferStatusActivity.finish();
            }
        } else {
            object = transferStatusActivity.Q0();
            bl = ((ClientViewModel)object).x();
            if (!bl) {
                transferStatusActivity.m1();
                transferStatusActivity.finish();
            } else {
                object = transferStatusActivity.S0();
                bl = ((k)object).y();
                if (!bl) {
                    object = transferStatusActivity.S0();
                    ((k)object).A();
                }
                if (bl = (object = transferStatusActivity.S0().m()).isEmpty()) {
                    object = transferStatusActivity.Q0();
                    p0 p02 = new p0(transferStatusActivity);
                    ((ClientViewModel)object).z(p02);
                } else {
                    transferStatusActivity.s1();
                }
            }
        }
    }

    private final void initData() {
        this.a1();
        this.W0();
        Object object = ((gv.b)this.getMViewBinding()).m;
        int n8 = n;
        ((ViewPager2)object).setCurrentItem(n8);
        boolean bl = n;
        if (bl) {
            object = this.S0().l();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("initData: clientIps:");
            stringBuilder.append(object);
            object = this.S0().m();
            stringBuilder = new StringBuilder();
            String string2 = "initData: clientNames:";
            stringBuilder.append(string2);
            stringBuilder.append(object);
        }
    }

    private final void initView() {
        Object object = new TransferStatusActivity$d(this);
        ((gv.b)this.getMViewBinding()).m.setAdapter((RecyclerView$Adapter)object);
        this.N0();
        object = ((gv.b)this.getMViewBinding()).g;
        View.OnClickListener onClickListener = new z(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((gv.b)this.getMViewBinding()).i;
        onClickListener = new k0(this);
        ((View)object).setOnClickListener(onClickListener);
    }

    public static /* synthetic */ ClientViewModel j0(TransferStatusActivity transferStatusActivity) {
        return TransferStatusActivity.O0(transferStatusActivity);
    }

    private static final Unit j1(TransferStatusActivity transferStatusActivity, boolean bl) {
        Object object = kv.b.a;
        Object object2 = TransferClient.t.k();
        ((b)object).l((String)object2);
        object = transferStatusActivity.S0().m();
        bl = object.isEmpty();
        if (bl) {
            transferStatusActivity.e = bl = true;
        } else {
            object = ((gv.b)transferStatusActivity.getMViewBinding()).b();
            object2 = new g0(transferStatusActivity);
            ((View)object).post((Runnable)object2);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit k0(TransferStatusActivity transferStatusActivity, String string2) {
        return TransferStatusActivity.X0(transferStatusActivity, string2);
    }

    private static final void k1(TransferStatusActivity transferStatusActivity) {
        transferStatusActivity.s1();
    }

    public static /* synthetic */ Unit l0(TransferStatusActivity transferStatusActivity, boolean bl) {
        return TransferStatusActivity.r1(transferStatusActivity, bl);
    }

    private static final void l1(TransferStatusActivity transferStatusActivity, View view) {
        transferStatusActivity.q1();
    }

    public static /* synthetic */ void m0(TransferStatusActivity transferStatusActivity, View view) {
        TransferStatusActivity.i1(transferStatusActivity, view);
    }

    private final void m1() {
        mv.b.a.b();
        mv.a.a.b();
        this.S0().C();
        iv.h.s.a();
        Object object = av.c.a;
        ((av.c)object).j();
        ((av.c)object).i();
        object = this.Q0();
        q0 q02 = new q0();
        ((ClientViewModel)object).B(q02);
    }

    public static /* synthetic */ void n0(TransferStatusActivity transferStatusActivity) {
        TransferStatusActivity.k1(transferStatusActivity);
    }

    private static final Unit n1() {
        WifiCreateManager.a.j();
        av.c c9 = av.c.a;
        c9.f();
        WifiConnectionManager.a.s();
        c9.e();
        return Unit.a;
    }

    public static /* synthetic */ TransferStatusActivity$g o0(TransferStatusActivity transferStatusActivity) {
        return TransferStatusActivity.o1(transferStatusActivity);
    }

    private static final TransferStatusActivity$g o1(TransferStatusActivity transferStatusActivity) {
        TransferStatusActivity$g transferStatusActivity$g = new TransferStatusActivity$g(transferStatusActivity);
        return transferStatusActivity$g;
    }

    public static /* synthetic */ hv.a p0() {
        return TransferStatusActivity.t1();
    }

    private static final k p1(TransferStatusActivity object) {
        Object object2 = new v0((y0)object);
        object2 = (k)((v0)object2).a(k.class);
        object = ((TransferStatusActivity)object).R0();
        ((k)object2).B((g)object);
        ((k)object2).z(1);
        return object2;
    }

    public static /* synthetic */ Unit q0(TransferStatusActivity transferStatusActivity, String string2) {
        return TransferStatusActivity.b1(transferStatusActivity, string2);
    }

    private final void q1() {
        TransferDisconnectTipsDialog transferDisconnectTipsDialog = new TransferDisconnectTipsDialog();
        e0 e02 = new e0(this);
        transferDisconnectTipsDialog.r0(e02);
        transferDisconnectTipsDialog.k0(this, "transfer_disconnect_tips_dialog");
    }

    public static /* synthetic */ Unit r0(TransferStatusActivity transferStatusActivity) {
        return TransferStatusActivity.e1(transferStatusActivity);
    }

    private static final Unit r1(TransferStatusActivity transferStatusActivity, boolean bl) {
        if (bl) {
            bl = n;
            if (bl) {
                b b9 = kv.b.a;
                String string2 = transferStatusActivity.S0().t();
                b9.p(string2);
            } else {
                b b10 = kv.b.a;
                String string3 = TransferClient.t.k();
                b10.f(string3);
            }
            transferStatusActivity.m1();
            transferStatusActivity.finish();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit s0(TransferStatusActivity transferStatusActivity, Integer n8) {
        return TransferStatusActivity.Z0(transferStatusActivity, n8);
    }

    private final void s1() {
        int n8;
        Object object;
        Object object2 = this.getSupportFragmentManager();
        Object object3 = "TransferSelectFragment";
        if ((object2 = ((FragmentManager)object2).k0((String)object3)) == null) {
            object2 = this.T0();
            if (object2 != null) {
                object = new TransferStatusActivity$h(this);
                object2.v((hv.b)object);
            }
            object = "null cannot be cast to non-null type androidx.fragment.app.Fragment";
            Intrinsics.f(object2, (String)object);
            object2 = (Fragment)object2;
        }
        object = object2;
        this.c = object = (hv.a)object2;
        if (object != null) {
            ClientViewModel clientViewModel = this.Q0();
            n8 = clientViewModel.w();
            int n9 = this.S0().w();
            n8 += n9;
            ClientViewModel clientViewModel2 = this.Q0();
            n9 = clientViewModel2.r();
            k k8 = this.S0();
            int n10 = k8.s();
            object.N(n8, n9 += n10);
        }
        this.d = true;
        boolean bl = ((Fragment)object2).isAdded();
        if (bl) {
            object3 = this.getSupportFragmentManager().p();
            object2 = ((w)object3).y((Fragment)object2);
            ((w)object2).l();
        } else {
            object = this.getSupportFragmentManager().p();
            n8 = R$id.fl_select_page_container;
            object2 = ((w)object).c(n8, (Fragment)object2, (String)object3);
            ((w)object2).l();
        }
    }

    public static /* synthetic */ Unit t0(TransferStatusActivity transferStatusActivity, boolean bl) {
        return TransferStatusActivity.j1(transferStatusActivity, bl);
    }

    private static final hv.a t1() {
        Object object = new Object[]{};
        Class<IDownloadApiProvider> clazz = IDownloadApiProvider.class;
        object = (object = (IDownloadApiProvider)TheRouter.d(clazz, (Object[])object)) != null ? object.a() : null;
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.transfer.impl.listener.ITransferSelectView");
        return (hv.a)object;
    }

    public static /* synthetic */ Unit u0(TransferStatusActivity transferStatusActivity, Pair pair) {
        return TransferStatusActivity.c1(transferStatusActivity, pair);
    }

    public static /* synthetic */ Unit v0(TransferStatusActivity transferStatusActivity, boolean bl, String string2) {
        return TransferStatusActivity.g1(transferStatusActivity, bl, string2);
    }

    public static /* synthetic */ Unit w0(TransferStatusActivity transferStatusActivity, Boolean bl) {
        return TransferStatusActivity.Y0(transferStatusActivity, bl);
    }

    public static /* synthetic */ Unit x0() {
        return TransferStatusActivity.n1();
    }

    public static final /* synthetic */ void y0(TransferStatusActivity transferStatusActivity, boolean bl, String string2) {
        transferStatusActivity.P0(bl, string2);
    }

    public static final /* synthetic */ ClientViewModel z0(TransferStatusActivity transferStatusActivity) {
        return transferStatusActivity.Q0();
    }

    public final hv.a T0() {
        return (hv.a)this.f.getValue();
    }

    public gv.b U0() {
        gv.b b9 = gv.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.initView();
        this.initData();
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = WifiUtils.a.l();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onCreate: ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        ((StringBuilder)object2).append((String)object);
        object = ((gv.b)this.getMViewBinding()).l;
        Intrinsics.g(object, "vTopBg");
        jg.c.e((View)object);
        this.getWindow().addFlags(128);
        object = this.getOnBackPressedDispatcher();
        object2 = new TransferStatusActivity$e(this);
        ((OnBackPressedDispatcher)object).i(this, (u)object2);
    }
}

