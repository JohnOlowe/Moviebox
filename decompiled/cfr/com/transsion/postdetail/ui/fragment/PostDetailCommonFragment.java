/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.l;
import com.transsion.baseui.util.o;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.video.NineGridVideoView;
import com.transsion.ninegridview.video.NineGridVideoViewAdapter;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$a;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$c;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$d;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment$a;
import com.transsion.postdetail.ui.fragment.a2;
import com.transsion.postdetail.ui.fragment.b2;
import com.transsion.postdetail.ui.fragment.c2;
import com.transsion.postdetail.ui.fragment.d2;
import com.transsion.postdetail.ui.fragment.e2;
import com.transsion.postdetail.ui.fragment.f2;
import com.transsion.postdetail.ui.fragment.g2;
import com.transsion.postdetail.ui.fragment.h2;
import com.transsion.postdetail.ui.fragment.i2;
import com.transsion.postdetail.ui.fragment.j2;
import com.transsion.postdetail.ui.fragment.k2;
import com.transsion.postdetail.ui.fragment.l2;
import com.transsion.postdetail.ui.fragment.m2;
import com.transsion.postdetail.ui.fragment.n2;
import com.transsion.postdetail.ui.fragment.o2;
import com.transsion.postdetail.ui.fragment.y1;
import com.transsion.postdetail.ui.fragment.z1;
import com.transsion.postdetail.ui.view.PostDetailOperationView;
import com.transsion.postdetail.ui.view.PostDetailSubjectView;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import g4.a;
import hh.b;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import so.m0;
import so.n0;
import so.o0;
import so.p;
import uh.b$a;

