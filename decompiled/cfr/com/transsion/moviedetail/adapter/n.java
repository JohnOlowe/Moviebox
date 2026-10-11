/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.m;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import oh.b;

public final class n
extends BaseQuickAdapter {
    private final String F;
    private final String G;
    private final List H;
    private final Integer I;
    private final boolean J;
    private VipInfo K;
    private Subject L;

    public n(String object, String string2, List list2, Integer n8) {
        int n9;
        Intrinsics.h(object, "title");
        String string3 = "list";
        Intrinsics.h(list2, string3);
        int n10 = R$layout.adapter_resource_detector_collection_layout;
        super(n10, list2);
        this.F = object;
        this.G = string2;
        this.H = list2;
        this.I = n8;
        object = SubjectType.AUDIO;
        int n11 = ((SubjectType)((Object)object)).getValue();
        if (n8 != null && (n9 = n8.intValue()) == n11) {
            n11 = 1;
        } else {
            n11 = 0;
            object = null;
        }
        this.J = n11;
    }

    public static /* synthetic */ Unit B1(n n8, AddToDownloadEvent addToDownloadEvent) {
        return n.K1(n8, addToDownloadEvent);
    }

    private final String D1(int n8) {
        String string2;
        int n9 = 10;
        if (n8 >= n9) {
            string2 = String.valueOf(n8);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "0";
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    private final String H1(int n8) {
        String string2;
        boolean bl = this.J;
        if (bl) {
            string2 = this.D1(n8);
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Chapter ";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
        } else {
            string2 = this.D1(n8);
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "Episode ";
            stringBuilder.append(string4);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    /*
     * Unable to fully structure code
     */
    private final String I1(BaseViewHolder var1_1, DownloadItem var2_3) {
        block19: {
            block20: {
                block18: {
                    var3_4 = var2_3.getEp();
                    var4_5 = 0;
                    var5_6 = "";
                    if (var3_4 > 0 || (var3_4 = var2_3.getSe()) > 0) break block18;
                    var1_1 = var2_3.getEpse();
                    if (var1_1 != null) {
                        var3_4 = var1_1.intValue();
                    } else {
                        var3_4 = 0;
                        var1_1 = null;
                    }
                    if (var3_4 > 0) {
                        var1_1 = var2_3.getEpse();
                        if (var1_1 != null) {
                            var4_5 = var1_1.intValue();
                        }
                        var5_6 = this.H1(var4_5);
                    }
                    break block19;
                }
                var1_1 = Result.Companion;
                var6_8 = "00";
                var1_1 = new DecimalFormat((String)var6_8);
                var7_9 = var2_3.getEp();
                var6_8 = var7_9;
                var1_1 = var1_1.format(var6_8);
                var6_8 = "format(...)";
                Intrinsics.g(var1_1, (String)var6_8);
                var5_6 = Unit.a;
                var5_6 = Result.constructor-impl(var5_6);
                return var5_6;
                ** finally { 
lbl36:
                // 1 sources

                break block20;
                catch (Throwable var1_2) {
                    var8_10 = var5_6;
                    var5_6 = var1_2;
                    var1_1 = var8_10;
                }
            }
            var6_8 = Result.Companion;
            var5_6 = Result.constructor-impl(ResultKt.a((Throwable)var5_6));
            var5_6 = Result.exceptionOrNull-impl(var5_6);
            if (var5_6 == null) {
                var5_6 = var1_1;
            } else {
                var1_1 = var2_3.getEpse();
                if (var1_1 != null) {
                    var4_5 = var1_1.intValue();
                }
                var5_6 = this.H1(var4_5);
            }
        }
        return var5_6;
    }

    private final void J1() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        m m8 = new m(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, m8);
    }

    private static final Unit K1(n object, AddToDownloadEvent addToDownloadEvent) {
        block16: {
            String string2;
            int n8;
            Object object2;
            block15: {
                Intrinsics.h(addToDownloadEvent, "value");
                object2 = ((BaseQuickAdapter)object).getData();
                object2 = object2.iterator();
                n8 = 0;
                string2 = null;
                while (true) {
                    block14: {
                        boolean bl = object2.hasNext();
                        if (!bl) break;
                        Object object3 = object2.next();
                        object3 = (DownloadItem)object3;
                        String string3 = addToDownloadEvent.getResourceId();
                        boolean bl2 = TextUtils.isEmpty(string3);
                        if (bl2) break block14;
                        object3 = ((DownloadItem)object3).getResourceId();
                        string3 = addToDownloadEvent.getResourceId();
                        bl = TextUtils.equals((CharSequence)object3, string3);
                        if (bl) break block15;
                    }
                    ++n8;
                }
                n8 = -1;
            }
            if (n8 < 0) break block16;
            try {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
            catch (Exception exception) {
                object = a.a;
                int n9 = 2;
                object2 = null;
                string2 = " callback change data fail";
                a$a.g((a$a)object, string2, false, n9, null);
            }
        }
        return Unit.a;
    }

    protected void C1(BaseViewHolder object, DownloadItem serializable) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(serializable, "item");
        Object object2 = a.a;
        int n9 = ((RecyclerView$b0)object).getLayoutPosition();
        Object object3 = ((DownloadItem)serializable).getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResourceDetectorCollectionAdapter ");
        stringBuilder.append(n9);
        stringBuilder.append("  ");
        stringBuilder.append((String)object3);
        String string2 = stringBuilder.toString();
        int n10 = 2;
        stringBuilder = null;
        a$a.g((a$a)object2, string2, false, n10, null);
        int n11 = R$id.group;
        object2 = (Group)((BaseViewHolder)object).getView(n11);
        ((Group)object2).setVisibility(0);
        n11 = R$id.tvAll;
        n9 = 1;
        ((BaseViewHolder)object).setGone(n11, n9 != 0);
        n11 = R$id.tvTitle;
        object3 = this.I1((BaseViewHolder)object, (DownloadItem)serializable);
        ((BaseViewHolder)object).setText(n11, (CharSequence)object3);
        n11 = R$id.tvSize;
        object3 = ((DownloadItem)serializable).getSize();
        long l8 = object3 != null ? (Long)object3 : 0L;
        object3 = b.a(l8, n9);
        ((BaseViewHolder)object).setText(n11, (CharSequence)object3);
        n11 = R$id.innerIvDownload;
        Object object4 = object2 = ((BaseViewHolder)object).getView(n11);
        object4 = (DownloadView)object2;
        String string3 = ((DownloadItem)serializable).getResourceId();
        Boolean bl = Boolean.FALSE;
        int n12 = 16;
        DownloadView.setShowType$default((DownloadView)object4, null, string3, bl, false, 0, n12, null);
        serializable = this.L;
        n11 = 8;
        if (serializable != null && (n8 = ((Subject)serializable).isMusicType()) == n9 || (serializable = this.L) != null && (n8 = (int)(((Subject)serializable).isEduType() ? 1 : 0)) == 0) {
            n8 = R$id.vipIcon;
            object = (AppCompatImageView)((BaseViewHolder)object).getView(n8);
            ((View)object).setVisibility(n11);
        } else {
            serializable = this.K;
            if (serializable != null && (serializable = ((VipInfo)serializable).getRequireMemberType()) != null && (n8 = ((Integer)serializable).intValue()) == n9) {
                n8 = R$id.vipIcon;
                object = (AppCompatImageView)((BaseViewHolder)object).getView(n8);
                ((View)object).setVisibility(0);
            } else {
                n8 = R$id.vipIcon;
                object = (AppCompatImageView)((BaseViewHolder)object).getView(n8);
                ((View)object).setVisibility(n11);
            }
        }
    }

    public final String E1() {
        return this.G;
    }

    public final List F1() {
        return this.H;
    }

    public final String G1() {
        return this.F;
    }

    public final void L1(Subject subject) {
        this.L = subject;
    }

    public final void M1(VipInfo vipInfo) {
        this.K = vipInfo;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.J1();
    }
}

