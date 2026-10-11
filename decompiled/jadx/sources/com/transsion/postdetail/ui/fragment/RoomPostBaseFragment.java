package com.transsion.postdetail.ui.fragment;

import ak.q;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import aq.f;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.adapter.i;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetail.util.g;
import com.transsion.postdetail.util.u;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.user.action.sync.event.CommentEvent;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.flow.event.sync.event.PublishEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dp.a;
import ep.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import okhttp3.internal.http2.Settings;
import so.s;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u001f\u0010\u0010\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006J#\u0010\u001c\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u0017\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001aH\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u00106J\u0015\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b?\u0010\u0006J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010\u0006J\u000f\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010\u0006J\u001f\u0010D\u001a\u00020\u00072\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00072\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010IJ1\u0010Q\u001a\u00020\u00072\u0006\u0010L\u001a\u00020K2\u0010\u0010N\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0M2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0011\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0016¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\u0007H\u0016¢\u0006\u0004\bW\u0010\u0006J\u0017\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u001aH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0007H\u0016¢\u0006\u0004\b[\u0010\u0006J\u000f\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010a\u001a\u00020\u00072\b\u0010`\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\ba\u0010bJ!\u0010d\u001a\u00020\u00072\u0006\u0010c\u001a\u00020K2\b\u0010`\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0007H\u0016¢\u0006\u0004\bf\u0010\u0006J\u0019\u0010h\u001a\u00020\u00072\b\u0010g\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bh\u0010\u0015J\u0019\u0010i\u001a\u00020\u00072\b\u0010g\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bi\u0010\u0015J\u0019\u0010j\u001a\u00020\u00072\b\u0010g\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bj\u0010\u0015J\u000f\u0010l\u001a\u00020kH&¢\u0006\u0004\bl\u0010mJ\u0019\u0010n\u001a\u00020\u00072\b\u0010g\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\bn\u0010\u0015J\u000f\u0010o\u001a\u00020\u000eH&¢\u0006\u0004\bo\u00106J#\u0010r\u001a\u00020\u00072\b\b\u0002\u0010p\u001a\u00020\u001a2\b\b\u0002\u0010q\u001a\u00020\u001aH&¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u000eH&¢\u0006\u0004\bt\u00106J\u000f\u0010u\u001a\u00020\u000eH&¢\u0006\u0004\bu\u00106J\u000f\u0010v\u001a\u00020\u001aH&¢\u0006\u0004\bv\u00108J\u000f\u0010w\u001a\u00020\u001aH&¢\u0006\u0004\bw\u00108J\u000f\u0010x\u001a\u00020KH&¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u001aH&¢\u0006\u0004\bz\u00108R\u0014\u0010{\u001a\u00020\u000e8\u0002XD¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010}\u001a\u00020\u000e8\u0004X\u0004¢\u0006\f\n\u0004\b}\u0010|\u001a\u0004\b~\u00106R+\u0010\u0001\u001a\u0004\u0018\u000108\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R(\u0010\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010|\u001a\u0005\b\u0001\u00106\"\u0005\b\u0001\u0010%R\u001e\u0010\u0001\u001a\u00020K8\u0004XD¢\u0006\u000f\n\u0006\b\u0001\u0010\u0001\u001a\u0005\b \u0001\u0010yR(\u0010¡\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010|\u001a\u0005\b¢\u0001\u00106\"\u0005\b£\u0001\u0010%R(\u0010¤\u0001\u001a\u00020K8\u0004@\u0004X\u000e¢\u0006\u0017\n\u0006\b¤\u0001\u0010\u0001\u001a\u0005\b¥\u0001\u0010y\"\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010«\u0001R\u001c\u0010­\u0001\u001a\u0005\u0018\u00010¬\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010®\u0001R(\u0010¯\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010|\u001a\u0005\b°\u0001\u00106\"\u0005\b±\u0001\u0010%R(\u0010²\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010|\u001a\u0005\b³\u0001\u00106\"\u0005\b´\u0001\u0010%R!\u0010µ\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R,\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R!\u0010È\u0001\u001a\u00030Ã\u00018BX\u0002¢\u0006\u0010\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001R#\u0010Í\u0001\u001a\u0005\u0018\u00010É\u00018BX\u0002¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Å\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R2\u0010Ó\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u000e0Î\u0001j\t\u0012\u0004\u0012\u00020\u000e`Ï\u00018BX\u0002¢\u0006\u0010\n\u0006\bÐ\u0001\u0010Å\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u0019\u0010Ô\u0001\u001a\u00020K8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010\u0001R\u0019\u0010Õ\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001¨\u0006×\u0001"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/RoomPostBaseFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lso/s;", "Lep/b;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "observePublish", "initExposureHelper", "observeComment", "observeDelete", "observeLike", "Lcom/tn/lib/net/bean/BaseDto;", "", "data", "updateDeletePost", "(Lcom/tn/lib/net/bean/BaseDto;)V", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "postItem", "onLikeClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "onCommentClick", "onDownloadClick", "requestPermission", "showSettingDialog", "", "navigateToComment", "openPostDetail", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Z)V", "onShareClick", "Lcom/transsion/baselib/db/download/DownloadBean;", "download", "saveBuiltInVideo", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "id", "removePost", "(Ljava/lang/String;)V", "localLogPause", "", "getPostExposurePercent", "()F", "initFeedVideo", "checkShowRefreshPopGuide", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lso/s;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "lazyLoadData", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isShowPageStateLayoutTitle", "()Z", "isAudioShowNoNetworkLayout", "getEmptyDescText", "Lak/q;", "listener", "setOnNumNotExposureListener", "(Lak/q;)V", "initViewData", "initListener", "retryLoadData", "Lkotlin/Function0;", "resultCallback", "doRefresh", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "onResume", "onPause", "hidden", "onHiddenChanged", "(Z)V", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/moviedetailapi/bean/PostSubjectBean;", "bean", "updateData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectBean;)V", "position", "updateRoomCacheData", "(ILcom/transsion/moviedetailapi/bean/PostSubjectBean;)V", "checkToShowEmptyView", "item", "openSubjectDetail", "openRoomDetail", "openUserCenter", "Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "postAdapterFrom", "()Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "onItemHeaderClick", "onItemHeaderModuleName", "isFirstLoad", "isRefresh", "loadData", "(ZZ)V", "pageName", "subpageName", "isSwipeRefreshEnable", "isNeedInsertPublishPost", "tabIndex", "()I", "isStaggeredPost", "KEY_POST_EXPOSURE_PERCENT", "Ljava/lang/String;", "TAG", "getTAG", "Lcom/transsion/postdetail/ui/adapter/i;", "mAdapter", "Lcom/transsion/postdetail/ui/adapter/i;", "getMAdapter", "()Lcom/transsion/postdetail/ui/adapter/i;", "setMAdapter", "(Lcom/transsion/postdetail/ui/adapter/i;)V", "Lsj/b;", "mExposureHelper", "Lsj/b;", "getMExposureHelper", "()Lsj/b;", "setMExposureHelper", "(Lsj/b;)V", "Lcom/transsion/postdetail/viewmodel/RoomPostViewModel;", "mViewModel", "Lcom/transsion/postdetail/viewmodel/RoomPostViewModel;", "getMViewModel", "()Lcom/transsion/postdetail/viewmodel/RoomPostViewModel;", "setMViewModel", "(Lcom/transsion/postdetail/viewmodel/RoomPostViewModel;)V", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "mDetailViewModel", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "getMDetailViewModel", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "setMDetailViewModel", "(Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;)V", "mPageFrom", "getMPageFrom", "setMPageFrom", "preLoadNum", "I", "getPreLoadNum", "mPage", "getMPage", "setMPage", "mPerPage", "getMPerPage", "setMPerPage", "(I)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "mSubject", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Lcom/transsion/moviedetailapi/bean/Group;", "mGroup", "Lcom/transsion/moviedetailapi/bean/Group;", "mGroupId", "getMGroupId", "setMGroupId", "mParentTypeName", "getMParentTypeName", "setMParentTypeName", "mRefreshResultCallback", "Lkotlin/jvm/functions/Function0;", "Lcom/transsion/moviedetailapi/bean/RoomTabItem;", "mTopTab", "Lcom/transsion/moviedetailapi/bean/RoomTabItem;", "getMTopTab", "()Lcom/transsion/moviedetailapi/bean/RoomTabItem;", "setMTopTab", "(Lcom/transsion/moviedetailapi/bean/RoomTabItem;)V", "Ldp/a;", "mFeedVideoManager", "Ldp/a;", "mLoadingView", "Landroid/view/View;", "Landroid/os/Handler;", "mHandler$delegate", "Lkotlin/Lazy;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi$delegate", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "mExposureList$delegate", "getMExposureList", "()Ljava/util/HashSet;", "mExposureList", "mExposureCount", "mRefreshShown", "Z", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class RoomPostBaseFragment extends LazyFragment<s> implements ep.b, TRDialogListener {
    private final String KEY_POST_EXPOSURE_PERCENT = SubjectListFragment.KEY_POST_EXPOSURE_PERCENT;
    private final String TAG;
    private i mAdapter;
    private PostDetailViewModel mDetailViewModel;
    private int mExposureCount;
    private sj.b mExposureHelper;
    private final Lazy mExposureList$delegate;
    private dp.a mFeedVideoManager;
    private Group mGroup;
    private String mGroupId;
    private final Lazy mHandler$delegate;
    private View mLoadingView;
    private final Lazy mLoginApi$delegate;
    private String mPage;
    private String mPageFrom;
    private String mParentTypeName;
    private int mPerPage;
    private Function0<Unit> mRefreshResultCallback;
    private boolean mRefreshShown;
    private Subject mSubject;
    private RoomTabItem mTopTab;
    private RoomPostViewModel mViewModel;
    private PostSubjectItem postItem;
    private final int preLoadNum;

    /* compiled from: source */
    public static final class a implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomPostBaseFragment f58492a;

        a(RoomPostBaseFragment roomPostBaseFragment) {
            this.f58492a = roomPostBaseFragment;
        }

        public void a(int i11, long j11, View view) {
            RoomPostBaseFragment roomPostBaseFragment = this.f58492a;
            try {
                Result.Companion companion = Result.Companion;
                i mAdapter = roomPostBaseFragment.getMAdapter();
                if (mAdapter != null) {
                    PostSubjectItem postSubjectItem = (PostSubjectItem) mAdapter.f0(i11);
                    if (postSubjectItem != null) {
                        roomPostBaseFragment.checkShowRefreshPopGuide();
                        if (!CollectionsKt.b0(roomPostBaseFragment.getMExposureList(), postSubjectItem.getPostId())) {
                            String postId = postSubjectItem.getPostId();
                            if (postId != null) {
                                roomPostBaseFragment.getMExposureList().add(postId);
                            }
                            com.transsion.postdetail.helper.a.f57755a.w(roomPostBaseFragment.getMPageFrom(), roomPostBaseFragment.pageName(), roomPostBaseFragment.subpageName(), i11, j11, postSubjectItem, roomPostBaseFragment.getMGroupId());
                        }
                        if (roomPostBaseFragment instanceof RoomPostExploreFragment) {
                            ((RoomPostExploreFragment) roomPostBaseFragment).deleteCacheRoom(postSubjectItem);
                        }
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class b extends DiffUtil.e {
        b() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(PostSubjectItem postSubjectItem, PostSubjectItem postSubjectItem2) {
            Intrinsics.h(postSubjectItem, "oldItem");
            Intrinsics.h(postSubjectItem2, "newItem");
            return Intrinsics.c(postSubjectItem.getPostId(), postSubjectItem2.getPostId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(PostSubjectItem postSubjectItem, PostSubjectItem postSubjectItem2) {
            Intrinsics.h(postSubjectItem, "oldItem");
            Intrinsics.h(postSubjectItem2, "newItem");
            return Intrinsics.c(postSubjectItem.getPostId(), postSubjectItem2.getPostId());
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShareDialogFragment f58493a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PostSubjectItem f58494b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ RoomPostBaseFragment f58495c;

        c(ShareDialogFragment shareDialogFragment, PostSubjectItem postSubjectItem, RoomPostBaseFragment roomPostBaseFragment) {
            this.f58493a = shareDialogFragment;
            this.f58494b = postSubjectItem;
            this.f58495c = roomPostBaseFragment;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
            RoomPostViewModel mViewModel = this.f58495c.getMViewModel();
            if (mViewModel != null) {
                mViewModel.z(str);
            }
        }

        public void b(String str) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = this.f58495c.getTAG();
            a.C0299a.f(aVar, tag, "id" + str, false, 4, (Object) null);
            this.f58495c.removePost(str);
        }

        public void c(String str, String str2, String str3, String str4) {
            List<Video> list;
            String str5;
            String str6;
            String str7;
            String str8;
            Long l11;
            String str9;
            String str10;
            String str11;
            String str12;
            Subject subject;
            ResourceDetectors resourceDetector;
            String resourceLink;
            Media media;
            Cover cover;
            Integer size;
            Media media2;
            Cover cover2;
            String url;
            String url2;
            String url3;
            Media media3;
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
            if (!com.transsion.baseui.util.c.f52699a.a(this.f58493a.getId(), 500)) {
                PostSubjectItem postSubjectItem = this.f58494b;
                String str13 = null;
                if (postSubjectItem == null || (media3 = postSubjectItem.getMedia()) == null) {
                    list = null;
                } else {
                    list = media3.getVideo();
                }
                Video a11 = u.a(list);
                PostSubjectItem postSubjectItem2 = this.f58494b;
                if (postSubjectItem2 != null) {
                    str5 = postSubjectItem2.getTitle();
                } else {
                    str5 = null;
                }
                if (TextUtils.isEmpty(str5)) {
                    PostSubjectItem postSubjectItem3 = this.f58494b;
                    if (postSubjectItem3 != null) {
                        str5 = postSubjectItem3.getContent();
                    } else {
                        str5 = null;
                    }
                }
                String str14 = str5;
                if (a11 == null || (url3 = a11.getUrl()) == null) {
                    str6 = "";
                } else {
                    str6 = url3;
                }
                if (a11 == null || (url2 = a11.getUrl()) == null) {
                    str7 = "";
                } else {
                    str7 = url2;
                }
                PostSubjectItem postSubjectItem4 = this.f58494b;
                if (postSubjectItem4 == null || (media2 = postSubjectItem4.getMedia()) == null || (cover2 = media2.getCover()) == null || (url = cover2.getUrl()) == null) {
                    str8 = "";
                } else {
                    str8 = url;
                }
                if (a11 == null || (size = a11.getSize()) == null) {
                    l11 = null;
                } else {
                    l11 = Long.valueOf((long) size.intValue());
                }
                PostSubjectItem postSubjectItem5 = this.f58494b;
                if (postSubjectItem5 != null) {
                    str9 = postSubjectItem5.getPostId();
                } else {
                    str9 = null;
                }
                PostSubjectItem postSubjectItem6 = this.f58494b;
                if (postSubjectItem6 != null) {
                    str10 = postSubjectItem6.getPostId();
                } else {
                    str10 = null;
                }
                DownloadBean downloadBean = new DownloadBean(str6, str7, str14, str8, l11, str10, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, str9, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -134217792, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                PostSubjectItem postSubjectItem7 = this.f58494b;
                if (postSubjectItem7 == null || (media = postSubjectItem7.getMedia()) == null || (cover = media.getCover()) == null) {
                    str11 = null;
                } else {
                    str11 = cover.getThumbnail();
                }
                downloadBean.setThumbnail(str11);
                PostSubjectItem postSubjectItem8 = this.f58494b;
                if (postSubjectItem8 == null || !postSubjectItem8.getBuiltIn()) {
                    DownloadManagerApi a12 = DownloadManagerApi.f2153j.a();
                    Context context = this.f58493a.getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    PostSubjectItem postSubjectItem9 = this.f58494b;
                    if (postSubjectItem9 != null) {
                        str13 = postSubjectItem9.getOps();
                    }
                    String str15 = str13;
                    PostSubjectItem postSubjectItem10 = this.f58494b;
                    if (postSubjectItem10 == null || (subject = postSubjectItem10.getSubject()) == null || (resourceDetector = subject.getResourceDetector()) == null || (resourceLink = resourceDetector.getResourceLink()) == null) {
                        str12 = "";
                    } else {
                        str12 = resourceLink;
                    }
                    DownloadManagerApi.P(a12, fragmentActivity, downloadBean, VideoFragment.PAGE_NAME, str15, str12, (Subject) null, (String) null, 96, (Object) null);
                } else {
                    this.f58495c.saveBuiltInVideo(downloadBean);
                }
                com.transsion.postdetail.helper.a.j(com.transsion.postdetail.helper.a.f57755a, this.f58494b, this.f58495c.subpageName(), (String) null, 4, (Object) null);
            }
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58496a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58496a = function1;
        }

        public final Function a() {
            return this.f58496a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f58496a.invoke(obj);
        }
    }

    public RoomPostBaseFragment() {
        String simpleName = getClass().getSimpleName();
        this.TAG = "Post_" + simpleName;
        this.preLoadNum = 2;
        this.mPerPage = 8;
        this.mHandler$delegate = LazyKt.b(new z3());
        this.mLoginApi$delegate = LazyKt.b(new a4());
        this.mExposureList$delegate = LazyKt.b(new b4());
    }

    /* access modifiers changed from: private */
    public final void checkShowRefreshPopGuide() {
        if (Intrinsics.c(this.mParentTypeName, "BOTTOM_TAB") && !this.mRefreshShown) {
            int i11 = this.mExposureCount + 1;
            this.mExposureCount = i11;
            if (i11 >= 9) {
                com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                boolean z10 = bVar.b().getBoolean("ROOM_POST_REFRESH_GUIDE", false);
                this.mRefreshShown = true;
                if (!z10) {
                    a.C0299a.f(lg.a.f27369a, this.TAG, "--ShowRefreshPopGuide", false, 4, (Object) null);
                    bVar.b().putBoolean("ROOM_POST_REFRESH_GUIDE", true);
                    f fVar = new f();
                    String name = f.class.getName();
                    Intrinsics.g(name, "getName(...)");
                    ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, fVar, 0);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final HashSet<String> getMExposureList() {
        return (HashSet) this.mExposureList$delegate.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.mLoginApi$delegate.getValue();
    }

    private final float getPostExposurePercent() {
        Float t11;
        String str = null;
        ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), this.KEY_POST_EXPOSURE_PERCENT, false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        if (str == null || str.length() == 0 || (t11 = StringsKt.t(str)) == null) {
            return 0.6f;
        }
        return t11.floatValue();
    }

    private final void initExposureHelper() {
        RecyclerView recyclerView;
        float postExposurePercent = getPostExposurePercent();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "PostList", "initExposureHelper, postExposurePercent:" + postExposurePercent, false, 4, (Object) null);
        sj.b bVar = new sj.b(postExposurePercent, new a(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (recyclerView = sVar.f63541b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.mExposureHelper = bVar;
    }

    private final void initFeedVideo() {
        RecyclerView recyclerView;
        a.C0701a aVar = dp.a.f61152h1;
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        s sVar = (s) getMViewBinding();
        if (sVar != null) {
            recyclerView = sVar.f63541b;
        } else {
            recyclerView = null;
        }
        RecyclerView recyclerView2 = recyclerView;
        this.mFeedVideoManager = aVar.a(requireContext, this, recyclerView2, this.mAdapter, pageName(), subpageName(), getActivity() instanceof vl.b);
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$12$lambda$11(RoomPostBaseFragment roomPostBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        PostSubjectItem postSubjectItem;
        String str;
        String str2;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            String str3 = null;
            if (item instanceof PostSubjectItem) {
                postSubjectItem = (PostSubjectItem) item;
            } else {
                postSubjectItem = null;
            }
            int id2 = view.getId();
            if (id2 == R$id.fl_cover || id2 == R$id.tv_room_name || id2 == R$id.iv_user_avatar || id2 == R$id.tv_user_name || id2 == R$id.tv_post_date) {
                roomPostBaseFragment.onItemHeaderClick(postSubjectItem);
                str3 = roomPostBaseFragment.onItemHeaderModuleName();
            } else {
                boolean z10 = false;
                if (id2 == R$id.v_post_like) {
                    if (postSubjectItem != null) {
                        z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
                    }
                    if (z10) {
                        str3 = "dislike";
                    } else {
                        str3 = "like";
                    }
                    roomPostBaseFragment.onLikeClick(postSubjectItem);
                } else if (id2 == R$id.tv_staggered_post_like) {
                    if (postSubjectItem != null) {
                        z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
                    }
                    if (z10) {
                        str2 = "dislike";
                    } else {
                        str2 = "like";
                    }
                    roomPostBaseFragment.onLikeClick(postSubjectItem);
                } else if (id2 == R$id.v_post_comment) {
                    roomPostBaseFragment.onCommentClick(postSubjectItem);
                    str3 = "comment";
                } else if (id2 == R$id.clHotComment) {
                    roomPostBaseFragment.onCommentClick(postSubjectItem);
                    str3 = "hot_comment";
                } else if (id2 == R$id.v_post_share) {
                    roomPostBaseFragment.onShareClick(postSubjectItem);
                    str3 = "share";
                } else if (id2 == R$id.v_post_download) {
                    roomPostBaseFragment.onDownloadClick(postSubjectItem);
                    str3 = "download";
                } else if (id2 == R$id.cl_subject_content) {
                    roomPostBaseFragment.openSubjectDetail(postSubjectItem);
                    str3 = "subject";
                } else if (id2 == R$id.tv_room_tag) {
                    roomPostBaseFragment.openRoomDetail(postSubjectItem);
                    str3 = "group";
                } else if (id2 == R$id.refresh_more) {
                    Fragment parentFragment = roomPostBaseFragment.getParentFragment();
                    if (parentFragment instanceof aq.d) {
                        ((aq.d) parentFragment).t();
                    }
                }
            }
            if (postSubjectItem != null) {
                com.transsion.postdetail.helper.a aVar = com.transsion.postdetail.helper.a.f57755a;
                String str4 = roomPostBaseFragment.mPageFrom;
                String pageName = roomPostBaseFragment.pageName();
                String subpageName = roomPostBaseFragment.subpageName();
                if (str3 == null) {
                    str = "";
                } else {
                    str = str3;
                }
                aVar.y(str4, pageName, subpageName, i11, str, postSubjectItem, roomPostBaseFragment.mGroupId);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initViewData$lambda$12$lambda$6$lambda$5(RoomPostBaseFragment roomPostBaseFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return Unit.f74408a;
        }
        if (roomPostBaseFragment.isSwipeRefreshEnable()) {
            s sVar = (s) roomPostBaseFragment.getMViewBinding();
            if (!(sVar == null || (swipeRefreshLayout = sVar.f63542c) == null)) {
                swipeRefreshLayout.setRefreshing(true);
            }
            b.a.a(roomPostBaseFragment, (Function0) null, 1, (Object) null);
        } else {
            Fragment parentFragment = roomPostBaseFragment.getParentFragment();
            if (parentFragment instanceof aq.d) {
                ((aq.d) parentFragment).e(false);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$12$lambda$8(RoomPostBaseFragment roomPostBaseFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            loadData$default(roomPostBaseFragment, false, false, 1, (Object) null);
            return;
        }
        s sVar = (s) roomPostBaseFragment.getMViewBinding();
        if (sVar != null && (recyclerView = sVar.f63541b) != null) {
            recyclerView.postDelayed(new u3(roomPostBaseFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$12$lambda$8$lambda$7(RoomPostBaseFragment roomPostBaseFragment) {
        r6.f h02;
        i iVar = roomPostBaseFragment.mAdapter;
        if (iVar != null && (h02 = iVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$12$lambda$9(RoomPostBaseFragment roomPostBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        PostSubjectItem postSubjectItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof PostSubjectItem) {
                postSubjectItem = (PostSubjectItem) item;
            } else {
                postSubjectItem = null;
            }
            if (postSubjectItem != null && !postSubjectItem.isRoomCacheListStart() && !postSubjectItem.isRoomCacheListEnd()) {
                com.transsion.postdetail.helper.a.f57755a.y(roomPostBaseFragment.mPageFrom, roomPostBaseFragment.pageName(), roomPostBaseFragment.subpageName(), i11, WebConstants.FIELD_ITEM, postSubjectItem, roomPostBaseFragment.mGroupId);
                openPostDetail$default(roomPostBaseFragment, postSubjectItem, false, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initViewData$lambda$15(RoomPostBaseFragment roomPostBaseFragment, BaseDto baseDto) {
        roomPostBaseFragment.updateDeletePost(baseDto);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewData$lambda$17(RoomPostBaseFragment roomPostBaseFragment, PostSubjectItem postSubjectItem) {
        String str;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = roomPostBaseFragment.TAG;
        String simpleName = roomPostBaseFragment.getClass().getSimpleName();
        if (postSubjectItem != null) {
            str = postSubjectItem.getPostId();
        } else {
            str = null;
        }
        a.C0299a.f(aVar, str2, simpleName + "--Publish get detail result,  id:" + str, false, 4, (Object) null);
        if (postSubjectItem == null) {
            return Unit.f74408a;
        }
        postSubjectItem.setDistanceStr("<1m");
        i iVar = roomPostBaseFragment.mAdapter;
        if (iVar != null) {
            iVar.n(0, postSubjectItem);
        }
        roomPostBaseFragment.getMHandler().post(new e4(roomPostBaseFragment));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$17$lambda$16(RoomPostBaseFragment roomPostBaseFragment) {
        RecyclerView recyclerView;
        s sVar = (s) roomPostBaseFragment.getMViewBinding();
        if (sVar != null && (recyclerView = sVar.f63541b) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$4$lambda$3(RoomPostBaseFragment roomPostBaseFragment) {
        b.a.a(roomPostBaseFragment, (Function0) null, 1, (Object) null);
    }

    public static /* synthetic */ void loadData$default(RoomPostBaseFragment roomPostBaseFragment, boolean z10, boolean z11, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            if ((i11 & 2) != 0) {
                z11 = true;
            }
            roomPostBaseFragment.loadData(z10, z11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
    }

    private final void localLogPause() {
        sj.b bVar = this.mExposureHelper;
        if (bVar != null) {
            bVar.f();
        }
    }

    /* access modifiers changed from: private */
    public static final HashSet mExposureList_delegate$lambda$2() {
        return new HashSet();
    }

    /* access modifiers changed from: private */
    public static final Handler mHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void observeComment() {
        x3 x3Var = new x3(this);
        String name = CommentEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, x3Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeComment$lambda$23(RoomPostBaseFragment roomPostBaseFragment, CommentEvent commentEvent) {
        PostSubjectItem postSubjectItem;
        Stat stat;
        Object obj;
        Long l11;
        long j11;
        long j12;
        List<Object> data;
        List<Object> data2;
        Intrinsics.h(commentEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            i iVar = roomPostBaseFragment.mAdapter;
            int i11 = -1;
            if (iVar != null && (data2 = iVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), commentEvent.getSubjectId())) {
                        i11 = i12;
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            if (i11 >= 0) {
                i iVar2 = roomPostBaseFragment.mAdapter;
                if (iVar2 == null || (data = iVar2.getData()) == null) {
                    postSubjectItem = null;
                } else {
                    postSubjectItem = (PostSubjectItem) data.get(i11);
                }
                if (!(postSubjectItem == null || (stat = postSubjectItem.getStat()) == null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        if (commentEvent.getStatus()) {
                            Long commentCount = stat.getCommentCount();
                            if (commentCount != null) {
                                j12 = commentCount.longValue();
                            } else {
                                j12 = 0;
                            }
                            l11 = Long.valueOf(j12 + 1);
                        } else {
                            Long commentCount2 = stat.getCommentCount();
                            if (commentCount2 != null) {
                                j11 = commentCount2.longValue();
                            } else {
                                j11 = 1;
                            }
                            l11 = Long.valueOf(j11 - 1);
                        }
                        stat.setCommentCount(l11);
                        obj = Result.m1constructorimpl(Unit.f74408a);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    Result.m0boximpl(obj);
                }
                i iVar3 = roomPostBaseFragment.mAdapter;
                if (iVar3 != null) {
                    iVar3.notifyItemChanged(i11);
                }
            }
        } catch (Exception e11) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail " + e11.getMessage(), false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void observeDelete() {
        g4 g4Var = new g4(this);
        String name = uy.b.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, g4Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeDelete$lambda$25(RoomPostBaseFragment roomPostBaseFragment, uy.b bVar) {
        i iVar;
        List<Object> data;
        Intrinsics.h(bVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            i iVar2 = roomPostBaseFragment.mAdapter;
            int i11 = -1;
            if (iVar2 != null && (data = iVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), bVar.a())) {
                        i11 = i12;
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            if (i11 >= 0 && (iVar = roomPostBaseFragment.mAdapter) != null) {
                iVar.G0(i11);
            }
            roomPostBaseFragment.checkToShowEmptyView();
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void observeLike() {
        y3 y3Var = new y3(this);
        String name = LikeEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, y3Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeLike$lambda$29(RoomPostBaseFragment roomPostBaseFragment, LikeEvent likeEvent) {
        int i11;
        PostSubjectItem postSubjectItem;
        Stat stat;
        Object obj;
        long j11;
        List<Object> data;
        List<Object> data2;
        int i12 = 1;
        Intrinsics.h(likeEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            i iVar = roomPostBaseFragment.mAdapter;
            if (iVar != null && (data2 = iVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), likeEvent.getSubjectId())) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            i11 = -1;
            if (i11 >= 0) {
                i iVar2 = roomPostBaseFragment.mAdapter;
                if (iVar2 == null || (data = iVar2.getData()) == null) {
                    postSubjectItem = null;
                } else {
                    postSubjectItem = (PostSubjectItem) data.get(i11);
                }
                if (postSubjectItem != null) {
                    postSubjectItem.setHasLike(Boolean.valueOf(likeEvent.getLike()));
                }
                if (!(postSubjectItem == null || (stat = postSubjectItem.getStat()) == null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Long likeCount = stat.getLikeCount();
                        if (likeCount != null) {
                            j11 = likeCount.longValue();
                        } else {
                            j11 = 0;
                        }
                        if (!likeEvent.getLike()) {
                            i12 = -1;
                        }
                        stat.setLikeCount(Long.valueOf(j11 + ((long) i12)));
                        obj = Result.m1constructorimpl(Unit.f74408a);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    Result.m0boximpl(obj);
                }
                i iVar3 = roomPostBaseFragment.mAdapter;
                if (iVar3 != null) {
                    iVar3.notifyItemChanged(i11, Boolean.valueOf(likeEvent.getLike()));
                }
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void observePublish() {
        if (isNeedInsertPublishPost()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.TAG;
            String simpleName = getClass().getSimpleName();
            a.C0299a.f(aVar, str, simpleName + "--observePublish", false, 4, (Object) null);
            d4 d4Var = new d4(this);
            String name = PublishEvent.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, d4Var);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit observePublish$lambda$18(RoomPostBaseFragment roomPostBaseFragment, PublishEvent publishEvent) {
        PostDetailViewModel postDetailViewModel;
        Intrinsics.h(publishEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Fragment parentFragment = roomPostBaseFragment.getParentFragment();
        if (!(parentFragment instanceof aq.d)) {
            return Unit.f74408a;
        }
        int A = ((aq.d) parentFragment).A();
        a.C0299a aVar = lg.a.f27369a;
        String str = roomPostBaseFragment.TAG;
        String simpleName = roomPostBaseFragment.getClass().getSimpleName();
        int tabIndex = roomPostBaseFragment.tabIndex();
        a.C0299a.f(aVar, str, simpleName + "--publishevent curTab:" + A + ", fTab:" + tabIndex, false, 4, (Object) null);
        if (roomPostBaseFragment.tabIndex() == A && (postDetailViewModel = roomPostBaseFragment.mDetailViewModel) != null) {
            postDetailViewModel.x(publishEvent.getPostId());
        }
        return Unit.f74408a;
    }

    private final void onCommentClick(PostSubjectItem postSubjectItem) {
        openPostDetail(postSubjectItem, true);
    }

    private final void onDownloadClick(PostSubjectItem postSubjectItem) {
        this.postItem = postSubjectItem;
        if (Build.VERSION.SDK_INT >= 29) {
            PostSaveHelper.f59033a.e(postSubjectItem);
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = Utils.a();
        }
        if (androidx.core.content.b.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            Context context2 = getContext();
            if (context2 == null) {
                context2 = Utils.a();
            }
            if (androidx.core.content.b.checkSelfPermission(context2, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                PostSaveHelper.f59033a.e(postSubjectItem);
                return;
            }
        }
        requestPermission();
    }

    private final void onLikeClick(PostSubjectItem postSubjectItem) {
        boolean z10;
        String str;
        if (postSubjectItem != null) {
            z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (m.f34545a.e()) {
            RoomPostViewModel roomPostViewModel = this.mViewModel;
            if (roomPostViewModel != null) {
                if (postSubjectItem != null) {
                    str = postSubjectItem.getPostId();
                } else {
                    str = null;
                }
                roomPostViewModel.Z(str, z10 ? 1 : 0);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void onShareClick(com.transsion.moviedetailapi.bean.PostSubjectItem r19) {
        /*
            r18 = this;
            r0 = r19
            com.transsnet.loginapi.ILoginApi r1 = r18.getMLoginApi()
            r2 = 0
            if (r1 == 0) goto L_0x000e
            com.transsnet.loginapi.bean.UserInfo r1 = r1.i()
            goto L_0x000f
        L_0x000e:
            r1 = r2
        L_0x000f:
            if (r1 == 0) goto L_0x0016
            java.lang.String r3 = r1.getUserId()
            goto L_0x0017
        L_0x0016:
            r3 = r2
        L_0x0017:
            if (r3 == 0) goto L_0x0034
            java.lang.String r1 = r1.getUserId()
            if (r0 == 0) goto L_0x002a
            com.transsion.moviedetailapi.bean.User r3 = r19.getUser()
            if (r3 == 0) goto L_0x002a
            java.lang.String r3 = r3.getUserId()
            goto L_0x002b
        L_0x002a:
            r3 = r2
        L_0x002b:
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r1 == 0) goto L_0x0034
            r1 = 1
        L_0x0032:
            r11 = r1
            goto L_0x0036
        L_0x0034:
            r1 = 0
            goto L_0x0032
        L_0x0036:
            com.transsion.share.share.ShareDialogFragment$a r3 = com.transsion.share.share.ShareDialogFragment.f64753s
            com.transsion.share.bean.PostType r4 = com.transsion.share.bean.PostType.POST_TYPE
            if (r0 == 0) goto L_0x0042
            java.lang.String r1 = r19.getPostId()
            r5 = r1
            goto L_0x0043
        L_0x0042:
            r5 = r2
        L_0x0043:
            if (r0 == 0) goto L_0x0051
            com.transsion.moviedetailapi.bean.User r1 = r19.getUser()
            if (r1 == 0) goto L_0x0051
            java.lang.String r1 = r1.getUserId()
            r6 = r1
            goto L_0x0052
        L_0x0051:
            r6 = r2
        L_0x0052:
            com.transsion.usercenterapi.ReportType r1 = com.transsion.usercenterapi.ReportType.POST
            java.lang.String r7 = r1.getValue()
            if (r0 == 0) goto L_0x0060
            java.lang.String r1 = r19.getTitle()
            r8 = r1
            goto L_0x0061
        L_0x0060:
            r8 = r2
        L_0x0061:
            android.content.Context r1 = r18.getContext()
            if (r1 == 0) goto L_0x006d
            int r2 = com.transsion.postdetail.R$string.save_video
            java.lang.String r2 = r1.getString(r2)
        L_0x006d:
            r15 = r2
            r16 = 1344(0x540, float:1.883E-42)
            r17 = 0
            java.lang.String r9 = ""
            r10 = 0
            r12 = 0
            java.lang.String r13 = "postdetail"
            r14 = 0
            com.transsion.share.share.ShareDialogFragment r1 = com.transsion.share.share.ShareDialogFragment.a.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$c r2 = new com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$c
            r3 = r18
            r2.<init>(r1, r0, r3)
            r1.G0(r2)
            androidx.fragment.app.FragmentManager r0 = r18.getChildFragmentManager()
            java.lang.String r2 = "share"
            r1.show((androidx.fragment.app.FragmentManager) r0, (java.lang.String) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.RoomPostBaseFragment.onShareClick(com.transsion.moviedetailapi.bean.PostSubjectItem):void");
    }

    private final void openPostDetail(PostSubjectItem postSubjectItem, boolean z10) {
        String str;
        String str2;
        String str3;
        if (postSubjectItem != null) {
            IPostDetailApi iPostDetailApi = (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
            if (iPostDetailApi != null) {
                iPostDetailApi.i(postSubjectItem);
            }
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                str2 = "/post/detailVideo";
            } else {
                str2 = "/post/detail";
            }
            Navigator K = TheRouter.c(str2).K(WebConstants.PAGE_FROM, pageName()).z("from_comment", z10).J("item_object", postSubjectItem).K("id", postSubjectItem.getPostId()).K("rec_ops", postSubjectItem.getOps()).K("item_type", postSubjectItem.getItemType());
            Media media2 = postSubjectItem.getMedia();
            if (media2 != null) {
                str3 = media2.getMediaType();
            } else {
                str3 = null;
            }
            Navigator.x(K.K("media_type", str3).z("is_build_in", postSubjectItem.getBuiltIn()), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    static /* synthetic */ void openPostDetail$default(RoomPostBaseFragment roomPostBaseFragment, PostSubjectItem postSubjectItem, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                z10 = false;
            }
            roomPostBaseFragment.openPostDetail(postSubjectItem, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPostDetail");
    }

    /* access modifiers changed from: private */
    public final void removePost(String str) {
        List<Object> data;
        i iVar;
        i iVar2 = this.mAdapter;
        if (iVar2 != null && (data = iVar2.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), str)) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0 && (iVar = this.mAdapter) != null) {
                iVar.G0(i11);
            }
        }
    }

    private final void requestPermission() {
        requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, FileHelper.f56571a.l());
    }

    /* access modifiers changed from: private */
    public final void saveBuiltInVideo(DownloadBean downloadBean) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new RoomPostBaseFragment$saveBuiltInVideo$1(downloadBean, (Continuation<? super RoomPostBaseFragment$saveBuiltInVideo$1>) null), 3, (Object) null);
    }

    private final void showSettingDialog() {
        String str = "\"" + Utils.a().getString(com.transsion.baseui.R$string.base_app_name) + "\"";
        String string = Utils.a().getString(com.transsion.ninegridview.R$string.permission_deny_down_tip, new Object[]{str, "\"" + Utils.a().getString(com.transsion.ninegridview.R$string.system_settings) + "\""});
        Intrinsics.g(string, "getString(...)");
        TRDialog.a g11 = new TRDialog.a().g(string);
        String string2 = Utils.a().getString(com.transsion.ninegridview.R$string.cancel);
        Intrinsics.g(string2, "getString(...)");
        TRDialog.a e11 = g11.e(string2);
        String string3 = Utils.a().getString(com.transsion.ninegridview.R$string.system_settings);
        Intrinsics.g(string3, "getString(...)");
        e11.j(string3).f(this).a().show(getChildFragmentManager(), "settings");
    }

    /* access modifiers changed from: private */
    public static final void updateData$lambda$39(RoomPostBaseFragment roomPostBaseFragment) {
        dp.a aVar = roomPostBaseFragment.mFeedVideoManager;
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void updateDeletePost(BaseDto<String> baseDto) {
        String str;
        Object obj;
        List<Object> data;
        i iVar;
        Unit unit = null;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "0")) {
            try {
                Result.Companion companion = Result.Companion;
                i iVar2 = this.mAdapter;
                if (!(iVar2 == null || (data = iVar2.getData()) == null)) {
                    Iterator<Object> it = data.iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i11 = -1;
                            break;
                        } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), baseDto.getData())) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (i11 >= 0 && (iVar = this.mAdapter) != null) {
                        iVar.G0(i11);
                    }
                    unit = Unit.f74408a;
                }
                obj = Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
            return;
        }
        uh.b.f35468a.e(getString(com.transsion.postdetail.R$string.delete_post_failed));
    }

    /* access modifiers changed from: private */
    public static final void updateRoomCacheData$lambda$47(RoomPostBaseFragment roomPostBaseFragment) {
        dp.a aVar = roomPostBaseFragment.mFeedVideoManager;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void checkToShowEmptyView() {
        if (getContext() != null) {
            if (!m.f34545a.e()) {
                i iVar = this.mAdapter;
                if (iVar != null) {
                    iVar.Y0(getLocalNoNetworkView(false));
                    return;
                }
                return;
            }
            i iVar2 = this.mAdapter;
            if (iVar2 != null) {
                iVar2.Y0(getEmptyView(false));
            }
        }
    }

    public void doRefresh(Function0<Unit> function0) {
        List<Object> list;
        s sVar;
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            s sVar2 = (s) getMViewBinding();
            if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f63542c) == null)) {
                swipeRefreshLayout.setRefreshing(false);
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        this.mRefreshResultCallback = function0;
        this.mPage = null;
        i iVar = this.mAdapter;
        if (iVar != null) {
            list = iVar.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (!(collection == null || collection.isEmpty() || (sVar = (s) getMViewBinding()) == null || (recyclerView = sVar.f63541b) == null)) {
            recyclerView.scrollToPosition(0);
        }
        loadData$default(this, false, false, 3, (Object) null);
    }

    public String getEmptyDescText() {
        String string = getString(com.transsion.usercenter.R$string.profile_not_content);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public View getLoadingView() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return new View(Utils.a());
        }
        if (this.mLoadingView == null) {
            this.mLoadingView = LayoutInflater.from(activity).inflate(R$layout.layout_room_post_loading, getFlStateView(), false);
        }
        return this.mLoadingView;
    }

    /* access modifiers changed from: protected */
    public final i getMAdapter() {
        return this.mAdapter;
    }

    /* access modifiers changed from: protected */
    public final PostDetailViewModel getMDetailViewModel() {
        return this.mDetailViewModel;
    }

    /* access modifiers changed from: protected */
    public final sj.b getMExposureHelper() {
        return this.mExposureHelper;
    }

    /* access modifiers changed from: protected */
    public final String getMGroupId() {
        return this.mGroupId;
    }

    /* access modifiers changed from: protected */
    public final String getMPage() {
        return this.mPage;
    }

    /* access modifiers changed from: protected */
    public final String getMPageFrom() {
        return this.mPageFrom;
    }

    /* access modifiers changed from: protected */
    public final String getMParentTypeName() {
        return this.mParentTypeName;
    }

    /* access modifiers changed from: protected */
    public final int getMPerPage() {
        return this.mPerPage;
    }

    /* access modifiers changed from: protected */
    public final RoomTabItem getMTopTab() {
        return this.mTopTab;
    }

    /* access modifiers changed from: protected */
    public final RoomPostViewModel getMViewModel() {
        return this.mViewModel;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    /* access modifiers changed from: protected */
    public final int getPreLoadNum() {
        return this.preLoadNum;
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.TAG;
    }

    public void initListener() {
        observeComment();
        observeDelete();
        observeLike();
        observePublish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: com.tn.lib.view.layoutmanager.NpaLinearLayoutManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: androidx.recyclerview.widget.StaggeredGridLayoutManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v33, resolved type: com.tn.lib.view.layoutmanager.NpaLinearLayoutManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v34, resolved type: com.tn.lib.view.layoutmanager.NpaLinearLayoutManager} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initViewData() {
        /*
            r20 = this;
            r0 = r20
            r20.initExposureHelper()
            boolean r1 = r20.isSwipeRefreshEnable()
            r2 = 0
            if (r1 == 0) goto L_0x0049
            g4.a r1 = r20.getMViewBinding()
            so.s r1 = (so.s) r1
            if (r1 == 0) goto L_0x0058
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f63542c
            if (r1 == 0) goto L_0x0058
            android.content.Context r3 = r1.getContext()
            int r4 = com.tn.lib.widget.R$color.bg_01
            int r3 = androidx.core.content.b.getColor(r3, r4)
            r1.setProgressBackgroundColorSchemeColor(r3)
            android.content.Context r3 = r1.getContext()
            int r4 = com.tn.lib.widget.R$color.main_gradient_center
            int r3 = androidx.core.content.b.getColor(r3, r4)
            android.content.Context r4 = r1.getContext()
            int r5 = com.tn.lib.widget.R$color.main_gradient_start
            int r4 = androidx.core.content.b.getColor(r4, r5)
            int[] r3 = new int[]{r3, r4}
            r1.setColorSchemeColors(r3)
            com.transsion.postdetail.ui.fragment.h4 r3 = new com.transsion.postdetail.ui.fragment.h4
            r3.<init>(r0)
            r1.setOnRefreshListener(r3)
            goto L_0x0058
        L_0x0049:
            g4.a r1 = r20.getMViewBinding()
            so.s r1 = (so.s) r1
            if (r1 == 0) goto L_0x0058
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f63542c
            if (r1 == 0) goto L_0x0058
            r1.setEnabled(r2)
        L_0x0058:
            com.transsion.postdetail.ui.adapter.i r1 = new com.transsion.postdetail.ui.adapter.i
            android.content.Context r4 = r20.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r3)
            com.transsion.postdetail.ui.adapter.PostAdapterFrom r5 = r20.postAdapterFrom()
            sj.b r6 = r0.mExposureHelper
            java.lang.String r7 = r20.pageName()
            java.lang.String r8 = r0.mPageFrom
            androidx.lifecycle.u r3 = r20.getViewLifecycleOwner()
            java.lang.String r9 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r9)
            androidx.lifecycle.LifecycleCoroutineScope r9 = androidx.lifecycle.v.a(r3)
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r6.f r3 = r1.h0()
            r4 = 1
            r3.z(r4)
            r6.f r3 = r1.h0()
            r3.y(r4)
            r6.f r3 = r1.h0()
            int r5 = r0.preLoadNum
            r3.E(r5)
            r6.f r3 = r1.h0()
            com.transsion.postdetail.ui.view.PostListLoadMoreView r5 = new com.transsion.postdetail.ui.view.PostListLoadMoreView
            r5.<init>()
            com.transsion.postdetail.ui.fragment.i4 r6 = new com.transsion.postdetail.ui.fragment.i4
            r6.<init>(r0)
            r5.setOnFailClickCallback(r6)
            r3.C(r5)
            r6.f r3 = r1.h0()
            com.transsion.postdetail.ui.fragment.j4 r5 = new com.transsion.postdetail.ui.fragment.j4
            r5.<init>(r0)
            r3.D(r5)
            com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$b r3 = new com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$b
            r3.<init>()
            r1.R0(r3)
            com.transsion.postdetail.ui.fragment.k4 r3 = new com.transsion.postdetail.ui.fragment.k4
            r3.<init>(r0)
            r1.w1(r3)
            int r5 = com.transsion.postdetail.R$id.fl_cover
            int r6 = com.transsion.postdetail.R$id.tv_room_name
            int r7 = com.transsion.postdetail.R$id.tv_post_date
            int r8 = com.transsion.postdetail.R$id.v_post_like
            int r9 = com.transsion.postdetail.R$id.v_post_comment
            int r10 = com.transsion.postdetail.R$id.v_post_share
            int r11 = com.transsion.postdetail.R$id.v_post_download
            int r12 = com.transsion.postdetail.R$id.cl_subject_content
            int r13 = com.transsion.postdetail.R$id.tv_room_tag
            int r14 = com.transsion.postdetail.R$id.clHotComment
            int r15 = com.transsion.postdetail.R$id.tv_staggered_post_like
            int r16 = com.transsion.postdetail.R$id.iv_user_avatar
            int r17 = com.transsion.postdetail.R$id.tv_user_name
            int r18 = com.transsion.postdetail.R$id.refresh_more
            int r19 = com.transsion.postdetail.R$id.ivNegativeFeedback
            int[] r3 = new int[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19}
            r1.l(r3)
            com.transsion.postdetail.ui.fragment.l4 r3 = new com.transsion.postdetail.ui.fragment.l4
            r3.<init>(r0)
            r1.s1(r3)
            r0.mAdapter = r1
            g4.a r1 = r20.getMViewBinding()
            so.s r1 = (so.s) r1
            if (r1 == 0) goto L_0x0156
            androidx.recyclerview.widget.RecyclerView r1 = r1.f63541b
            if (r1 == 0) goto L_0x0156
            boolean r3 = r20.isStaggeredPost()
            if (r3 == 0) goto L_0x0113
            androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = new androidx.recyclerview.widget.StaggeredGridLayoutManager
            r5 = 2
            r3.<init>(r5, r4)
            r3.f0(r5)
            goto L_0x011c
        L_0x0113:
            com.tn.lib.view.layoutmanager.NpaLinearLayoutManager r3 = new com.tn.lib.view.layoutmanager.NpaLinearLayoutManager
            android.content.Context r5 = r1.getContext()
            r3.<init>(r5)
        L_0x011c:
            r1.setLayoutManager(r3)
            boolean r3 = r20.isStaggeredPost()
            if (r3 == 0) goto L_0x0151
            g4.a r3 = r20.getMViewBinding()
            so.s r3 = (so.s) r3
            if (r3 == 0) goto L_0x0151
            androidx.recyclerview.widget.RecyclerView r3 = r3.f63541b
            if (r3 == 0) goto L_0x0151
            int r3 = r3.getItemDecorationCount()
            if (r3 != 0) goto L_0x0151
            g4.a r3 = r20.getMViewBinding()
            so.s r3 = (so.s) r3
            if (r3 == 0) goto L_0x0151
            androidx.recyclerview.widget.RecyclerView r3 = r3.f63541b
            if (r3 == 0) goto L_0x0151
            ig.g r5 = new ig.g
            r6 = 1086324736(0x40c00000, float:6.0)
            int r6 = com.blankj.utilcode.util.a0.a(r6)
            r5.<init>(r6, r4)
            r3.addItemDecoration(r5)
        L_0x0151:
            com.transsion.postdetail.ui.adapter.i r3 = r0.mAdapter
            r1.setAdapter(r3)
        L_0x0156:
            com.transsion.postdetail.viewmodel.RoomPostViewModel r1 = r0.mViewModel
            if (r1 == 0) goto L_0x016d
            androidx.lifecycle.b0 r1 = r1.C()
            if (r1 == 0) goto L_0x016d
            com.transsion.postdetail.ui.fragment.v3 r3 = new com.transsion.postdetail.ui.fragment.v3
            r3.<init>(r0)
            com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$d r4 = new com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$d
            r4.<init>(r3)
            r1.j(r0, r4)
        L_0x016d:
            com.transsion.postdetail.viewmodel.PostDetailViewModel r1 = r0.mDetailViewModel
            if (r1 == 0) goto L_0x0184
            androidx.lifecycle.LiveData r1 = r1.A()
            if (r1 == 0) goto L_0x0184
            com.transsion.postdetail.ui.fragment.w3 r3 = new com.transsion.postdetail.ui.fragment.w3
            r3.<init>(r0)
            com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$d r4 = new com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$d
            r4.<init>(r3)
            r1.j(r0, r4)
        L_0x0184:
            nh.m r1 = nh.m.f34545a
            boolean r1 = r1.e()
            if (r1 != 0) goto L_0x0197
            com.transsion.postdetail.ui.adapter.i r1 = r0.mAdapter
            if (r1 == 0) goto L_0x0197
            android.view.View r2 = r0.getLocalNoNetworkView(r2)
            r1.Y0(r2)
        L_0x0197:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.RoomPostBaseFragment.initViewData():void");
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public abstract boolean isNeedInsertPublishPost();

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public abstract boolean isStaggeredPost();

    public abstract boolean isSwipeRefreshEnable();

    public void lazyLoadData() {
        if (isAdded() && !isDetached() && !isRemoving()) {
            showLoadingView();
            loadData$default(this, true, false, 2, (Object) null);
            g.f59053a.d(true);
            initFeedVideo();
        }
    }

    public abstract void loadData(boolean z10, boolean z11);

    public hj.b newLogViewConfig() {
        return new hj.b(pageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        HashMap g11;
        super.onCreate(bundle);
        this.mViewModel = (RoomPostViewModel) new v0((androidx.lifecycle.y0) this).a(RoomPostViewModel.class);
        this.mDetailViewModel = (PostDetailViewModel) new v0((androidx.lifecycle.y0) this).a(PostDetailViewModel.class);
        this.mPageFrom = hj.i.f61672a.i();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.put("subpage_name", subpageName());
        }
    }

    public void onDestroy() {
        super.onDestroy();
        getMHandler().removeCallbacksAndMessages((Object) null);
        dp.a aVar = this.mFeedVideoManager;
        if (aVar != null) {
            aVar.onPageDestroy();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
                localLogPause();
                dp.a aVar = this.mFeedVideoManager;
                if (aVar != null) {
                    aVar.b();
                }
            } else {
                logResume();
                dp.a aVar2 = this.mFeedVideoManager;
                if (aVar2 != null) {
                    aVar2.c();
                }
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public abstract void onItemHeaderClick(PostSubjectItem postSubjectItem);

    public abstract String onItemHeaderModuleName();

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        localLogPause();
        dp.a aVar = this.mFeedVideoManager;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != FileHelper.f56571a.l()) {
            return;
        }
        if (iArr.length > 1 && iArr[0] == 0 && iArr[1] == 0) {
            PostSaveHelper.f59033a.e(this.postItem);
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        if (!ActivityCompat.j(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            showSettingDialog();
        }
    }

    public void onResume() {
        dp.a aVar;
        super.onResume();
        if (isVisible() && (aVar = this.mFeedVideoManager) != null) {
            aVar.c();
        }
        String e11 = NegativeFeedbackHelper.f57738a.e();
        if (e11 != null) {
            removePost(e11);
            checkToShowEmptyView();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b bVar = com.transsion.ninegridview.helper.b.f56580a;
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        bVar.a(activity, 101);
    }

    public void openRoomDetail(PostSubjectItem postSubjectItem) {
        Group group;
        String groupId;
        if (postSubjectItem != null && (group = postSubjectItem.getGroup()) != null && (groupId = group.getGroupId()) != null) {
            Navigator.x(TheRouter.c("/room/detail").K("id", groupId), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    public void openSubjectDetail(PostSubjectItem postSubjectItem) {
        Subject subject;
        int i11;
        if (postSubjectItem != null && (subject = postSubjectItem.getSubject()) != null) {
            Navigator c11 = TheRouter.c("/movie/detail");
            Integer subjectType = subject.getSubjectType();
            if (subjectType != null) {
                i11 = subjectType.intValue();
            } else {
                i11 = SubjectType.MOVIE.getValue();
            }
            Navigator.x(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("ops", subject.getOps()), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    public void openUserCenter(PostSubjectItem postSubjectItem) {
        User user;
        if (postSubjectItem != null && (user = postSubjectItem.getUser()) != null) {
            UserInfo userInfo = new UserInfo();
            userInfo.setUserId(user.getUserId());
            userInfo.setAvatar(user.getAvatar());
            userInfo.setUsername(user.getUsername());
            userInfo.setNickname(user.getNickname());
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", userInfo.getUserId()), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    public abstract String pageName();

    public abstract PostAdapterFrom postAdapterFrom();

    public void retryLoadData() {
        List<Object> list;
        boolean z10;
        i iVar = this.mAdapter;
        if (iVar != null) {
            list = iVar.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            showLoadingView();
        }
        loadData$default(this, false, z10, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void setMAdapter(i iVar) {
        this.mAdapter = iVar;
    }

    /* access modifiers changed from: protected */
    public final void setMDetailViewModel(PostDetailViewModel postDetailViewModel) {
        this.mDetailViewModel = postDetailViewModel;
    }

    /* access modifiers changed from: protected */
    public final void setMExposureHelper(sj.b bVar) {
        this.mExposureHelper = bVar;
    }

    /* access modifiers changed from: protected */
    public final void setMGroupId(String str) {
        this.mGroupId = str;
    }

    /* access modifiers changed from: protected */
    public final void setMPage(String str) {
        this.mPage = str;
    }

    /* access modifiers changed from: protected */
    public final void setMPageFrom(String str) {
        this.mPageFrom = str;
    }

    /* access modifiers changed from: protected */
    public final void setMParentTypeName(String str) {
        this.mParentTypeName = str;
    }

    /* access modifiers changed from: protected */
    public final void setMPerPage(int i11) {
        this.mPerPage = i11;
    }

    /* access modifiers changed from: protected */
    public final void setMTopTab(RoomTabItem roomTabItem) {
        this.mTopTab = roomTabItem;
    }

    /* access modifiers changed from: protected */
    public final void setMViewModel(RoomPostViewModel roomPostViewModel) {
        this.mViewModel = roomPostViewModel;
    }

    public final void setOnNumNotExposureListener(q qVar) {
        Intrinsics.h(qVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        sj.b bVar = this.mExposureHelper;
        if (bVar != null) {
            bVar.p(qVar);
        }
    }

    public abstract String subpageName();

    public abstract int tabIndex();

    public void updateData(PostSubjectBean postSubjectBean) {
        List list;
        boolean z10;
        boolean z11;
        Pager pager;
        r6.f h02;
        boolean z12;
        r6.f h03;
        r6.f h04;
        r6.f h05;
        Collection items;
        String str;
        boolean z13;
        i iVar;
        r6.f h06;
        r6.f h07;
        i iVar2;
        r6.f h08;
        r6.f h09;
        FrameLayout b11;
        SwipeRefreshLayout swipeRefreshLayout;
        s sVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        List<PostSubjectItem> items2;
        PostSubjectItem postSubjectItem;
        String ops;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        hj.b logViewConfig = getLogViewConfig();
        if (!((logViewConfig != null && (g13 = logViewConfig.g()) != null && g13.containsKey("ops")) || postSubjectBean == null || (items2 = postSubjectBean.getItems()) == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(items2)) == null || (ops = postSubjectItem.getOps()) == null)) {
            hj.b logViewConfig2 = getLogViewConfig();
            if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
                String str2 = (String) g12.put("ops", ops);
            }
            if (getParentFragment() instanceof PageStatusFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.baseui.fragment.PageStatusFragment<*>");
                hj.b logViewConfig3 = ((PageStatusFragment) parentFragment).getLogViewConfig();
                if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
                    String str3 = (String) g11.put("ops", ops);
                }
            }
        }
        Function0<Unit> function0 = this.mRefreshResultCallback;
        if (function0 != null) {
            function0.invoke();
        }
        showContentView();
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f63542c) == null || !swipeRefreshLayout.isRefreshing() || (sVar = (s) getMViewBinding()) == null || (swipeRefreshLayout2 = sVar.f63542c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        i iVar3 = this.mAdapter;
        if (iVar3 == null || (list = iVar3.getData()) == null) {
            list = new ArrayList();
        }
        if (postSubjectBean != null && (items = postSubjectBean.getItems()) != null && !items.isEmpty()) {
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 instanceof aq.d) {
                ((aq.d) parentFragment2).O();
            }
            hj.b logViewConfig4 = getLogViewConfig();
            if (logViewConfig4 != null) {
                logViewConfig4.k(true);
            }
            Pager pager2 = postSubjectBean.getPager();
            if (pager2 != null) {
                str = pager2.getNextPage();
            } else {
                str = null;
            }
            this.mPage = str;
            if (postSubjectBean.getSubject() != null) {
                this.mSubject = postSubjectBean.getSubject();
            }
            if (postSubjectBean.getGroup() != null) {
                this.mGroup = postSubjectBean.getGroup();
            }
            if (postSubjectBean.isRefresh()) {
                i iVar4 = this.mAdapter;
                if (iVar4 != null) {
                    iVar4.n1(postSubjectBean.getItems());
                }
                s sVar3 = (s) getMViewBinding();
                if (!(sVar3 == null || (b11 = sVar3.getRoot()) == null)) {
                    b11.post(new c4(this));
                }
            } else {
                List<PostSubjectItem> items3 = postSubjectBean.getItems();
                if (items3 != null) {
                    if (this instanceof RoomPostExploreFragment) {
                        ArrayList arrayList = new ArrayList();
                        for (Object next : items3) {
                            PostSubjectItem postSubjectItem2 = (PostSubjectItem) next;
                            if (postSubjectItem2.getGroup() != null || postSubjectItem2.isRoomCacheListStart() || postSubjectItem2.isRoomCacheListEnd()) {
                                arrayList.add(next);
                            }
                        }
                        items3 = arrayList;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (!list.isEmpty()) {
                        for (PostSubjectItem next2 : items3) {
                            if (!list.contains(next2)) {
                                Subject subject = this.mSubject;
                                if (subject != null) {
                                    next2.setSubject(subject);
                                }
                                Group group = this.mGroup;
                                if (group != null) {
                                    next2.setGroup(group);
                                }
                                arrayList2.add(next2);
                            }
                        }
                    } else {
                        for (PostSubjectItem postSubjectItem3 : items3) {
                            Subject subject2 = this.mSubject;
                            if (subject2 != null) {
                                postSubjectItem3.setSubject(subject2);
                            }
                            Group group2 = this.mGroup;
                            if (group2 != null) {
                                postSubjectItem3.setGroup(group2);
                            }
                        }
                        arrayList2.addAll(items3);
                    }
                    if (arrayList2.isEmpty()) {
                        i iVar5 = this.mAdapter;
                        if (!(iVar5 == null || (h09 = iVar5.h0()) == null)) {
                            r6.f.u(h09, false, 1, (Object) null);
                        }
                        if (list.isEmpty()) {
                            checkToShowEmptyView();
                        }
                    } else {
                        i iVar6 = this.mAdapter;
                        if (iVar6 != null) {
                            iVar6.q(arrayList2);
                        }
                    }
                }
            }
            i iVar7 = this.mAdapter;
            if (!(iVar7 == null || (h07 = iVar7.h0()) == null || !h07.r() || (iVar2 = this.mAdapter) == null || (h08 = iVar2.h0()) == null)) {
                h08.s();
            }
            if (postSubjectBean.getPager() != null) {
                Pager pager3 = postSubjectBean.getPager();
                if (pager3 != null) {
                    z13 = Intrinsics.c(pager3.getHasMore(), Boolean.TRUE);
                } else {
                    z13 = false;
                }
                if (!z13 && (iVar = this.mAdapter) != null && (h06 = iVar.h0()) != null) {
                    r6.f.u(h06, false, 1, (Object) null);
                }
            }
        } else if (list.isEmpty()) {
            checkToShowEmptyView();
        } else {
            i iVar8 = this.mAdapter;
            if (iVar8 == null || (h05 = iVar8.h0()) == null || !h05.r()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                PostSubjectItem postSubjectItem4 = (PostSubjectItem) CollectionsKt.v0(list);
                if (postSubjectItem4 == null || !postSubjectItem4.isRoomCache()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    i iVar9 = this.mAdapter;
                    if (iVar9 != null && (h04 = iVar9.h0()) != null) {
                        h04.s();
                        return;
                    }
                    return;
                }
                if (postSubjectBean != null) {
                    pager = postSubjectBean.getPager();
                } else {
                    pager = null;
                }
                if (pager != null) {
                    Pager pager4 = postSubjectBean.getPager();
                    if (pager4 != null) {
                        z12 = Intrinsics.c(pager4.getHasMore(), Boolean.TRUE);
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        i iVar10 = this.mAdapter;
                        if (iVar10 != null && (h03 = iVar10.h0()) != null) {
                            r6.f.u(h03, false, 1, (Object) null);
                            return;
                        }
                        return;
                    }
                }
                i iVar11 = this.mAdapter;
                if (iVar11 != null && (h02 = iVar11.h0()) != null) {
                    h02.v();
                }
            }
        }
    }

    public void updateRoomCacheData(int i11, PostSubjectBean postSubjectBean) {
        List list;
        boolean z10;
        boolean z11;
        r6.f h02;
        r6.f h03;
        Pager pager;
        r6.f h04;
        Collection items;
        String str;
        boolean z12;
        i iVar;
        r6.f h05;
        r6.f h06;
        i iVar2;
        r6.f h07;
        int i12;
        r6.f h08;
        FrameLayout b11;
        SwipeRefreshLayout swipeRefreshLayout;
        s sVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        Function0<Unit> function0 = this.mRefreshResultCallback;
        if (function0 != null) {
            function0.invoke();
        }
        showContentView();
        s sVar2 = (s) getMViewBinding();
        if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f63542c) == null || !swipeRefreshLayout.isRefreshing() || (sVar = (s) getMViewBinding()) == null || (swipeRefreshLayout2 = sVar.f63542c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        i iVar3 = this.mAdapter;
        if (iVar3 == null || (list = iVar3.getData()) == null) {
            list = new ArrayList();
        }
        if (postSubjectBean != null && (items = postSubjectBean.getItems()) != null && !items.isEmpty()) {
            Pager pager2 = postSubjectBean.getPager();
            if (pager2 != null) {
                str = pager2.getNextPage();
            } else {
                str = null;
            }
            this.mPage = str;
            if (postSubjectBean.getSubject() != null) {
                this.mSubject = postSubjectBean.getSubject();
            }
            if (postSubjectBean.getGroup() != null) {
                this.mGroup = postSubjectBean.getGroup();
            }
            if (postSubjectBean.isRefresh()) {
                i iVar4 = this.mAdapter;
                if (iVar4 != null) {
                    iVar4.n1(postSubjectBean.getItems());
                }
                s sVar3 = (s) getMViewBinding();
                if (!(sVar3 == null || (b11 = sVar3.getRoot()) == null)) {
                    b11.post(new f4(this));
                }
            } else {
                List<PostSubjectItem> items2 = postSubjectBean.getItems();
                if (items2 != null) {
                    if (this instanceof RoomPostExploreFragment) {
                        ArrayList arrayList = new ArrayList();
                        for (Object next : items2) {
                            PostSubjectItem postSubjectItem = (PostSubjectItem) next;
                            if (postSubjectItem.getGroup() != null || postSubjectItem.isRoomCacheListStart() || postSubjectItem.isRoomCacheListEnd()) {
                                arrayList.add(next);
                            }
                        }
                        items2 = arrayList;
                    }
                    if (items2.isEmpty()) {
                        i iVar5 = this.mAdapter;
                        if (!(iVar5 == null || (h08 = iVar5.h0()) == null)) {
                            r6.f.u(h08, false, 1, (Object) null);
                        }
                        if (list.isEmpty()) {
                            checkToShowEmptyView();
                        }
                    } else {
                        int i13 = i11 + 1;
                        i iVar6 = this.mAdapter;
                        if (iVar6 != null) {
                            i12 = iVar6.getItemCount();
                        } else {
                            i12 = 0;
                        }
                        if (i13 < i12) {
                            i iVar7 = this.mAdapter;
                            if (iVar7 != null) {
                                iVar7.o(i13, items2);
                            }
                        } else {
                            i iVar8 = this.mAdapter;
                            if (iVar8 != null) {
                                if (i11 < 0) {
                                    i11 = 0;
                                }
                                iVar8.o(i11, items2);
                            }
                        }
                    }
                }
            }
            i iVar9 = this.mAdapter;
            if (!(iVar9 == null || (h06 = iVar9.h0()) == null || !h06.r() || (iVar2 = this.mAdapter) == null || (h07 = iVar2.h0()) == null)) {
                h07.s();
            }
            Pager pager3 = postSubjectBean.getPager();
            if (pager3 != null) {
                z12 = Intrinsics.c(pager3.getHasMore(), Boolean.TRUE);
            } else {
                z12 = false;
            }
            if (!z12 && (iVar = this.mAdapter) != null && (h05 = iVar.h0()) != null) {
                r6.f.u(h05, false, 1, (Object) null);
            }
        } else if (list.isEmpty()) {
            checkToShowEmptyView();
        } else {
            i iVar10 = this.mAdapter;
            if (iVar10 == null || (h04 = iVar10.h0()) == null || !h04.r()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (postSubjectBean == null || (pager = postSubjectBean.getPager()) == null) {
                    z11 = false;
                } else {
                    z11 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
                }
                if (!z11) {
                    i iVar11 = this.mAdapter;
                    if (iVar11 != null && (h03 = iVar11.h0()) != null) {
                        r6.f.u(h03, false, 1, (Object) null);
                        return;
                    }
                    return;
                }
                i iVar12 = this.mAdapter;
                if (iVar12 != null && (h02 = iVar12.h0()) != null) {
                    h02.v();
                }
            }
        }
    }

    public s getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        s c11 = s.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
