package com.transsion.ad.test.ad_config;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.PSAdTypeEnum;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.web.api.WebConstants;
import hi.f;
import java.util.List;
import ji.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdPsOfferActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "Z", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lji/y;", "a", "Lji/y;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdPsOfferActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public y f51618a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdPsOfferActivity$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ad/db/pslink/PsLinkAdPlan;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ad/db/pslink/PsLinkAdPlan;)V", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        public a() {
            super(R$layout.test_item_ad_plan_layout, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, PsLinkAdPlan psLinkAdPlan) {
            String str;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(psLinkAdPlan, WebConstants.FIELD_ITEM);
            StringBuilder sb2 = new StringBuilder();
            RecommendInfo recommendInfo = (RecommendInfo) o.d(psLinkAdPlan.getPsInfoJson(), RecommendInfo.class);
            int id2 = psLinkAdPlan.getId();
            sb2.append("id = " + id2 + "\n");
            String nonId = psLinkAdPlan.getNonId();
            sb2.append("nonId = " + nonId + "\n");
            String adSource = psLinkAdPlan.getAdSource();
            sb2.append("adSource = " + adSource + "\n");
            String extAdSlot = psLinkAdPlan.getExtAdSlot();
            sb2.append("extAdSlot = " + extAdSlot + "\n");
            Integer showMax = psLinkAdPlan.getShowMax();
            sb2.append("showMax = " + showMax + "\n");
            Integer clickMax = psLinkAdPlan.getClickMax();
            sb2.append("clickMax = " + clickMax + "\n");
            String showHours = psLinkAdPlan.getShowHours();
            sb2.append("showHours = " + showHours + "\n");
            int showedTimes = psLinkAdPlan.getShowedTimes();
            sb2.append("showedTimes = " + showedTimes + "\n");
            int clickedTimes = psLinkAdPlan.getClickedTimes();
            sb2.append("clickedTimes = " + clickedTimes + "\n");
            String showDate = psLinkAdPlan.getShowDate();
            sb2.append("showDate = " + showDate + "\n");
            int rank = psLinkAdPlan.getRank();
            sb2.append("rank = " + rank + "\n");
            String psPlanId = psLinkAdPlan.getPsPlanId();
            sb2.append("psPlanId = " + psPlanId + "\n");
            Long updateTimestamp = psLinkAdPlan.getUpdateTimestamp();
            sb2.append("updateTimestamp = " + updateTimestamp + "\n");
            String packageName = recommendInfo.getPackageName();
            sb2.append("packageName = " + packageName + "\n");
            ItemDetail detail = recommendInfo.getDetail();
            if (detail != null) {
                str = detail.getName();
            } else {
                str = null;
            }
            sb2.append("name = " + str + "\n");
            String showAttributionLink = recommendInfo.getShowAttributionLink();
            sb2.append("showAttributionLink = " + showAttributionLink + "\n");
            String attributionLink = recommendInfo.getAttributionLink();
            sb2.append("attributionLink = " + attributionLink + "\n");
            String deepLink = recommendInfo.getDeepLink();
            sb2.append("deepLink = " + deepLink + "\n");
            String gpLink = recommendInfo.getGpLink();
            sb2.append("gpLink = " + gpLink + "\n");
            int isOffer = recommendInfo.isOffer();
            sb2.append("isOffer = " + isOffer + "\n");
            Integer adType = recommendInfo.getAdType();
            int value = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1.getValue();
            if (adType != null && adType.intValue() == value) {
                sb2.append("adType = 拉活\n");
            } else {
                sb2.append("adType = 拉新\n");
            }
            baseViewHolder.setText(R$id.tvConfig, (CharSequence) sb2.toString());
        }
    }

    /* access modifiers changed from: private */
    public static final void W(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        f fVar = f.f61639a;
        fVar.j(!fVar.e());
        testAdPsOfferActivity.Z();
    }

    /* access modifiers changed from: private */
    public static final void X(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        t1 unused = k.d(v.a(testAdPsOfferActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdPsOfferActivity$onCreate$4$1(testAdPsOfferActivity, (Continuation<? super TestAdPsOfferActivity$onCreate$4$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void Y(TestAdPsOfferActivity testAdPsOfferActivity, View view) {
        f fVar = f.f61639a;
        fVar.g(!fVar.b());
        testAdPsOfferActivity.Z();
    }

    private final void Z() {
        String str;
        String str2;
        y yVar = this.f51618a;
        y yVar2 = null;
        if (yVar == null) {
            Intrinsics.z("binding");
            yVar = null;
        }
        Button button = yVar.f62216b;
        f fVar = f.f61639a;
        if (fVar.e()) {
            str = "releasePsApi = true";
        } else {
            str = "releasePsApi = false";
        }
        button.setText(str);
        y yVar3 = this.f51618a;
        if (yVar3 == null) {
            Intrinsics.z("binding");
        } else {
            yVar2 = yVar3;
        }
        Button button2 = yVar2.f62218d;
        if (fVar.b()) {
            str2 = "detailRequestLog = true";
        } else {
            str2 = "detailRequestLog = false";
        }
        button2.setText(str2);
    }

    public String getLogTag() {
        return "ad_ps_d";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y c11 = y.c(getLayoutInflater());
        this.f51618a = c11;
        y yVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        a aVar = new a();
        y yVar2 = this.f51618a;
        if (yVar2 == null) {
            Intrinsics.z("binding");
            yVar2 = null;
        }
        RecyclerView recyclerView = yVar2.f62219e;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(aVar);
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestAdPsOfferActivity$onCreate$2(this, aVar, (Continuation<? super TestAdPsOfferActivity$onCreate$2>) null), 3, (Object) null);
        Z();
        y yVar3 = this.f51618a;
        if (yVar3 == null) {
            Intrinsics.z("binding");
            yVar3 = null;
        }
        yVar3.f62216b.setOnClickListener(new g(this));
        y yVar4 = this.f51618a;
        if (yVar4 == null) {
            Intrinsics.z("binding");
            yVar4 = null;
        }
        yVar4.f62217c.setOnClickListener(new h(this));
        y yVar5 = this.f51618a;
        if (yVar5 == null) {
            Intrinsics.z("binding");
        } else {
            yVar = yVar5;
        }
        yVar.f62218d.setOnClickListener(new i(this));
    }
}
