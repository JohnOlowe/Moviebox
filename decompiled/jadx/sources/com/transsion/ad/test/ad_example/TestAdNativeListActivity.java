package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.web.api.WebConstants;
import java.util.LinkedHashMap;
import java.util.List;
import ji.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0015\u0011\u0019\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdNativeListActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "X", "Z", "V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lji/t;", "a", "Lji/t;", "binding", "Lcom/transsion/ad/test/ad_example/TestAdNativeListActivity$a;", "b", "Lcom/transsion/ad/test/ad_example/TestAdNativeListActivity$a;", "mTestAdapter", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "c", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "d", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdNativeListActivity extends TestBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    private t f51662a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public a f51663b;

    /* renamed from: c  reason: collision with root package name */
    private BiddingListManager f51664c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdNativeListActivity$a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/ad/test/ad_example/TestAdNativeListActivity$b;", "Lr6/i;", "<init>", "()V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseProviderMultiAdapter<b> implements i {
        public a() {
            super((List) null, 1, (DefaultConstructorMarker) null);
            F1(new c());
            F1(new d());
        }

        /* access modifiers changed from: protected */
        public int N1(List<b> list, int i11) {
            Intrinsics.h(list, "data");
            if (list.get(i11).a() != null) {
                return 2;
            }
            return 1;
        }

        public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
            return h.a(this, baseQuickAdapter);
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        public static final a f51665c = new a((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private final String f51666a;

        /* renamed from: b  reason: collision with root package name */
        private final BiddingNativeManager f51667b;

        /* compiled from: source */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(String str, BiddingNativeManager biddingNativeManager) {
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            this.f51666a = str;
            this.f51667b = biddingNativeManager;
        }

        public final BiddingNativeManager a() {
            return this.f51667b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f51666a, bVar.f51666a) && Intrinsics.c(this.f51667b, bVar.f51667b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = this.f51666a.hashCode() * 31;
            BiddingNativeManager biddingNativeManager = this.f51667b;
            if (biddingNativeManager == null) {
                i11 = 0;
            } else {
                i11 = biddingNativeManager.hashCode();
            }
            return hashCode + i11;
        }

        public String toString() {
            String str = this.f51666a;
            BiddingNativeManager biddingNativeManager = this.f51667b;
            return "TestAdNativeListBean(title=" + str + ", adManager=" + biddingNativeManager + ")";
        }
    }

    /* compiled from: source */
    public static final class c extends BaseItemProvider {
        public int l() {
            return 2;
        }

        public int m() {
            return R$layout.test_ad_native_list_ad_item_layout;
        }

        /* renamed from: y */
        public void b(BaseViewHolder baseViewHolder, b bVar) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
            c0 c0Var = new c0(k());
            NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.nativeView);
            if (nativeWrapperAdView != null) {
                BiddingNativeManager a11 = bVar.a();
                BiddingNativeManager a12 = bVar.a();
                if (a12 != null) {
                    biddingIntermediateMaterialBean = a12.n0();
                } else {
                    biddingIntermediateMaterialBean = null;
                }
                nativeWrapperAdView.bindNativeView(a11, c0Var, biddingIntermediateMaterialBean);
            }
        }
    }

    /* compiled from: source */
    public static final class d extends BaseItemProvider {
        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.test_ad_native_list_content_item_layout;
        }

        /* renamed from: y */
        public void b(BaseViewHolder baseViewHolder, b bVar) {
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        }
    }

    private final void V() {
        BiddingListManager biddingListManager = new BiddingListManager();
        t tVar = this.f51662a;
        if (tVar == null) {
            Intrinsics.z("binding");
            tVar = null;
        }
        biddingListManager.F(tVar.f62201b);
        biddingListManager.A(v.a(this));
        biddingListManager.G("MBNativeTestId");
        biddingListManager.B(new LinkedHashMap());
        biddingListManager.z(new y(this));
        this.f51664c = biddingListManager;
    }

    /* access modifiers changed from: private */
    public static final Unit W(TestAdNativeListActivity testAdNativeListActivity, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        Intrinsics.h(biddingNativeManager, "current");
        a aVar = testAdNativeListActivity.f51663b;
        if (aVar == null || (data = aVar.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data.size();
        }
        b bVar = new b("", biddingNativeManager);
        if (i11 < i12) {
            a aVar2 = testAdNativeListActivity.f51663b;
            if (aVar2 != null) {
                aVar2.n(i11, bVar);
            }
        } else {
            a aVar3 = testAdNativeListActivity.f51663b;
            if (aVar3 != null) {
                aVar3.p(bVar);
            }
        }
        return Unit.f74408a;
    }

    private final void X() {
        t tVar = this.f51662a;
        if (tVar == null) {
            Intrinsics.z("binding");
            tVar = null;
        }
        RecyclerView recyclerView = tVar.f62201b;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        a aVar = new a();
        aVar.h0().z(true);
        aVar.h0().B(true);
        aVar.h0().D(new z(this));
        this.f51663b = aVar;
        recyclerView.setAdapter(aVar);
        Z();
    }

    /* access modifiers changed from: private */
    public static final void Y(TestAdNativeListActivity testAdNativeListActivity) {
        testAdNativeListActivity.Z();
    }

    private final void Z() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestAdNativeListActivity$loadMore$1(this, (Continuation<? super TestAdNativeListActivity$loadMore$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        t c11 = t.c(getLayoutInflater());
        this.f51662a = c11;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        V();
        X();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.f51664c;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }
}
