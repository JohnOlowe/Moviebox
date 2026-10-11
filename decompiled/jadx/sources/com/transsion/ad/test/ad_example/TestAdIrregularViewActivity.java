package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import ji.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdIrregularViewActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lji/o;", "a", "Lji/o;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdIrregularViewActivity extends TestBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    private o f51657a;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdIrregularViewActivity$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "strList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/String;)V", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(List<String> list) {
            super(R$layout.item_test_irregular_layout, list);
            Intrinsics.h(list, "strList");
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, String str) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(str, WebConstants.FIELD_ITEM);
            baseViewHolder.setText(R$id.btn, (CharSequence) str);
        }
    }

    public String getLogTag() {
        return "ad_fb";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o c11 = o.c(getLayoutInflater());
        this.f51657a = c11;
        o oVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        o oVar2 = this.f51657a;
        if (oVar2 == null) {
            Intrinsics.z("binding");
            oVar2 = null;
        }
        oVar2.f62173b.setSceneId("MBNativeTestId");
        o oVar3 = this.f51657a;
        if (oVar3 == null) {
            Intrinsics.z("binding");
            oVar3 = null;
        }
        oVar3.f62173b.loadAd();
        o oVar4 = this.f51657a;
        if (oVar4 == null) {
            Intrinsics.z("binding");
            oVar4 = null;
        }
        RecyclerView recyclerView = oVar4.f62174c;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 200; i11++) {
            arrayList.add("我是谁 我在哪里 我要干什么 " + i11);
        }
        recyclerView.setAdapter(new a(arrayList));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        o oVar5 = this.f51657a;
        if (oVar5 == null) {
            Intrinsics.z("binding");
            oVar5 = null;
        }
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView = oVar5.f62173b;
        o oVar6 = this.f51657a;
        if (oVar6 == null) {
            Intrinsics.z("binding");
        } else {
            oVar = oVar6;
        }
        biddingFloatingIrregularAnimationView.setRecyclerView(oVar.f62174c);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        o oVar = this.f51657a;
        if (oVar == null) {
            Intrinsics.z("binding");
            oVar = null;
        }
        oVar.f62173b.onAdViewDestroy();
    }
}
