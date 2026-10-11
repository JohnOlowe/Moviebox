package com.transsion.usercenter;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import fw.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/transsion/usercenter/FollowActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/c;", "<init>", "()V", "", "l0", "o0", "s0", "q0", "", "", "j0", "()Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "k0", "()Lfw/c;", "", "isTranslucent", "()Z", "", "a", "I", "followType", "Lcom/transsion/usercenter/g;", "b", "Lcom/transsion/usercenter/g;", "followAdapter", "c", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FollowActivity extends BaseActivity<c> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f68778c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f68779a = 1;

    /* renamed from: b  reason: collision with root package name */
    private g f68780b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final List j0() {
        return CollectionsKt.q("A", "B", "C", "D", "E");
    }

    private final void l0() {
        this.f68780b = new g(this.f68779a);
        RecyclerView recyclerView = ((c) getMViewBinding()).f73211b;
        g gVar = this.f68780b;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.z("followAdapter");
            gVar = null;
        }
        recyclerView.setAdapter(gVar);
        ((c) getMViewBinding()).f73211b.setLayoutManager(new LinearLayoutManager(this));
        g gVar3 = this.f68780b;
        if (gVar3 == null) {
            Intrinsics.z("followAdapter");
            gVar3 = null;
        }
        gVar3.l(R$id.btnFollow);
        g gVar4 = this.f68780b;
        if (gVar4 == null) {
            Intrinsics.z("followAdapter");
        } else {
            gVar2 = gVar4;
        }
        gVar2.s1(new b());
        ((c) getMViewBinding()).f73212c.setOnRefreshListener(new c(this));
        o0();
        ((c) getMViewBinding()).f73212c.setRefreshing(true);
        q0();
    }

    /* access modifiers changed from: private */
    public static final void m0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        h hVar = h.f33286a;
        hVar.a("点击了第" + i11 + "个");
    }

    /* access modifiers changed from: private */
    public static final void n0(FollowActivity followActivity) {
        followActivity.q0();
    }

    private final void o0() {
        g gVar = this.f68780b;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.z("followAdapter");
            gVar = null;
        }
        gVar.h0().z(true);
        g gVar3 = this.f68780b;
        if (gVar3 == null) {
            Intrinsics.z("followAdapter");
            gVar3 = null;
        }
        gVar3.h0().y(true);
        g gVar4 = this.f68780b;
        if (gVar4 == null) {
            Intrinsics.z("followAdapter");
            gVar4 = null;
        }
        gVar4.h0().B(true);
        g gVar5 = this.f68780b;
        if (gVar5 == null) {
            Intrinsics.z("followAdapter");
            gVar5 = null;
        }
        gVar5.h0().A(false);
        g gVar6 = this.f68780b;
        if (gVar6 == null) {
            Intrinsics.z("followAdapter");
            gVar6 = null;
        }
        gVar6.h0().r();
        g gVar7 = this.f68780b;
        if (gVar7 == null) {
            Intrinsics.z("followAdapter");
            gVar7 = null;
        }
        gVar7.h0().E(1);
        g gVar8 = this.f68780b;
        if (gVar8 == null) {
            Intrinsics.z("followAdapter");
        } else {
            gVar2 = gVar8;
        }
        gVar2.h0().D(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void p0(FollowActivity followActivity) {
        followActivity.s0();
    }

    private final void q0() {
        ((c) getMViewBinding()).getRoot().postDelayed(new d(this), 2000);
    }

    /* access modifiers changed from: private */
    public static final void r0(FollowActivity followActivity) {
        ((c) followActivity.getMViewBinding()).f73212c.setRefreshing(false);
        g gVar = followActivity.f68780b;
        if (gVar == null) {
            Intrinsics.z("followAdapter");
            gVar = null;
        }
        gVar.n1(followActivity.j0());
    }

    private final void s0() {
        g gVar = this.f68780b;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.z("followAdapter");
            gVar = null;
        }
        if (gVar.getData().size() > 20) {
            g gVar3 = this.f68780b;
            if (gVar3 == null) {
                Intrinsics.z("followAdapter");
            } else {
                gVar2 = gVar3;
            }
            gVar2.h0().t(false);
            return;
        }
        ((c) getMViewBinding()).getRoot().postDelayed(new f(this), 2000);
    }

    /* access modifiers changed from: private */
    public static final void t0(FollowActivity followActivity) {
        g gVar = followActivity.f68780b;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.z("followAdapter");
            gVar = null;
        }
        gVar.q(followActivity.j0());
        g gVar3 = followActivity.f68780b;
        if (gVar3 == null) {
            Intrinsics.z("followAdapter");
        } else {
            gVar2 = gVar3;
        }
        gVar2.h0().s();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* renamed from: k0 */
    public c getViewBinding() {
        c c11 = c.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68779a = getIntent().getIntExtra("follow_type_key", 1);
        LinearLayoutCompat b11 = ((c) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        jg.c.e(b11);
        TitleLayout titleLayout = ((c) getMViewBinding()).f73213d;
        titleLayout.goneRightViewLayout();
        if (this.f68779a == 1) {
            String string = getString(R$string.user_center_follow_following);
            Intrinsics.g(string, "getString(...)");
            titleLayout.setTitleText(string);
        } else {
            String string2 = getString(R$string.user_center_follow_followers);
            Intrinsics.g(string2, "getString(...)");
            titleLayout.setTitleText(string2);
        }
        l0();
    }
}