public abstract class PostDetailCommonFragment
extends PageStatusFragment {
    public static final PostDetailCommonFragment$a j;
    private String a;
    private String b;
    private boolean c;
    private PostSubjectItem d;
    private PostRecommendFragment e;
    private final Lazy f;
    private DownloadView g;
    private final Lazy h;
    private com.transsion.ninegridview.a i;

    static {
        PostDetailCommonFragment$a postDetailCommonFragment$a;
        j = postDetailCommonFragment$a = new PostDetailCommonFragment$a(null);
    }

    public PostDetailCommonFragment() {
        Object object = new PostDetailCommonFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        PostDetailCommonFragment$special$$inlined$viewModels$default$2 postDetailCommonFragment$special$$inlined$viewModels$default$2 = new PostDetailCommonFragment$special$$inlined$viewModels$default$2((Function0)object);
        PostDetailCommonFragment$special$$inlined$viewModels$default$3 postDetailCommonFragment$special$$inlined$viewModels$default$3 = new PostDetailCommonFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.f = object = FragmentViewModelLazyKt.a(this, kClass, postDetailCommonFragment$special$$inlined$viewModels$default$2, postDetailCommonFragment$special$$inlined$viewModels$default$3);
        object = new i2();
        this.h = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ PostDetailViewModel A0(PostDetailCommonFragment postDetailCommonFragment) {
        return postDetailCommonFragment.getViewModel();
    }

    public static final /* synthetic */ void B0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.O0();
    }

    private final void C0() {
        int n8;
        int n9;
        DownloadView downloadView;
        float f9;
        int n10;
        Object object;
        Object object2 = this.getContext();
        Boolean bl = null;
        if (object2 != null) {
            object = new DownloadView((Context)object2);
        } else {
            n10 = 0;
            object = null;
            f9 = 0.0f;
        }
        this.g = object;
        if (object != null) {
            object2 = this.getPageName();
            ((DownloadView)object).setPageFrom((String)object2);
        }
        if ((downloadView = this.g) != null) {
            int n11 = a0.d(16.0f);
            float f10 = n11;
            Float f11 = Float.valueOf(f10);
            int n12 = 5;
            n9 = 0;
            DownloadView.setAttrs$default(downloadView, null, f11, null, n12, null);
        }
        if ((object2 = this.g) != null) {
            object = this.getContext();
            if (object != null) {
                n8 = R$drawable.bg_btn_radius_20;
                object = androidx.core.content.b.getDrawable((Context)object, n8);
            } else {
                n10 = 0;
                object = null;
                f9 = 0.0f;
            }
            ((View)object2).setBackground((Drawable)object);
        }
        n10 = a0.a(140.0f);
        n8 = a0.a(40.0f);
        object2 = new ConstraintLayout$b(n10, n8);
        ((ConstraintLayout$b)object2).l = n10 = R$id.cl_container;
        ((ConstraintLayout$b)object2).t = n10;
        ((ConstraintLayout$b)object2).v = n10;
        f9 = 48.0f;
        n10 = a0.a(f9);
        n8 = 0;
        downloadView = null;
        ((ViewGroup.MarginLayoutParams)object2).setMargins(0, 0, 0, n10);
        object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).b()) != null) {
            downloadView = this.g;
            n9 = -1;
            ((ViewGroup)object).addView((View)downloadView, n9, (ViewGroup.LayoutParams)object2);
        }
        if ((object2 = this.g) != null) {
            object = new j2(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.d) != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
            bl = ((Subject)object2).getHasResource();
        }
        this.a1(bl);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void D0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        boolean bl;
        Object object = postDetailCommonFragment;
        Object object2 = DownloadManagerApi.j;
        Object object3 = ((DownloadManagerApi$a)object2).a();
        Object object4 = postDetailCommonFragment.d;
        String string2 = null;
        object4 = object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null ? ((Subject)object4).getSubjectId() : null;
        Object object5 = ((PostDetailCommonFragment)object).d;
        object5 = object5 != null && (object5 = ((PostSubjectItem)object5).getSubject()) != null && (object5 = ((Subject)object5).getResourceDetector()) != null ? ((ResourceDetectors)object5).getResourceId() : null;
        Object object6 = ((PostDetailCommonFragment)object).d;
        if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null) {
            bl = ((Subject)object6).isSeries();
        } else {
            bl = false;
            object6 = null;
        }
        int n8 = 8;
        int n9 = 0;
        String string3 = null;
        boolean bl2 = DownloadManagerApi.x0((DownloadManagerApi)object3, (String)object4, (String)object5, bl, false, n8, null);
        if (bl2) {
            object3 = ((PostDetailCommonFragment)object).d;
            if (object3 == null) return;
            if ((object3 = ((PostSubjectItem)object3).getSubject()) == null) return;
            object5 = ((Subject)object3).getSubjectId();
            if (object5 == null) return;
            object4 = ((DownloadManagerApi$a)object2).a();
            object6 = postDetailCommonFragment.getContext();
            Intrinsics.e(object6);
            string3 = postDetailCommonFragment.getPageName();
            n9 = 8;
            string2 = null;
            n8 = 0;
            DownloadManagerApi.z0((DownloadManagerApi)object4, (String)object5, (Context)object6, string3, null, n9, null);
            return;
        }
        DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
        object2 = postDetailCommonFragment.getContext();
        object3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(object2, (String)object3);
        Object object7 = object2;
        object7 = (FragmentActivity)object2;
        object2 = ((PostDetailCommonFragment)object).d;
        Object object8 = object2 != null ? (object2 = ((PostSubjectItem)object2).getSubject()) : null;
        String string4 = postDetailCommonFragment.getPageName();
        object2 = ((PostDetailCommonFragment)object).d;
        Object object9 = object2 != null && (object2 = ((PostSubjectItem)object2).getGroup()) != null ? (object2 = ((Group)object2).getGroupId()) : null;
        object2 = ((PostDetailCommonFragment)object).d;
        Object object10 = object2 != null ? (object2 = ((PostSubjectItem)object2).getOps()) : null;
        object2 = ((PostDetailCommonFragment)object).d;
        if (object2 == null || (object2 = ((PostSubjectItem)object2).getSubject()) == null || (object2 = ((Subject)object2).getResourceDetector()) == null || (object2 = ((ResourceDetectors)object2).getResourceLink()) == null) {
            object2 = "";
        }
        Object object11 = object2;
        object = ((PostDetailCommonFragment)object).d;
        if (object != null && (object = ((PostSubjectItem)object).getUser()) != null) {
            string2 = ((User)object).getNickname();
        }
        int n10 = 704;
        DownloadManagerApi.M(downloadManagerApi, (FragmentActivity)object7, (Subject)object8, string4, (String)object9, (String)object10, (String)object11, null, null, string2, false, n10, null);
    }

    private static final void H0(PostDetailCommonFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final void I0(PostDetailCommonFragment postDetailCommonFragment, View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 2000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) == 0) {
            object = TheRouter.c("/profile/user_profile");
            object2 = postDetailCommonFragment.d;
            object2 = object2 != null && (object2 = ((PostSubjectItem)object2).getUser()) != null ? ((User)object2).getUserId() : null;
            String string2 = "userId";
            object = ((Navigator)object).K(string2, (String)object2);
            object2 = postDetailCommonFragment.requireContext();
            int n9 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
            com.transsion.postdetail.helper.a a9 = com.transsion.postdetail.helper.a.a;
            PostSubjectItem postSubjectItem = postDetailCommonFragment.d;
            int n10 = 6;
            com.transsion.postdetail.helper.a.d(a9, postSubjectItem, null, null, n10, null);
        }
    }

    private static final Unit J0(PostDetailCommonFragment postDetailCommonFragment, PostSubjectItem postSubjectItem) {
        if (postSubjectItem == null) {
            PageStatusFragment.showEmptyView$default(postDetailCommonFragment, false, 1, null);
            return Unit.a;
        }
        postDetailCommonFragment.showContentView();
        postDetailCommonFragment.d = postSubjectItem;
        String string2 = postDetailCommonFragment.a;
        postSubjectItem.setTran_ops(string2);
        postDetailCommonFragment.updatePostDetail();
        return Unit.a;
    }

    private static final Unit K0(PostDetailCommonFragment object, String object2) {
        Object object3 = "0";
        boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)object2);
        if (bl) {
            object2 = ((PostDetailCommonFragment)object).b;
            if (object2 != null) {
                object3 = ty.b.a.a();
                ((ty.b)object3).e((String)object2);
            }
            if ((object = ((Fragment)object).getActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object2 = uh.b.a;
            if ((object = ((Fragment)object).getActivity()) != null) {
                int n8 = R$string.delete_post_failed;
                object = ((Context)object).getString(n8);
            } else {
                object = null;
            }
            ((b$a)object2).e((CharSequence)object);
        }
        return Unit.a;
    }

    private final void L0() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        y1 y12 = new y1(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        kotlinx.coroutines.a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, y12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit M0(PostDetailCommonFragment object, AddToDownloadEvent object2) {
        Intrinsics.h(object2, "value");
        try {
            object2 = ((AddToDownloadEvent)object2).getSubjectId();
            Object object3 = ((PostDetailCommonFragment)object).d;
            if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null) {
                object3 = ((Subject)object3).getSubjectId();
            } else {
                boolean bl = false;
                object3 = null;
            }
            boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
            if (!bl) {
                return Unit.a;
            }
            object2 = ((PostDetailCommonFragment)object).d;
            if (object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
                object2 = ((Subject)object2).getHasResource();
            } else {
                bl = false;
                object2 = null;
            }
            super.a1((Boolean)object2);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            boolean bl = false;
            object2 = null;
            int n8 = 2;
            String string2 = " callback change data fail";
            a$a.g((a$a)object, string2, false, n8, null);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit N0(PostDetailCommonFragment object, LikeEvent object2) {
        Throwable throwable2;
        block13: {
            boolean bl;
            Long l8;
            Object object3;
            block12: {
                block11: {
                    object3 = "value";
                    Intrinsics.h(object2, (String)object3);
                    try {
                        object3 = Result.Companion;
                        object3 = ((PostDetailCommonFragment)object).d;
                        l8 = null;
                        if (object3 == null) break block11;
                        object3 = ((PostSubjectItem)object3).getPostId();
                        break block12;
                    }
                    catch (Throwable throwable2) {
                        break block13;
                    }
                }
                bl = false;
                object3 = null;
            }
            Object object4 = ((LikeEvent)object2).getSubjectId();
            bl = TextUtils.equals((CharSequence)object3, (CharSequence)object4);
            if (!bl) {
                return Unit.a;
            }
            object3 = ((PostDetailCommonFragment)object).d;
            if (object3 != null) {
                boolean bl2 = ((LikeEvent)object2).getLike();
                object4 = bl2;
                ((PostSubjectItem)object3).setHasLike((Boolean)object4);
            }
            boolean bl3 = ((LikeEvent)object2).getLike();
            long l9 = 1L;
            if (bl3) {
                object2 = ((PostDetailCommonFragment)object).d;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null) {
                    object3 = ((PostDetailCommonFragment)object).d;
                    if (object3 != null && (object3 = ((PostSubjectItem)object3).getStat()) != null && (object3 = ((Stat)object3).getLikeCount()) != null) {
                        long l10 = (Long)object3 + l9;
                        l8 = l10;
                    }
                    ((Stat)object2).setLikeCount(l8);
                }
            } else {
                object2 = ((PostDetailCommonFragment)object).d;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null) {
                    object3 = ((PostDetailCommonFragment)object).d;
                    if (object3 != null && (object3 = ((PostSubjectItem)object3).getStat()) != null && (object3 = ((Stat)object3).getLikeCount()) != null) {
                        long l11 = (Long)object3 - l9;
                        l8 = l11;
                    }
                    ((Stat)object2).setLikeCount(l8);
                }
            }
            ((PostDetailCommonFragment)object).O0();
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }

    private final void O0() {
        PostDetailOperationView postDetailOperationView;
        p p8 = (p)this.getMViewBinding();
        if (p8 != null && (postDetailOperationView = p8.s) != null) {
            PostSubjectItem postSubjectItem = this.d;
            b2 b22 = new b2(this);
            c2 c22 = new c2(this);
            d2 d22 = new d2(this);
            e2 e22 = new e2(this);
            postDetailOperationView.showData(postSubjectItem, b22, c22, d22, e22);
        }
    }

    private static final Unit P0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.clickLike();
        return Unit.a;
    }

    private static final Unit Q0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.showCommentsDialog();
        return Unit.a;
    }

    private static final Unit R0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.doShare();
        return Unit.a;
    }

    private static final Unit S0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.clickDownload();
        return Unit.a;
    }

    private final void T0(Media object) {
        Object object2 = (p)this.getMViewBinding();
        if (object2 != null && (object2 = ((p)object2).r) != null) {
            List list2 = object != null ? ((Media)object).getImage() : null;
            if (list2 == null) {
                jg.c.g((View)object2);
            } else {
                list2 = ((Media)object).getImage();
                if (list2 != null) {
                    NineGridVideoViewAdapter nineGridVideoViewAdapter = new NineGridVideoViewAdapter(list2);
                    ((NineGridVideoView)object2).setAdapter(nineGridVideoViewAdapter);
                    ((NineGridVideoView)object2).loadImage();
                }
                jg.c.k((View)object2);
            }
            boolean bl = qn.b.a((Media)object);
            if (bl) {
                object = new o2(this);
                ((View)object2).post((Runnable)object);
            }
        }
    }

    private static final void U0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.initPlayer();
    }

    private final void V0(String object, String string2, String string3) {
        Object object2;
        Object object3 = (p)this.getMViewBinding();
        if (object3 != null && (object3 = ((p)object3).y) != null) {
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            String string4 = "tvPostTitle";
            if (bl) {
                object = ((o0)object3).b;
                Intrinsics.g(object, string4);
                jg.c.g((View)object);
            } else {
                object2 = ((o0)object3).b;
                Intrinsics.g(object2, string4);
                jg.c.k((View)object2);
                object3 = ((o0)object3).b;
                ((TextView)object3).setText((CharSequence)object);
            }
        }
        if ((object = (p)this.getMViewBinding()) != null && (object = ((p)object).w) != null) {
            object3 = ((m0)object).b;
            object2 = new z1(string2, (m0)object, string3, this);
            ((View)object3).post((Runnable)object2);
        }
    }

    private static final void W0(String object, m0 object2, String object3, PostDetailCommonFragment postDetailCommonFragment) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            object = ((m0)object2).b;
            object2 = "tvPostDesc";
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
        } else {
            StringBuilder stringBuilder;
            boolean bl2;
            Object object4;
            object2 = ((m0)object2).b;
            Intrinsics.e(object2);
            jg.c.k((View)object2);
            bl = TextUtils.isEmpty((CharSequence)object3);
            if (!bl) {
                if (object3 != null) {
                    int n8 = 4;
                    String string2 = " ";
                    String string3 = "%20";
                    object4 = object3;
                    object3 = StringsKt.Q((String)object3, string2, string3, false, n8, null);
                } else {
                    bl2 = false;
                    object3 = null;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append((String)object);
                stringBuilder.append("\n");
                stringBuilder.append((String)object3);
                object = stringBuilder.toString();
            }
            object3 = postDetailCommonFragment.d;
            bl = false;
            stringBuilder = null;
            if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getSubjectId()) != null && (bl2 = object3.length()) > false) {
                bl = true;
            }
            bl2 = bl ^ true;
            object4 = new f2(bl, postDetailCommonFragment);
            l.f((TextView)object2, (CharSequence)object, bl2, (Function2)object4);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit X0(boolean bl, PostDetailCommonFragment postDetailCommonFragment, View view, String string2) {
        if (bl) {
            Serializable serializable;
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            FragmentActivity fragmentActivity = postDetailCommonFragment.requireActivity();
            Intrinsics.g(fragmentActivity, "requireActivity(...)");
            Object object = postDetailCommonFragment.d;
            if (object != null) {
                object = ((PostSubjectItem)object).getSubject();
                serializable = object;
            } else {
                serializable = null;
            }
            Intrinsics.e(string2);
            String string3 = postDetailCommonFragment.a;
            object = postDetailCommonFragment.d;
            if (object == null || (object = ((PostSubjectItem)object).getSubject()) == null || (object = ((Subject)object).getResourceDetector()) == null || (object = ((ResourceDetectors)object).getResourceLink()) == null) {
                object = "";
            }
            Object object2 = object;
            object = postDetailCommonFragment.d;
            Object object3 = object != null && (object = ((PostSubjectItem)object).getUser()) != null ? (object = ((User)object).getNickname()) : null;
            String string4 = "postdetail";
            downloadManagerApi.U(fragmentActivity, (Subject)serializable, string2, string4, string3, (String)object2, (String)object3);
        }
        return Unit.a;
    }

    private final void Y0(Integer object) {
        int n8 = 1;
        a a9 = (p)this.getMViewBinding();
        if (a9 != null && (a9 = a9.i) != null) {
            Object object2;
            int n9;
            if (object != null) {
                n9 = (Integer)object;
            } else {
                n9 = 0;
                object2 = null;
            }
            Object object3 = "clRating";
            if (n9 <= 0) {
                object = ((n0)a9).b;
                Intrinsics.g(object, (String)object3);
                jg.c.g((View)object);
            } else {
                object2 = ((n0)a9).b;
                Intrinsics.g(object2, (String)object3);
                jg.c.k((View)object2);
                object2 = StringCompanionObject.a;
                n9 = R$string.score;
                object2 = this.getString(n9);
                Intrinsics.g(object2, "getString(...)");
                object3 = new Object[n8];
                object3[0] = object;
                object3 = Arrays.copyOf(object3, n8);
                object2 = String.format((String)object2, (Object[])object3);
                Intrinsics.g(object2, "format(...)");
                object3 = new SpannableStringBuilder((CharSequence)object2);
                int n10 = String.valueOf(object).length();
                object2 = new AbsoluteSizeSpan(16, n8 != 0);
                n8 = 17;
                ((SpannableStringBuilder)object3).setSpan(object2, 0, n10, n8);
                FragmentActivity fragmentActivity = this.requireActivity();
                int n11 = R$color.color_ffaa33;
                int n12 = androidx.core.content.b.getColor(fragmentActivity, n11);
                object2 = new ForegroundColorSpan(n12);
                ((SpannableStringBuilder)object3).setSpan(object2, 0, n10, n8);
                object = ((n0)a9).d;
                ((TextView)object).setText((CharSequence)object3);
            }
        }
    }

    private final void Z0() {
        Object object = this.getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = PostRecommendFragment.j;
        String string2 = this.b;
        object2 = ((PostRecommendFragment$a)object2).a(string2);
        int n8 = R$id.flContainer;
        ((w)object).s(n8, (Fragment)object2);
        this.e = object2;
        ((w)object).j();
    }

    private final void a1(Boolean object) {
        boolean bl;
        Object object2;
        Object object3 = Boolean.TRUE;
        boolean bl2 = Intrinsics.c(object, object3);
        if (bl2) {
            object = this.g;
            if (object != null) {
                boolean bl3 = false;
                object3 = null;
                ((View)object).setVisibility(0);
            }
        } else {
            object = this.g;
            if (object != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
        }
        if ((object2 = this.g) != null) {
            Object object4;
            object = this.d;
            boolean bl4 = false;
            object3 = null;
            Object object5 = object != null && (object = ((PostSubjectItem)object).getSubject()) != null ? (object = ((Subject)object).getSubjectId()) : null;
            object = this.d;
            Object object6 = object != null && (object = ((PostSubjectItem)object).getSubject()) != null && (object = ((Subject)object).getResourceDetector()) != null ? (object = ((ResourceDetectors)object).getResourceId()) : null;
            object = this.d;
            if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null) {
                bl2 = ((Subject)object).isSeries();
                object4 = object = Boolean.valueOf(bl2);
            } else {
                object4 = null;
            }
            int n9 = 24;
            DownloadView.setShowType$default((DownloadView)object2, (String)object5, (String)object6, (Boolean)object4, false, 0, n9, null);
        }
        object = (object = this.g) != null && (bl2 = ((DownloadView)object).getShowType()) == (bl = true) ? "play_subject" : "download_subject";
        object3 = this.getLogViewConfig();
        if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
            object2 = "show_type";
            object = (String)((HashMap)object3).put(object2, object);
        }
    }

    private static final void b1(PostDetailCommonFragment postDetailCommonFragment, View object) {
        object = TheRouter.c("/room/detail");
        Object object2 = postDetailCommonFragment.d;
        object2 = object2 != null && (object2 = ((PostSubjectItem)object2).getGroup()) != null ? ((Group)object2).getGroupId() : null;
        object = ((Navigator)object).K("id", (String)object2);
        object2 = postDetailCommonFragment.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        com.transsion.postdetail.helper.a a9 = com.transsion.postdetail.helper.a.a;
        PostSubjectItem postSubjectItem = postDetailCommonFragment.d;
        com.transsion.postdetail.helper.a.n(a9, postSubjectItem, null, null, 6, null);
    }

    private static final Unit c1(PostDetailCommonFragment e9) {
        Object object = hh.b.b.a().c();
        Object object2 = new Object[]{};
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)(object2 = (object2 = (IMovieDetailService)TheRouter.d(IMovieDetailService.class, (Object[])object2)) != null ? object2.d() : null));
        if (bl) {
            e9 = ((Fragment)e9).requireActivity();
            ((Activity)((Object)e9)).finish();
        } else {
            Object object3;
            object = ((PostDetailCommonFragment)e9).d;
            if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null && (object = ((Subject)object).getSubjectId()) != null) {
                int n8;
                object2 = TheRouter.c("/movie/detail");
                Object object4 = ((PostDetailCommonFragment)e9).d;
                if (object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null && (object4 = ((Subject)object4).getSubjectType()) != null) {
                    n8 = (Integer)object4;
                } else {
                    object4 = SubjectType.MOVIE;
                    n8 = ((SubjectType)((Object)object4)).getValue();
                }
                object3 = "subject_type";
                object2 = ((Navigator)object2).F((String)object3, n8);
                object4 = "id";
                object = ((Navigator)object2).K((String)object4, (String)object);
                object2 = ((PostDetailCommonFragment)e9).d;
                object2 = object2 != null ? ((PostSubjectItem)object2).getOps() : null;
                object4 = "ops";
                object = ((Navigator)object).K((String)object4, (String)object2);
                object2 = ((Fragment)e9).requireContext();
                n8 = 2;
                Navigator.x((Navigator)object, (Context)object2, null, n8, null);
            }
            object3 = com.transsion.postdetail.helper.a.a;
            PostSubjectItem postSubjectItem = ((PostDetailCommonFragment)e9).d;
            int n9 = 6;
            com.transsion.postdetail.helper.a.D((com.transsion.postdetail.helper.a)object3, postSubjectItem, null, null, n9, null);
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void clickDownload() {
        block23: {
            var1_1 = this;
            var2_2 = this.d;
            var3_3 = null;
            var4_4 = null;
            if (var2_2 != null && (var2_2 = var2_2.getMedia()) != null && (var2_2 = var2_2.getAudio()) != null) {
                var2_2 = (Audio)var2_2.get(0);
            } else {
                var5_5 = 0;
                var2_2 = null;
            }
            var6_6 = var1_1.d;
            if (var6_6 != null) {
                var6_6 = var6_6.getTitle();
            } else {
                var7_7 = false;
                var6_6 = null;
            }
            var8_8 = TextUtils.isEmpty((CharSequence)var6_6);
            if (var8_8 != 0) {
                var6_6 = var1_1.d;
                if (var6_6 != null) {
                    var6_6 = var6_6.getContent();
                } else {
                    var7_7 = false;
                    var6_6 = null;
                }
            }
            var9_9 = var6_6;
            var6_6 = var1_1.d;
            if (var6_6 != null) {
                var8_8 = 1;
                var3_3 = PostSubjectItem.getCoverUrl$default((PostSubjectItem)var6_6, false, var8_8, null);
            } else {
                var3_3 = null;
            }
            var7_7 = TextUtils.isEmpty(var3_3);
            var10_10 = "";
            if (var7_7 && ((var3_3 = var1_1.d) == null || (var3_3 = var3_3.getMedia()) == null || (var3_3 = var3_3.getCover()) == null || (var3_3 = var3_3.getUrl()) == null)) {
                var3_3 = var10_10;
            }
            var11_11 = var3_3;
            var3_3 = var1_1.d;
            var3_3 = var3_3 != null ? var3_3.getSubject() : null;
            if (var3_3 != null) {
                var3_3 = var1_1.d;
                if (var3_3 != null && (var3_3 = var3_3.getSubject()) != null && (var3_3 = var3_3.getResourceDetector()) != null) {
                    var3_3 = var3_3.getResourceId();
lbl42:
                    // 2 sources

                    while (true) {
                        var12_12 = var3_3;
                        break block23;
                        break;
                    }
                }
lbl45:
                // 3 sources

                while (true) {
                    var12_12 = null;
                    break block23;
                    break;
                }
            }
            ** while (var2_2 == null)
lbl49:
            // 1 sources

            var3_3 = var2_2.getUrl();
            ** while (true)
        }
        var13_13 = var2_2 != null && (var6_6 = var2_2.getUrl()) != null ? var6_6 : var10_10;
        if (var2_2 != null && (var2_2 = var2_2.getSize()) != null) {
            var5_5 = var2_2.intValue();
            var14_14 = var5_5;
            var16_15 = var2_2 = Long.valueOf(var14_14);
        } else {
            var16_15 = null;
        }
        var17_16 = (char)-1;
        var18_17 = null;
        var19_18 = null;
        var20_19 = 0L;
        var22_20 = 1;
        var23_21 = 0L;
        var25_22 = 0L;
        var27_23 = 0L;
        var29_24 = 0L;
        var31_25 = 0L;
        var33_26 = 0L;
        var35_27 = -8256;
        var36_28 = -1;
        var37_29 = "";
        var38_30 = var3_3;
        var3_3 = new DownloadBean((String)var13_13, (String)var12_12, (String)var9_9, var11_11, (Long)var16_15, (String)var37_29, null, null, null, null, var20_19, 0, 0, var22_20, var23_21, var25_22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, var27_23, 0, 0, null, null, var29_24, null, null, var31_25, 0, var33_26, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, var35_27, var36_28, var17_16, null);
        var2_2 = var1_1.d;
        if (var2_2 != null) {
            var2_2 = var2_2.getPostId();
        } else {
            var5_5 = 0;
            var2_2 = null;
        }
        var3_3.setPostId((String)var2_2);
        var2_2 = var1_1.d;
        if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
            var2_2 = var2_2.getSubjectId();
        } else {
            var5_5 = 0;
            var2_2 = null;
        }
        var3_3.setSubjectId((String)var2_2);
        var2_2 = var1_1.d;
        if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
            var2_2 = var2_2.getTitle();
        } else {
            var5_5 = 0;
            var2_2 = null;
        }
        var3_3.setSubjectName((String)var2_2);
        var16_15 = DownloadManagerApi.j.a();
        var2_2 = this.getContext();
        var6_6 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(var2_2, (String)var6_6);
        var37_29 = var2_2;
        var37_29 = (FragmentActivity)var2_2;
        var2_2 = var1_1.d;
        var18_17 = var2_2 != null ? (var2_2 = var2_2.getOps()) : null;
        var2_2 = var1_1.d;
        var19_18 = var2_2 != null && (var2_2 = var2_2.getSubject()) != null && (var2_2 = var2_2.getResourceDetector()) != null && (var2_2 = var2_2.getResourceLink()) != null ? var2_2 : var10_10;
        var2_2 = var1_1.d;
        if (var2_2 != null) {
            var4_4 = var2_2.getSubject();
        }
        DownloadManagerApi.P((DownloadManagerApi)var16_15, (FragmentActivity)var37_29, (DownloadBean)var3_3, "post_audio_detail", (String)var18_17, (String)var19_18, (Subject)var4_4, null, 64, null);
        var4_4 = com.transsion.postdetail.helper.a.a;
        var6_6 = var1_1.d;
        var38_30 = this.getPageName();
        com.transsion.postdetail.helper.a.j((com.transsion.postdetail.helper.a)var4_4, (PostSubjectItem)var6_6, (String)var38_30, null, 4, null);
    }

    private final void clickLike() {
        Object object = m.a;
        int n8 = ((m)object).e() ? 1 : 0;
        if (n8 != 0) {
            Object object2;
            object = this.d;
            boolean bl = false;
            Boolean bl2 = null;
            if (object != null) {
                object = ((PostSubjectItem)object).getHasLike();
                object2 = Boolean.TRUE;
                n8 = Intrinsics.c(object, object2);
            } else {
                n8 = 0;
                object = null;
            }
            object2 = this.getViewModel();
            Object object3 = this.d;
            object3 = object3 != null ? ((PostSubjectItem)object3).getPostId() : null;
            ((PostDetailViewModel)object2).G((String)object3, n8);
            com.transsion.postdetail.helper.a a9 = com.transsion.postdetail.helper.a.a;
            PostSubjectItem postSubjectItem = this.d;
            if (postSubjectItem != null) {
                object = postSubjectItem.getHasLike();
                bl2 = Boolean.TRUE;
                bl = Intrinsics.c(object, bl2);
            }
            String string2 = this.getPageName();
            int n9 = 8;
            com.transsion.postdetail.helper.a.q(a9, postSubjectItem, bl, string2, null, n9, null);
        } else {
            object = uh.b.a;
            int n10 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n10);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void doShare() {
        boolean bl;
        PostDetailCommonFragment postDetailCommonFragment = this;
        Object object = this.getMLoginApi();
        Object object2 = null;
        if (object != null) {
            object = object.i();
        } else {
            bl = false;
            object = null;
        }
        Object object3 = object != null ? ((UserInfo)object).getUserId() : null;
        if (object3 != null && (bl = Intrinsics.c(object = ((UserInfo)object).getUserId(), object3 = (object3 = postDetailCommonFragment.d) != null && (object3 = ((PostSubjectItem)object3).getUser()) != null ? ((User)object3).getUserId() : null))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = bl;
        object3 = ShareDialogFragment.s;
        PostType postType = PostType.POST_TYPE;
        object = postDetailCommonFragment.d;
        Object object4 = object != null ? (object = ((PostSubjectItem)object).getPostId()) : null;
        object = postDetailCommonFragment.d;
        Object object5 = object != null && (object = ((PostSubjectItem)object).getUser()) != null ? (object = ((User)object).getUserId()) : null;
        String string2 = ReportType.POST.getValue();
        object = postDetailCommonFragment.d;
        if (object != null) {
            object2 = ((PostSubjectItem)object).getTitle();
        }
        String string3 = postDetailCommonFragment.a;
        object = ShareDialogFragment$a.b((ShareDialogFragment$a)object3, postType, (String)object4, (String)object5, string2, (String)object2, "", false, bl2, false, "postdetail", string3, null, 2304, null);
        object2 = new PostDetailCommonFragment$b(postDetailCommonFragment);
        ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
        object2 = this.getChildFragmentManager();
        ((DialogFragment)object).show((FragmentManager)object2, "share");
        com.transsion.postdetail.helper.a a9 = com.transsion.postdetail.helper.a.a;
        object4 = postDetailCommonFragment.d;
        object5 = this.getPageName();
        com.transsion.postdetail.helper.a.B(a9, (PostSubjectItem)object4, (String)object5, null, 4, null);
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.h.getValue();
    }

    private final PostDetailViewModel getViewModel() {
        return (PostDetailViewModel)this.f.getValue();
    }

    private final void initPlayer() {
        com.transsion.ninegridview.a a9 = new com.transsion.ninegridview.a();
        a9.h();
        a9.i();
        Object object = this.requireContext();
        Object object2 = "requireContext(...)";
        Intrinsics.g(object, (String)object2);
        a9.j((Context)object);
        object = a9.g();
        if (object != null) {
            ((qn.a)object).a();
        }
        if ((object = a9.g()) != null) {
            object2 = this.d;
            Object object3 = (p)this.getMViewBinding();
            object3 = object3 != null ? ((p)object3).r : null;
            ((qn.a)object).s((PostSubjectItem)object2, (View)object3, 0);
        }
        if ((object = a9.g()) != null) {
            boolean bl = true;
            ((qn.a)object).y(bl);
        }
        this.i = a9;
    }

    public static /* synthetic */ void j0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        PostDetailCommonFragment.b1(postDetailCommonFragment, view);
    }

    public static /* synthetic */ void k0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        PostDetailCommonFragment.H0(postDetailCommonFragment, view);
    }

    public static /* synthetic */ Unit l0(PostDetailCommonFragment postDetailCommonFragment, String string2) {
        return PostDetailCommonFragment.K0(postDetailCommonFragment, string2);
    }

    private final void loadData() {
        Object object = this.d;
        String string2 = "";
        if (object != null) {
            int n8;
            String string3;
            if (object != null) {
                string3 = this.a;
                ((PostSubjectItem)object).setTran_ops(string3);
            }
            this.updatePostDetail();
            object = ((PostSubjectItem)object).getSubject();
            if (object != null && (object = ((Subject)object).getSubjectId()) != null && (n8 = object.length()) == 0) {
                object = this.getViewModel();
                string3 = this.b;
                if (string3 != null) {
                    string2 = string3;
                }
                ((PostDetailViewModel)object).x(string2);
            }
        } else {
            this.showLoadingView();
            object = this.getViewModel();
            String string4 = this.b;
            if (string4 != null) {
                string2 = string4;
            }
            ((PostDetailViewModel)object).x(string2);
        }
    }

    public static /* synthetic */ Unit m0(PostDetailCommonFragment postDetailCommonFragment) {
        return PostDetailCommonFragment.R0(postDetailCommonFragment);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void n0(PostDetailCommonFragment postDetailCommonFragment) {
        PostDetailCommonFragment.U0(postDetailCommonFragment);
    }

    public static /* synthetic */ void o0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        PostDetailCommonFragment.D0(postDetailCommonFragment, view);
    }

    private final void observeLike() {
        a2 a22 = new a2(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = LikeEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        kotlinx.coroutines.a2 a23 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a23, false, a22);
    }

    public static /* synthetic */ Unit p0(PostDetailCommonFragment postDetailCommonFragment) {
        return PostDetailCommonFragment.S0(postDetailCommonFragment);
    }

    public static /* synthetic */ ILoginApi q0() {
        return PostDetailCommonFragment.mLoginApi_delegate$lambda$0();
    }

    public static /* synthetic */ Unit r0(PostDetailCommonFragment postDetailCommonFragment, AddToDownloadEvent addToDownloadEvent) {
        return PostDetailCommonFragment.M0(postDetailCommonFragment, addToDownloadEvent);
    }

    public static /* synthetic */ Unit s0(PostDetailCommonFragment postDetailCommonFragment) {
        return PostDetailCommonFragment.Q0(postDetailCommonFragment);
    }

    private final void setPTParams(PostSubjectItem object) {
        Object object2;
        Object object3;
        Object object4;
        boolean bl;
        Object object5 = this.getLogViewConfig();
        if (object5 != null) {
            bl = true;
            ((hj.b)object5).k(bl);
        }
        if ((object5 = this.getLogViewConfig()) != null) {
            object4 = ((PostSubjectItem)object).getRec_ops();
            ((hj.b)object5).n((String)object4);
        }
        object5 = ((PostSubjectItem)object).getPostId();
        boolean bl2 = TextUtils.isEmpty((CharSequence)object5);
        object4 = "";
        if (!bl2 && (object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object3 = ((PostSubjectItem)object).getPostId();
            if (object3 == null) {
                object3 = object4;
            }
            object2 = "post_id";
            object5.put(object2, object3);
        }
        object5 = ((PostSubjectItem)object).getMedia();
        object3 = null;
        if (object5 != null) {
            object5 = ((Media)object5).getMediaType();
        } else {
            bl2 = false;
            object5 = null;
        }
        bl2 = TextUtils.isEmpty((CharSequence)object5);
        if (!bl2 && (object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object2 = ((PostSubjectItem)object).getMedia();
            if (object2 != null && (object2 = ((Media)object2).getMediaType()) != null) {
                object4 = object2;
            }
            object2 = "post_media_type";
            object5.put(object2, object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object4 = ((PostSubjectItem)object).getSubject();
            if (object4 != null) {
                object4 = ((Subject)object4).getSubjectId();
            } else {
                bl = false;
                object4 = null;
            }
            object2 = "subject_id";
            object5.put(object2, object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            if ((object = ((PostSubjectItem)object).getSubject()) != null) {
                object3 = ((Subject)object).getHasResource();
            }
            object = String.valueOf(object3);
            object4 = "has_resource";
            object5.put(object4, object);
        }
    }

    private final void showCommentsDialog() {
        Object object = ImmVideoCommentDialog.m;
        Object object2 = this.d;
        object = ImmVideoCommentDialog$a.b((ImmVideoCommentDialog$a)object, (PostSubjectItem)object2, null, null, null, 14, null);
        object2 = new PostDetailCommonFragment$d(this);
        ((ImmVideoCommentDialog)object).A0((CommentFragment$b)object2);
        object2 = this.getChildFragmentManager();
        Intrinsics.g(object2, "getChildFragmentManager(...)");
        ((BaseDialog)object).show((FragmentManager)object2, "PostDetailCommentsFragment.TAG_POST_DETAIL_COMMENTS_FRAGMENT");
    }

    public static /* synthetic */ void t0(String string2, m0 m02, String string3, PostDetailCommonFragment postDetailCommonFragment) {
        PostDetailCommonFragment.W0(string2, m02, string3, postDetailCommonFragment);
    }

    public static /* synthetic */ Unit u0(boolean bl, PostDetailCommonFragment postDetailCommonFragment, View view, String string2) {
        return PostDetailCommonFragment.X0(bl, postDetailCommonFragment, view, string2);
    }

    private final void updatePostDetail() {
        Object object = this.d;
        if (object != null) {
            Object object2;
            Object object3 = (p)this.getMViewBinding();
            Boolean bl = null;
            if (object3 != null) {
                float f9;
                int n8;
                object2 = ((p)object3).A;
                Object object4 = ((PostSubjectItem)object).getUser();
                if (object4 != null) {
                    object4 = ((User)object4).getNickname();
                } else {
                    n8 = 0;
                    object4 = null;
                    f9 = 0.0f;
                }
                ((TextView)object2).setText((CharSequence)object4);
                object2 = ((p)object3).n;
                f9 = 28.0f;
                n8 = a0.a(f9);
                Object object5 = ej.f.a;
                Object object6 = ((View)object2).getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object6, string2);
                object5 = ((f$a)object5).m((Context)object6);
                object6 = ((PostSubjectItem)object).getUser();
                if (object6 == null || (object6 = ((User)object6).getAvatar()) == null) {
                    object6 = "";
                }
                object5 = ((f$b)object5).g((String)object6).m(n8);
                object4 = ((f$b)object5).c(n8);
                Intrinsics.e(object2);
                ((f$b)object4).d((ImageView)object2);
                object2 = ((PostSubjectItem)object).getGroup();
                object4 = "tvSubject";
                if (object2 != null) {
                    object2 = ((p)object3).z;
                    object5 = ((PostSubjectItem)object).getGroup();
                    object5 = object5 != null ? ((Group)object5).getName() : null;
                    ((TextView)object2).setText((CharSequence)object5);
                    object2 = ((p)object3).z;
                    Intrinsics.g(object2, (String)object4);
                    jg.c.k((View)object2);
                    object2 = ((p)object3).z;
                    object4 = new k2(this);
                    ((View)object2).setOnClickListener((View.OnClickListener)object4);
                } else {
                    object2 = ((p)object3).z;
                    Intrinsics.g(object2, (String)object4);
                    jg.c.g((View)object2);
                }
                object2 = ((p)object3).x;
                object4 = ((PostSubjectItem)object).getCreatedAt();
                if (object4 == null) {
                    Intrinsics.e(object2);
                    jg.c.g((View)object2);
                } else {
                    Intrinsics.e(object2);
                    jg.c.k((View)object2);
                    object4 = ((PostSubjectItem)object).getCreatedAt();
                    long l8 = object4 != null ? Long.parseLong((String)object4) : 0L;
                    object4 = n.a(l8);
                    ((TextView)object2).setText((CharSequence)object4);
                }
                object3 = ((p)object3).t;
                object2 = this.getPageName();
                object4 = new l2(this);
                ((PostDetailSubjectView)object3).showData((PostSubjectItem)object, (String)object2, (Function0)object4);
            }
            object3 = ((PostSubjectItem)object).getSubjectRate();
            this.Y0((Integer)object3);
            object3 = ((PostSubjectItem)object).getMedia();
            this.T0((Media)object3);
            this.setPTParams((PostSubjectItem)object);
            object3 = ((PostSubjectItem)object).getTitle();
            object2 = ((PostSubjectItem)object).getContent();
            object = ((PostSubjectItem)object).getLink();
            object = object != null ? ((Link)object).getUrl() : null;
            this.V0((String)object3, (String)object2, (String)object);
            this.F0();
            object = this.d;
            if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null) {
                bl = ((Subject)object).getHasResource();
            }
            this.a1(bl);
            this.O0();
        }
    }

    public static /* synthetic */ Unit v0(PostDetailCommonFragment postDetailCommonFragment, PostSubjectItem postSubjectItem) {
        return PostDetailCommonFragment.J0(postDetailCommonFragment, postSubjectItem);
    }

    public static /* synthetic */ Unit w0(PostDetailCommonFragment postDetailCommonFragment, LikeEvent likeEvent) {
        return PostDetailCommonFragment.N0(postDetailCommonFragment, likeEvent);
    }

    public static /* synthetic */ Unit x0(PostDetailCommonFragment postDetailCommonFragment) {
        return PostDetailCommonFragment.c1(postDetailCommonFragment);
    }

    public static /* synthetic */ void y0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        PostDetailCommonFragment.I0(postDetailCommonFragment, view);
    }

    public static /* synthetic */ Unit z0(PostDetailCommonFragment postDetailCommonFragment) {
        return PostDetailCommonFragment.P0(postDetailCommonFragment);
    }

    public p E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = p.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public abstract void F0();

    public abstract void G0();

    public final PostSubjectItem getMPostDetailBean() {
        return this.d;
    }

    public abstract String getPageName();

    public String getPageStateLayoutTitle() {
        return "";
    }

    public abstract void initAudioListener();

    public void initListener() {
        Object object;
        Object object2 = (p)this.getMViewBinding();
        if (object2 != null && (object2 = ((p)object2).o) != null) {
            object = new g2(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        object2 = o.a;
        object = (p)this.getMViewBinding();
        AppCompatTextView appCompatTextView = null;
        object = object != null ? ((p)object).n : null;
        View[] viewArray = (View[])this.getMViewBinding();
        if (viewArray != null) {
            appCompatTextView = viewArray.A;
        }
        viewArray = new View[]{object, appCompatTextView};
        object = new h2(this);
        ((o)object2).a(viewArray, (View.OnClickListener)object);
    }

    public void initViewData() {
        this.Z0();
        this.G0();
        this.initAudioListener();
        this.loadData();
        this.C0();
        this.L0();
    }

    public void initViewModel() {
        Object object = this.getViewModel();
        Object object2 = ((PostDetailViewModel)object).A();
        Object object3 = new m2(this);
        PostDetailCommonFragment$c postDetailCommonFragment$c = new PostDetailCommonFragment$c((Function1)object3);
        ((LiveData)object2).j(this, postDetailCommonFragment$c);
        object = ((PostDetailViewModel)object).t();
        object2 = new n2(this);
        object3 = new PostDetailCommonFragment$c((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        this.observeLike();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        com.transsion.ninegridview.a a9 = this.i;
        if (a9 != null) {
            a9.f();
        }
    }

    public void onPause() {
        super.onPause();
        com.transsion.ninegridview.a a9 = this.i;
        if (a9 != null) {
            a9.k();
        }
    }

    public void onResume() {
        super.onResume();
        com.transsion.ninegridview.a a9 = this.i;
        if (a9 != null) {
            a9.l();
        }
    }

    public void receiveArguments() {
        boolean bl;
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.b = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "from_comment";
            bl = ((BaseBundle)object).getBoolean(string2);
        } else {
            bl = false;
            object = null;
        }
        this.c = bl;
        object = this.getArguments();
        if (object != null) {
            string2 = "rec_ops";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.a = object;
        object = this.getArguments();
        if (object != null && (object = ((Bundle)object).getSerializable(string2 = "item_object")) != null) {
            object2 = object;
            object2 = (PostSubjectItem)object;
        }
        this.d = object2;
    }

    public void retryLoadData() {
    }
}

