package com.transsion.home.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import th.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001` 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010,\u001a\u00020)8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b-\u0010%R\u0018\u00100\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010%¨\u00061"}, d2 = {"Lcom/transsion/home/activity/UGCHashTagActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lth/a;", "Lcom/transsion/baselib/report/g;", "Lcom/transsion/home/fragment/hashtag/UGCHashTagFragment$b;", "<init>", "()V", "", "g0", "", "isTranslucent", "()Z", "isStatusDark", "f0", "()Lth/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "retryLoadData", "", "getPageName", "()Ljava/lang/String;", "title", "l", "(Ljava/lang/String;)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "a", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "mainHasTag", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "hasTagList", "c", "Ljava/lang/String;", "fromOptId", "d", "ugcVideoId", "", "e", "I", "tabId", "f", "mHashtagJson", "g", "currentHashTagTitle", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCHashTagActivity extends BaseActivity<a> implements g, UGCHashTagFragment.b {

    /* renamed from: a  reason: collision with root package name */
    public UGCVideoHashTag f53370a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f53371b;

    /* renamed from: c  reason: collision with root package name */
    public String f53372c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f53373d;

    /* renamed from: e  reason: collision with root package name */
    public int f53374e;

    /* renamed from: f  reason: collision with root package name */
    public String f53375f;

    /* renamed from: g  reason: collision with root package name */
    private String f53376g;

    private final void g0() {
        UGCHashTagFragment uGCHashTagFragment;
        String str = this.f53375f;
        if (str == null || str.length() == 0) {
            uGCHashTagFragment = UGCHashTagFragment.f54189i.a(this.f53370a, this.f53371b, this.f53372c, this.f53373d, this.f53374e);
        } else {
            uGCHashTagFragment = UGCHashTagFragment.f54189i.b(this.f53375f, this.f53372c, this.f53373d, this.f53374e);
        }
        getSupportFragmentManager().p().s(R$id.container, uGCHashTagFragment).k();
    }

    /* access modifiers changed from: private */
    public static final void h0(UGCHashTagActivity uGCHashTagActivity, View view) {
        uGCHashTagActivity.finish();
    }

    /* renamed from: f0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "/home/hashtag";
    }

    public void initView(Bundle bundle) {
        TitleLayout titleLayout = ((a) getMViewBinding()).f35408c;
        titleLayout.setLeftOnclick(new bl.g(this));
        titleLayout.setTitleText("");
        titleLayout.setPadding(0, d.c(), 0, 0);
        g0();
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void l(String str) {
        this.f53376g = str;
        TitleLayout titleLayout = ((a) getMViewBinding()).f35408c;
        if (str == null) {
            str = "";
        }
        titleLayout.setTitleText(str);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}
