package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.gameres.GameResView;
import com.transsion.commercialization.pslink.PsLinkDownLoadButton;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.memberapi.IMemberApi;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mk.a;
import nh.m;
import qi.b;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/transsion/commercialization/gameres/ps/PSGameResView;", "Lcom/transsion/commercialization/gameres/GameResView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lmk/a;", "info", "", "i", "(Lmk/a;)V", "j", "()V", "setContent", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PSGameResView extends GameResView {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PSGameResView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    private final void i(a aVar) {
        String str;
        String str2;
        PsLinkServiceHelper psLinkServiceHelper = PsLinkServiceHelper.f53016a;
        if (psLinkServiceHelper.k()) {
            psLinkServiceHelper.h();
        }
        RecommendInfo i11 = aVar.i();
        b bVar = b.f62987a;
        String str3 = null;
        if (i11 != null) {
            str = i11.getPackageName();
        } else {
            str = null;
        }
        if (bVar.c(str)) {
            if (i11 != null) {
                str3 = i11.getPackageName();
            }
            if (!bVar.o(str3)) {
                b.b(bVar, i11, true, "PSGame", (Double) null, 8, (Object) null);
            }
            str2 = MRAIDPresenter.OPEN;
        } else if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        } else {
            b.b(bVar, i11, true, "PSGame", (Double) null, 8, (Object) null);
            j();
            str2 = "install";
        }
        nk.a.f62800a.e(aVar, getGamePageStyle(), str2);
    }

    private final void j() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void k(PSGameResView pSGameResView, a aVar, View view) {
        pSGameResView.i(aVar);
    }

    public void setContent(a aVar) {
        Intrinsics.h(aVar, "info");
        super.setContent(aVar);
        PsLinkServiceHelper.f53016a.h();
        AppCompatTextView appCompatTextView = getViewBinding().f62377c;
        Intrinsics.g(appCompatTextView, "tvAhaBtn");
        c.h(appCompatTextView);
        PsLinkDownLoadButton psLinkDownLoadButton = getViewBinding().f62379e;
        Intrinsics.g(psLinkDownLoadButton, "tvPsBtn");
        c.k(psLinkDownLoadButton);
        PsLinkDownLoadButton psLinkDownLoadButton2 = getViewBinding().f62379e;
        Intrinsics.g(psLinkDownLoadButton2, "tvPsBtn");
        c.k(psLinkDownLoadButton2);
        RecommendInfo i11 = aVar.i();
        if (i11 != null) {
            getViewBinding().f62379e.setItemInfo(i11);
        }
        getViewBinding().f62379e.setOnClickListener(new c(this, aVar));
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PSGameResView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PSGameResView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
    }
}
