/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.task.DownloadInterceptDialog;

public final class DownloadInterceptDialog$d
extends di.a {
    final /* synthetic */ DownloadInterceptDialog d;

    DownloadInterceptDialog$d(DownloadInterceptDialog downloadInterceptDialog) {
        this.d = downloadInterceptDialog;
    }

    public void i(TAdErrorCode object) {
        object = a.a;
        String string2 = this.d.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> rewardedListener --> onBiddingError() --> \u5e7f\u544a\u52a0\u8f7d\u5931\u8d25");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        DownloadInterceptDialog.J0(this.d);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        a a9 = a.a;
        String string2 = this.d.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> rewardedListener --> onLoad() --> \u5e7f\u544a\u52a0\u8f7d\u6210\u529f");
        string2 = stringBuilder.toString();
        a9.a(string2);
        DownloadInterceptDialog.L0(this.d, biddingIntermediateMaterialBean);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        object = a.a;
        String string2 = this.d.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> rewardedListener --> onClosed() --> \u5e7f\u544a\u5173\u95ed");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        DownloadInterceptDialog.I0(this.d);
    }

    public void n(BiddingIntermediateMaterialBean object) {
        object = a.a;
        String string2 = this.d.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> rewardedListener --> onShow() --> \u5e7f\u544a\u5c55\u793a");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        DownloadInterceptDialog.M0(this.d);
    }

    public void o(BiddingIntermediateMaterialBean object) {
        object = a.a;
        String string2 = this.d.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> rewardedListener --> onRewarded() --> \u6fc0\u52b1\u5e7f\u544a\u5956\u52b1");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        DownloadInterceptDialog.G0(this.d);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        object = a.a;
        String string2 = this.d.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> rewardedListener --> onShowError() --> \u5e7f\u544a\u5c55\u793a\u5931\u8d25");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        DownloadInterceptDialog.K0(this.d);
    }
}

