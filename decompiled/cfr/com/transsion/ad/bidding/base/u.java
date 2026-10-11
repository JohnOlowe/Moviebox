/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cloud.hisavana.sdk.api.view.AdChoicesView;
import com.cloud.hisavana.sdk.api.view.AdCloseView;
import com.cloud.hisavana.sdk.api.view.MediaView;
import com.cloud.hisavana.sdk.api.view.StoreMarkView;
import com.cloud.hisavana.sdk.api.view.TNativeView;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public abstract class u {
    private final Context a;

    public u(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
    }

    public abstract AdChoicesView a();

    public abstract AdCloseView b();

    public abstract TextView c();

    public final List d(TNativeView tNativeView, TaNativeInfo object) {
        Object object2;
        Intrinsics.h(tNativeView, "nativeView");
        Intrinsics.h(object, "nativeInfo");
        ArrayList<View> arrayList = new ArrayList<View>();
        View view = this.g();
        if (view != null) {
            object2 = ImageView.ScaleType.FIT_XY;
            tNativeView.setMediaView((MediaView)view, (ImageView.ScaleType)((Object)object2));
            arrayList.add(view);
        }
        if ((view = this.f()) != null) {
            tNativeView.setIconView((ImageView)view);
            arrayList.add(view);
        }
        if ((view = this.a()) != null) {
            tNativeView.setAdChoiceView((AdChoicesView)view);
            arrayList.add(view);
        }
        if ((view = this.b()) != null) {
            tNativeView.setAdCloseView((AdCloseView)view);
            arrayList.add(view);
        }
        if ((view = this.h()) != null) {
            tNativeView.setPsMarkView((StoreMarkView)view);
            arrayList.add(view);
        }
        if ((view = this.j()) != null) {
            object2 = ((TaNativeInfo)object).getTitle();
            ((TextView)view).setText((CharSequence)object2);
            arrayList.add(view);
        }
        if ((view = this.e()) != null) {
            object2 = ((TaNativeInfo)object).getDescription();
            ((TextView)view).setText((CharSequence)object2);
            arrayList.add(view);
        }
        if ((view = this.c()) != null) {
            object = ((TaNativeInfo)object).getCtatext();
            ((TextView)view).setText((CharSequence)object);
            arrayList.add(view);
        }
        object = this.i();
        tNativeView.addView((View)object);
        return arrayList;
    }

    public abstract TextView e();

    public abstract ImageView f();

    public abstract MediaView g();

    public abstract StoreMarkView h();

    public abstract View i();

    public abstract TextView j();
}

