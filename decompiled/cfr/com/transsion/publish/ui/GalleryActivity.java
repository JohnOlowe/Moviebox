/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager$h;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.o0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.n;
import com.transsion.publish.ui.GalleryActivity$a;
import com.transsion.publish.ui.GalleryActivity$b;
import com.transsion.publish.ui.e0;
import com.transsion.publish.ui.f0;
import com.transsion.publish.ui.g0;
import com.transsion.publish.ui.h0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import lg.a$a;

public final class GalleryActivity
extends BaseActivity {
    public static final GalleryActivity$a f;
    private List a;
    private List b;
    private o0 c;
    private int d;
    private int e;

    static {
        GalleryActivity$a galleryActivity$a;
        f = galleryActivity$a = new GalleryActivity$a(null);
    }

    public GalleryActivity() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
        this.b = arrayList = new ArrayList();
        this.e = 1;
    }

    public static /* synthetic */ Unit e0(GalleryActivity galleryActivity, View view) {
        return GalleryActivity.q0(galleryActivity, view);
    }

    public static /* synthetic */ void f0(GalleryActivity galleryActivity, View view) {
        GalleryActivity.o0(galleryActivity, view);
    }

    public static /* synthetic */ void g0(GalleryActivity galleryActivity, View view) {
        GalleryActivity.p0(galleryActivity, view);
    }

    public static /* synthetic */ void h0(GalleryActivity galleryActivity, View view) {
        GalleryActivity.s0(galleryActivity, view);
    }

    public static final /* synthetic */ void i0(GalleryActivity galleryActivity, int n8) {
        galleryActivity.k0(n8);
    }

    private final void initData() {
        this.r0();
    }

    private final void initView() {
        View view = ((hp.c)this.getMViewBinding()).d;
        Object object = new f0(this);
        view.setOnClickListener((View.OnClickListener)object);
        view = ((hp.c)this.getMViewBinding()).i;
        object = new g0(this);
        view.setOnClickListener((View.OnClickListener)object);
        object = ((hp.c)this.getMViewBinding()).g;
        Intrinsics.g(object, "confirmTV");
        h0 h02 = new h0(this);
        jg.c.c((View)object, 0L, h02, 1, null);
    }

    private final void j0() {
        int n8 = 1;
        TextView textView = ((hp.c)this.getMViewBinding()).j;
        Intrinsics.g(textView, "selectNumTV");
        List list2 = this.b;
        int n9 = list2.size();
        if (n9 > 0) {
            n9 = n8;
        } else {
            n9 = 0;
            list2 = null;
        }
        if (n9 != 0) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = 8;
        }
        textView.setVisibility(n9);
        textView = ((hp.c)this.getMViewBinding()).j;
        n9 = R$string.image_select_num_tips;
        Integer n10 = this.b.size();
        Integer n11 = this.e;
        Object[] objectArray = new Object[2];
        objectArray[0] = n10;
        objectArray[n8] = n11;
        String string2 = this.getString(n9, objectArray);
        textView.setText(string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void k0(int n8) {
        Exception exception2;
        block7: {
            int n9;
            block6: {
                String string2;
                List list2;
                int n10;
                try {
                    n9 = this.d;
                    n10 = 2;
                    if (n10 != n9) break block6;
                    n9 = n8 + 1;
                    list2 = this.a;
                    n10 = list2.size();
                    string2 = "/";
                    if (n9 > n10) {
                        Object object = this.getMViewBinding();
                        object = (hp.c)object;
                        object = ((hp.c)object).k;
                        list2 = this.a;
                        n10 = list2.size();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n8);
                        stringBuilder.append(string2);
                        stringBuilder.append(n10);
                        String string3 = stringBuilder.toString();
                        ((TextView)object).setText(string3);
                        return;
                    }
                }
                catch (Exception exception2) {
                    break block7;
                }
                Object object = this.getMViewBinding();
                object = (hp.c)object;
                object = ((hp.c)object).k;
                list2 = this.a;
                n10 = list2.size();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n9);
                stringBuilder.append(string2);
                stringBuilder.append(n10);
                String string4 = stringBuilder.toString();
                ((TextView)object).setText(string4);
                return;
            }
            String string5 = "";
            int n11 = 3;
            if (n11 == n9) {
                Object object = this.a;
                Object object2 = object.get(n8);
                n8 = ((PhotoEntity)(object2 = (PhotoEntity)object2)).getEnableSelect() ? 1 : 0;
                if (n8 != 0) {
                    object2 = this.getMViewBinding();
                    object2 = (hp.c)object2;
                    object2 = ((hp.c)object2).l;
                    object = "1";
                    ((TextView)object2).setText((CharSequence)object);
                    object2 = this.getMViewBinding();
                    object2 = (hp.c)object2;
                    object2 = ((hp.c)object2).l;
                    n9 = R$drawable.bg_linear_r16;
                    ((View)object2).setBackgroundResource(n9);
                    return;
                }
                object2 = this.getMViewBinding();
                object2 = (hp.c)object2;
                object2 = ((hp.c)object2).l;
                ((TextView)object2).setText(string5);
                object2 = this.getMViewBinding();
                object2 = (hp.c)object2;
                object2 = ((hp.c)object2).l;
                n9 = R$drawable.ic_select_number_bro;
                ((View)object2).setBackgroundResource(n9);
                return;
            }
            Object object = this.a;
            Object object3 = object.get(n8);
            n9 = ((PhotoEntity)(object3 = (PhotoEntity)object3)).getEnableSelect() ? 1 : 0;
            if (n9 != 0) {
                object = this.getMViewBinding();
                object = (hp.c)object;
                object = ((hp.c)object).l;
                object3 = this.m0((PhotoEntity)object3);
                ((TextView)object).setText((CharSequence)object3);
                object3 = this.getMViewBinding();
                object3 = (hp.c)object3;
                object3 = ((hp.c)object3).l;
                n9 = R$drawable.bg_linear_r16;
                ((View)object3).setBackgroundResource(n9);
                return;
            }
            object3 = this.getMViewBinding();
            object3 = (hp.c)object3;
            object3 = ((hp.c)object3).l;
            ((TextView)object3).setText(string5);
            object3 = this.getMViewBinding();
            object3 = (hp.c)object3;
            object3 = ((hp.c)object3).l;
            n9 = R$drawable.ic_select_number_bro;
            ((View)object3).setBackgroundResource(n9);
            return;
        }
        String string6 = exception2.getMessage();
        if (string6 == null) return;
        a$a a$a = lg.a.a;
        int n12 = 4;
        String string7 = "checkStatus";
        Object var7_16 = null;
        a$a.f(a$a, string7, string6, false, n12, null);
    }

    private final void l0(PhotoEntity object) {
        Object object2;
        boolean n8 = ((PhotoEntity)object).getEnableSelect();
        if (!n8) {
            object2 = this.b;
            object2.add(object);
            boolean bl = true;
            ((PhotoEntity)object).setEnableSelect(bl);
        }
        object2 = ((hp.c)this.getMViewBinding()).l;
        object = this.m0((PhotoEntity)object);
        ((TextView)object2).setText((CharSequence)object);
        object = ((hp.c)this.getMViewBinding()).l;
        int n9 = R$drawable.bg_linear_r16;
        ((View)object).setBackgroundResource(n9);
        this.z0();
        this.j0();
    }

    private final String m0(PhotoEntity photoEntity) {
        boolean bl;
        Iterator iterator = ((Iterable)this.b).iterator();
        int n8 = 0;
        String string2 = null;
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object = (PhotoEntity)object;
            string2 = photoEntity.getLocalPath();
            n8 = Intrinsics.c(string2, object = ((PhotoEntity)object).getLocalPath()) ? 1 : 0;
            if (n8 != 0) {
                return String.valueOf(n9);
            }
            n8 = n9;
        }
        return "-1";
    }

    private static final void o0(GalleryActivity galleryActivity, View view) {
        galleryActivity.z0();
        galleryActivity.finish();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void p0(GalleryActivity galleryActivity, View object) {
        object = ((hp.c)galleryActivity.getMViewBinding()).n;
        int n8 = ((ViewPager)object).getCurrentItem();
        List list2 = galleryActivity.a;
        int n9 = list2.isEmpty();
        if (n9 != 0) {
            return;
        }
        list2 = galleryActivity.a;
        n9 = list2.size();
        if (n8 > n9) {
            return;
        }
        list2 = galleryActivity.a;
        object = (PhotoEntity)list2.get(n8);
        n9 = 2;
        try {
            int n10 = galleryActivity.d;
            int n11 = 1;
            if (n10 == n11) {
                galleryActivity.v0((PhotoEntity)object);
                return;
            }
            if (n10 == n9) {
                galleryActivity.w0((PhotoEntity)object);
                return;
            }
            n11 = 3;
            if (n10 != n11) {
                return;
            }
            galleryActivity.y0((PhotoEntity)object);
            return;
        }
        catch (Exception exception) {}
        object = lg.a.a;
        String string2 = exception.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ext:");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        boolean bl = false;
        stringBuilder = null;
        boolean bl2 = false;
        a$a.g((a$a)object, string2, false, n9, null);
    }

    private static final Unit q0(GalleryActivity galleryActivity, View object) {
        Intrinsics.h(object, "it");
        object = new PreviewMediaConfirmEvent(0, 1, null);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, object, 0L);
        galleryActivity.finish();
        return Unit.a;
    }

    private final void r0() {
        int n8;
        int n9;
        Object object = ((hp.c)this.getMViewBinding()).f;
        Object object2 = "clipLoading";
        Intrinsics.g(object, (String)object2);
        jg.c.k((View)object);
        object = this.getIntent();
        Object object3 = "list";
        boolean n82 = ((Intent)object).hasExtra((String)object3);
        String string2 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.publish.api.PhotoEntity>";
        if (n82) {
            object = this.getIntent().getSerializableExtra((String)object3);
            Intrinsics.f(object, string2);
            object = TypeIntrinsics.c(object);
        } else {
            object = n.b.a().e();
        }
        this.a = object;
        object = this.getIntent();
        object3 = "select";
        boolean bl = ((Intent)object).hasExtra((String)object3);
        if (bl) {
            object = this.getIntent().getSerializableExtra((String)object3);
            Intrinsics.f(object, string2);
            this.b = object = TypeIntrinsics.c(object);
        }
        object = this.getIntent();
        boolean bl2 = true;
        this.d = n9 = ((Intent)object).getIntExtra("from", bl2 ? 1 : 0);
        this.e = n8 = this.getIntent().getIntExtra("key_list", bl2 ? 1 : 0);
        object = this.getIntent();
        int n10 = ((Intent)object).getIntExtra("index", 0);
        Object object4 = this.a;
        this.c = object3 = new o0((List)object4);
        object3 = ((hp.c)this.getMViewBinding()).n;
        object4 = this.c;
        ((ViewPager)object3).setAdapter((PagerAdapter)object4);
        object3 = ((hp.c)this.getMViewBinding()).f;
        Intrinsics.g(object3, (String)object2);
        jg.c.g((View)object3);
        object2 = ((hp.c)this.getMViewBinding()).n;
        object3 = new GalleryActivity$b(this);
        ((ViewPager)object2).addOnPageChangeListener((ViewPager$h)object3);
        object2 = ((hp.c)this.getMViewBinding()).n;
        ((ViewPager)object2).setCurrentItem(n10);
        int n11 = this.d;
        object3 = "llSelect";
        object4 = "bottomGroup";
        String string3 = "ivDelete";
        int n12 = 2;
        if (n12 == n11) {
            ((hp.c)this.getMViewBinding()).k.getVisibility();
            object2 = ((hp.c)this.getMViewBinding()).h;
            Intrinsics.g(object2, string3);
            jg.c.k((View)object2);
            object2 = ((hp.c)this.getMViewBinding()).i;
            Intrinsics.g(object2, (String)object3);
            jg.c.g((View)object2);
            object2 = ((hp.c)this.getMViewBinding()).b;
            Intrinsics.g(object2, (String)object4);
            jg.c.g((View)object2);
            object2 = ((hp.c)this.getMViewBinding()).h;
            object3 = new e0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        } else {
            n12 = 4;
            if (n12 == n11) {
                ((hp.c)this.getMViewBinding()).k.getVisibility();
                object2 = ((hp.c)this.getMViewBinding()).h;
                Intrinsics.g(object2, string3);
                jg.c.g((View)object2);
                object2 = ((hp.c)this.getMViewBinding()).i;
                Intrinsics.g(object2, (String)object3);
                jg.c.g((View)object2);
                object2 = ((hp.c)this.getMViewBinding()).b;
                Intrinsics.g(object2, (String)object4);
                jg.c.g((View)object2);
            } else {
                this.j0();
                object2 = ((hp.c)this.getMViewBinding()).b;
                Intrinsics.g(object2, (String)object4);
                jg.c.k((View)object2);
                object2 = ((hp.c)this.getMViewBinding()).k;
                object3 = "tvNum";
                Intrinsics.g(object2, (String)object3);
                jg.c.g((View)object2);
                object2 = ((hp.c)this.getMViewBinding()).h;
                Intrinsics.g(object2, string3);
                jg.c.g((View)object2);
            }
        }
        this.k0(n10);
        object = this.getLogViewConfig();
        if (object != null) {
            ((b)object).k(bl2);
        }
    }

    private static final void s0(GalleryActivity galleryActivity, View object) {
        object = ((hp.c)galleryActivity.getMViewBinding()).n;
        int n8 = ((ViewPager)object).getCurrentItem();
        Object object2 = galleryActivity.a;
        int n9 = object2.isEmpty();
        if (n9 != 0) {
            return;
        }
        object2 = galleryActivity.a;
        n9 = object2.size();
        if (n8 > n9) {
            return;
        }
        object2 = galleryActivity.a;
        object = (PhotoEntity)object2.get(n8);
        try {
            galleryActivity.w0((PhotoEntity)object);
        }
        catch (Exception exception) {
            object = lg.a.a;
            String string2 = exception.getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("ext:");
            ((StringBuilder)object2).append(string2);
            string2 = ((StringBuilder)object2).toString();
            n9 = 2;
            a$a.g((a$a)object, string2, false, n9, null);
        }
    }

    private final void t0(PhotoEntity object, boolean bl) {
        boolean bl2 = ((PhotoEntity)object).getEnableSelect();
        if (bl2) {
            this.x0((PhotoEntity)object);
            ((PhotoEntity)object).setEnableSelect(false);
            object = ((hp.c)this.getMViewBinding()).l;
            String string2 = "";
            ((TextView)object).setText(string2);
            object = ((hp.c)this.getMViewBinding()).l;
            int n8 = R$drawable.ic_select_number_bro;
            ((View)object).setBackgroundResource(n8);
        }
    }

    private final boolean u0() {
        int n8;
        List list2 = this.b;
        int n9 = list2.size();
        if (n9 >= (n8 = this.e)) {
            n9 = 1;
        } else {
            n9 = 0;
            list2 = null;
        }
        return n9 != 0;
    }

    private final void v0(PhotoEntity object) {
        String string2 = null;
        int n8 = 1;
        boolean bl = this.u0();
        if (bl) {
            boolean bl2 = ((PhotoEntity)object).getEnableSelect();
            if (!bl2) {
                object = h.a;
                int n9 = R$string.add_img_max_tips;
                Integer n10 = this.e;
                Object[] objectArray = new Object[n8];
                objectArray[0] = n10;
                string2 = this.getString(n9, objectArray);
                ((h)object).l(string2);
                return;
            }
            this.t0((PhotoEntity)object, n8 != 0);
            return;
        }
        boolean bl3 = ((PhotoEntity)object).getEnableSelect();
        if (bl3) {
            this.t0((PhotoEntity)object, false);
        } else {
            this.l0((PhotoEntity)object);
        }
    }

    private final void w0(PhotoEntity object) {
        boolean bl = ((PhotoEntity)object).getEnableSelect();
        if (bl) {
            boolean bl2;
            Object object2 = ((Iterable)this.a).iterator();
            Object object3 = null;
            int n8 = 0;
            int n9 = 0;
            while (bl2 = object2.hasNext()) {
                String string2;
                String string3;
                boolean bl3;
                Object object4 = object2.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if (bl3 = TextUtils.equals(string3 = ((PhotoEntity)(object4 = (PhotoEntity)object4)).getLocalPath(), string2 = ((PhotoEntity)object).getLocalPath())) {
                    n9 = n8;
                    object3 = object4;
                }
                n8 = n10;
            }
            if (object3 == null) {
                return;
            }
            this.a.remove(object3);
            object2 = this.c;
            if (object2 != null) {
                object3 = this.a;
                ((o0)object2).c((List)object3);
            }
            this.x0((PhotoEntity)object);
            object = this.a;
            int n11 = object.isEmpty();
            if (n11 != 0) {
                this.z0();
                this.finish();
                return;
            }
            object = ((hp.c)this.getMViewBinding()).n;
            object2 = "vp";
            Intrinsics.g(object, (String)object2);
            n11 = ((ViewGroup)object).getChildCount();
            if (n9 > n11) {
                object = ((hp.c)this.getMViewBinding()).n;
                ((ViewPager)object).setCurrentItem(0, false);
            } else {
                object = ((hp.c)this.getMViewBinding()).n;
                ((ViewPager)object).setCurrentItem(n9, false);
            }
            this.k0(n9);
        }
    }

    private final void x0(PhotoEntity object) {
        boolean bl;
        Iterator iterator = ((Iterable)this.b).iterator();
        PhotoEntity photoEntity = null;
        while (bl = iterator.hasNext()) {
            String string2;
            PhotoEntity photoEntity2 = (PhotoEntity)iterator.next();
            String string3 = photoEntity2.getLocalPath();
            boolean bl2 = TextUtils.equals(string3, string2 = ((PhotoEntity)object).getLocalPath());
            if (!bl2) continue;
            photoEntity2.setEnableSelect(false);
            photoEntity = photoEntity2;
        }
        if (photoEntity != null) {
            object = this.b;
            object.remove(photoEntity);
        }
        this.z0();
        this.j0();
    }

    private final void y0(PhotoEntity object) {
        Object object2 = new ArrayList();
        object2.add(object);
        BigImageBean bigImageBean = new BigImageBean();
        int n8 = this.d;
        Object object3 = n8;
        bigImageBean.setFrom((Integer)object3);
        bigImageBean.setSelect((List)object2);
        boolean n9 = ((PhotoEntity)object).getEnableSelect();
        object3 = "getName(...)";
        Class<BigImageBean> clazz = BigImageBean.class;
        Class<FlowEventBus> clazz2 = FlowEventBus.class;
        long l8 = 0L;
        if (n9) {
            boolean bl = false;
            ((PhotoEntity)object).setEnableSelect(false);
            int n10 = 2;
            object = n10;
            bigImageBean.setOperator((Integer)object);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(clazz2);
            object2 = clazz.getName();
            Intrinsics.g(object2, (String)object3);
            ((FlowEventBus)object).postEvent((String)object2, bigImageBean, l8);
        } else {
            int n11 = 1;
            ((PhotoEntity)object).setEnableSelect(n11 != 0);
            object = n11;
            bigImageBean.setOperator((Integer)object);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(clazz2);
            object2 = clazz.getName();
            Intrinsics.g(object2, (String)object3);
            ((FlowEventBus)object).postEvent((String)object2, bigImageBean, l8);
            this.finish();
        }
    }

    private final void z0() {
        BigImageBean bigImageBean = new BigImageBean();
        Object object = this.d;
        bigImageBean.setFrom((Integer)object);
        object = this.b;
        bigImageBean.setSelect((List)object);
        object = 1;
        bigImageBean.setOperator((Integer)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = BigImageBean.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object).postEvent(string2, bigImageBean, 0L);
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hp.c n0() {
        hp.c c9 = hp.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public b newLogViewConfig() {
        b b9 = new b("gallery_page", false, 2, null);
        return b9;
    }

    public void onBackPressed() {
        super.onBackPressed();
        this.z0();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
        this.initData();
    }

    protected void onDestroy() {
        super.onDestroy();
        ProgressBar progressBar = ((hp.c)this.getMViewBinding()).f;
        Intrinsics.g(progressBar, "clipLoading");
        jg.c.g(progressBar);
    }
}

