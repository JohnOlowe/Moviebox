/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import cn.m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.b;
import com.transsion.baseui.util.n;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.activity.MovieDetailActivity$a;
import com.transsion.moviedetail.adapter.l;
import com.transsion.moviedetail.adapter.p;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment$a;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment$a;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment$b;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment$c;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment$d;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment;
import com.transsion.moviedetail.fragment.VideoDetailSeasonsSelectFragment$a;
import com.transsion.moviedetail.fragment.a1;
import com.transsion.moviedetail.fragment.b1;
import com.transsion.moviedetail.fragment.c1;
import com.transsion.moviedetail.fragment.d1;
import com.transsion.moviedetail.fragment.e1;
import com.transsion.moviedetail.fragment.f1;
import com.transsion.moviedetail.fragment.g1;
import com.transsion.moviedetail.fragment.o0;
import com.transsion.moviedetail.fragment.p0;
import com.transsion.moviedetail.fragment.q0;
import com.transsion.moviedetail.fragment.r0;
import com.transsion.moviedetail.fragment.s0;
import com.transsion.moviedetail.fragment.t0;
import com.transsion.moviedetail.fragment.u0;
import com.transsion.moviedetail.fragment.v0;
import com.transsion.moviedetail.fragment.w0;
import com.transsion.moviedetail.fragment.x0;
import com.transsion.moviedetail.fragment.y0;
import com.transsion.moviedetail.fragment.z0;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.videodetail.api.IStreamDetailService;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.util.DownloadUtil;
import hj.i;
import ig.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import jn.f;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a;
import lg.a$a;
import uh.b$a;

