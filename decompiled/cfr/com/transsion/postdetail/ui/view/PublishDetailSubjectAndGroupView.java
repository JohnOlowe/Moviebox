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
import androidx.constraintlayout.widget.ConstraintLayout$b;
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
import com.transsion.postdetail.ui.view.r1;
import com.transsion.postdetail.ui.view.s1;
import com.transsion.postdetail.ui.view.t1;
import com.transsion.postdetail.ui.view.u1;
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

public final class PublishDetailSubjectAndGroupView
extends ConstraintLayout {
    private Function0 a;
    private Function0 b;
    private String c;
    private ConstraintLayout d;
    private DownloadView e;
    private AppCompatTextView f;
    private AppCompatTextView g;
    private AppCompatImageView h;
    private AppCompatImageView i;
    private ConstraintLayout j;
    private ConstraintLayout k;
    private View l;
    private AppCompatTextView m;
    private PostSubjectItem n;

    public PublishDetailSubjectAndGroupView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PublishDetailSubjectAndGroupView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PublishDetailSubjectAndGroupView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        int n9 = R$layout.view_post_detail_subject_and_group_layout;
        View.inflate(context, n9, this);
        this.p();
        this.l();
    }

    public static /* synthetic */ void h(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, View view) {
        PublishDetailSubjectAndGroupView.o(publishDetailSubjectAndGroupView, view);
    }

    public static /* synthetic */ void i(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, View view) {
        PublishDetailSubjectAndGroupView.n(publishDetailSubjectAndGroupView, view);
    }

    public static /* synthetic */ Unit j(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, AddToDownloadEvent addToDownloadEvent) {
        return PublishDetailSubjectAndGroupView.r(publishDetailSubjectAndGroupView, addToDownloadEvent);
    }

    public static /* synthetic */ void k(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, View view) {
        PublishDetailSubjectAndGroupView.m(publishDetailSubjectAndGroupView, view);
    }

    private final void l() {
        View.OnClickListener onClickListener;
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            onClickListener = new r1(this);
            viewGroup.setOnClickListener(onClickListener);
        }
        if ((viewGroup = this.j) != null) {
            onClickListener = new s1(this);
            viewGroup.setOnClickListener(onClickListener);
        }
        if ((viewGroup = this.k) != null) {
            onClickListener = new t1(this);
            viewGroup.setOnClickListener(onClickListener);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void m(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, View view) {
        boolean bl;
        int n8;
        Object object = publishDetailSubjectAndGroupView;
        Object object2 = publishDetailSubjectAndGroupView.getContext();
        boolean bl2 = object2 instanceof FragmentActivity;
        if (!bl2) return;
        object2 = DownloadManagerApi.j;
        Object object3 = ((DownloadManagerApi$a)object2).a();
        Object object4 = publishDetailSubjectAndGroupView.n;
        Object object5 = null;
        object4 = object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null ? ((Subject)object4).getSubjectId() : null;
        Object object6 = ((PublishDetailSubjectAndGroupView)object).n;
        if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null && (object6 = ((Subject)object6).getResourceDetector()) != null) {
            object6 = ((ResourceDetectors)object6).getResourceId();
        } else {
            n8 = 0;
            object6 = null;
        }
        Object object7 = ((PublishDetailSubjectAndGroupView)object).n;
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
            object3 = ((PublishDetailSubjectAndGroupView)object).n;
            if (object3 == null) return;
            if ((object3 = ((PostSubjectItem)object3).getSubject()) == null) return;
            object6 = ((Subject)object3).getSubjectId();
            if (object6 == null) return;
            object4 = ((DownloadManagerApi$a)object2).a();
            object7 = publishDetailSubjectAndGroupView.getContext();
            Intrinsics.e(object7);
            string2 = ((PublishDetailSubjectAndGroupView)object).c;
            n10 = 8;
            object5 = null;
            n9 = 0;
            DownloadManagerApi.z0((DownloadManagerApi)object4, (String)object6, (Context)object7, string2, null, n10, null);
            return;
        }
        object3 = ((PublishDetailSubjectAndGroupView)object).n;
        object4 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null) {
            object3 = ((Subject)object3).getSubjectType();
            object6 = SubjectType.SHORT_TV;
            n8 = ((SubjectType)((Object)object6)).getValue();
            if (object3 != null && (n11 = ((Integer)object3).intValue()) == n8) {
                DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
                object2 = publishDetailSubjectAndGroupView.getContext();
                Intrinsics.f(object2, (String)object4);
                Object object8 = object2;
                object8 = (FragmentActivity)object2;
                String string3 = ((PublishDetailSubjectAndGroupView)object).c;
                object2 = ((PublishDetailSubjectAndGroupView)object).n;
                Object object9 = object2 != null && (object2 = ((PostSubjectItem)object2).getGroup()) != null ? (object2 = ((Group)object2).getGroupId()) : null;
                object2 = ((PublishDetailSubjectAndGroupView)object).n;
                Object object10 = object2 != null ? (object2 = ((PostSubjectItem)object2).getOps()) : null;
                object = ((PublishDetailSubjectAndGroupView)object).n;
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
        object2 = publishDetailSubjectAndGroupView.getContext();
        Intrinsics.f(object2, (String)object4);
        Object object11 = object2;
        object11 = (FragmentActivity)object2;
        object2 = ((PublishDetailSubjectAndGroupView)object).n;
        Object object12 = object2 != null ? (object2 = ((PostSubjectItem)object2).getSubject()) : null;
        object2 = ((PublishDetailSubjectAndGroupView)object).c;
        object3 = ((PublishDetailSubjectAndGroupView)object).n;
        Object object13 = object3 != null && (object3 = ((PostSubjectItem)object3).getGroup()) != null ? (object3 = ((Group)object3).getGroupId()) : null;
        object3 = ((PublishDetailSubjectAndGroupView)object).n;
        Object object14 = object3 != null ? (object3 = ((PostSubjectItem)object3).getOps()) : null;
        object3 = ((PublishDetailSubjectAndGroupView)object).n;
        if (object3 == null || (object3 = ((PostSubjectItem)object3).getSubject()) == null || (object3 = ((Subject)object3).getResourceDetector()) == null || (object3 = ((ResourceDetectors)object3).getResourceLink()) == null) {
            object3 = "";
        }
        Object object15 = object3;
        object = ((PublishDetailSubjectAndGroupView)object).n;
        if (object != null && (object = ((PostSubjectItem)object).getUser()) != null) {
            object5 = ((User)object).getNickname();
        }
        int n13 = 704;
        DownloadManagerApi.M(downloadManagerApi, (FragmentActivity)object11, (Subject)object12, (String)object2, (String)object13, (String)object14, (String)object15, null, null, (String)object5, false, n13, null);
    }

    private static final void n(PublishDetailSubjectAndGroupView object, View view) {
        c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 2000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = ((PublishDetailSubjectAndGroupView)object).a;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private static final void o(PublishDetailSubjectAndGroupView object, View view) {
        c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 2000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = ((PublishDetailSubjectAndGroupView)object).b;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private final void p() {
        View view;
        int n8 = R$id.ivGaussianBlur;
        this.i = view = (AppCompatImageView)this.findViewById(n8);
        n8 = R$id.ivCover;
        this.h = view = (AppCompatImageView)this.findViewById(n8);
        n8 = R$id.tvSubjectTitle;
        view = (AppCompatTextView)this.findViewById(n8);
        this.g = view;
        n8 = R$id.tvSubjectYear;
        view = (AppCompatTextView)this.findViewById(n8);
        this.f = view;
        n8 = R$id.llDownload;
        view = (DownloadView)this.findViewById(n8);
        this.e = view;
        n8 = R$id.clSubjectRoot;
        view = (ConstraintLayout)this.findViewById(n8);
        this.d = view;
        n8 = R$id.clSubject;
        view = (ConstraintLayout)this.findViewById(n8);
        this.j = view;
        n8 = R$id.clGroup;
        view = (ConstraintLayout)this.findViewById(n8);
        this.k = view;
        n8 = R$id.view_line;
        view = this.findViewById(n8);
        this.l = view;
        n8 = R$id.tvGroupName;
        view = (AppCompatTextView)this.findViewById(n8);
        this.m = view;
    }

    private final void q() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        u1 u12 = new u1(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, u12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit r(PublishDetailSubjectAndGroupView object, AddToDownloadEvent object2) {
        Intrinsics.h(object2, "value");
        try {
            Object object3;
            object2 = ((AddToDownloadEvent)object2).getSubjectId();
            Object object4 = ((PublishDetailSubjectAndGroupView)object).n;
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
            object4 = ((PublishDetailSubjectAndGroupView)object).e;
            if (object4 == null) return Unit.a;
            object2 = ((PublishDetailSubjectAndGroupView)object).n;
            Object object5 = object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null ? (object2 = ((Subject)object2).getSubjectId()) : null;
            object2 = ((PublishDetailSubjectAndGroupView)object).n;
            Object object6 = object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null && (object2 = ((Subject)object2).getResourceDetector()) != null ? (object2 = ((ResourceDetectors)object2).getResourceId()) : null;
            object = ((PublishDetailSubjectAndGroupView)object).n;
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

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void showData$default(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, PostSubjectItem postSubjectItem, String string2, boolean bl, Function0 function0, Function0 function02, int n8, Object object) {
        void var5_8;
        void var4_7;
        boolean bl2;
        void var6_9;
        int n9 = var6_9 & 4;
        if (n9 != 0) {
            bl2 = true;
        }
        void var9_12 = bl2;
        int n10 = var6_9 & 8;
        n9 = 0;
        Object object2 = n10 != 0 ? null : var4_7;
        int n11 = var6_9 & 0x10;
        Object object3 = n11 != 0 ? null : var5_8;
        publishDetailSubjectAndGroupView.showData(postSubjectItem, string2, (boolean)var9_12, (Function0)object2, (Function0)object3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void showData(PostSubjectItem postSubjectItem, String string2, boolean bl, Function0 function0, Function0 function02) {
        int n8;
        Object object;
        int n9;
        boolean bl2;
        int n10;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        int n11;
        float f9;
        int n12;
        Object object6;
        Object object7;
        Object object8;
        Object object9;
        PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView;
        block41: {
            block43: {
                Throwable throwable2;
                block37: {
                    block42: {
                        int n13;
                        block34: {
                            block36: {
                                block35: {
                                    block39: {
                                        block40: {
                                            block38: {
                                                publishDetailSubjectAndGroupView = this;
                                                object9 = postSubjectItem;
                                                object8 = string2;
                                                Intrinsics.h(postSubjectItem, "postSubjectItem");
                                                Intrinsics.h(string2, "pageName");
                                                this.c = string2;
                                                this.n = postSubjectItem;
                                                object7 = function0;
                                                this.a = function0;
                                                object7 = function02;
                                                this.b = function02;
                                                object7 = null;
                                                if (postSubjectItem != null && (object6 = postSubjectItem.getSubject()) != null) {
                                                    object6 = ((Subject)object6).getSubjectId();
                                                } else {
                                                    n13 = 0;
                                                    object6 = null;
                                                }
                                                n13 = TextUtils.isEmpty((CharSequence)object6);
                                                n12 = 8;
                                                f9 = 1.1E-44f;
                                                if (n13 == 0) break block38;
                                                object6 = publishDetailSubjectAndGroupView.j;
                                                if (object6 != null) {
                                                    ((View)object6).setVisibility(n12);
                                                }
                                                if ((object6 = publishDetailSubjectAndGroupView.l) != null) {
                                                    ((View)object6).setVisibility(n12);
                                                }
                                                break block39;
                                            }
                                            object6 = publishDetailSubjectAndGroupView.n;
                                            if (object6 != null && (object6 = ((PostSubjectItem)object6).getGroup()) != null) {
                                                object6 = ((Group)object6).getGroupId();
                                            } else {
                                                n13 = 0;
                                                object6 = null;
                                            }
                                            if (object6 == null || (n13 = object6.length()) == 0) break block40;
                                            object6 = publishDetailSubjectAndGroupView.n;
                                            if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null) {
                                                object6 = ((Subject)object6).getSubjectId();
                                            } else {
                                                n13 = 0;
                                                object6 = null;
                                            }
                                            n13 = TextUtils.isEmpty((CharSequence)object6) ? 1 : 0;
                                            if (n13 != 0) {
                                                object6 = publishDetailSubjectAndGroupView.n;
                                                if (object6 != null && (object6 = ((PostSubjectItem)object6).getGroup()) != null) {
                                                    object6 = ((Group)object6).getGroupId();
                                                } else {
                                                    n13 = 0;
                                                    object6 = null;
                                                }
                                                if ((object6 == null || (n13 = object6.length()) == 0) && (object6 = publishDetailSubjectAndGroupView.d) != null) {
                                                    ((View)object6).setVisibility(n12);
                                                }
                                            }
                                            break block39;
                                        }
                                        object6 = publishDetailSubjectAndGroupView.k;
                                        if (object6 != null) {
                                            ((View)object6).setVisibility(n12);
                                        }
                                        if ((object6 = publishDetailSubjectAndGroupView.l) != null) {
                                            ((View)object6).setVisibility(n12);
                                        }
                                        if ((object6 = publishDetailSubjectAndGroupView.j) != null) {
                                            int n14 = -1;
                                            n11 = -2;
                                            object5 = new ConstraintLayout$b(n14, n11);
                                            ((View)object6).setLayoutParams((ViewGroup.LayoutParams)object5);
                                        }
                                    }
                                    object6 = publishDetailSubjectAndGroupView.n;
                                    object5 = null;
                                    if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null) {
                                        object6 = ((Subject)object6).getHasResource();
                                        object4 = Boolean.FALSE;
                                        n13 = Intrinsics.c(object6, object4) ? 1 : 0;
                                    } else {
                                        n13 = 0;
                                        object6 = null;
                                    }
                                    if (!(n13 == 0 && bl || (object6 = publishDetailSubjectAndGroupView.e) == null)) {
                                        ((View)object6).setVisibility(n12);
                                    }
                                    if ((object6 = publishDetailSubjectAndGroupView.e) != null) {
                                        ((DownloadView)object6).setPageFrom((String)object8);
                                    }
                                    if ((object8 = publishDetailSubjectAndGroupView.n) == null || (object8 = ((PostSubjectItem)object8).getSubject()) == null) break block41;
                                    object6 = publishDetailSubjectAndGroupView.i;
                                    n12 = 1109917696;
                                    f9 = 42.0f;
                                    object4 = "";
                                    if (object6 != null) {
                                        object3 = ej.g.a;
                                        object2 = ((Subject)object8).getCover();
                                        if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                                            object2 = object4;
                                        }
                                        n10 = a0.a(f9);
                                        int n15 = 240;
                                        bl2 = true;
                                        boolean bl3 = true;
                                        object3 = ej.g.e((ej.g)object3, (String)object2, n10, bl2, bl3, 0, false, false, 0, n15, null);
                                        object3 = Glide.with(((View)object6).getContext()).load((String)object3);
                                        n10 = 50;
                                        object2 = new a(n10, bl2 ? 1 : 0, bl2);
                                        object3 = (RequestBuilder)((BaseRequestOptions)object3).transform((Transformation)object2);
                                        ((RequestBuilder)object3).into((ImageView)object6);
                                    }
                                    if ((object6 = publishDetailSubjectAndGroupView.h) != null) {
                                        n12 = a0.a(f9);
                                        object3 = ej.f.a;
                                        object2 = ((View)object6).getContext();
                                        String string3 = "getContext(...)";
                                        Intrinsics.g(object2, string3);
                                        object3 = ((f$a)object3).m((Context)object2);
                                        object2 = ((Subject)object8).getCover();
                                        if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                                            object2 = object4;
                                        }
                                        object3 = ((f$b)object3).g((String)object2);
                                        n9 = R$mipmap.home_ic_default_res;
                                        object3 = ((f$b)object3).i(n9).m(n12);
                                        object = ((f$b)object3).c(n12);
                                        ((f$b)object).d((ImageView)object6);
                                    }
                                    if ((object6 = publishDetailSubjectAndGroupView.g) != null) {
                                        object = ((Subject)object8).getTitle();
                                        ((TextView)object6).setText((CharSequence)object);
                                    }
                                    try {
                                        object6 = Result.Companion;
                                        object6 = publishDetailSubjectAndGroupView.f;
                                        if (object6 == null) break block34;
                                        object = ((Subject)object8).getReleaseDate();
                                        if (object == null) break block35;
                                        n11 = 4;
                                        object = ((String)object).substring(0, n11);
                                        object3 = "substring(...)";
                                        Intrinsics.g(object, (String)object3);
                                        break block36;
                                    }
                                    catch (Throwable throwable2) {
                                        break block37;
                                    }
                                }
                                n12 = 0;
                                object = null;
                                f9 = 0.0f;
                            }
                            object3 = ((Subject)object8).getCountryName();
                            n11 = TextUtils.isEmpty((CharSequence)object3) ? 1 : 0;
                            if (n11 == 0) {
                                object8 = ((Subject)object8).getCountryName();
                                object4 = new StringBuilder();
                                object3 = " \u00b7 ";
                                ((StringBuilder)object4).append((String)object3);
                                ((StringBuilder)object4).append((String)object8);
                                object4 = ((StringBuilder)object4).toString();
                            }
                            object8 = new StringBuilder();
                            ((StringBuilder)object8).append((String)object);
                            ((StringBuilder)object8).append((String)object4);
                            object8 = ((StringBuilder)object8).toString();
                            ((TextView)object6).setText((CharSequence)object8);
                            object9 = postSubjectItem.getSubject();
                            if (object9 != null) {
                                object9 = ((Subject)object9).getSubjectType();
                            } else {
                                n8 = 0;
                                object9 = null;
                            }
                            n8 = com.transsion.moviedetailapi.g.a((Integer)object9);
                            ((AppCompatTextView)object6).setCompoundDrawablesRelativeWithIntrinsicBounds(n8, 0, 0, 0);
                            break block42;
                        }
                        n13 = 0;
                        object6 = null;
                    }
                    object9 = Result.constructor-impl(object6);
                    break block43;
                }
                object8 = Result.Companion;
                object9 = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object9);
        }
        if ((object6 = publishDetailSubjectAndGroupView.e) != null) {
            object9 = publishDetailSubjectAndGroupView.n;
            if (object9 != null && (object9 = ((PostSubjectItem)object9).getSubject()) != null) {
                object = object9 = ((Subject)object9).getSubjectId();
            } else {
                n12 = 0;
                object = null;
                f9 = 0.0f;
            }
            object9 = publishDetailSubjectAndGroupView.n;
            object5 = object9 != null && (object9 = ((PostSubjectItem)object9).getSubject()) != null && (object9 = ((Subject)object9).getResourceDetector()) != null ? (object9 = ((ResourceDetectors)object9).getResourceId()) : null;
            object9 = publishDetailSubjectAndGroupView.n;
            if (object9 != null && (object9 = ((PostSubjectItem)object9).getSubject()) != null) {
                n8 = ((Subject)object9).isSeries();
                object7 = n8 != 0;
            }
            object4 = object7;
            n10 = 24;
            bl2 = false;
            n11 = 0;
            object3 = null;
            n9 = 0;
            object2 = null;
            DownloadView.setShowType$default((DownloadView)object6, (String)object, (String)object5, (Boolean)object7, false, 0, n10, null);
        }
        this.q();
        object9 = publishDetailSubjectAndGroupView.n;
        if (object9 != null && (object9 = ((PostSubjectItem)object9).getGroup()) != null && (object8 = publishDetailSubjectAndGroupView.m) != null) {
            object9 = ((Group)object9).getName();
            ((TextView)object8).setText((CharSequence)object9);
        }
    }
}

