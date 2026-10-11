/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.request.BaseRequestOptions;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.g;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.view.v1;
import com.transsion.postdetail.ui.view.w1;
import com.transsion.postdetail.ui.view.x1;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f;
import ej.f$a;
import ej.f$b;
import hg.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class PublishDetailSubjectView
extends ConstraintLayout {
    private Function0 a;
    private String b;
    private ConstraintLayout c;
    private DownloadView d;
    private AppCompatTextView e;
    private AppCompatTextView f;
    private AppCompatImageView g;
    private AppCompatImageView h;
    private PostSubjectItem i;

    public PublishDetailSubjectView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PublishDetailSubjectView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PublishDetailSubjectView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        int n9 = R$layout.view_publish_detail_subject_layout;
        View.inflate(context, n9, this);
        this.n();
        this.k();
    }

    public static /* synthetic */ Unit h(PublishDetailSubjectView publishDetailSubjectView, AddToDownloadEvent addToDownloadEvent) {
        return PublishDetailSubjectView.p(publishDetailSubjectView, addToDownloadEvent);
    }

    public static /* synthetic */ void i(PublishDetailSubjectView publishDetailSubjectView, View view) {
        PublishDetailSubjectView.l(publishDetailSubjectView, view);
    }

    public static /* synthetic */ void j(PublishDetailSubjectView publishDetailSubjectView, View view) {
        PublishDetailSubjectView.m(publishDetailSubjectView, view);
    }

    private final void k() {
        View.OnClickListener onClickListener;
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            onClickListener = new v1(this);
            viewGroup.setOnClickListener(onClickListener);
        }
        if ((viewGroup = this.c) != null) {
            onClickListener = new w1(this);
            viewGroup.setOnClickListener(onClickListener);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void l(PublishDetailSubjectView publishDetailSubjectView, View view) {
        boolean bl;
        int n8;
        Object object = publishDetailSubjectView;
        Object object2 = publishDetailSubjectView.getContext();
        boolean bl2 = object2 instanceof FragmentActivity;
        if (!bl2) return;
        object2 = DownloadManagerApi.j;
        Object object3 = ((DownloadManagerApi$a)object2).a();
        Object object4 = publishDetailSubjectView.i;
        Object object5 = null;
        object4 = object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null ? ((Subject)object4).getSubjectId() : null;
        Object object6 = ((PublishDetailSubjectView)object).i;
        if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null && (object6 = ((Subject)object6).getResourceDetector()) != null) {
            object6 = ((ResourceDetectors)object6).getResourceId();
        } else {
            n8 = 0;
            object6 = null;
        }
        Object object7 = ((PublishDetailSubjectView)object).i;
        if (object7 != null && (object7 = ((PostSubjectItem)object7).getSubject()) != null) {
            bl = ((Subject)object7).isSeries();
        } else {
            bl = false;
            object7 = null;
        }
        int n9 = 8;
        int n10 = 0;
        String string2 = null;
        int n11 = DownloadManagerApi.x0((DownloadManagerApi)object3, (String)object4, (String)object6, bl, false, n9, null);
        if (n11 != 0) {
            object3 = ((PublishDetailSubjectView)object).i;
            if (object3 == null) return;
            if ((object3 = ((PostSubjectItem)object3).getSubject()) == null) return;
            object6 = ((Subject)object3).getSubjectId();
            if (object6 == null) return;
            object4 = ((DownloadManagerApi$a)object2).a();
            object7 = publishDetailSubjectView.getContext();
            Intrinsics.e(object7);
            string2 = ((PublishDetailSubjectView)object).b;
            n10 = 8;
            object5 = null;
            n9 = 0;
            DownloadManagerApi.z0((DownloadManagerApi)object4, (String)object6, (Context)object7, string2, null, n10, null);
            return;
        }
        object3 = ((PublishDetailSubjectView)object).i;
        object4 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null) {
            object3 = ((Subject)object3).getSubjectType();
            object6 = SubjectType.SHORT_TV;
            n8 = ((SubjectType)((Object)object6)).getValue();
            if (object3 != null && (n11 = ((Integer)object3).intValue()) == n8) {
                DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
                object2 = publishDetailSubjectView.getContext();
                Intrinsics.f(object2, (String)object4);
                Object object8 = object2;
                object8 = (FragmentActivity)object2;
                String string3 = ((PublishDetailSubjectView)object).b;
                object2 = ((PublishDetailSubjectView)object).i;
                Object object9 = object2 != null && (object2 = ((PostSubjectItem)object2).getGroup()) != null ? (object2 = ((Group)object2).getGroupId()) : null;
                object2 = ((PublishDetailSubjectView)object).i;
                Object object10 = object2 != null ? (object2 = ((PostSubjectItem)object2).getOps()) : null;
                object = ((PublishDetailSubjectView)object).i;
                if (object != null) {
                    object5 = ((PostSubjectItem)object).getSubject();
                }
                int n12 = 384;
                String string4 = "download_subject";
                boolean bl3 = true;
                DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object8, string3, (String)object9, (String)object10, string4, bl3, (Subject)object5, null, null, n12, null);
                return;
            }
        }
        DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
        object2 = publishDetailSubjectView.getContext();
        Intrinsics.f(object2, (String)object4);
        Object object11 = object2;
        object11 = (FragmentActivity)object2;
        object2 = ((PublishDetailSubjectView)object).i;
        Object object12 = object2 != null ? (object2 = ((PostSubjectItem)object2).getSubject()) : null;
        object2 = ((PublishDetailSubjectView)object).b;
        object3 = ((PublishDetailSubjectView)object).i;
        Object object13 = object3 != null && (object3 = ((PostSubjectItem)object3).getGroup()) != null ? (object3 = ((Group)object3).getGroupId()) : null;
        object3 = ((PublishDetailSubjectView)object).i;
        Object object14 = object3 != null ? (object3 = ((PostSubjectItem)object3).getOps()) : null;
        object3 = ((PublishDetailSubjectView)object).i;
        if (object3 == null || (object3 = ((PostSubjectItem)object3).getSubject()) == null || (object3 = ((Subject)object3).getResourceDetector()) == null || (object3 = ((ResourceDetectors)object3).getResourceLink()) == null) {
            object3 = "";
        }
        Object object15 = object3;
        object = ((PublishDetailSubjectView)object).i;
        if (object != null && (object = ((PostSubjectItem)object).getUser()) != null) {
            object5 = ((User)object).getNickname();
        }
        int n13 = 704;
        DownloadManagerApi.M(downloadManagerApi, (FragmentActivity)object11, (Subject)object12, (String)object2, (String)object13, (String)object14, (String)object15, null, null, (String)object5, false, n13, null);
    }

    private static final void m(PublishDetailSubjectView object, View view) {
        c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 2000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = ((PublishDetailSubjectView)object).a;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private final void n() {
        View view;
        int n8 = R$id.ivGaussianBlur;
        this.h = view = (AppCompatImageView)this.findViewById(n8);
        n8 = R$id.ivCover;
        this.g = view = (AppCompatImageView)this.findViewById(n8);
        n8 = R$id.tvSubjectTitle;
        view = (AppCompatTextView)this.findViewById(n8);
        this.f = view;
        n8 = R$id.tvSubjectYear;
        view = (AppCompatTextView)this.findViewById(n8);
        this.e = view;
        n8 = R$id.llDownload;
        view = (DownloadView)this.findViewById(n8);
        this.d = view;
        n8 = R$id.clSubjectRoot;
        view = (ConstraintLayout)this.findViewById(n8);
        this.c = view;
    }

    private final void o() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        x1 x12 = new x1(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, x12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit p(PublishDetailSubjectView object, AddToDownloadEvent object2) {
        Intrinsics.h(object2, "value");
        try {
            Object object3;
            object2 = ((AddToDownloadEvent)object2).getSubjectId();
            Object object4 = ((PublishDetailSubjectView)object).i;
            if (object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null) {
                object4 = ((Subject)object4).getSubjectId();
            } else {
                boolean bl = false;
                object4 = null;
            }
            boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object4);
            if (!bl) {
                return Unit.a;
            }
            object4 = ((PublishDetailSubjectView)object).d;
            if (object4 == null) return Unit.a;
            object2 = ((PublishDetailSubjectView)object).i;
            Object object5 = object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null ? (object2 = ((Subject)object2).getSubjectId()) : null;
            object2 = ((PublishDetailSubjectView)object).i;
            Object object6 = object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null && (object2 = ((Subject)object2).getResourceDetector()) != null ? (object2 = ((ResourceDetectors)object2).getResourceId()) : null;
            object = ((PublishDetailSubjectView)object).i;
            if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null) {
                boolean bl2 = ((Subject)object).isSeries();
                object3 = object = Boolean.valueOf(bl2);
            } else {
                object3 = null;
            }
            int n8 = 24;
            DownloadView.setShowType$default((DownloadView)object4, (String)object5, (String)object6, (Boolean)object3, false, 0, n8, null);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            boolean bl = false;
            object2 = null;
            int n9 = 2;
            String string2 = " callback change data fail";
            a$a.g((a$a)object, string2, false, n9, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ void showData$default(PublishDetailSubjectView publishDetailSubjectView, PostSubjectItem postSubjectItem, String string2, boolean bl, Function0 function0, int n8, Object object) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            bl = true;
        }
        if ((n8 &= 8) != 0) {
            function0 = null;
        }
        publishDetailSubjectView.showData(postSubjectItem, string2, bl, function0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void showData(PostSubjectItem postSubjectItem, String string2, boolean bl, Function0 function0) {
        int n8;
        int n9;
        Object object;
        int n10;
        boolean bl2;
        int n11;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        float f9;
        int n12;
        Object object6;
        Object object7;
        Object object8;
        PublishDetailSubjectView publishDetailSubjectView;
        block26: {
            block28: {
                Throwable throwable2;
                Object object9;
                block25: {
                    block27: {
                        boolean bl3;
                        block22: {
                            block24: {
                                block23: {
                                    publishDetailSubjectView = this;
                                    object8 = postSubjectItem;
                                    object9 = string2;
                                    Intrinsics.h(postSubjectItem, "postSubjectItem");
                                    Intrinsics.h(string2, "pageName");
                                    this.b = string2;
                                    this.i = postSubjectItem;
                                    object7 = function0;
                                    this.a = function0;
                                    object7 = null;
                                    if (postSubjectItem != null && (object6 = postSubjectItem.getSubject()) != null) {
                                        object6 = ((Subject)object6).getSubjectId();
                                    } else {
                                        bl3 = false;
                                        object6 = null;
                                    }
                                    bl3 = TextUtils.isEmpty((CharSequence)object6);
                                    n12 = 8;
                                    f9 = 1.1E-44f;
                                    if (bl3) {
                                        object8 = publishDetailSubjectView.c;
                                        if (object8 != null) {
                                            ((View)object8).setVisibility(n12);
                                        }
                                        return;
                                    }
                                    object6 = publishDetailSubjectView.i;
                                    object5 = null;
                                    if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null) {
                                        object6 = ((Subject)object6).getHasResource();
                                        object4 = Boolean.FALSE;
                                        bl3 = Intrinsics.c(object6, object4);
                                    } else {
                                        bl3 = false;
                                        object6 = null;
                                    }
                                    if ((bl3 || !bl) && (object6 = publishDetailSubjectView.d) != null) {
                                        ((View)object6).setVisibility(n12);
                                    }
                                    if ((object6 = publishDetailSubjectView.d) != null) {
                                        ((DownloadView)object6).setPageFrom((String)object9);
                                    }
                                    if ((object9 = publishDetailSubjectView.i) == null || (object9 = ((PostSubjectItem)object9).getSubject()) == null) break block26;
                                    object6 = publishDetailSubjectView.h;
                                    n12 = 1109917696;
                                    f9 = 42.0f;
                                    object4 = "";
                                    if (object6 != null) {
                                        object3 = ej.g.a;
                                        object2 = ((Subject)object9).getCover();
                                        if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                                            object2 = object4;
                                        }
                                        n11 = a0.a(f9);
                                        int n13 = 240;
                                        bl2 = true;
                                        boolean bl4 = true;
                                        object3 = ej.g.e((ej.g)object3, (String)object2, n11, bl2, bl4, 0, false, false, 0, n13, null);
                                        object3 = Glide.with(((View)object6).getContext()).load((String)object3);
                                        n11 = 50;
                                        object2 = new a(n11, bl2 ? 1 : 0, bl2);
                                        object3 = (RequestBuilder)((BaseRequestOptions)object3).transform((Transformation)object2);
                                        ((RequestBuilder)object3).into((ImageView)object6);
                                    }
                                    if ((object6 = publishDetailSubjectView.g) != null) {
                                        n12 = a0.a(f9);
                                        object3 = ej.f.a;
                                        object2 = ((View)object6).getContext();
                                        String string3 = "getContext(...)";
                                        Intrinsics.g(object2, string3);
                                        object3 = ((f$a)object3).m((Context)object2);
                                        object2 = ((Subject)object9).getCover();
                                        if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                                            object2 = object4;
                                        }
                                        object3 = ((f$b)object3).g((String)object2);
                                        n10 = R$mipmap.home_ic_default_res;
                                        object3 = ((f$b)object3).i(n10).m(n12);
                                        object = ((f$b)object3).c(n12);
                                        ((f$b)object).d((ImageView)object6);
                                    }
                                    if ((object6 = publishDetailSubjectView.f) != null) {
                                        object = ((Subject)object9).getTitle();
                                        ((TextView)object6).setText((CharSequence)object);
                                    }
                                    try {
                                        object6 = Result.Companion;
                                        object6 = publishDetailSubjectView.e;
                                        if (object6 == null) break block22;
                                        object = ((Subject)object9).getReleaseDate();
                                        if (object == null) break block23;
                                        n9 = 4;
                                        object = ((String)object).substring(0, n9);
                                        object3 = "substring(...)";
                                        Intrinsics.g(object, (String)object3);
                                        break block24;
                                    }
                                    catch (Throwable throwable2) {
                                        break block25;
                                    }
                                }
                                n12 = 0;
                                object = null;
                                f9 = 0.0f;
                            }
                            object3 = ((Subject)object9).getCountryName();
                            n9 = TextUtils.isEmpty((CharSequence)object3) ? 1 : 0;
                            if (n9 == 0) {
                                object9 = ((Subject)object9).getCountryName();
                                object4 = new StringBuilder();
                                object3 = " \u00b7 ";
                                ((StringBuilder)object4).append((String)object3);
                                ((StringBuilder)object4).append((String)object9);
                                object4 = ((StringBuilder)object4).toString();
                            }
                            object9 = new StringBuilder();
                            ((StringBuilder)object9).append((String)object);
                            ((StringBuilder)object9).append((String)object4);
                            object9 = ((StringBuilder)object9).toString();
                            ((TextView)object6).setText((CharSequence)object9);
                            object8 = postSubjectItem.getSubject();
                            if (object8 != null) {
                                object8 = ((Subject)object8).getSubjectType();
                            } else {
                                n8 = 0;
                                object8 = null;
                            }
                            n8 = com.transsion.moviedetailapi.g.a((Integer)object8);
                            ((AppCompatTextView)object6).setCompoundDrawablesRelativeWithIntrinsicBounds(n8, 0, 0, 0);
                            break block27;
                        }
                        bl3 = false;
                        object6 = null;
                    }
                    object8 = Result.constructor-impl(object6);
                    break block28;
                }
                object9 = Result.Companion;
                object8 = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object8);
        }
        if ((object6 = publishDetailSubjectView.d) != null) {
            object8 = publishDetailSubjectView.i;
            if (object8 != null && (object8 = ((PostSubjectItem)object8).getSubject()) != null) {
                object = object8 = ((Subject)object8).getSubjectId();
            } else {
                n12 = 0;
                object = null;
                f9 = 0.0f;
            }
            object8 = publishDetailSubjectView.i;
            object5 = object8 != null && (object8 = ((PostSubjectItem)object8).getSubject()) != null && (object8 = ((Subject)object8).getResourceDetector()) != null ? (object8 = ((ResourceDetectors)object8).getResourceId()) : null;
            object8 = publishDetailSubjectView.i;
            if (object8 != null && (object8 = ((PostSubjectItem)object8).getSubject()) != null) {
                n8 = ((Subject)object8).isSeries();
                object7 = n8 != 0;
            }
            object4 = object7;
            n11 = 24;
            bl2 = false;
            n9 = 0;
            object3 = null;
            n10 = 0;
            object2 = null;
            DownloadView.setShowType$default((DownloadView)object6, (String)object, (String)object5, (Boolean)object7, false, 0, n11, null);
        }
        this.o();
    }
}