public final class ResourceDetectorFragment
extends PageStatusFragment {
    public static final ResourceDetectorFragment$a o;
    private String a;
    private Subject b;
    private final Lazy c;
    private String d;
    private boolean e;
    private String f;
    private Map g;
    private com.transsion.moviedetail.adapter.n h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private final Lazy m;
    private boolean n;

    static {
        ResourceDetectorFragment$a resourceDetectorFragment$a;
        o = resourceDetectorFragment$a = new ResourceDetectorFragment$a(null);
    }

    public ResourceDetectorFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new ResourceDetectorFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new ResourceDetectorFragment$special$$inlined$activityViewModels$default$2(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = new LinkedHashMap();
        this.g = object;
        this.i = 1;
        this.j = 480;
        object = Reflection.b(com.transsion.player.longvideo.helper.o0.class);
        super(this);
        super(this);
        this.m = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    public static /* synthetic */ Unit A0(ResourceDetectorFragment resourceDetectorFragment, DownloadListBean downloadListBean) {
        return ResourceDetectorFragment.a1(resourceDetectorFragment, downloadListBean);
    }

    public static /* synthetic */ void B0(ResourcesSeasonList resourcesSeasonList, ResourceDetectorFragment resourceDetectorFragment, List list2, View view) {
        ResourceDetectorFragment.f1(resourcesSeasonList, resourceDetectorFragment, list2, view);
    }

    public static final /* synthetic */ void C0(ResourceDetectorFragment resourceDetectorFragment, int n8, DownloadItem downloadItem, Integer n9) {
        resourceDetectorFragment.i1(n8, downloadItem, n9);
    }

    private final void D0() {
        boolean bl = this.e;
        if (bl) {
            bl = false;
            this.e = false;
            Object object = (m)this.getMViewBinding();
            if (object != null && (object = ((m)object).k) != null) {
                t0 t02 = new t0(this);
                ((View)object).post(t02);
            }
        }
    }

    private static final void E0(ResourceDetectorFragment object) {
        String string2 = ((ResourceDetectorFragment)object).f;
        if (string2 != null && (object = ((Fragment)object).getContext()) != null) {
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            String string3 = "subjectdetail";
            downloadManagerApi.y0(null, (Context)object, string3, string2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void F0(DownloadItem downloadItem, Integer n8, int n9, int n10) {
        Throwable throwable2;
        Object object;
        block28: {
            Object object2;
            String string2;
            Object object3;
            ResourceDetectorFragment resourceDetectorFragment;
            block27: {
                block26: {
                    resourceDetectorFragment = this;
                    try {
                        object3 = Result.Companion;
                        string2 = "";
                        if (downloadItem == null || (object = downloadItem.getUrl()) == null) break block26;
                        object2 = object;
                        break block27;
                    }
                    catch (Throwable throwable2) {
                        break block28;
                    }
                }
                object2 = string2;
            }
            Object object4 = downloadItem != null && (object = downloadItem.getResourceId()) != null ? object : string2;
            Object object5 = downloadItem != null && (object = downloadItem.getName()) != null ? object : string2;
            object = resourceDetectorFragment.b;
            Integer n11 = null;
            Object object6 = object != null && (object = ((Subject)object).getCover()) != null ? (object = ((Cover)object).getUrl()) : null;
            Object object7 = downloadItem != null ? (object = downloadItem.getSize()) : null;
            char c9 = (char)-1;
            Object object8 = null;
            Object object9 = null;
            String string3 = null;
            long l8 = 0L;
            int n12 = 0;
            long l9 = 0L;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            int n13 = -32;
            int n14 = -1;
            object = object3;
            {
                block32: {
                    block29: {
                        block31: {
                            block30: {
                                int n15;
                                object3 = new DownloadBean((String)object2, (String)object4, (String)object5, (String)object6, (Long)object7, null, null, null, null, null, l8, 0, 0, 0, l9, l10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l11, 0, 0, null, null, l12, null, null, l13, 0, l14, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n13, n14, c9, null);
                                if (downloadItem == null || (object = downloadItem.getUploadBy()) == null) {
                                    object = string2;
                                }
                                ((DownloadBean)object3).setUploadBy((String)object);
                                if (downloadItem == null || (object = downloadItem.getSourceUrl()) == null) {
                                    object = string2;
                                }
                                ((DownloadBean)object3).setSourceUrl((String)object);
                                object = downloadItem != null ? downloadItem.getPostId() : null;
                                ((DownloadBean)object3).setPostId((String)object);
                                object = null;
                                if (downloadItem != null && (object2 = downloadItem.getEpse()) != null) {
                                    n15 = (Integer)object2;
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setEpse(n15);
                                if (downloadItem != null) {
                                    n15 = downloadItem.getEp();
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setEp(n15);
                                if (downloadItem != null) {
                                    n15 = downloadItem.getSe();
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setSe(n15);
                                if (downloadItem != null && (object2 = downloadItem.getResolution()) != null) {
                                    n15 = (Integer)object2;
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setResolution(n15);
                                if (downloadItem != null) {
                                    object2 = downloadItem.getRequireMemberType();
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setRequireMemberType((Integer)object2);
                                n15 = n9;
                                ((DownloadBean)object3).setMultiresolution(n9);
                                object2 = resourceDetectorFragment.b;
                                if (object2 != null) {
                                    object2 = ((Subject)object2).getSubjectId();
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setSubjectId((String)object2);
                                object2 = resourceDetectorFragment.b;
                                if (object2 != null) {
                                    object2 = ((Subject)object2).getTitle();
                                } else {
                                    n15 = 0;
                                    object2 = null;
                                }
                                ((DownloadBean)object3).setSubjectName((String)object2);
                                n15 = 1;
                                int n16 = n10 + 1;
                                ((DownloadBean)object3).setResourcePosition(n16);
                                object4 = DownloadBean.Companion;
                                object5 = resourceDetectorFragment.b;
                                if (object5 != null) {
                                    n11 = ((Subject)object5).getSubjectType();
                                }
                                object5 = n11;
                                n16 = ((DownloadBean$a)object4).c(n11);
                                ((DownloadBean)object3).setType(n16);
                                object4 = resourceDetectorFragment.b;
                                if (object4 != null && (object4 = ((Subject)object4).getSubjectType()) != null) {
                                    n16 = (Integer)object4;
                                } else {
                                    object4 = SubjectType.MOVIE;
                                    n16 = ((SubjectType)((Object)object4)).getValue();
                                }
                                ((DownloadBean)object3).setSubjectType(n16);
                                if (n8 != null) {
                                    n15 = n8;
                                }
                                ((DownloadBean)object3).setTotalEpisode(n15);
                                object3 = resourceDetectorFragment.b;
                                if (object3 == null || (object3 = ((Subject)object3).getResourceDetectors()) == null) break block29;
                                object2 = object3;
                                object2 = (Collection)object3;
                                n15 = object2.isEmpty() ? 1 : 0;
                                if (n15 != 0) break block30;
                                object3 = object3.get(0);
                                object3 = (ResourceDetectors)object3;
                                if ((object3 = ((ResourceDetectors)object3).getResourceLink()) != null) break block31;
                            }
                            object3 = string2;
                        }
                        object8 = object3;
                        break block32;
                    }
                    object8 = string2;
                }
                object3 = DownloadManagerApi.j;
                object = ((DownloadManagerApi$a)object3).a();
                object2 = this.requireActivity();
                object3 = "requireActivity(...)";
                Intrinsics.g(object2, (String)object3);
                object4 = resourceDetectorFragment.b;
                object5 = "subjectdetail";
                object7 = resourceDetectorFragment.d;
                object9 = downloadItem != null && (object3 = downloadItem.getResourceId()) != null ? object3 : string2;
                string3 = resourceDetectorFragment.a;
                int n17 = resourceDetectorFragment.i;
                n12 = 776;
                object6 = null;
                DownloadManagerApi.N((DownloadManagerApi)object, (FragmentActivity)object2, (Subject)object4, (String)object5, null, (String)object7, (String)object8, (String)object9, string3, null, false, n17, false, n12, null);
                object3 = Unit.a;
                Result.constructor-impl(object3);
                return;
            }
        }
        object = Result.Companion;
        Object object10 = ResultKt.a(throwable2);
        Result.constructor-impl(object10);
    }

    private final MovieDetailViewModel G0() {
        return (MovieDetailViewModel)this.c.getValue();
    }

    private final com.transsion.player.longvideo.helper.o0 H0() {
        return (com.transsion.player.longvideo.helper.o0)this.m.getValue();
    }

    private final void J0() {
        Object object;
        boolean bl;
        Object object2 = this.b;
        if (object2 != null && (object2 = ((Subject)object2).getResourceDetectors()) != null && !(bl = object2.isEmpty()) && (object = (m)this.getMViewBinding()) != null && (object = ((m)object).k) != null) {
            Object object3 = this.requireContext();
            Object object4 = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
            float f9 = 8.0f;
            int n8 = a0.a(f9);
            object4 = new j(n8);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
            int n9 = 0;
            object4 = null;
            object3 = (ResourceDetectors)object2.get(0);
            n8 = ((ResourceDetectors)object3).isMultiResolution() ? 1 : 0;
            VipInfo vipInfo = null;
            if (n8 != 0) {
                object4 = ((ResourceDetectors)object2.get(0)).getResolutionList();
                Subject subject = this.b;
                object3 = new p(subject, (List)object4);
                if ((object4 = ((p)object3).D1()) != null) {
                    vipInfo = ((Subject)object4).getVipInfo();
                }
                ((p)object3).H1(vipInfo);
                n9 = R$id.itemRoot;
                object4 = new int[]{n9};
                ((BaseQuickAdapter)object3).l((int[])object4);
                object4 = new u0((p)object3, this, (List)object2);
                ((BaseQuickAdapter)object3).s1((p6.b)object4);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            } else {
                object3 = this.b;
                object4 = new l((Subject)object3, (List)object2);
                if ((object2 = ((l)object4).D1()) != null) {
                    vipInfo = ((Subject)object2).getVipInfo();
                }
                ((l)object4).H1(vipInfo);
                int n10 = R$id.itemRoot;
                object2 = new int[]{n10};
                ((BaseQuickAdapter)object4).l((int[])object2);
                object2 = new v0(this);
                ((BaseQuickAdapter)object4).s1((p6.b)object2);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
            }
        }
    }

    private static final void K0(p p8, ResourceDetectorFragment resourceDetectorFragment, List list2, BaseQuickAdapter object, View object2, int n8) {
        Object object3 = "adapter";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "view");
        Object object4 = object = p8.getData().get(n8);
        object4 = (DownloadItem)object;
        object = new Object[]{};
        object2 = IMemberApi.class;
        object = (IMemberApi)TheRouter.d((Class)object2, (Object[])object);
        if (object != null) {
            ResourceDetectorFragment$b resourceDetectorFragment$b;
            object2 = ((DownloadItem)object4).getResolution();
            object3 = resourceDetectorFragment$b;
            resourceDetectorFragment$b = new ResourceDetectorFragment$b(resourceDetectorFragment, n8, (DownloadItem)object4, list2, p8);
            object.o((Integer)object2, resourceDetectorFragment$b);
        }
    }

    private static final void L0(ResourceDetectorFragment resourceDetectorFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        resourceDetectorFragment.h1(n8);
    }

    private final void M0(List list2) {
    }

    private static final void N0(ResourceDetectorFragment object, View object2) {
        object2 = ((ResourceDetectorFragment)object).b;
        if (object2 != null && (object2 = ((Subject)object2).getResourceDetectors()) != null) {
            Object object3 = object2;
            object3 = (Collection)object2;
            boolean bl = object3.isEmpty();
            if (!bl) {
                bl = false;
                object2 = (ResourceDetectors)object2.get(0);
                object3 = ResourceDetectorDialogFragment.e;
                Object object4 = ((ResourceDetectorFragment)object).b;
                if (object4 == null || (object4 = ((Subject)object4).getTitle()) == null) {
                    object4 = "";
                }
                object2 = ((ResourceDetectorDialogFragment$a)object3).a((String)object4, (ResourceDetectors)object2);
                object = ((Fragment)object).getChildFragmentManager();
                Intrinsics.g(object, "getChildFragmentManager(...)");
                object3 = "ResourceDetectorFragment --> ";
                ((BaseDialog)object2).show((FragmentManager)object, (String)object3);
            }
        }
    }

    private static final void O0(ResourceDetectorFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((ResourceDetectorFragment)object).b;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void P0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        resourceDetectorFragment.l1();
    }

    private static final void Q0(ResourceDetectorFragment resourceDetectorFragment, View object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        Object object3 = "VideoEpisodeFragment";
        Class<IStreamDetailService> clazz = "tvLanguage click then switch audio track";
        r0 r02 = null;
        a$a.f((a$a)object2, (String)object3, (String)((Object)clazz), false, n8, null);
        object = resourceDetectorFragment.b;
        if (object != null && (object = ((Subject)object).getSubjectId()) != null && (object2 = resourceDetectorFragment.getParentFragment()) != null) {
            object3 = new Object[]{};
            clazz = IStreamDetailService.class;
            if ((object3 = (IStreamDetailService)TheRouter.d(clazz, (Object[])object3)) != null) {
                int n9 = R$id.fl_bottom_dialog_container;
                r02 = new r0(resourceDetectorFragment);
                object3.c((Fragment)object2, n9, (String)object, r02);
            }
        }
    }

    private static final Unit R0(ResourceDetectorFragment resourceDetectorFragment, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "info");
        resourceDetectorFragment.d1(dubsInfo);
        return Unit.a;
    }

    private static final void S0(ResourceDetectorFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((ResourceDetectorFragment)object).b;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private final void T0() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).g) != null) {
            q0 q02 = new q0();
            ((View)object).setOnClickListener(q02);
        }
    }

    private static final void U0(View object) {
        object = uh.b.a;
        int n8 = R$string.movie_detail_res_loading;
        ((b$a)object).d(n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void V0() {
        int n8 = this.l;
        if (n8 == 0) return;
        n8 = this.k;
        if (n8 == 0) {
            return;
        }
        n8 = this.i;
        int n9 = 1;
        if (n8 <= n9) {
            return;
        }
        this.k1();
        Object object = (ResourcesSeasonList)this.G0().L().f();
        if (object == null) return;
        if ((object = ((ResourcesSeasonList)object).getSeasons()) == null) return;
        Object object2 = DownloadUtil.a;
        int n10 = this.i;
        n8 = ((DownloadUtil)object2).t((List)object, n10);
        if (n8 <= 0) {
            n8 = this.j;
        }
        int n11 = n8;
        object = lg.a.a;
        int n12 = this.i;
        Object object3 = new StringBuilder();
        String string2 = "initOtherSe se:";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(n12);
        ((StringBuilder)object3).append(" resolution:");
        ((StringBuilder)object3).append(n8);
        object2 = ((StringBuilder)object3).toString();
        object3 = "ResourceDetectorFragment --> ";
        ((a$a)object).c((String)object3, (String)object2, n9 != 0);
        object2 = this.G0();
        object = this.b;
        if (object != null) {
            object = ((Subject)object).getSubjectId();
        } else {
            n8 = 0;
            object = null;
        }
        object3 = object;
        int n13 = this.i;
        int n14 = 1;
        int n15 = 3;
        ((MovieDetailViewModel)object2).x((String)object, n13, n14, n15, n11);
    }

    private static final Unit W0(ResourceDetectorFragment resourceDetectorFragment, Integer n8) {
        a$a a$a = lg.a.a;
        int n9 = resourceDetectorFragment.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("seObserve:");
        stringBuilder.append(n9);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "ResourceDetectorFragment --> ", string2, false, 4, null);
        resourceDetectorFragment.k1();
        return Unit.a;
    }

    private static final Unit X0(ResourceDetectorFragment object, Pair object2) {
        a$a a$a = lg.a.a;
        Object object3 = ((Pair)object2).getFirst();
        Object object4 = ((Pair)object2).getSecond();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u5b57\u5e55\u9009\u62e9\u4e86, name:");
        charSequence.append(object3);
        charSequence.append(", ");
        charSequence.append(object4);
        charSequence = charSequence.toString();
        int n8 = 4;
        object4 = "ResourceDetectorFragment --> ";
        object3 = a$a;
        a$a.f(a$a, (String)object4, (String)charSequence, false, n8, null);
        boolean bl = ((ResourceDetectorFragment)object).n;
        if (bl) {
            a$a.f(a$a, "ResourceDetectorFragment --> ", "\u5b57\u5e55\u9009\u62e9\u4e86, \u662f\u591a\u914d\u97f3\uff0c\u4e0d\u5c55\u793a\u5b57\u5e55", false, 4, null);
            return Unit.a;
        }
        if ((object = (m)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((m)object).l) != null) {
            object2 = (CharSequence)((Pair)object2).getFirst();
            ((TextView)object).setText((CharSequence)object2);
        }
        return Unit.a;
    }

    private static final Unit Y0(ResourceDetectorFragment object, List collection) {
        boolean bl;
        if ((collection = (Collection)collection) != null && !(bl = collection.isEmpty())) {
            if ((object = (m)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((m)object).l) != null) {
                jg.c.k((View)object);
            }
            return Unit.a;
        }
        if ((object = (m)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((m)object).l) != null) {
            jg.c.g((View)object);
        }
        return Unit.a;
    }

    private static final Unit Z0(ResourceDetectorFragment resourceDetectorFragment, ResourcesSeasonList resourcesSeasonList) {
        Object object;
        boolean bl;
        resourceDetectorFragment.l = bl = true;
        if (resourcesSeasonList != null) {
            object = resourcesSeasonList.getSeasons();
        } else {
            bl = false;
            object = null;
        }
        resourceDetectorFragment.e1(resourcesSeasonList, (List)object);
        a$a a$a = lg.a.a;
        int n8 = resourceDetectorFragment.i;
        object = new StringBuilder();
        ((StringBuilder)object).append("seasonListObserve:");
        ((StringBuilder)object).append(n8);
        String string2 = ((StringBuilder)object).toString();
        a$a.f(a$a, "ResourceDetectorFragment --> ", string2, false, 4, null);
        resourceDetectorFragment.V0();
        return Unit.a;
    }

    private static final Unit a1(ResourceDetectorFragment resourceDetectorFragment, DownloadListBean serializable) {
        Object object = lg.a.a;
        int n8 = resourceDetectorFragment.i;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("downloadListPreload Observe:");
        ((StringBuilder)object2).append(n8);
        object2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        Object object3 = "ResourceDetectorFragment --> ";
        a$a.f((a$a)object, (String)object3, (String)object2, false, n9, null);
        resourceDetectorFragment.k = true;
        int n10 = resourceDetectorFragment.c1();
        if (n10 != 0) {
            n10 = serializable != null && (object = serializable.getResolution()) != null ? (Integer)object : 480;
            resourceDetectorFragment.j = n10;
            if (serializable != null && (object = serializable.getItems()) != null) {
                object3 = object;
                object3 = (Collection)object;
                n8 = object3.isEmpty() ? 1 : 0;
                if (n8 == 0) {
                    object3 = resourceDetectorFragment.g;
                    int n11 = resourceDetectorFragment.i;
                    object2 = n11;
                    object3.put(object2, object);
                    serializable = serializable.getTotalEpisode();
                    resourceDetectorFragment.m1((List)object, (Integer)serializable);
                }
            }
            resourceDetectorFragment.V0();
        }
        return Unit.a;
    }

    private static final Unit b1(ResourceDetectorFragment resourceDetectorFragment, DownloadListBean serializable) {
        resourceDetectorFragment.hideLoading();
        Object object = MovieDetailActivity.t;
        Object object2 = "\u83b7\u53d6\u5230\u6570\u636e\u4e4b\u540e\u5c55\u793a\u6570\u636e";
        ((MovieDetailActivity$a)object).a((String)object2);
        int n8 = resourceDetectorFragment.c1();
        if (n8 != 0) {
            n8 = serializable != null && (object = serializable.getResolution()) != null ? (Integer)object : 480;
            resourceDetectorFragment.j = n8;
            if (serializable != null && (object = serializable.getItems()) != null) {
                object2 = object;
                object2 = (Collection)object;
                boolean bl = object2.isEmpty();
                if (!bl) {
                    object2 = resourceDetectorFragment.g;
                    int n9 = resourceDetectorFragment.i;
                    Integer n10 = n9;
                    object2.put(n10, object);
                    serializable = serializable.getTotalEpisode();
                    resourceDetectorFragment.m1((List)object, (Integer)serializable);
                }
            }
        }
        return Unit.a;
    }

    private final boolean c1() {
        Object object = this.b;
        if (object != null && (object = ((Subject)object).getResourceDetectors()) != null) {
            Object object2 = object;
            object2 = (Collection)object;
            boolean bl = object2.isEmpty();
            if (!bl) {
                return ((ResourceDetectors)object.get(0)).isCollection();
            }
        }
        return false;
    }

    private final void d1(DubsInfo dubsInfo) {
        this.G0().P().q(dubsInfo);
    }

    private final void e1(ResourcesSeasonList object, List list2) {
        Object object2;
        int n8;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        int n9 = 1;
        if (n8 <= n9) {
            object = (m)this.getMViewBinding();
            if (object != null && (object = ((m)object).f) != null) {
                jg.c.g((View)object);
            }
            return;
        }
        if (list2 != null && (object2 = (m)this.getMViewBinding()) != null && (object2 = ((m)object2).f) != null) {
            jg.c.k((View)object2);
            w0 w02 = new w0((ResourcesSeasonList)object, this, list2);
            ((View)object2).setOnClickListener(w02);
        }
    }

    private static final void f1(ResourcesSeasonList object, ResourceDetectorFragment resourceDetectorFragment, List list2, View object2) {
        int n8;
        object2 = VideoDetailSeasonsSelectFragment.h;
        Serializable serializable = resourceDetectorFragment.b;
        if (serializable != null) {
            serializable = serializable.getSubjectType();
        } else {
            n8 = 0;
            serializable = null;
        }
        object = ((VideoDetailSeasonsSelectFragment$a)object2).a((ResourcesSeasonList)object, (Integer)serializable);
        int n9 = resourceDetectorFragment.i;
        ((VideoDetailSeasonsSelectFragment)object).x0(n9);
        object2 = resourceDetectorFragment.getParentFragment();
        if (object2 != null) {
            n8 = R$id.fl_bottom_dialog_container;
            ((BaseBottomDialogFragment)object).n0((Fragment)object2, n8);
        }
        object2 = new x0(list2, resourceDetectorFragment);
        ((VideoDetailSeasonsSelectFragment)object).w0((Function1)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit g1(List object, ResourceDetectorFragment resourceDetectorFragment, int n8) {
        String string2;
        Object object2;
        Object object3;
        int n9;
        Object object4;
        block6: {
            boolean bl;
            block5: {
                object4 = object;
                object4 = ((Iterable)object).iterator();
                do {
                    bl = object4.hasNext();
                    string2 = null;
                    if (!bl) break block5;
                    object3 = object2 = object4.next();
                } while ((n9 = ((ResourcesSeason)(object3 = (ResourcesSeason)object2)).getSe()) != n8);
                break block6;
            }
            bl = false;
            object2 = null;
        }
        object2 = (ResourcesSeason)object2;
        if (object2 == null) {
            return Unit.a;
        }
        resourceDetectorFragment.i = n8 = ((ResourcesSeason)object2).getSe();
        resourceDetectorFragment.k1();
        Object object5 = lg.a.a;
        int n10 = resourceDetectorFragment.i;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("seChange:");
        ((StringBuilder)object3).append(n10);
        String string3 = ((StringBuilder)object3).toString();
        int n11 = 4;
        int n12 = 0;
        Object object6 = "ResourceDetectorFragment --> ";
        int n13 = 0;
        object3 = object5;
        a$a.f((a$a)object5, (String)object6, string3, false, n11, null);
        object4 = resourceDetectorFragment.G0().K();
        object3 = resourceDetectorFragment.i;
        ((b0)object4).q(object3);
        object4 = com.transsion.baseui.util.n.a(((ResourcesSeason)object2).getSe());
        resourceDetectorFragment.j1((String)object4);
        object4 = resourceDetectorFragment.g;
        n9 = ((ResourcesSeason)object2).getSe();
        object3 = n9;
        boolean bl = object4.containsKey(object3);
        object3 = "se:";
        if (bl) {
            int n14 = resourceDetectorFragment.i;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(n14);
            ((StringBuilder)object4).append(" \u5df2\u6709\u7f13\u5b58, \u76f4\u63a5\u8bbe\u6570\u636e");
            string3 = ((StringBuilder)object4).toString();
            n11 = 4;
            n12 = 0;
            object6 = "ResourceDetectorFragment --> ";
            n13 = 0;
            object3 = object5;
            a$a.f((a$a)object5, (String)object6, string3, false, n11, null);
            object = resourceDetectorFragment.g;
            n8 = ((ResourcesSeason)object2).getSe();
            object5 = n8;
            object = (List)object.get(object5);
            if (object == null) return Unit.a;
            n8 = ((ResourcesSeason)object2).getMaxEp();
            object5 = n8;
            resourceDetectorFragment.m1((List)object, (Integer)object5);
            return Unit.a;
        }
        resourceDetectorFragment.showLoading();
        object4 = DownloadUtil.a;
        int n15 = resourceDetectorFragment.i;
        int n16 = ((DownloadUtil)object4).t((List)object, n15);
        if (n16 <= 0) {
            n16 = resourceDetectorFragment.j;
        }
        int n17 = n16;
        n16 = resourceDetectorFragment.i;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(n16);
        ((StringBuilder)object4).append(" \u65e0\u7f13\u5b58\uff0c\u8bf7\u6c42\u6570\u636e, resolution:");
        ((StringBuilder)object4).append(n17);
        object = ((StringBuilder)object4).toString();
        boolean bl2 = true;
        object3 = "ResourceDetectorFragment --> ";
        ((a$a)object5).c((String)object3, (String)object, bl2);
        object6 = resourceDetectorFragment.G0();
        object = resourceDetectorFragment.b;
        if (object != null) {
            string2 = ((Subject)object).getSubjectId();
        }
        string3 = string2;
        n13 = ((ResourcesSeason)object2).getSe();
        n11 = 1;
        n12 = 3;
        ((MovieDetailViewModel)object6).x(string2, n13, n11, n12, n17);
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private final void h1(int n8) {
        void var10_15;
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        int n10;
        Object object5;
        int n11;
        ResourceDetectorFragment resourceDetectorFragment;
        block17: {
            block13: {
                block16: {
                    block15: {
                        block14: {
                            resourceDetectorFragment = this;
                            n11 = n8;
                            object5 = this.b;
                            n10 = 1;
                            object4 = "";
                            if (object5 == null || (object5 = ((Subject)object5).getResourceDetectors()) == null) break block13;
                            object3 = object5;
                            object3 = (Collection)object5;
                            boolean bl2 = object3.isEmpty();
                            if (bl2) break block14;
                            object3 = ((ResourceDetectors)object5.get(0)).getResourceLink();
                            if (object3 == null) {
                                object3 = object4;
                            }
                            if ((object2 = ((ResourceDetectors)object5.get(0)).getResourceId()) != null) {
                                object4 = object2;
                            }
                            object5 = (ResourceDetectors)object5.get(0);
                            int n9 = ((ResourceDetectors)object5).isMultiResolution();
                            if (n9 != n10) break block15;
                            int n12 = n10;
                            break block16;
                        }
                        object3 = object4;
                    }
                    boolean bl2 = false;
                    object5 = null;
                }
                object = object3;
                break block17;
            }
            object = object4;
            boolean bl3 = false;
            object5 = null;
        }
        object3 = DownloadManagerApi.j;
        object2 = ((DownloadManagerApi$a)object3).a();
        Object object6 = resourceDetectorFragment.b;
        Object object7 = null;
        object6 = object6 != null ? ((Subject)object6).getSubjectId() : null;
        Object object8 = resourceDetectorFragment.b;
        if (object8 != null) {
            bl = ((Subject)object8).isSeries();
        } else {
            bl = false;
            object8 = null;
        }
        boolean bl4 = ((DownloadManagerApi)object2).w0((String)object6, (String)object4, bl, (boolean)var10_15);
        if (bl4) {
            Subject subject = resourceDetectorFragment.b;
            if (subject != null && (object6 = subject.getSubjectId()) != null && (object7 = this.getContext()) != null) {
                object2 = ((DownloadManagerApi$a)object3).a();
                int n13 = 8;
                object8 = "subjectdetail";
                Object var18_25 = null;
                DownloadManagerApi.z0((DownloadManagerApi)object2, (String)object6, (Context)object7, (String)object8, null, n13, null);
            }
        } else {
            object5 = resourceDetectorFragment.b;
            if (object5 != null && (object5 = ((Subject)object5).getResourceDetectors()) != null) {
                object4 = object5;
                object4 = (Collection)object5;
                int n14 = object4.isEmpty();
                if (!n14) {
                    if ((object5 = (ResourceDetectors)object5.get(0)) != null && (n14 = ((ResourceDetectors)object5).isMultiResolution()) == n10) {
                        if ((object5 = ((ResourceDetectors)object5).getResolutionList()) != null) {
                            object7 = object5 = object5.get(n11);
                            object7 = (DownloadItem)object5;
                        }
                        if (object7 != null) {
                            object5 = n10;
                            resourceDetectorFragment.F0((DownloadItem)object7, (Integer)object5, n10, n11);
                        }
                    } else {
                        object3 = ((DownloadManagerApi$a)object3).a();
                        object2 = this.requireActivity();
                        String string2 = "requireActivity(...)";
                        Intrinsics.g(object2, string2);
                        object6 = resourceDetectorFragment.b;
                        String string3 = resourceDetectorFragment.d;
                        String string4 = resourceDetectorFragment.a;
                        n11 = resourceDetectorFragment.i;
                        int n15 = 840;
                        object7 = "subjectdetail";
                        bl = false;
                        object8 = null;
                        DownloadManagerApi.N((DownloadManagerApi)object3, (FragmentActivity)object2, (Subject)object6, (String)object7, null, string3, (String)object, null, string4, null, false, n11, false, n15, null);
                    }
                }
            }
        }
    }

    private final void hideLoading() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).g) != null) {
            jg.c.g((View)object);
        }
    }

    private final void i1(int n8, DownloadItem object, Integer object2) {
        boolean bl;
        Object object3 = DownloadManagerApi.j;
        Object object4 = ((DownloadManagerApi$a)object3).a();
        String string2 = ((DownloadItem)object).getResourceId();
        Object object5 = this.b;
        boolean bl2 = object5 != null ? (bl = ((Subject)object5).isSeries()) : false;
        int n9 = 8;
        bl = false;
        object5 = null;
        int n10 = DownloadManagerApi.x0((DownloadManagerApi)object4, null, string2, bl2, false, n9, null) ? 1 : 0;
        if (n10 != 0) {
            String string3 = ((DownloadItem)object).getResourceId();
            if (string3 != null && (object = this.getContext()) != null) {
                object2 = ((DownloadManagerApi$a)object3).a();
                object3 = "subjectdetail";
                ((DownloadManagerApi)object2).y0(null, (Context)object, (String)object3, string3);
            }
        } else {
            object3 = this.b;
            if (object3 != null && (object3 = ((Subject)object3).getResourceDetectors()) != null) {
                object4 = object3;
                object4 = (Collection)object3;
                n10 = object4.isEmpty();
                if (n10 == 0) {
                    int n11;
                    if ((object3 = (ResourceDetectors)object3.get(0)) != null && (n10 = ((ResourceDetectors)object3).isMultiResolution()) == (n11 = 1)) {
                        object = ((ResourceDetectors)object3).getResolutionList();
                        if (object != null) {
                            object5 = object = object.get(n8);
                            object5 = (DownloadItem)object;
                        }
                        if (object5 != null) {
                            this.F0((DownloadItem)object5, (Integer)object2, n11, n8);
                        }
                    } else {
                        this.F0((DownloadItem)object, (Integer)object2, 0, n8);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void j0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        ResourceDetectorFragment.N0(resourceDetectorFragment, view);
    }

    private final void j1(String object) {
        i i8 = hj.i.a;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("type", "season_tab");
        linkedHashMap.put("title", (String)object);
        object = Unit.a;
        i8.p("subjectdetail", linkedHashMap);
    }

    public static /* synthetic */ void k0(p p8, ResourceDetectorFragment resourceDetectorFragment, List list2, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ResourceDetectorFragment.K0(p8, resourceDetectorFragment, list2, baseQuickAdapter, view, n8);
    }

    private final void k1() {
        int n8;
        Object object = this.b;
        int n9 = 0;
        String string2 = null;
        int n10 = 1;
        if (object != null && (n8 = ((Subject)object).isTvType()) == n10) {
            object = (m)this.getMViewBinding();
            if (object != null && (object = ((m)object).f) != null) {
                Context context = this.getContext();
                if (context != null) {
                    n9 = com.transsnet.downloader.R$string.download_video_detail_season_index;
                    int n11 = this.i;
                    String string3 = jn.f.a(n11);
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = string3;
                    string2 = context.getString(n9, objectArray);
                }
                ((TextView)object).setText(string2);
            }
        } else {
            object = this.b;
            if (object != null && (n8 = ((Subject)object).isEduType()) == n10 && (object = (m)this.getMViewBinding()) != null && (object = ((m)object).f) != null) {
                Context context = this.getContext();
                if (context != null) {
                    n9 = com.transsnet.downloader.R$string.download_video_detail_unit_index;
                    int n12 = this.i;
                    String string4 = jn.f.a(n12);
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = string4;
                    string2 = context.getString(n9, objectArray);
                }
                ((TextView)object).setText(string2);
            }
        }
    }

    public static /* synthetic */ Unit l0(ResourceDetectorFragment resourceDetectorFragment, Integer n8) {
        return ResourceDetectorFragment.W0(resourceDetectorFragment, n8);
    }

    private final void l1() {
        Object object;
        ResourceDetectorFragment resourceDetectorFragment = this;
        Object object2 = this.b;
        Object object3 = "";
        if (object2 != null && (object2 = ((Subject)object2).getResourceDetectors()) != null) {
            object = object2;
            object = (Collection)object2;
            boolean bl = object.isEmpty();
            if (!bl) {
                bl = false;
                object = null;
                if ((object2 = ((ResourceDetectors)object2.get(0)).getResourceLink()) != null) {
                    object3 = object2;
                }
            }
        }
        object = DownloadManagerApi.j.a();
        FragmentActivity fragmentActivity = this.requireActivity();
        Intrinsics.g(fragmentActivity, "requireActivity(...)");
        Subject subject = resourceDetectorFragment.b;
        String string2 = resourceDetectorFragment.d;
        String string3 = resourceDetectorFragment.a;
        int n8 = resourceDetectorFragment.i;
        DownloadManagerApi.N((DownloadManagerApi)object, fragmentActivity, subject, "subjectdetail", null, string2, (String)object3, null, string3, null, false, n8, false, 840, null);
    }

    public static /* synthetic */ void m0(ResourceDetectorFragment resourceDetectorFragment, Integer n8, BaseQuickAdapter baseQuickAdapter, View view, int n9) {
        ResourceDetectorFragment.n1(resourceDetectorFragment, n8, baseQuickAdapter, view, n9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void m1(List object, Integer object2) {
        Throwable throwable2;
        block11: {
            int n8;
            int n9;
            int n10;
            Object object3 = new ArrayList();
            Object object4 = this.getContext();
            n10 = object4 != null && (n10 = (int)(com.transsion.baseui.util.b.a((Context)object4) ? 1 : 0)) == (n9 = 1) ? 6 : 3;
            n9 = object.size();
            if (n9 > n10) {
                n8 = 0;
                object3 = object.subList(0, n10);
                object = (m)this.getMViewBinding();
                if (object != null && (object = ((m)object).m) != null) {
                    jg.c.k((View)object);
                }
            } else {
                object = (Collection)object;
                object3.addAll(object);
            }
            try {
                object = Result.Companion;
                object = this.h;
                if (object != null) {
                    if (object == null) return;
                    object3 = (Collection)object3;
                    ((BaseQuickAdapter)object).n1((Collection)object3);
                    return;
                }
            }
            catch (Throwable throwable2) {
                break block11;
            }
            object = this.getMViewBinding();
            object = (m)object;
            n9 = 0;
            Object object5 = null;
            if (object != null && (object = ((m)object).k) != null) {
                Object object6 = this.requireContext();
                Object object7 = new GridLayoutManager((Context)object6, n10);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object7);
                object4 = new ResourceDetectorFragment$d();
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
                object7 = this.b;
                if (object7 == null || (object7 = ((Subject)object7).getTitle()) == null) {
                    object7 = "";
                }
                object6 = (object6 = this.b) != null ? ((Subject)object6).getDuration() : null;
                Serializable serializable = new StringBuilder();
                ((StringBuilder)serializable).append((String)object6);
                object6 = ((StringBuilder)serializable).toString();
                serializable = this.b;
                serializable = serializable != null ? ((Subject)serializable).getSubjectType() : null;
                this.h = object4 = new com.transsion.moviedetail.adapter.n((String)object7, (String)object6, (List)object3, (Integer)serializable);
                object3 = this.b;
                if (object3 != null) {
                    object3 = ((Subject)object3).getVipInfo();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                ((com.transsion.moviedetail.adapter.n)object4).M1((VipInfo)object3);
                object3 = this.b;
                ((com.transsion.moviedetail.adapter.n)object4).L1((Subject)object3);
                n8 = R$id.itemRoot;
                object3 = new int[]{n8};
                ((BaseQuickAdapter)object4).l((int[])object3);
                object3 = new s0(this, (Integer)object2);
                ((BaseQuickAdapter)object4).s1((p6.b)object3);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
                object2 = this.getMViewBinding();
                object2 = (m)object2;
                if (object2 != null && (object2 = ((m)object2).k) != null) {
                    ((RecyclerView)object2).setItemAnimator(null);
                }
                object5 = object;
            }
            Result.constructor-impl(object5);
            return;
        }
        object2 = Result.Companion;
        Object object8 = ResultKt.a(throwable2);
        Result.constructor-impl(object8);
    }

    public static /* synthetic */ void n0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        ResourceDetectorFragment.S0(resourceDetectorFragment, view);
    }

    private static final void n1(ResourceDetectorFragment resourceDetectorFragment, Integer n8, BaseQuickAdapter object, View view, int n9) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n10 = ((BaseQuickAdapter)object).getItemCount();
        if (n10 > n9) {
            n10 = (object = ((BaseQuickAdapter)object).f0(n9)) instanceof DownloadItem;
            if ((object = n10 != 0 ? (DownloadItem)object : null) == null) {
                return;
            }
            resourceDetectorFragment.i1(n9, (DownloadItem)object, n8);
        }
    }

    public static /* synthetic */ Unit o0(ResourceDetectorFragment resourceDetectorFragment, DubsInfo dubsInfo) {
        return ResourceDetectorFragment.R0(resourceDetectorFragment, dubsInfo);
    }

    public static /* synthetic */ void p0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        ResourceDetectorFragment.O0(resourceDetectorFragment, view);
    }

    public static /* synthetic */ void q0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        ResourceDetectorFragment.Q0(resourceDetectorFragment, view);
    }

    public static /* synthetic */ void r0(ResourceDetectorFragment resourceDetectorFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ResourceDetectorFragment.L0(resourceDetectorFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit s0(List list2, ResourceDetectorFragment resourceDetectorFragment, int n8) {
        return ResourceDetectorFragment.g1(list2, resourceDetectorFragment, n8);
    }

    private final void showLoading() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).g) != null) {
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ Unit t0(ResourceDetectorFragment resourceDetectorFragment, Pair pair) {
        return ResourceDetectorFragment.X0(resourceDetectorFragment, pair);
    }

    public static /* synthetic */ Unit u0(ResourceDetectorFragment resourceDetectorFragment, ResourcesSeasonList resourcesSeasonList) {
        return ResourceDetectorFragment.Z0(resourceDetectorFragment, resourcesSeasonList);
    }

    public static /* synthetic */ Unit v0(ResourceDetectorFragment resourceDetectorFragment, List list2) {
        return ResourceDetectorFragment.Y0(resourceDetectorFragment, list2);
    }

    public static /* synthetic */ void w0(View view) {
        ResourceDetectorFragment.U0(view);
    }

    public static /* synthetic */ Unit x0(ResourceDetectorFragment resourceDetectorFragment, DownloadListBean downloadListBean) {
        return ResourceDetectorFragment.b1(resourceDetectorFragment, downloadListBean);
    }

    public static /* synthetic */ void y0(ResourceDetectorFragment resourceDetectorFragment) {
        ResourceDetectorFragment.E0(resourceDetectorFragment);
    }

    public static /* synthetic */ void z0(ResourceDetectorFragment resourceDetectorFragment, View view) {
        ResourceDetectorFragment.P0(resourceDetectorFragment, view);
    }

    public m I0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = cn.m.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).c) != null) {
            onClickListener = new o0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (m)this.getMViewBinding()) != null && (object = ((m)object).b) != null) {
            onClickListener = new y0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (m)this.getMViewBinding()) != null && (object = ((m)object).m) != null) {
            onClickListener = new z0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (m)this.getMViewBinding()) != null && (object = ((m)object).l) != null) {
            onClickListener = new a1(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (m)this.getMViewBinding()) != null && (object = ((m)object).b) != null) {
            onClickListener = new b1(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void initViewData() {
        block13: {
            var1_1 = this.c1();
            var2_2 = null;
            if (var1_1) {
                var3_3 = this.G0();
                var4_4 = this.b;
                var4_4 = var4_4 != null ? var4_4.getSubjectId() : null;
                var3_3.z((String)var4_4);
            } else {
                this.J0();
            }
            this.D0();
            this.T0();
            var3_3 = this.b;
            if (var3_3 != null && (var3_3 = var3_3.getDubs()) != null) {
                this.M0((List)var3_3);
            }
            if ((var3_3 = this.b) == null) break block13;
            var4_4 = var3_3.getSubjectId();
            var5_5 = var3_3.getDubs();
            var6_6 = 1;
            if (var5_5 == null) ** GOTO lbl-1000
            var7_7 = var5_5;
            var7_7 = (Collection)var5_5;
            var8_8 = var7_7.isEmpty() ^ var6_6;
            if (var8_8 == var6_6 && (var8_8 = var5_5.size()) > var6_6) {
                var8_8 = var6_6;
            } else lbl-1000:
            // 2 sources

            {
                var8_8 = 0;
                var7_7 = null;
            }
            this.n = var8_8;
            var9_9 = lg.a.a;
            if (var5_5 != null) {
                var8_8 = var5_5.size();
                var7_7 = var8_8;
            } else {
                var8_8 = 0;
                var7_7 = null;
            }
            var10_10 /* !! */  = new StringBuilder();
            var10_10 /* !! */ .append("video res-dubs size: ");
            var10_10 /* !! */ .append(var7_7);
            var11_11 = var10_10 /* !! */ .toString();
            var12_12 = 4;
            var10_10 /* !! */  = "ResourceDetectorFragment --> ";
            a$a.f((a$a)var9_9, (String)var10_10 /* !! */ , var11_11, false, var12_12, null);
            var8_8 = (int)this.n;
            if (var8_8 != 0 && var5_5 != null) {
                var5_5 = ((Iterable)var5_5).iterator();
                while ((var8_8 = (int)var5_5.hasNext()) != 0) {
                    var9_9 = var7_7 = var5_5.next();
                    var9_9 = ((DubsInfo)var7_7).getSubjectId();
                    var13_13 = Intrinsics.c(var9_9, var4_4);
                    if (!var13_13) continue;
                    var2_2 = var7_7;
                    break;
                }
                if ((var2_2 = (DubsInfo)var2_2) != null) {
                    var2_2.setSelected((boolean)var6_6);
                    var4_4 = (m)this.getMViewBinding();
                    if (var4_4 != null && (var4_4 = var4_4.l) != null) {
                        var2_2 = var2_2.getLanName();
                        var4_4.setText((CharSequence)var2_2);
                    }
                }
            }
            if ((var3_3 = var3_3.getResourceDetectors()) != null && (var3_3 = (ResourceDetectors)CollectionsKt.k0((List)var3_3)) != null && (var2_2 = (m)this.getMViewBinding()) != null && (var2_2 = var2_2.d) != null) {
                var3_3 = var3_3.getUploadBy();
                var2_2.setText((CharSequence)var3_3);
            }
        }
        if ((var3_3 = (m)this.getMViewBinding()) != null && (var3_3 = var3_3.j) != null) {
            var3_3.checkShow();
        }
    }

    public void initViewModel() {
        int n8;
        Object object = this.G0().L();
        Object object2 = new c1(this);
        ResourceDetectorFragment$c resourceDetectorFragment$c = new ResourceDetectorFragment$c((Function1)object2);
        ((LiveData)object).j(this, resourceDetectorFragment$c);
        object = this.G0().y();
        object2 = new d1(this);
        resourceDetectorFragment$c = new ResourceDetectorFragment$c((Function1)object2);
        ((LiveData)object).j(this, resourceDetectorFragment$c);
        object = this.G0().w();
        object2 = new e1(this);
        resourceDetectorFragment$c = new ResourceDetectorFragment$c((Function1)object2);
        ((LiveData)object).j(this, resourceDetectorFragment$c);
        object = this.G0().K();
        object2 = new f1(this);
        resourceDetectorFragment$c = new ResourceDetectorFragment$c((Function1)object2);
        ((LiveData)object).j(this, resourceDetectorFragment$c);
        object = this.G0().K();
        object2 = this.i;
        ((b0)object).q(object2);
        object = this.b;
        int n9 = 1;
        if (object != null && (n8 = ((Subject)object).isMovieType()) == n9 || (object = this.b) != null && (n8 = ((Subject)object).isTvType()) == n9) {
            object = (m)this.getMViewBinding();
            if (object != null && (object = ((m)object).l) != null) {
                n9 = this.n;
                if (n9 != 0) {
                    n9 = 0;
                    object2 = null;
                } else {
                    n9 = 8;
                }
                ((View)object).setVisibility(n9);
            }
        } else {
            object = (m)this.getMViewBinding();
            if (object != null && (object = ((m)object).l) != null) {
                jg.c.g((View)object);
            }
        }
        object = this.H0().d();
        object2 = new g1(this);
        resourceDetectorFragment$c = new ResourceDetectorFragment$c((Function1)object2);
        ((LiveData)object).j(this, resourceDetectorFragment$c);
        object = this.H0().c();
        object2 = new p0(this);
        resourceDetectorFragment$c = new ResourceDetectorFragment$c((Function1)object2);
        ((LiveData)object).j(this, resourceDetectorFragment$c);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void receiveArguments() {
        void var5_14;
        void var5_10;
        String string2;
        Object object = this.getArguments();
        int n9 = 0;
        String string3 = null;
        if (object != null) {
            string2 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            boolean n8 = false;
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object = (Subject)object;
        } else {
            boolean bl2 = false;
            object = null;
        }
        this.b = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "ops";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl3 = false;
            object = null;
        }
        this.d = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "auto_play";
            boolean bl4 = ((BaseBundle)object).getBoolean(string2);
        } else {
            boolean bl5 = false;
            object = null;
        }
        this.e = var5_10;
        object = this.getArguments();
        if (object != null) {
            string2 = "auto_play_resource_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl6 = false;
            object = null;
        }
        this.f = (String)object;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("module_name");
        }
        this.a = string3;
        object = this.getArguments();
        n9 = 1;
        if (object != null) {
            string2 = "season";
            int n8 = ((BaseBundle)object).getInt(string2);
        } else {
            int n10 = n9;
        }
        this.i = var5_14;
        if (var5_14 <= 0) {
            this.i = n9;
        }
    }

    public void retryLoadData() {
    }
}

