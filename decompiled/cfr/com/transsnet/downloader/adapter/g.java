/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.adapter.f;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.b0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import oh.b;
import r6.i;

public final class g
extends BaseQuickAdapter
implements i {
    private final int F;
    private String G;
    private Integer H;
    private Boolean I;
    private final Function0 J;
    private String K;
    private com.transsnet.downloader.manager.g L;
    private DownloadBean M;
    private final CopyOnWriteArrayList N;
    private Function2 O;

    public g(int n8, List object, String string2, String string3, Integer n9, Boolean bl, Function0 function0) {
        Intrinsics.h(object, "dataList");
        Intrinsics.h(string2, "page_from");
        Intrinsics.h(function0, "hasMore");
        int n10 = R$layout.item_bottom_dialog_download_ana_group;
        super(n10, (List)object);
        this.F = n8;
        this.G = string3;
        this.H = n9;
        this.I = bl;
        this.J = function0;
        this.K = "";
        Object object2 = new CopyOnWriteArrayList();
        this.N = object2;
        object2 = p.a;
        object = Utils.a();
        this.L = object2 = ((p$a)object2).a((Context)object);
        this.K = string2;
    }

    public /* synthetic */ g(int n8, List list2, String string2, String string3, Integer n9, Boolean bl, Function0 function0, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl2;
        int n11 = n10 & 0x20;
        Boolean bl3 = n11 != 0 ? (bl2 = Boolean.FALSE) : bl;
        this(n8, list2, string2, string3, n9, bl3, function0);
    }

    public static /* synthetic */ void B1(g g9, AppCompatImageView appCompatImageView, DownloadBean downloadBean, View view) {
        g.E1(g9, appCompatImageView, downloadBean, view);
    }

    private static final void E1(g object, AppCompatImageView objectArray, DownloadBean downloadBean, View object2) {
        object2 = ((BaseQuickAdapter)object).h0();
        boolean bl = ((r6.f)object2).r();
        if (bl) {
            return;
        }
        bl = objectArray.isSelected();
        if (!bl) {
            boolean bl2;
            int n8;
            int n9;
            boolean bl3;
            bl = false;
            object2 = null;
            Object object3 = new Object[]{};
            Class<IPremiumApi> clazz = IPremiumApi.class;
            if ((object3 = (IPremiumApi)TheRouter.d(clazz, (Object[])object3)) != null) {
                bl3 = object3.c();
            } else {
                bl3 = false;
                object3 = null;
            }
            Object object4 = ((g)object).H;
            if (object4 != null && (n9 = ((Integer)object4).intValue()) == (n8 = 5) || (object4 = ((g)object).H) != null && (n9 = ((Integer)object4).intValue()) == (n8 = 6)) {
                bl3 = true;
            }
            int n10 = (clazz = (IPremiumApi)TheRouter.d(clazz, (Object[])(object4 = new Object[0]))) != null ? clazz.i() : 3;
            object4 = ((Iterable)((BaseQuickAdapter)object).getData()).iterator();
            n8 = 0;
            while (bl2 = object4.hasNext()) {
                DownloadBean downloadBean2 = (DownloadBean)object4.next();
                boolean bl4 = downloadBean2.isCheck();
                if (!bl4 || (bl2 = downloadBean2.isUnable())) continue;
                ++n8;
            }
            if (!bl3 && n8 >= n10) {
                object = new StringBuilder();
                ((StringBuilder)object).append("Select up to ");
                ((StringBuilder)object).append(n10);
                ((StringBuilder)object).append(" episodes at a time");
                object = ((StringBuilder)object).toString();
                objectArray = new Object[]{};
                ToastUtils.s((String)object, objectArray);
            } else {
                ((g)object).M1((AppCompatImageView)objectArray, downloadBean);
            }
        } else {
            ((g)object).M1((AppCompatImageView)objectArray, downloadBean);
        }
    }

    private final void I1(DownloadBean object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = ((DownloadBean)object).getUrl();
        hashMap.put("url", string2);
        string2 = ((DownloadBean)object).getPostId();
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        hashMap.put("post_id", string2);
        String string3 = this.K;
        hashMap.put("page_from", string3);
        string2 = String.valueOf(this.g0(object));
        hashMap.put("sequence", string2);
        int n8 = ((DownloadBean)object).getType();
        string2 = String.valueOf(n8);
        string3 = "item_type";
        hashMap.put(string3, string2);
        object = ((DownloadBean)object).getName();
        if (object == null) {
            object = object2;
        }
        string2 = "item_title";
        hashMap.put(string2, object);
        object = this.G;
        if (object != null) {
            object2 = object;
        }
        hashMap.put("subject_id", object2);
        object = String.valueOf(this.H);
        hashMap.put("subject_type", object);
    }

    private final void J1(DownloadBean object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = ((DownloadBean)object).getUrl();
        hashMap.put("url", string2);
        string2 = ((DownloadBean)object).getPostId();
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        hashMap.put("post_id", string2);
        String string3 = this.K;
        hashMap.put("page_from", string3);
        string2 = String.valueOf(this.g0(object));
        hashMap.put("sequence", string2);
        int n8 = ((DownloadBean)object).getType();
        string2 = String.valueOf(n8);
        string3 = "item_type";
        hashMap.put(string3, string2);
        object = ((DownloadBean)object).getName();
        if (object == null) {
            object = object2;
        }
        string2 = "item_title";
        hashMap.put(string2, object);
        object = this.G;
        if (object != null) {
            object2 = object;
        }
        hashMap.put("subject_id", object2);
        object = String.valueOf(this.H);
        hashMap.put("subject_type", object);
    }

    private final void M1(AppCompatImageView appCompatImageView, DownloadBean downloadBean) {
        boolean bl = appCompatImageView.isSelected();
        if (bl) {
            bl = false;
            this.C1(downloadBean, false);
            ((View)appCompatImageView).setSelected(false);
        } else {
            bl = true;
            this.C1(downloadBean, bl);
            ((View)appCompatImageView).setSelected(bl);
        }
        bl = appCompatImageView.isSelected();
        downloadBean.setCheck(bl);
        this.O1(appCompatImageView, downloadBean);
        this.H1();
        this.J1(downloadBean);
    }

    private final void O1(AppCompatImageView appCompatImageView, DownloadBean downloadBean) {
        int n8;
        block12: {
            int n9;
            int n10;
            int n11;
            float f9;
            int n12;
            Object object;
            block10: {
                block11: {
                    object = downloadBean.getVipInfo();
                    n12 = 1;
                    f9 = Float.MIN_VALUE;
                    n8 = 0;
                    if (object != null && (object = ((VipInfo)object).getRequireMemberType()) != null && (n11 = ((Integer)object).intValue()) == n12) {
                        n11 = n12;
                    } else {
                        n11 = 0;
                        object = null;
                    }
                    n10 = downloadBean.getSubjectType();
                    n9 = 5;
                    if (n10 == n9 || (n10 = downloadBean.getSubjectType()) == (n9 = 6)) {
                        n11 = 0;
                        object = null;
                    }
                    if (n11 == 0) break block10;
                    n12 = downloadBean.getEp();
                    if (n12 <= 0) break block11;
                    Serializable serializable = downloadBean.getVipInfo();
                    if (serializable != null && (serializable = ((VipInfo)serializable).getFreeEpisodeCount()) != null) {
                        n12 = (Integer)serializable;
                    } else {
                        n12 = 0;
                        serializable = null;
                        f9 = 0.0f;
                    }
                    n10 = downloadBean.getEp();
                    if (n12 >= n10) break block12;
                }
                n8 = n11;
                break block12;
            }
            Object object2 = new Object[0];
            object = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])object2);
            n11 = object != null ? object.t() : 720;
            object2 = b0.a;
            n9 = downloadBean.getResolution();
            String string2 = String.valueOf(n9);
            n10 = ((b0)object2).a(string2);
            if (n10 < n11) {
                n12 = 0;
                Object var10_11 = null;
                f9 = 0.0f;
            }
            n8 = n12;
        }
        int n13 = downloadBean.isCheck();
        if (n13 != 0 && n8 != 0) {
            n13 = R$mipmap.p_v2_ic_download_group_selected;
            appCompatImageView.setImageResource(n13);
        } else {
            n13 = R$drawable.selector_download_group_check;
            appCompatImageView.setImageResource(n13);
        }
    }

    public final void C1(DownloadBean object, boolean bl) {
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        if (bl) {
            Object object3 = this.N;
            bl = ((CopyOnWriteArrayList)object3).contains(object);
            if (!bl) {
                object2 = a.a;
                object3 = ((DownloadBean)object).getEpName();
                CharSequence charSequence = new StringBuilder();
                charSequence.append("==add, epName:");
                charSequence.append((String)object3);
                String string2 = charSequence.toString();
                int n8 = 4;
                charSequence = "DownloadReDete ";
                a$a.f((a$a)object2, (String)charSequence, string2, false, n8, null);
                object3 = this.N;
                ((CopyOnWriteArrayList)object3).add(object);
            } else {
                object2 = a.a;
                object = ((DownloadBean)object).getEpName();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("==add contains, epName:");
                ((StringBuilder)object3).append((String)object);
                String string3 = ((StringBuilder)object3).toString();
                int n9 = 4;
                String string4 = "DownloadReDete ";
                a$a.f((a$a)object2, string4, string3, false, n9, null);
            }
        } else {
            a$a a$a = a.a;
            Object object4 = ((DownloadBean)object).getEpName();
            object2 = new StringBuilder();
            String string5 = "==remove, epName:";
            ((StringBuilder)object2).append(string5);
            ((StringBuilder)object2).append((String)object4);
            String string6 = ((StringBuilder)object2).toString();
            int n10 = 4;
            String string7 = "DownloadReDete ";
            a$a.f(a$a, string7, string6, false, n10, null);
            object4 = this.N;
            ((CopyOnWriteArrayList)object4).remove(object);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    protected void D1(BaseViewHolder var1_1, DownloadBean var2_2) {
        Intrinsics.h(var1_1, "holder");
        Intrinsics.h(var2_2, "item");
        var3_3 = this.H;
        var4_4 = SubjectType.TV;
        var5_5 = var4_4.getValue();
        if (var3_3 != null && (var6_6 = var3_3.intValue()) == var5_5) ** GOTO lbl-1000
        var3_3 = this.H;
        var4_4 = SubjectType.EDUCATION;
        var5_5 = var4_4.getValue();
        if (var3_3 == null || (var6_6 = var3_3.intValue()) != var5_5) {
            var6_6 = R$id.tv_title;
            var4_4 = var2_2.getTitleName();
            var1_1.setText(var6_6, (CharSequence)var4_4);
            var6_6 = R$id.tv_ep;
            var4_4 = var2_2.getEpName();
            var7_7 = new StringBuilder();
            var8_8 = " ";
            var7_7.append(var8_8);
            var7_7.append((String)var4_4);
            var4_4 = var7_7.toString();
            var1_1.setText(var6_6, (CharSequence)var4_4);
        } else lbl-1000:
        // 2 sources

        {
            var6_6 = R$id.tv_title;
            var5_5 = (int)((Boolean)this.J.invoke()).booleanValue();
            var4_4 = var2_2.getEpTitleName((boolean)var5_5);
            var1_1.setText(var6_6, (CharSequence)var4_4);
        }
        var3_3 = var2_2.getSizeFormat();
        var6_6 = (int)TextUtils.isEmpty((CharSequence)var3_3);
        var5_5 = 1;
        if (var6_6 != 0) {
            var3_3 = var2_2.getSize();
            if (var3_3 != null) {
                var9_9 = var3_3.longValue();
                var3_3 = b.a(var9_9, var5_5);
            } else {
                var6_6 = 0;
                var3_3 = null;
            }
        } else {
            var3_3 = var2_2.getSizeFormat();
        }
        var11_10 = R$id.tv_size;
        var1_1.setText((int)var11_10, (CharSequence)var3_3);
        var6_6 = (int)var2_2.getCanPlay();
        var9_9 = 0L;
        if (var6_6 != 0) {
            var3_3 = var2_2.getDuration();
            if (var3_3 != null) {
                var9_9 = var3_3.longValue();
            }
        } else {
            var3_3 = var2_2.getDuration();
            if (var3_3 != null) {
                var9_9 = var3_3.longValue();
            }
            var6_6 = 1000;
            var12_11 = var6_6;
            var9_9 *= var12_11;
        }
        var6_6 = R$id.tv_time;
        var7_7 = TimeUtilKt.n(var9_9);
        var1_1.setText(var6_6, (CharSequence)var7_7);
        var6_6 = R$id.iv_check;
        var3_3 = (AppCompatImageView)var1_1.getView(var6_6);
        var11_10 = var2_2.isUnable();
        var14_12 = 0;
        var8_8 = null;
        if (var11_10) {
            var11_10 = R$drawable.selector_download_group_check;
            var3_3.setImageResource((int)var11_10);
            var7_7 = var1_1.itemView;
            var7_7.setClickable(false);
            var3_3.setSelected(false);
            var3_3.setEnabled(false);
        } else {
            var3_3.setEnabled((boolean)var5_5);
            var11_10 = var2_2.isCheck();
            var3_3.setSelected(var11_10);
            this.O1((AppCompatImageView)var3_3, var2_2);
            var7_7 = var1_1.itemView;
            var15_13 = new f(this, (AppCompatImageView)var3_3, var2_2);
            var7_7.setOnClickListener(var15_13);
        }
        var6_6 = R$id.ivPremium;
        var1_1 = (ImageView)var1_1.getView(var6_6);
        var3_3 = var2_2.getVipInfo();
        if (var3_3 != null && (var3_3 = var3_3.getRequireMemberType()) != null && (var6_6 = var3_3.intValue()) == var5_5) {
            var6_6 = var2_2.getEp();
            var4_4 = var2_2.getVipInfo();
            if (var4_4 != null && (var4_4 = var4_4.getFreeEpisodeCount()) != null) {
                var14_12 = var4_4.intValue();
            }
            if (var6_6 > var14_12) {
                c.k((View)var1_1);
            } else {
                c.g((View)var1_1);
            }
        } else {
            c.g((View)var1_1);
        }
        this.I1(var2_2);
    }

    public final CopyOnWriteArrayList F1() {
        return this.N;
    }

    public final DownloadBean G1() {
        return this.M;
    }

    public final void H1() {
        Comparable<Boolean> comparable;
        Object object;
        boolean bl;
        long l8;
        Object object2 = this.N.iterator();
        long l9 = l8 = 0L;
        while (bl = object2.hasNext()) {
            object = (DownloadBean)object2.next();
            boolean bl2 = ((DownloadBean)object).isUnable();
            if (bl2) continue;
            long l10 = (object = ((DownloadBean)object).getSize()) != null ? (Long)object : l8;
            l9 += l10;
        }
        object2 = this.O;
        if (object2 != null) {
            Long l11 = l9;
            comparable = Boolean.FALSE;
            object2.invoke(l11, comparable);
        }
        object = a.a;
        int n8 = this.N.size();
        int n9 = this.getData().size();
        comparable = new Comparable<Boolean>();
        ((StringBuilder)comparable).append("onItemSelect, totalSize = ");
        ((StringBuilder)comparable).append(l9);
        ((StringBuilder)comparable).append(", checkList.size = ");
        ((StringBuilder)comparable).append(n8);
        ((StringBuilder)comparable).append(", itemCount = ");
        ((StringBuilder)comparable).append(n9);
        String string2 = ((StringBuilder)comparable).toString();
        a$a.f((a$a)object, "downloadAna", string2, false, 4, null);
    }

    public final void K1() {
        this.N.clear();
    }

    public final void L1(DownloadBean downloadBean) {
        this.M = downloadBean;
    }

    public final void N1(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.O = function2;
    }

    public final void P1(String string2) {
        Intrinsics.h(string2, "newSubjectId");
        this.G = string2;
    }
}

