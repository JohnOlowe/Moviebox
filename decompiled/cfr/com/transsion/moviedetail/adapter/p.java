/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.o;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import oh.b;

public final class p
extends BaseQuickAdapter {
    private String F;
    private Subject G;
    private DownloadView H;
    private VipInfo I;

    public p(Subject subject, List list2) {
        int n8 = R$layout.adapter_resource_detector_alone_layout;
        super(n8, list2);
        this.G = subject;
    }

    public static /* synthetic */ Unit B1(p p8, AddToDownloadEvent addToDownloadEvent) {
        return p.F1(p8, addToDownloadEvent);
    }

    private final void E1() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        o o8 = new o(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, o8);
    }

    private static final Unit F1(p object, AddToDownloadEvent addToDownloadEvent) {
        block13: {
            String string2;
            int n8;
            Object object2;
            block12: {
                Intrinsics.h(addToDownloadEvent, "value");
                object2 = ((BaseQuickAdapter)object).getData();
                object2 = object2.iterator();
                n8 = 0;
                string2 = null;
                while (true) {
                    boolean bl = object2.hasNext();
                    if (!bl) break;
                    Object object3 = object2.next();
                    object3 = (DownloadItem)object3;
                    object3 = ((DownloadItem)object3).getResourceId();
                    String string3 = addToDownloadEvent.getResourceId();
                    bl = TextUtils.equals((CharSequence)object3, string3);
                    if (!bl) {
                        ++n8;
                        continue;
                    }
                    break block12;
                    break;
                }
                n8 = -1;
            }
            if (n8 < 0) break block13;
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
        int n9;
        String string2;
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(serializable, (String)object2);
        int n92 = R$id.tvTitle;
        Object object3 = ((DownloadItem)serializable).getResolution();
        Object object4 = this.G;
        Boolean bl = null;
        object4 = object4 != null ? ((Subject)object4).getTitle() : null;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append(object3);
        ((StringBuilder)object5).append("P ");
        ((StringBuilder)object5).append((String)object4);
        object3 = ((StringBuilder)object5).toString();
        ((BaseViewHolder)object).setText(n92, (CharSequence)object3);
        object2 = ((DownloadItem)serializable).getSize();
        long l8 = 0L;
        long l9 = object2 != null ? (Long)object2 : l8;
        object2 = ((DownloadItem)serializable).getDuration();
        long l10 = object2 != null ? (Long)object2 : l8;
        n92 = 1;
        object5 = b.a(l9, n92);
        long l11 = l10 == l8 ? 0 : (l10 < l8 ? -1 : 1);
        if (l11 > 0) {
            l8 = 1000L;
            object3 = TimeUtilKt.n(l10 *= l8);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(" \u00b7 ");
            ((StringBuilder)object4).append((String)object3);
            object5 = ((StringBuilder)object4).toString();
        }
        l11 = R$id.tvSize;
        ((BaseViewHolder)object).setText((int)l11, (CharSequence)object5);
        l11 = R$id.innerIvDownload;
        this.H = object3 = (DownloadView)((BaseViewHolder)object).getView((int)l11);
        if (object3 != null) {
            object4 = "subjectdetail";
            ((DownloadView)object3).setPageFrom((String)object4);
        }
        this.F = string2 = ((DownloadItem)serializable).getResourceId();
        object5 = this.H;
        if (object5 != null) {
            serializable = this.G;
            if (serializable != null) {
                boolean n82 = ((Subject)serializable).isSeries();
                bl = n82;
            }
            int n10 = 24;
            DownloadView.setShowType$default((DownloadView)object5, null, string2, bl, false, 0, n10, null);
        }
        serializable = this.G;
        l11 = 8;
        if (serializable != null && (n9 = ((Subject)serializable).isMusicType()) == n92 || (serializable = this.G) != null && (n8 = ((Subject)serializable).isEduType()) == n92) {
            int n11 = R$id.vipIcon;
            object = (AppCompatImageView)((BaseViewHolder)object).getView(n11);
            ((View)object).setVisibility((int)l11);
        } else {
            int n12;
            serializable = this.I;
            if (serializable != null && (serializable = ((VipInfo)serializable).getRequireMemberType()) != null && (n12 = ((Integer)serializable).intValue()) == n92) {
                int n13 = R$id.vipIcon;
                object = (AppCompatImageView)((BaseViewHolder)object).getView(n13);
                boolean bl2 = false;
                serializable = null;
                ((View)object).setVisibility(0);
            } else {
                int n14 = R$id.vipIcon;
                object = (AppCompatImageView)((BaseViewHolder)object).getView(n14);
                ((View)object).setVisibility((int)l11);
            }
        }
    }

    public final Subject D1() {
        return this.G;
    }

    public final void G1(Subject subject) {
        this.G = subject;
    }

    public final void H1(VipInfo vipInfo) {
        this.I = vipInfo;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.E1();
    }
}

