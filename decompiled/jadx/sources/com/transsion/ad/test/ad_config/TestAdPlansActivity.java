package com.transsion.ad.test.ad_config;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.test.TestBaseActivity;
import java.util.List;
import ji.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ti.p;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdPlansActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lji/x;", "a", "Lji/x;", "binding", "AdPlansAdapter", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdPlansActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public x f51617a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdPlansActivity$AdPlansAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ad/db/plan/MbAdDbPlans;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "mbAdDbPlans", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ad/db/plan/MbAdDbPlans;)V", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class AdPlansAdapter extends BaseQuickAdapter {
        public AdPlansAdapter() {
            super(R$layout.test_item_ad_plan_layout, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, MbAdDbPlans mbAdDbPlans) {
            Long l11;
            Long l12;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(mbAdDbPlans, "mbAdDbPlans");
            StringBuilder sb2 = new StringBuilder();
            List list = (List) o.e(mbAdDbPlans.getAdMaterialList(), new TestAdPlansActivity$AdPlansAdapter$convert$adMaterialList$1().getType());
            Intrinsics.e(list);
            if (!list.isEmpty()) {
                sb2.append("type = " + ((AdMaterialList) list.get(0)).getType() + "\n");
            }
            sb2.append("id = " + mbAdDbPlans.getId() + "\n");
            sb2.append("name = " + mbAdDbPlans.getName() + "\n");
            p pVar = p.f63667a;
            String startTime = mbAdDbPlans.getStartTime();
            if (startTime != null) {
                l11 = Long.valueOf(Long.parseLong(startTime));
            } else {
                l11 = null;
            }
            sb2.append("startTime = " + p.b(pVar, l11, (String) null, 2, (Object) null) + "\n");
            String endTime = mbAdDbPlans.getEndTime();
            if (endTime != null) {
                l12 = Long.valueOf(Long.parseLong(endTime));
            } else {
                l12 = null;
            }
            sb2.append("endTime = " + p.b(pVar, l12, (String) null, 2, (Object) null) + "\n");
            sb2.append("dispatchTimeStart = " + mbAdDbPlans.getDispatchTimeStart() + "\n");
            sb2.append("dispatchTimeEnd = " + mbAdDbPlans.getDispatchTimeEnd() + "\n");
            sb2.append("displayTimes = " + mbAdDbPlans.getDisplayTimes() + "\n");
            sb2.append("showedTimes = " + mbAdDbPlans.getShowedTimes() + "\n");
            sb2.append("showDate = " + mbAdDbPlans.getShowDate() + "\n");
            sb2.append("brand = " + mbAdDbPlans.getBrand() + "\n");
            sb2.append("denyBrand = " + mbAdDbPlans.getDenyBrand() + "\n");
            sb2.append("model = " + mbAdDbPlans.getModel() + "\n");
            sb2.append("denyModel = " + mbAdDbPlans.getDenyModel() + "\n");
            sb2.append("country = " + mbAdDbPlans.getCountry() + "\n");
            sb2.append("adSource = " + mbAdDbPlans.getAdSource() + "\n");
            sb2.append("extAdSlot = " + mbAdDbPlans.getExtAdSlot() + "\n");
            sb2.append("sort = " + mbAdDbPlans.getSort() + "\n");
            sb2.append("bidEcpmCent = " + mbAdDbPlans.getBidEcpmCent() + "\n");
            sb2.append("ecpmCent = " + mbAdDbPlans.getEcpmCent() + "\n");
            sb2.append("h5LinkPreload = " + mbAdDbPlans.getH5LinkPreload() + "\n");
            sb2.append("h5LinkOpenByCct = " + mbAdDbPlans.getH5LinkOpenByCct() + "\n");
            baseViewHolder.setText(R$id.tvConfig, (CharSequence) sb2.toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void V(TestAdPlansActivity testAdPlansActivity, View view) {
        t1 unused = k.d(v.a(testAdPlansActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdPlansActivity$onCreate$1$1((Continuation<? super TestAdPlansActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void W(TestAdPlansActivity testAdPlansActivity, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        MbAdDbPlans mbAdDbPlans;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object obj = baseQuickAdapter.getData().get(i11);
        if (obj instanceof MbAdDbPlans) {
            mbAdDbPlans = (MbAdDbPlans) obj;
        } else {
            mbAdDbPlans = null;
        }
        if (mbAdDbPlans != null) {
            Intent intent = new Intent(testAdPlansActivity, TestAdPlanDetailActivity.class);
            intent.putExtra("MbAdDbPlans", mbAdDbPlans);
            testAdPlansActivity.startActivity(intent);
        }
    }

    public String getLogTag() {
        return "ad_";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x c11 = x.c(getLayoutInflater());
        this.f51617a = c11;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        x xVar = this.f51617a;
        if (xVar == null) {
            Intrinsics.z("binding");
            xVar = null;
        }
        xVar.f62212b.setOnClickListener(new e(this));
        AdPlansAdapter adPlansAdapter = new AdPlansAdapter();
        x xVar2 = this.f51617a;
        if (xVar2 == null) {
            Intrinsics.z("binding");
            xVar2 = null;
        }
        RecyclerView recyclerView = xVar2.f62213c;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adPlansAdapter);
        adPlansAdapter.w1(new f(this));
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestAdPlansActivity$onCreate$4(adPlansAdapter, this, (Continuation<? super TestAdPlansActivity$onCreate$4>) null), 3, (Object) null);
    }
}
