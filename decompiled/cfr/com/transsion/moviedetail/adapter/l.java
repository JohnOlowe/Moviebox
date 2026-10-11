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
import com.transsion.moviedetail.adapter.k;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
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

public final class l
extends BaseQuickAdapter {
    private String F;
    private Subject G;
    private DownloadView H;
    private VipInfo I;

    public l(Subject subject, List list2) {
        Intrinsics.h(list2, "list");
        int n8 = R$layout.adapter_resource_detector_alone_layout;
        super(n8, list2);
        this.G = subject;
    }

    public static /* synthetic */ Unit B1(l l8, AddToDownloadEvent addToDownloadEvent) {
        return l.F1(l8, addToDownloadEvent);
    }

    private final void E1() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        k k8 = new k(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, k8);
    }

    private static final Unit F1(l object, AddToDownloadEvent addToDownloadEvent) {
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
                    object3 = (ResourceDetectors)object3;
                    object3 = ((ResourceDetectors)object3).getResourceId();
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

    protected void C1(BaseViewHolder object, ResourceDetectors object2) {
        int n8;
        Object object3;
        StringBuilder stringBuilder;
        String string2;
        int n9;
        Boolean bl;
        int n10;
        Object object4;
        block18: {
            long l8;
            block17: {
                Intrinsics.h(object, "holder");
                object4 = "item";
                Intrinsics.h(object2, (String)object4);
                n10 = R$id.tvTitle;
                Object object5 = this.G;
                bl = null;
                if (object5 != null) {
                    object5 = ((Subject)object5).getTitle();
                } else {
                    n9 = 0;
                    object5 = null;
                }
                ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
                object4 = ((ResourceDetectors)object2).getType();
                l8 = 0L;
                if (object4 != null && (n10 = ((Integer)object4).intValue()) == 0) {
                    object4 = ((ResourceDetectors)object2).getTotalSize();
                    if (object4 != null) {
                        l8 = (Long)object4;
                    }
                } else {
                    object4 = ((ResourceDetectors)object2).getFirstSize();
                    if (object4 != null) {
                        l8 = (Long)object4;
                    }
                }
                object4 = this.G;
                n9 = 1;
                if (object4 == null || (object4 = ((Subject)object4).getDurationSeconds()) == null) break block17;
                n10 = ((Number)object4).intValue();
                int n11 = R$id.tvSize;
                string2 = b.a(l8, n9);
                long l9 = n10;
                long l10 = 1000L;
                object4 = TimeUtilKt.n(l9 *= l10);
                stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                string2 = " \u00b7 ";
                stringBuilder.append(string2);
                stringBuilder.append((String)object4);
                object4 = stringBuilder.toString();
                object4 = ((BaseViewHolder)object).setText(n11, (CharSequence)object4);
                if (object4 != null) break block18;
            }
            n10 = R$id.tvSize;
            object3 = b.a(l8, n9);
            ((BaseViewHolder)object).setText(n10, (CharSequence)object3);
        }
        n10 = R$id.innerIvDownload;
        this.H = object4 = (DownloadView)((BaseViewHolder)object).getView(n10);
        if (object4 != null) {
            object3 = "subjectdetail";
            ((DownloadView)object4).setPageFrom((String)object3);
        }
        this.F = object2 = ((ResourceDetectors)object2).getResourceId();
        object3 = this.H;
        if (object3 != null) {
            object2 = this.G;
            Object object6 = object2 != null ? (object2 = ((Subject)object2).getSubjectId()) : null;
            String string3 = this.F;
            object2 = this.G;
            if (object2 != null) {
                n8 = ((Subject)object2).isSeries() ? 1 : 0;
                bl = n8 != 0;
            }
            string2 = bl;
            int n12 = 24;
            stringBuilder = null;
            DownloadView.setShowType$default((DownloadView)object3, (String)object6, string3, bl, false, 0, n12, null);
        }
        object2 = this.G;
        n10 = 8;
        if (object2 != null && (n8 = ((Subject)object2).isMusicType()) == n9 || (object2 = this.G) != null && (n8 = (int)(((Subject)object2).isEduType() ? 1 : 0)) == n9) {
            n8 = R$id.vipIcon;
            object = (AppCompatImageView)((BaseViewHolder)object).getView(n8);
            ((View)object).setVisibility(n10);
        } else {
            object2 = this.I;
            if (object2 != null && (object2 = ((VipInfo)object2).getRequireMemberType()) != null && (n8 = ((Integer)object2).intValue()) == n9) {
                n8 = R$id.vipIcon;
                object = (AppCompatImageView)((BaseViewHolder)object).getView(n8);
                n8 = 0;
                object2 = null;
                ((View)object).setVisibility(0);
            } else {
                n8 = R$id.vipIcon;
                object = (AppCompatImageView)((BaseViewHolder)object).getView(n8);
                ((View)object).setVisibility(n10);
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

