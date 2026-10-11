/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder;
import com.transsion.home.adapter.suboperate.provider.l;
import com.transsion.home.adapter.suboperate.provider.m;
import com.transsion.home.adapter.suboperate.provider.n;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.Arrays;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rl.h;

public final class SubFeedsEducationProvider
extends BaseItemProvider {
    private final int e;
    private final int f;

    public SubFeedsEducationProvider(int n8) {
        this.e = n8;
        this.f = n8 = y.e();
    }

    public static /* synthetic */ Unit A(Subject subject, boolean bl, boolean bl2, long l8) {
        return SubFeedsEducationProvider.C(subject, bl, bl2, l8);
    }

    private static final Unit C(Subject subject, boolean bl, boolean bl2, long l8) {
        subject.setLoadCoverSuccess(bl);
        subject.setCoverCache(bl2);
        subject.setLoadCoverDuration(l8);
        return Unit.a;
    }

    private static final void D(OperateItem operateItem, SubFeedsEducationProvider subFeedsEducationProvider, View object) {
        object = operateItem.getFeedsSubject();
        if (object != null) {
            h.f((Subject)object, "opt_sub_feeds");
            Object object2 = subFeedsEducationProvider.g();
            int n8 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? object2.indexOf(operateItem) : -1;
            object2 = null;
            subFeedsEducationProvider.G(n8, (Subject)object, false);
        }
    }

    private static final void E(OperateItem object, Subject subject, SubFeedsEducationProvider subFeedsEducationProvider, View object2) {
        object2 = CourseManager.a;
        object = ((OperateItem)object).getFeedsSubject();
        CourseManager.v((CourseManager)object2, (Subject)object, null, 2, null);
        object = SubTabFragment.u;
        int n8 = subFeedsEducationProvider.e;
        object = ((SubTabFragment$a)object).a(n8);
        wk.a.b(subject, (String)object, "opt_feeds");
    }

    private final String F(int n8) {
        int n9 = n8 / 3600;
        int n10 = n8 % 3600 / 60;
        Integer n11 = n9;
        Integer n12 = n10;
        Object object = Integer.valueOf(n8 %= 60);
        int n13 = 3;
        Object[] objectArray = new Object[n13];
        objectArray[0] = n11;
        objectArray[1] = n12;
        objectArray[2] = object;
        object = Arrays.copyOf(objectArray, n13);
        object = String.format("%02d:%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    private final void G(int n8, Subject object, boolean bl) {
        int n9;
        HashMap<Object, CharSequence> hashMap = new HashMap<Object, CharSequence>();
        Object object2 = bl ? "browse_feeds_item" : "click_feeds_item";
        String string2 = "event_type";
        hashMap.put(string2, (CharSequence)object2);
        Object object3 = String.valueOf(n8);
        hashMap.put("sequence", (CharSequence)object3);
        hashMap.put("item_type", "rec");
        object3 = ((Subject)object).getOps();
        object2 = "";
        if (object3 == null) {
            object3 = object2;
        }
        string2 = "ops";
        hashMap.put(string2, (CharSequence)object3);
        object3 = ((Subject)object).getSubjectId();
        if (object3 != null) {
            object2 = object3;
        }
        object3 = "subject_id";
        hashMap.put(object3, (CharSequence)object2);
        n8 = ((Subject)object).getBuiltIn() ? 1 : 0;
        object3 = n8 != 0 ? "1" : "0";
        hashMap.put("builtin", (CharSequence)object3);
        n8 = this.e;
        object3 = String.valueOf(n8);
        hashMap.put("tabId", (CharSequence)object3);
        object3 = new StringBuilder();
        object2 = ((Subject)object).getExplains();
        if (object2 != null) {
            object2 = ((Iterable)object2).iterator();
            while ((n9 = object2.hasNext()) != 0) {
                string2 = ((ExplainBean)object2.next()).getType();
                ((StringBuilder)object3).append(string2);
                string2 = ",";
                ((StringBuilder)object3).append(string2);
            }
        }
        object3 = ((StringBuilder)object3).toString();
        Intrinsics.g(object3, "toString(...)");
        int n10 = 1;
        object2 = new char[n10];
        n9 = 44;
        object2[0] = n9;
        object3 = StringsKt.r1((String)object3, (char[])object2);
        object2 = "rec_explain_type";
        hashMap.put(object2, (CharSequence)object3);
        b.e((Subject)object, hashMap);
        if (bl) {
            object3 = com.transsion.baselib.helper.a.a;
            object = SubTabFragment.u;
            int n11 = this.e;
            object = ((SubTabFragment$a)object).a(n11);
            ((com.transsion.baselib.helper.a)object3).e((String)object, hashMap);
        } else {
            object3 = com.transsion.baselib.helper.a.a;
            object = SubTabFragment.u;
            int n12 = this.e;
            object = ((SubTabFragment$a)object).a(n12);
            ((com.transsion.baselib.helper.a)object3).f((String)object, hashMap);
        }
    }

    public static /* synthetic */ void y(OperateItem operateItem, Subject subject, SubFeedsEducationProvider subFeedsEducationProvider, View view) {
        SubFeedsEducationProvider.E(operateItem, subject, subFeedsEducationProvider, view);
    }

    public static /* synthetic */ void z(OperateItem operateItem, SubFeedsEducationProvider subFeedsEducationProvider, View view) {
        SubFeedsEducationProvider.D(operateItem, subFeedsEducationProvider, view);
    }

    public void B(BaseViewHolder object, OperateItem operateItem) {
        int n8;
        Object object2;
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(operateItem, (String)object3);
        boolean bl = object instanceof SubFeedsEducationProvider$MyViewHolder;
        if (bl) {
            object3 = object;
            object3 = (SubFeedsEducationProvider$MyViewHolder)object;
            ((SubFeedsEducationProvider$MyViewHolder)object3).i(operateItem);
        }
        if ((object3 = operateItem.getFeedsSubject()) != null && (object2 = ((Subject)object3).getSubjectId()) != null && (n8 = object2.length()) != 0) {
            int n9;
            Object object4;
            Object object5;
            n8 = R$id.iv_cover;
            object2 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
            if (object2 != null) {
                object5 = ej.f.a;
                object4 = ((View)object2).getContext();
                Intrinsics.g(object4, "getContext(...)");
                object5 = ((f$a)object5).m((Context)object4);
                object4 = ((Subject)object3).getCover();
                Object object6 = "";
                if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                    object4 = object6;
                }
                object5 = ((f$b)object5).g((String)object4);
                object4 = ((Subject)object3).getCover();
                if (object4 != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
                    object6 = object4;
                }
                object5 = ((f$b)object5).l((String)object6);
                int n10 = R$color.skeleton;
                object5 = ((f$b)object5).i(n10);
                n10 = this.f;
                object5 = ((f$b)object5).m(n10);
                object4 = new l((Subject)object3);
                object5 = ((f$b)object5).b((Function3)object4);
                ((f$b)object5).d((ImageView)object2);
            }
            n8 = R$id.tv_subject;
            object5 = ((Subject)object3).getTitle();
            ((BaseViewHolder)object).setText(n8, (CharSequence)object5);
            n8 = R$id.tv_subject_year;
            object5 = a.b(this.k(), (Subject)object3);
            ((BaseViewHolder)object).setText(n8, (CharSequence)object5);
            n8 = R$id.tv_duration;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            c.k((View)object2);
            object5 = ((Subject)object3).getDurationSeconds();
            if (object5 != null) {
                n9 = (Integer)object5;
            } else {
                n9 = 0;
                object5 = null;
            }
            object5 = this.F(n9);
            ((TextView)object2).setText((CharSequence)object5);
            object2 = ((RecyclerView$b0)object).itemView;
            object5 = new m(operateItem, this);
            ((View)object2).setOnClickListener((View.OnClickListener)object5);
            n8 = R$id.ll_download;
            object2 = (DownloadView)((BaseViewHolder)object).getViewOrNull(n8);
            if (object2 != null) {
                object5 = ((Subject)object3).getHasResource();
                n9 = Intrinsics.c(object5, object4 = Boolean.TRUE) ? 1 : 0;
                if (n9) {
                    c.k((View)object2);
                } else {
                    c.g((View)object2);
                }
                object5 = new n(operateItem, (Subject)object3, this);
                ((View)object2).setOnClickListener((View.OnClickListener)object5);
            }
            object2 = operateItem.getFeedsSubject();
            n9 = 1;
            if (object2 != null && (object2 = ((Subject)object2).getSeenStatus()) != null && (n8 = ((Integer)object2).intValue()) == n9) {
                n8 = R$id.ll_download;
                if ((object = (DownloadView)((BaseViewHolder)object).getViewOrNull(n8)) != null) {
                    ((DownloadView)object).setCourseAdded();
                }
            } else {
                n8 = R$id.ll_download;
                if ((object = (DownloadView)((BaseViewHolder)object).getViewOrNull(n8)) != null) {
                    ((DownloadView)object).setAddCourse();
                }
            }
            int n11 = (object = this.g()) != null && (object = ((BaseQuickAdapter)object).getData()) != null ? object.indexOf(operateItem) : -1;
            this.G(n11, (Subject)object3, n9 != 0);
        }
    }

    public int l() {
        return PostItemType.EDUCATION_SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_subject_education;
    }

    public BaseViewHolder r(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        int n9 = this.e;
        int n10 = this.m();
        view = s6.a.a(view, n10);
        SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder = new SubFeedsEducationProvider$MyViewHolder(n9, view);
        return subFeedsEducationProvider$MyViewHolder;
    }

    public void t(BaseViewHolder baseViewHolder) {
        String string2 = "holder";
        Intrinsics.h(baseViewHolder, string2);
        super.t(baseViewHolder);
        boolean bl = baseViewHolder instanceof SubFeedsEducationProvider$MyViewHolder;
        if (bl) {
            baseViewHolder = (SubFeedsEducationProvider$MyViewHolder)baseViewHolder;
            ((SubFeedsEducationProvider$MyViewHolder)baseViewHolder).h();
        }
    }

    public void u(BaseViewHolder baseViewHolder) {
        String string2 = "holder";
        Intrinsics.h(baseViewHolder, string2);
        super.u(baseViewHolder);
        boolean bl = baseViewHolder instanceof SubFeedsEducationProvider$MyViewHolder;
        if (bl) {
            baseViewHolder = (SubFeedsEducationProvider$MyViewHolder)baseViewHolder;
            ((SubFeedsEducationProvider$MyViewHolder)baseViewHolder).j();
        }
    }
}

