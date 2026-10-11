/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment$a;
import com.transsion.shorttv._channel.ui.widget.ShortTvTitleLayout;
import com.transsion.shorttv.base.activity.BaseActivity;
import ds.e;
import ds.g;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ms.n;
import pr.a;
import tr.b;

public final class ShortTvMovieFilterActivity
extends BaseActivity
implements e {
    public int g;
    public boolean h = true;
    public String i = "";
    public String j;
    private final List k;

    public ShortTvMovieFilterActivity() {
        ArrayList arrayList;
        this.k = arrayList = new ArrayList();
    }

    public static /* synthetic */ void Z(ShortTvMovieFilterActivity shortTvMovieFilterActivity, View view) {
        ShortTvMovieFilterActivity.b0(shortTvMovieFilterActivity, view);
    }

    private static final void b0(ShortTvMovieFilterActivity shortTvMovieFilterActivity, View view) {
        shortTvMovieFilterActivity.d0();
        shortTvMovieFilterActivity.finish();
    }

    private final void c0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "back_browse");
        Object object = String.valueOf(this.g);
        hashMap.put("tabId", (String)object);
        object = hj.i.a;
        String string2 = this.getPageName();
        ((i)object).D(string2, hashMap);
    }

    private final void d0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "back_click");
        Object object = String.valueOf(this.g);
        hashMap.put("tabId", (String)object);
        object = hj.i.a;
        String string2 = this.getPageName();
        ((i)object).D(string2, hashMap);
    }

    public n a0() {
        n n8 = n.c(this.getLayoutInflater());
        Intrinsics.g(n8, "inflate(...)");
        return n8;
    }

    public String getPageName() {
        return "movie_filter_page";
    }

    public void initView(Bundle object) {
        object = ((n)this.getMViewBinding()).c;
        Object object2 = new a(this);
        ((ShortTvTitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
        this.c0();
        int n8 = R$string.short_tv_filter;
        object2 = this.getString(n8);
        Intrinsics.g(object2, "getString(...)");
        ((ShortTvTitleLayout)object).setTitleText((String)object2);
        object2 = ((View)object).getContext();
        Intrinsics.g(object2, "getContext(...)");
        n8 = tr.b.b((Context)object2);
        ((View)object).setPadding(0, n8, 0, 0);
        object = this.getSupportFragmentManager().p();
        n8 = R$id.content_layout;
        Object object3 = ShortTvMovieFragment.A;
        String string2 = this.j;
        object3 = ((ShortTvMovieFragment$a)object3).a(true, string2);
        ((w)object).s(n8, (Fragment)object3).j();
    }

    public boolean isStatusDark() {
        return ds.g.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }
}

