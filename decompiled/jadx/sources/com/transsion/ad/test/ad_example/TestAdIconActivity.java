package com.transsion.ad.test.ad_example;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import ji.m;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdIconActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/transsion/ad/test/ad_example/TestAdIconActivity$a;", "a", "Lcom/transsion/ad/test/ad_example/TestAdIconActivity$a;", "iconAdapter", "Lji/m;", "b", "Lji/m;", "binding", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "c", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "d", "Ljava/util/List;", "iconList", "Ldi/a;", "e", "Ldi/a;", "listener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdIconActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public a f51647a;

    /* renamed from: b  reason: collision with root package name */
    private m f51648b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingIconAdManager f51649c = new BiddingIconAdManager();

    /* renamed from: d  reason: collision with root package name */
    private final List f51650d = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final di.a f51651e = new b(this);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdIconActivity$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "<init>", "(Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;)V", "F", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "C1", "()Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "", "G", "I", "designW", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        private final BiddingIconAdManager F;
        private final int G = a0.a(160.0f);

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(BiddingIconAdManager biddingIconAdManager) {
            super(R$layout.item_test_ad_icon_layout, (List) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.h(biddingIconAdManager, "adManager");
            this.F = biddingIconAdManager;
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, BiddingWrapperIconBean biddingWrapperIconBean) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(biddingWrapperIconBean, WebConstants.FIELD_ITEM);
            BiddingWrapperIconView biddingWrapperIconView = (BiddingWrapperIconView) baseViewHolder.getViewOrNull(R$id.wrapperIconView);
            if (biddingWrapperIconView != null) {
                biddingWrapperIconView.getLayoutParams().width = this.G;
            } else {
                biddingWrapperIconView = null;
            }
            if (biddingWrapperIconView != null) {
                biddingWrapperIconView.showData(this.F, biddingWrapperIconBean, new f0(getContext()));
            }
        }

        public final BiddingIconAdManager C1() {
            return this.F;
        }
    }

    /* compiled from: source */
    public static final class b extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdIconActivity f51652d;

        b(TestAdIconActivity testAdIconActivity) {
            this.f51652d = testAdIconActivity;
        }

        public void e(TAdErrorCode tAdErrorCode, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            String str;
            super.e(tAdErrorCode, biddingIntermediateMaterialBean);
            oi.a.i(oi.a.f62864a, "", 0, false, 6, (Object) null);
            TestAdIconActivity testAdIconActivity = this.f51652d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdIconActivity, 6, "onBiddingBuyOutError() --> PS兜底加载失败 --> errorMessage = " + str, (String) null, false, 12, (Object) null);
        }

        public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
            String str;
            Intrinsics.h(additionalInfo, "p1");
            super.onLoadFailure(tAdErrorCode, additionalInfo);
            TestAdIconActivity testAdIconActivity = this.f51652d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdIconActivity, 6, "onLoadFailure() --> Hi程序化加载失败 --> errorMessage = " + str, (String) null, false, 12, (Object) null);
        }

        public void w(List list) {
            super.w(list);
            a T = this.f51652d.f51647a;
            if (T != null) {
                T.n1(list);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {
        c() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            recyclerView.getChildAdapterPosition(view);
            rect.right = a0.a(12.0f);
        }
    }

    public String getLogTag() {
        return "ad_ic";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m c11 = m.c(getLayoutInflater());
        this.f51648b = c11;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        m mVar = this.f51648b;
        if (mVar == null) {
            Intrinsics.z("binding");
            mVar = null;
        }
        RecyclerView recyclerView = mVar.f62169b;
        a aVar = new a(this.f51649c);
        this.f51647a = aVar;
        recyclerView.setAdapter(aVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        recyclerView.addItemDecoration(new c());
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestAdIconActivity$onCreate$2(this, (Continuation<? super TestAdIconActivity$onCreate$2>) null), 3, (Object) null);
    }
}
