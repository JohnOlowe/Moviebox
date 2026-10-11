package com.transsion.postdetail.ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.f0;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.DefaultView;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentBody;
import com.transsion.postdetail.bean.CommentLikeBean;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.bean.Pager;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;
import com.transsion.postdetail.comment.SocialStatus;
import com.transsion.postdetail.comment.g;
import com.transsion.postdetail.comment.g0;
import com.transsion.postdetail.comment.i0;
import com.transsion.postdetail.comment.m;
import com.transsion.postdetail.comment.n;
import com.transsion.postdetail.comment.u;
import com.transsion.postdetail.util.m;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import lg.a;
import nh.n;
import so.j;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ì\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0002x{B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J#\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u0019\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b!\u0010\u0013J'\u0010&\u001a\u00020\b2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0007J#\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102JO\u00109\u001a\u00020\b2\u0006\u00103\u001a\u00020\u001026\u00108\u001a2\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\b04H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020C2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020(H\u0016¢\u0006\u0004\bI\u0010*J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u00020\b2\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b\u0018\u00010NH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\bH\u0016¢\u0006\u0004\bQ\u0010\u0007J\u0017\u0010S\u001a\u00020(2\b\u0010R\u001a\u0004\u0018\u00010#¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\bH\u0016¢\u0006\u0004\bU\u0010\u0007J\u000f\u0010V\u001a\u00020\bH\u0016¢\u0006\u0004\bV\u0010\u0007J\u0017\u0010W\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bW\u0010\u0013J#\u0010[\u001a\u00020\b2\b\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010Z\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\bH\u0016¢\u0006\u0004\b]\u0010\u0007J1\u0010c\u001a\u00020\b2\b\u0010G\u001a\u0004\u0018\u00010^2\u0006\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020_2\u0006\u0010b\u001a\u00020_H\u0016¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bg\u0010fJI\u0010i\u001a\u00020\b2:\u00108\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b( \u0012\u0015\u0012\u0013\u0018\u00010(¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(h\u0012\u0004\u0012\u00020\b04¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bk\u0010fJ\u0019\u0010l\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bl\u0010fJ\u001f\u0010o\u001a\u00020\b2\u0006\u0010n\u001a\u00020m2\u0006\u0010b\u001a\u00020_H\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010#¢\u0006\u0004\bq\u0010fJ\u000f\u0010r\u001a\u00020\bH\u0016¢\u0006\u0004\br\u0010\u0007J\u0017\u0010t\u001a\u00020\b2\u0006\u0010s\u001a\u00020(H\u0016¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\bH\u0016¢\u0006\u0004\bv\u0010\u0007R\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bO\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010¢\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0019\u0010¤\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001R\u0019\u0010§\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010©\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010|R\u0018\u0010«\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010|R\u0017\u0010¬\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010|R\u001a\u0010Z\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010®\u0001R\u0017\u0010¯\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010|R\u0019\u0010±\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¡\u0001R\u0019\u0010³\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010¦\u0001R#\u0010¹\u0001\u001a\u0005\u0018\u00010´\u00018BX\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R*\u0010¾\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bº\u0001\u0010\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0005\b½\u0001\u0010\u0013R,\u0010Æ\u0001\u001a\u0005\u0018\u00010¿\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001d\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100Ë\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bg\u0010Ì\u0001R\u001a\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0001R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u0001R\u001a\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b]\u0010\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010\u0001R\u001a\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bk\u0010\u0001R\u001b\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010\u0001R#\u0010Þ\u0001\u001a\f\u0012\u0005\u0012\u00030Ü\u0001\u0018\u00010Û\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010Ý\u0001R\u0018\u0010ß\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¦\u0001\u0010|R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0019\u0010ä\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bã\u0001\u0010¦\u0001R3\u0010ç\u0001\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001c\u0010ë\u0001\u001a\u0005\u0018\u00010è\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001¨\u0006í\u0001"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/CommentFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lso/j;", "Lcom/transsion/postdetail/comment/i0;", "Lcom/transsion/postdetail/comment/g0;", "Lep/a;", "<init>", "()V", "", "initAdapter", "initExposureHelper", "I0", "initViewModel", "j1", "loadData", "W0", "", "txt", "S0", "(Ljava/lang/String;)V", "showEmpty", "f1", "Lcom/transsion/postdetail/bean/CommentListBean;", "data", "B0", "(Lcom/transsion/postdetail/bean/CommentListBean;)V", "F0", "postId", "a1", "(Ljava/lang/String;Lcom/transsion/postdetail/bean/CommentListBean;)V", "k1", "R0", "commentId", "i1", "Ljava/util/ArrayList;", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "Lkotlin/collections/ArrayList;", "list", "D0", "(Ljava/util/ArrayList;)V", "", "checkLogin", "()Z", "h1", "moduleName", "X0", "(Ljava/lang/String;Ljava/lang/String;)V", "Lfp/a;", "operationMenu", "C0", "(Lfp/a;)V", "path", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "bucket", "callback", "l1", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "G0", "(Landroid/view/LayoutInflater;)Lso/j;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "s", "(Landroid/view/View;)V", "q", "", "commentCount", "updateCommentCount", "(J)V", "Lkotlin/Function1;", "f", "(Lkotlin/jvm/functions/Function1;)V", "lazyLoadData", "item", "d1", "(Lcom/transsion/moviedetailapi/bean/CommentBean;)Z", "startLoading", "hideLoading", "E0", "Landroid/text/Editable;", "text", "replyItem", "S", "(Landroid/text/Editable;Lcom/transsion/moviedetailapi/bean/CommentBean;)V", "E", "", "", "start", "before", "count", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "Q", "(Lcom/transsion/moviedetailapi/bean/CommentBean;)V", "z", "likeStatu", "Z0", "(Lkotlin/jvm/functions/Function2;)V", "G", "P", "Lqo/a;", "info", "T", "(Lqo/a;I)V", "c1", "onPause", "hidden", "onHiddenChanged", "(Z)V", "onDestroyView", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "mCommentList", "b", "Z", "mNeedUpdate", "Lcom/transsion/postdetail/comment/n;", "c", "Lcom/transsion/postdetail/comment/n;", "mCommentExpandAdapter", "Lcom/transsion/postdetail/comment/m;", "d", "Lcom/transsion/postdetail/comment/m;", "getMCommentEditInputViewHelper", "()Lcom/transsion/postdetail/comment/m;", "setMCommentEditInputViewHelper", "(Lcom/transsion/postdetail/comment/m;)V", "mCommentEditInputViewHelper", "Lcom/transsion/postdetail/util/m;", "e", "Lcom/transsion/postdetail/util/m;", "mSoftKeyBoardListener", "Lcom/transsion/postdetail/comment/g;", "Lcom/transsion/postdetail/comment/g;", "mCommentEditInputDialog", "g", "Lcom/transsion/postdetail/bean/CommentListBean;", "mMsgData", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "h", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "mCommentViewModel", "i", "Lkotlin/jvm/functions/Function1;", "loadResultCallback", "j", "Ljava/lang/String;", "topicId", "k", "topicType", "l", "I", "page", "m", "mPerPage", "n", "J", "mCommentCount", "o", "mShowDownload", "p", "mFromDetail", "isNeedCloseInput", "r", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "replyLoading", "t", "showCommentCount", "u", "lastCreatedTime", "Lcom/transsnet/loginapi/ILoginApi;", "v", "Lkotlin/Lazy;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "w", "getImagePath", "()Ljava/lang/String;", "setImagePath", "imagePath", "Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "x", "Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "getOnCommentCountChangedListener", "()Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "b1", "(Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;)V", "onCommentCountChangedListener", "Lsj/b;", "y", "Lsj/b;", "exposureHelper", "", "Ljava/util/Set;", "exposedCommentIds", "A", "B", "pageFrom", "C", "trackId", "D", "previousTrackId", "previousPageVideoId", "F", "ugcVideoId", "pageName", "H", "collectionId", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "Landroidx/activity/result/b;", "loginLaunch", "isNeedShowLoginActivity", "K", "Landroid/text/Editable;", "mText", "L", "mPostClickTime", "M", "Lkotlin/jvm/functions/Function2;", "mCommentCallback", "Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment;", "N", "Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment;", "mCommentDeleteDialog", "O", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CommentFragment extends BaseFragment<j> implements i0, g0, ep.a {
    public static final a O = new a((DefaultConstructorMarker) null);
    private String A;
    /* access modifiers changed from: private */
    public String B;
    /* access modifiers changed from: private */
    public String C;
    /* access modifiers changed from: private */
    public String D;
    /* access modifiers changed from: private */
    public String E;
    /* access modifiers changed from: private */
    public String F;
    private String G;
    /* access modifiers changed from: private */
    public String H;
    private androidx.activity.result.b I;
    private boolean J;
    private Editable K;
    private long L;
    private Function2 M;
    private CommentDeleteDialogFragment N;

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView f58350a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f58351b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public n f58352c;

    /* renamed from: d  reason: collision with root package name */
    private m f58353d;

    /* renamed from: e  reason: collision with root package name */
    private com.transsion.postdetail.util.m f58354e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public com.transsion.postdetail.comment.g f58355f;

    /* renamed from: g  reason: collision with root package name */
    private CommentListBean f58356g;

    /* renamed from: h  reason: collision with root package name */
    private CommentViewModel f58357h;

    /* renamed from: i  reason: collision with root package name */
    private Function1 f58358i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f58359j;

    /* renamed from: k  reason: collision with root package name */
    private String f58360k = CommentTopicType.POST.getValue();

    /* renamed from: l  reason: collision with root package name */
    private int f58361l = 1;

    /* renamed from: m  reason: collision with root package name */
    private int f58362m = 10;

    /* renamed from: n  reason: collision with root package name */
    private long f58363n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f58364o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f58365p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f58366q;

    /* renamed from: r  reason: collision with root package name */
    private CommentBean f58367r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f58368s;

    /* renamed from: t  reason: collision with root package name */
    private int f58369t;

    /* renamed from: u  reason: collision with root package name */
    private long f58370u;

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f58371v = LazyKt.b(new a());

    /* renamed from: w  reason: collision with root package name */
    private String f58372w;

    /* renamed from: x  reason: collision with root package name */
    private b f58373x;

    /* renamed from: y  reason: collision with root package name */
    private sj.b f58374y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public final Set f58375z = new LinkedHashSet();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CommentFragment b(a aVar, String str, String str2, long j11, boolean z10, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i11, Object obj) {
            boolean z12;
            boolean z13;
            String str11;
            String str12;
            String str13;
            String str14;
            String str15;
            String str16;
            String str17;
            int i12 = i11;
            if ((i12 & 8) != 0) {
                z12 = true;
            } else {
                z12 = z10;
            }
            if ((i12 & 16) != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            if ((i12 & 32) != 0) {
                str11 = "";
            } else {
                str11 = str3;
            }
            if ((i12 & 128) != 0) {
                str12 = null;
            } else {
                str12 = str5;
            }
            if ((i12 & 256) != 0) {
                str13 = null;
            } else {
                str13 = str6;
            }
            if ((i12 & 512) != 0) {
                str14 = null;
            } else {
                str14 = str7;
            }
            if ((i12 & 1024) != 0) {
                str15 = null;
            } else {
                str15 = str8;
            }
            if ((i12 & 2048) != 0) {
                str16 = null;
            } else {
                str16 = str9;
            }
            if ((i12 & 4096) != 0) {
                str17 = null;
            } else {
                str17 = str10;
            }
            return aVar.a(str, str2, j11, z12, z13, str11, str4, str12, str13, str14, str15, str16, str17);
        }

        public final CommentFragment a(String str, String str2, long j11, boolean z10, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            String str11 = str3;
            Intrinsics.h(str3, "commentId");
            CommentFragment commentFragment = new CommentFragment();
            Bundle bundle = new Bundle();
            String str12 = str;
            bundle.putString(GifImagePreviewActivity.POST_ID, str);
            String str13 = str2;
            bundle.putString("TOPIC_TYPE", str2);
            long j12 = j11;
            bundle.putLong("comment_count", j11);
            boolean z12 = z10;
            bundle.putBoolean("show_download", z10);
            boolean z13 = z11;
            bundle.putBoolean("from_detail", z11);
            String str14 = str4;
            bundle.putString(WebConstants.PAGE_FROM, str4);
            if (str3.length() > 0) {
                bundle.putString("comment_id", str3);
            }
            String str15 = str5;
            bundle.putString("TRACK_ID", str5);
            bundle.putString("PREVIOUS_TRACK_ID", str6);
            bundle.putString("PREVIOUS_PAGE_VIDEO_ID", str7);
            bundle.putString("UGC_VIDEO_ID", str8);
            bundle.putString("PAGE_NAME", str9);
            bundle.putString("COLLECTION_ID", str10);
            commentFragment.setArguments(bundle);
            return commentFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void a(long j11);
    }

    /* compiled from: source */
    public static final class c implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommentFragment f58376a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f58377b;

        c(CommentFragment commentFragment, String str) {
            this.f58376a = commentFragment;
            this.f58377b = str;
        }

        public void a(int i11, long j11, View view) {
            CommentBean commentBean;
            String str;
            int i12 = i11;
            CommentFragment commentFragment = this.f58376a;
            String str2 = this.f58377b;
            try {
                Result.Companion companion = Result.Companion;
                n r02 = commentFragment.f58352c;
                if (r02 != null) {
                    if (i12 >= 0) {
                        if (i12 < r02.getItemCount()) {
                            Object f02 = r02.f0(i12);
                            if (f02 instanceof CommentBean) {
                                commentBean = (CommentBean) f02;
                            } else {
                                commentBean = null;
                            }
                            if (commentBean != null) {
                                String commentId = commentBean.getCommentId();
                                if (commentId != null) {
                                    if (!commentFragment.f58375z.contains(commentId)) {
                                        commentFragment.f58375z.add(commentId);
                                        if (commentBean.isSubComment()) {
                                            str = "reply";
                                        } else {
                                            str = "main";
                                        }
                                        String str3 = str;
                                        com.transsion.postdetail.helper.a.f57755a.g(str2, i11, j11, commentId, commentFragment.f58359j, str3, commentFragment.B, commentFragment.C, commentFragment.D, commentFragment.E, commentFragment.F, commentFragment.H);
                                    }
                                }
                            }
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
    public static final class d implements nh.n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommentFragment f58378a;

        d(CommentFragment commentFragment) {
            this.f58378a = commentFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            com.transsion.postdetail.comment.n r02 = this.f58378a.f58352c;
            if (r02 != null && r02.q0()) {
                this.f58378a.loadData();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    public static final class f implements CommentDeleteDialogFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommentFragment f58380a;

        f(CommentFragment commentFragment) {
            this.f58380a = commentFragment;
        }

        public void a(String str) {
            this.f58380a.E0(str);
            this.f58380a.X0("delete_comment", str);
        }
    }

    /* compiled from: source */
    public static final class g implements cw.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f58381a;

        g(Function2 function2) {
            this.f58381a = function2;
        }

        public void a(String str, long j11, long j12) {
            Intrinsics.h(str, "localFilePath");
        }

        public void b(String str, String str2, String str3) {
            Intrinsics.h(str, "localFilePath");
            Intrinsics.h(str2, "url");
            Intrinsics.h(str3, "bucket");
            this.f58381a.invoke(str2, str3);
        }

        public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.g(aVar, "uploadKey: " + str + "; clientMessage:" + str2 + "; serviceMessage: " + str3, false, 2, (Object) null);
        }
    }

    private final void B0(CommentListBean commentListBean) {
        int i11;
        List<CommentBean> commentList;
        long j11;
        boolean z10;
        Pager pager;
        Pager pager2;
        Integer perPage;
        k1(this.f58356g);
        if (commentListBean == null || (pager2 = commentListBean.getPager()) == null || (perPage = pager2.getPerPage()) == null) {
            i11 = 10;
        } else {
            i11 = perPage.intValue();
        }
        this.f58362m = i11;
        com.transsion.postdetail.comment.n nVar = this.f58352c;
        boolean z11 = false;
        if (nVar != null) {
            if (nVar.h0().r()) {
                nVar.h0().s();
            }
            if (commentListBean == null || (pager = commentListBean.getPager()) == null) {
                z10 = false;
            } else {
                z10 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
            }
            if (z10) {
                nVar.h0().t(false);
            }
        }
        if (!(commentListBean == null || (commentList = commentListBean.getCommentList()) == null)) {
            for (CommentBean commentBean : commentList) {
                this.f58369t += commentBean.getSubCommentCnt() + 1;
                Long createdAt = commentBean.getCreatedAt();
                if (createdAt != null) {
                    j11 = createdAt.longValue();
                } else {
                    j11 = 0;
                }
                this.f58370u = j11;
            }
        }
        com.transsion.postdetail.comment.n nVar2 = this.f58352c;
        if (nVar2 != null && nVar2.getItemCount() == 0) {
            z11 = true;
        }
        if (z11) {
            showEmpty();
        } else {
            F0();
        }
    }

    private final void C0(fp.a aVar) {
        m h11;
        List h12 = aVar.h();
        if (h12 != null && !h12.isEmpty()) {
            this.f58372w = ((PhotoEntity) h12.get(0)).getLocalPath();
            PhotoEntity photoEntity = (PhotoEntity) h12.get(0);
            com.transsion.postdetail.comment.g gVar = this.f58355f;
            if (gVar != null && (h11 = gVar.h()) != null) {
                h11.w(photoEntity);
            }
        }
    }

    private final void D0(ArrayList arrayList) {
        int i11;
        int i12;
        Integer num;
        CommentBean commentBean;
        CommentBean commentBean2;
        List<CommentBean> subComments;
        List<CommentBean> commentList;
        List<CommentBean> commentList2;
        Integer num2;
        CommentBean commentBean3;
        List<CommentBean> commentList3;
        List<CommentBean> commentList4;
        List<CommentBean> commentList5;
        String str;
        List<CommentBean> commentList6;
        CommentListBean commentListBean = this.f58356g;
        if (commentListBean == null) {
            return;
        }
        if ((commentListBean == null || (commentList6 = commentListBean.getCommentList()) == null || !commentList6.isEmpty()) && arrayList != null && !arrayList.isEmpty()) {
            int i13 = 0;
            for (Object next : arrayList) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                CommentBean commentBean4 = (CommentBean) next;
                CommentListBean commentListBean2 = this.f58356g;
                String str2 = null;
                if (commentListBean2 == null || (commentList5 = commentListBean2.getCommentList()) == null) {
                    i12 = -1;
                    i11 = -1;
                } else {
                    int i15 = 0;
                    i12 = -1;
                    i11 = -1;
                    for (Object next2 : commentList5) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            CollectionsKt.u();
                        }
                        CommentBean commentBean5 = (CommentBean) next2;
                        String commentId = commentBean4.getCommentId();
                        if (TextUtils.equals(commentBean5.getCommentId(), commentId)) {
                            i12 = i15;
                        } else {
                            List<CommentBean> subComments2 = commentBean5.getSubComments();
                            if (subComments2 != null) {
                                int i17 = 0;
                                for (Object next3 : subComments2) {
                                    int i18 = i17 + 1;
                                    if (i17 < 0) {
                                        CollectionsKt.u();
                                    }
                                    CommentBean commentBean6 = (CommentBean) next3;
                                    if (commentBean6 != null) {
                                        str = commentBean6.getCommentId();
                                    } else {
                                        str = null;
                                    }
                                    if (TextUtils.equals(commentId, str)) {
                                        i12 = i15;
                                        i11 = i17;
                                    }
                                    i17 = i18;
                                }
                            }
                        }
                        i15 = i16;
                    }
                }
                if (i12 != -1 || i11 != -1) {
                    if (i12 == -1 || i11 != -1) {
                        CommentListBean commentListBean3 = this.f58356g;
                        if (commentListBean3 == null || (commentList2 = commentListBean3.getCommentList()) == null) {
                            num = null;
                        } else {
                            num = Integer.valueOf(commentList2.size());
                        }
                        Intrinsics.e(num);
                        if (num.intValue() >= i12) {
                            CommentListBean commentListBean4 = this.f58356g;
                            if (commentListBean4 == null || (commentList = commentListBean4.getCommentList()) == null) {
                                commentBean = null;
                            } else {
                                commentBean = commentList.get(i12);
                            }
                            if (commentBean == null || (subComments = commentBean.getSubComments()) == null) {
                                commentBean2 = null;
                            } else {
                                commentBean2 = subComments.remove(i11);
                            }
                            a.C0299a aVar = lg.a.f27369a;
                            if (commentBean2 != null) {
                                str2 = commentBean2.getContent();
                            }
                            a.C0299a.f(aVar, "deleteComment list:", "remove childMsg:" + str2, false, 4, (Object) null);
                        } else {
                            a.C0299a.f(lg.a.f27369a, "deleteComment list:", "remove childMsg: index ", false, 4, (Object) null);
                        }
                    } else {
                        CommentListBean commentListBean5 = this.f58356g;
                        if (commentListBean5 == null || (commentList4 = commentListBean5.getCommentList()) == null) {
                            num2 = null;
                        } else {
                            num2 = Integer.valueOf(commentList4.size());
                        }
                        Intrinsics.e(num2);
                        if (num2.intValue() >= i12) {
                            CommentListBean commentListBean6 = this.f58356g;
                            if (commentListBean6 == null || (commentList3 = commentListBean6.getCommentList()) == null) {
                                commentBean3 = null;
                            } else {
                                commentBean3 = commentList3.remove(i12);
                            }
                            a.C0299a aVar2 = lg.a.f27369a;
                            if (commentBean3 != null) {
                                str2 = commentBean3.getContent();
                            }
                            a.C0299a.f(aVar2, "deleteComment list:", "remove parentsMsg:" + str2, false, 4, (Object) null);
                        } else {
                            a.C0299a.f(lg.a.f27369a, "deleteComment list:", "remove parentsMsg: index ", false, 4, (Object) null);
                        }
                    }
                }
                i13 = i14;
            }
        }
    }

    private final void F0() {
        LinearLayout linearLayout;
        j jVar = (j) getMViewBinding();
        if (jVar != null && (linearLayout = jVar.f63393d) != null) {
            jg.c.g(linearLayout);
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(CommentFragment commentFragment) {
        commentFragment.R0();
    }

    private final void I0() {
        setNetListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void J0(CommentFragment commentFragment, ActivityResult activityResult) {
        String str;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            a.C0299a.f(lg.a.f27369a, "loginStatus", "登录成功", false, 4, (Object) null);
            h hVar = h.f33286a;
            ILoginApi loginApi = commentFragment.getLoginApi();
            if (loginApi != null) {
                str = loginApi.b();
            } else {
                str = null;
            }
            hVar.l(str);
            return;
        }
        a.C0299a.f(lg.a.f27369a, "loginStatus", "登录失败或者取消", false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit K0(CommentFragment commentFragment, qo.b bVar) {
        List<CommentBean> commentList;
        List<CommentBean> commentList2;
        Pager pager;
        commentFragment.hideLoading();
        if (bVar == null) {
            commentFragment.k1(commentFragment.f58356g);
            return Unit.f74408a;
        }
        CommentListBean commentListBean = commentFragment.f58356g;
        if (commentListBean == null) {
            commentFragment.k1(commentListBean);
            return Unit.f74408a;
        }
        List list = null;
        if (commentListBean != null) {
            CommentListBean b11 = bVar.b();
            if (b11 != null) {
                pager = b11.getPager();
            } else {
                pager = null;
            }
            commentListBean.setPager(pager);
        }
        CommentListBean commentListBean2 = commentFragment.f58356g;
        if (commentListBean2 != null && (commentList = commentListBean2.getCommentList()) != null) {
            Iterator it = commentList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CommentBean commentBean = (CommentBean) it.next();
                if (Intrinsics.c(commentBean.getCommentId(), bVar.a().a())) {
                    CommentListBean b12 = bVar.b();
                    if (b12 != null && (commentList2 = b12.getCommentList()) != null) {
                        List<CommentBean> subComments = commentBean.getSubComments();
                        if (subComments != null) {
                            list = CollectionsKt.U0(subComments);
                        }
                        if (list != null) {
                            list.addAll(commentList2);
                        }
                        commentBean.setSubComments(list);
                    }
                }
            }
        }
        commentFragment.k1(commentFragment.f58356g);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L0(CommentFragment commentFragment, CommentBean commentBean) {
        List<CommentBean> commentList;
        List<Object> data;
        List list;
        m h11;
        m h12;
        Editable h13;
        int i11 = 0;
        commentFragment.f58368s = false;
        com.transsion.postdetail.comment.g gVar = commentFragment.f58355f;
        if (gVar != null) {
            gVar.f();
        }
        if (commentBean == null) {
            uh.b.f35468a.d(R$string.comment_failed);
            return Unit.f74408a;
        }
        uh.b.f35468a.d(R$string.comment_success);
        com.transsion.postdetail.comment.g gVar2 = commentFragment.f58355f;
        if (!(gVar2 == null || (h12 = gVar2.h()) == null || (h13 = h12.h()) == null)) {
            h13.clear();
        }
        com.transsion.postdetail.comment.g gVar3 = commentFragment.f58355f;
        if (!(gVar3 == null || (h11 = gVar3.h()) == null)) {
            h11.u();
        }
        com.transsion.postdetail.comment.g gVar4 = commentFragment.f58355f;
        if (gVar4 != null) {
            gVar4.dismiss();
        }
        if (commentFragment.f58367r == null) {
            CommentListBean commentListBean = commentFragment.f58356g;
            if (commentListBean == null) {
                commentFragment.f58356g = new CommentListBean(CollectionsKt.h(commentBean), new Pager(Boolean.FALSE, "2", "1", 10, 1));
            } else {
                if (commentListBean != null) {
                    if (commentListBean == null || (list = commentListBean.getCommentList()) == null) {
                        list = new ArrayList();
                    }
                    list.add(0, commentBean);
                    commentListBean.setCommentList(list);
                }
                commentFragment.f58363n++;
            }
            commentFragment.j1();
            commentFragment.k1(commentFragment.f58356g);
            RecyclerView recyclerView = commentFragment.f58350a;
            if (recyclerView != null) {
                recyclerView.post(new c(commentFragment));
            }
        } else {
            commentFragment.f58363n++;
            CommentListBean commentListBean2 = commentFragment.f58356g;
            if (commentListBean2 != null && (commentList = commentListBean2.getCommentList()) != null) {
                Iterator it = commentList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CommentBean commentBean2 = (CommentBean) it.next();
                    if (Intrinsics.c(commentBean2.getCommentId(), commentBean.getRootCommentId())) {
                        List<CommentBean> subComments = commentBean2.getSubComments();
                        if (subComments != null) {
                            subComments.add(commentBean);
                        }
                        commentBean2.setSubCommentCnt(commentBean2.getSubCommentCnt() + 1);
                        commentFragment.j1();
                        commentFragment.k1(commentFragment.f58356g);
                        com.transsion.postdetail.comment.n nVar = commentFragment.f58352c;
                        if (nVar != null && (data = nVar.getData()) != null) {
                            Iterator it2 = data.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                int i12 = i11 + 1;
                                if (i11 < 0) {
                                    CollectionsKt.u();
                                }
                                if (Intrinsics.c((n6.a) next, commentBean)) {
                                    RecyclerView recyclerView2 = commentFragment.f58350a;
                                    if (recyclerView2 != null) {
                                        recyclerView2.post(new d(commentFragment, i11));
                                    }
                                } else {
                                    i11 = i12;
                                }
                            }
                        }
                    }
                }
            }
        }
        ty.b a11 = ty.b.f77254a.a();
        String commentId = commentBean.getCommentId();
        if (commentId == null) {
            commentId = "";
        }
        a11.d(1, commentId, String.valueOf(commentFragment.f58363n), commentFragment.f58359j);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void M0(CommentFragment commentFragment) {
        RecyclerView.m layoutManager;
        try {
            RecyclerView recyclerView = commentFragment.f58350a;
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                layoutManager.scrollToPosition(0);
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(CommentFragment commentFragment, int i11) {
        RecyclerView.m layoutManager;
        try {
            RecyclerView recyclerView = commentFragment.f58350a;
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                layoutManager.scrollToPosition(i11);
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public static final Unit O0(CommentLikeBean commentLikeBean) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P0(CommentFragment commentFragment, BaseDto baseDto) {
        String str;
        if (baseDto != null) {
            str = (String) baseDto.getData();
        } else {
            str = null;
        }
        commentFragment.E0(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(CommentFragment commentFragment, CommentListBean commentListBean) {
        com.transsion.postdetail.comment.n nVar;
        r6.f h02;
        commentFragment.hideLoading();
        if (commentListBean != null || (((nVar = commentFragment.f58352c) != null && (nVar == null || nVar.getItemCount() != 0)) || nh.m.f34545a.e())) {
            commentFragment.a1(commentFragment.f58359j, commentListBean);
            commentFragment.B0(commentListBean);
            Function1 function1 = commentFragment.f58358i;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            return Unit.f74408a;
        }
        commentFragment.f1();
        com.transsion.postdetail.comment.n nVar2 = commentFragment.f58352c;
        if (!(nVar2 == null || (h02 = nVar2.h0()) == null)) {
            h02.s();
        }
        Function1 function12 = commentFragment.f58358i;
        if (function12 != null) {
            function12.invoke(Boolean.FALSE);
        }
        return Unit.f74408a;
    }

    private final void R0() {
        CommentViewModel commentViewModel = this.f58357h;
        if (commentViewModel != null) {
            String str = this.f58359j;
            if (str == null) {
                str = "";
            }
            String str2 = this.f58360k;
            int i11 = this.f58361l + 1;
            this.f58361l = i11;
            commentViewModel.h(str, str2, "0", String.valueOf(i11), this.f58362m, "");
        }
    }

    /* access modifiers changed from: private */
    public static final ILoginApi T0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit U0(CommentFragment commentFragment, fp.a aVar) {
        Intrinsics.h(aVar, "it");
        Integer e11 = aVar.e();
        if (e11 != null && e11.intValue() == 0) {
            commentFragment.C0(aVar);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V0(CommentBody commentBody, CommentFragment commentFragment, String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "bucket");
        if (str.length() > 0) {
            List<String> imageList = commentBody.getImageList();
            if (imageList != null) {
                imageList.clear();
            }
            List<String> imageList2 = commentBody.getImageList();
            if (imageList2 != null) {
                imageList2.add(str);
            }
            commentBody.setBucket(str2);
            CommentViewModel commentViewModel = commentFragment.f58357h;
            if (commentViewModel != null) {
                commentViewModel.s(commentFragment.f58360k, commentBody);
            }
        }
        return Unit.f74408a;
    }

    private final void W0() {
        if (this.f58354e == null) {
            this.f58354e = new com.transsion.postdetail.util.m();
        }
        com.transsion.postdetail.util.m mVar = this.f58354e;
        if (mVar != null) {
            mVar.d(getActivity(), new e(this));
        }
    }

    /* access modifiers changed from: private */
    public final void X0(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        String str3 = this.f58359j;
        if (str3 == null) {
            str3 = "";
        }
        hashMap.put("post_id", str3);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("comment_id", str2);
        String str4 = this.B;
        if (!(str4 == null || str4.length() == 0)) {
            String str5 = this.B;
            Intrinsics.e(str5);
            hashMap.put(WebConstants.PAGE_FROM, str5);
        }
        String str6 = this.C;
        if (str6 != null) {
            hashMap.put("track_id", str6);
        }
        String str7 = this.D;
        if (str7 != null) {
            hashMap.put("parent_track_id", str7);
        }
        String str8 = this.E;
        if (str8 != null) {
            hashMap.put("parent_content_id", str8);
        }
        String str9 = this.F;
        if (str9 != null) {
            hashMap.put("content_id", str9);
        }
        String str10 = this.G;
        if (str10 == null) {
            if (this.f58365p) {
                str10 = PostDetailFragment.PAGE_NAME;
            } else {
                str10 = VideoFragment.PAGE_NAME;
            }
        }
        com.transsion.baselib.helper.a.f52514a.i(str10, hashMap);
    }

    static /* synthetic */ void Y0(CommentFragment commentFragment, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        commentFragment.X0(str, str2);
    }

    private final void a1(String str, CommentListBean commentListBean) {
        List<CommentBean> commentList;
        List<CommentBean> commentList2;
        HashMap<String, CommentBean> G1;
        String str2;
        if (this.f58356g == null) {
            this.f58359j = str;
            this.f58356g = commentListBean;
        } else if (commentListBean != null && (commentList = commentListBean.getCommentList()) != null) {
            for (CommentBean commentBean : commentList) {
                com.transsion.postdetail.comment.n nVar = this.f58352c;
                if (!(nVar == null || (G1 = nVar.G1()) == null)) {
                    if (commentBean != null) {
                        str2 = commentBean.getCommentId();
                    } else {
                        str2 = null;
                    }
                    if (G1.containsKey(str2)) {
                    }
                }
                CommentListBean commentListBean2 = this.f58356g;
                if (!(commentListBean2 == null || (commentList2 = commentListBean2.getCommentList()) == null)) {
                    commentList2.add(commentBean);
                }
            }
        }
    }

    private final boolean checkLogin() {
        ILoginApi loginApi = getLoginApi();
        if (loginApi != null && !loginApi.a()) {
            if (this.I == null) {
                this.J = true;
            }
            if (isAdded() && !isDetached() && !isRemoving()) {
                androidx.activity.result.b bVar = this.I;
                if (bVar == null) {
                    return false;
                }
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                Intent o11 = loginApi.o(requireContext);
                o11.putExtra("title_name", getString(R$string.comment_login_title));
                bVar.a(o11);
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void e1(CommentFragment commentFragment, DialogInterface dialogInterface) {
        Editable editable;
        if (dialogInterface instanceof com.transsion.postdetail.comment.g) {
            m h11 = ((com.transsion.postdetail.comment.g) dialogInterface).h();
            if (h11 != null) {
                editable = h11.h();
            } else {
                editable = null;
            }
            commentFragment.K = editable;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "CommentFragment", "text=" + editable, false, 4, (Object) null);
        }
    }

    private final void f1() {
        TextView textView;
        TextView textView2;
        if (isAdded() && !isDetached() && !isRemoving()) {
            View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.post_detail_no_comment, (ViewGroup) null);
            if (!(inflate == null || (textView2 = (TextView) inflate.findViewById(R$id.tv_status)) == null)) {
                textView2.setText(R$string.base_net_err);
                textView2.setTextSize(12.0f);
                textView2.setVisibility(0);
            }
            if (!(inflate == null || (textView = (TextView) inflate.findViewById(R$id.tv_retry)) == null)) {
                textView.setText(R$string.comment_retry);
                textView.setVisibility(0);
                textView.setOnClickListener(new h(this));
            }
            com.transsion.postdetail.comment.n nVar = this.f58352c;
            if (nVar != null) {
                Intrinsics.e(inflate);
                nVar.Y0(inflate);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void g1(CommentFragment commentFragment, View view) {
        if (!nh.m.f34545a.e()) {
            uh.b.f35468a.d(R$string.base_net_err);
            return;
        }
        commentFragment.loadData();
        Y0(commentFragment, "retry", (String) null, 2, (Object) null);
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f58371v.getValue();
    }

    private final void h1() {
        f0.b(300);
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void i1(java.lang.String r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.transsion.postdetail.comment.n r3 = r0.f58352c
            if (r3 == 0) goto L_0x0047
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0047
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0019:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0047
            java.lang.Object r4 = r3.next()
            n6.a r4 = (n6.a) r4
            boolean r5 = r4 instanceof com.transsion.moviedetailapi.bean.CommentBean
            if (r5 == 0) goto L_0x0019
            r5 = r4
            com.transsion.moviedetailapi.bean.CommentBean r5 = (com.transsion.moviedetailapi.bean.CommentBean) r5
            java.lang.String r6 = r5.getCommentId()
            boolean r6 = android.text.TextUtils.equals(r6, r1)
            if (r6 == 0) goto L_0x0039
            r2.add(r4)
        L_0x0039:
            java.lang.String r5 = r5.getRootCommentId()
            boolean r5 = android.text.TextUtils.equals(r5, r1)
            if (r5 == 0) goto L_0x0019
            r2.add(r4)
            goto L_0x0019
        L_0x0047:
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r8 = r2.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r3)
            r10 = 4
            r11 = 0
            java.lang.String r7 = "deleteComment list:"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x0117
            r3 = 1
            r0.f58351b = r3
            java.util.Iterator r3 = r2.iterator()
        L_0x0067:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0081
            java.lang.Object r4 = r3.next()
            com.transsion.moviedetailapi.bean.CommentBean r4 = (com.transsion.moviedetailapi.bean.CommentBean) r4
            com.transsion.postdetail.comment.n r5 = r0.f58352c
            if (r5 == 0) goto L_0x0067
            java.util.List r5 = r5.getData()
            if (r5 == 0) goto L_0x0067
            r5.remove(r4)
            goto L_0x0067
        L_0x0081:
            com.transsion.postdetail.comment.n r3 = r0.f58352c
            r4 = 0
            if (r3 == 0) goto L_0x008b
            java.util.List r3 = r3.getData()
            goto L_0x008c
        L_0x008b:
            r3 = r4
        L_0x008c:
            r5 = 0
            if (r3 == 0) goto L_0x00ef
            com.transsion.postdetail.comment.n r3 = r0.f58352c
            if (r3 == 0) goto L_0x0098
            java.util.List r4 = r3.getData()
        L_0x0098:
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L_0x00ef
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L_0x00a3
            goto L_0x00ef
        L_0x00a3:
            com.transsion.postdetail.comment.n r3 = r0.f58352c
            if (r3 == 0) goto L_0x0100
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0100
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x00b3:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0100
            java.lang.Object r4 = r3.next()
            n6.a r4 = (n6.a) r4
            boolean r7 = r4 instanceof com.transsion.moviedetailapi.bean.CommentBean
            if (r7 == 0) goto L_0x00b3
            com.transsion.moviedetailapi.bean.CommentBean r4 = (com.transsion.moviedetailapi.bean.CommentBean) r4
            java.lang.Long r4 = r4.getCreatedAt()
            if (r4 == 0) goto L_0x00d0
            long r7 = r4.longValue()
            goto L_0x00d1
        L_0x00d0:
            r7 = r5
        L_0x00d1:
            r0.f58370u = r7
            lg.a$a r9 = lg.a.f27369a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r10 = "mCommentExpandAdapter createdTime:"
            r4.append(r10)
            r4.append(r7)
            java.lang.String r11 = r4.toString()
            r13 = 4
            r14 = 0
            java.lang.String r10 = "deleteComment list:"
            r12 = 0
            lg.a.C0299a.f(r9, r10, r11, r12, r13, r14)
            goto L_0x00b3
        L_0x00ef:
            r0.f58370u = r5
            lg.a$a r15 = lg.a.f27369a
            r19 = 4
            r20 = 0
            java.lang.String r16 = "deleteComment list:"
            java.lang.String r17 = "mCommentExpandAdapter null"
            r18 = 0
            lg.a.C0299a.f(r15, r16, r17, r18, r19, r20)
        L_0x0100:
            com.transsion.postdetail.comment.n r3 = r0.f58352c
            if (r3 == 0) goto L_0x0107
            r3.notifyDataSetChanged()
        L_0x0107:
            long r3 = r0.f58363n
            int r5 = r2.size()
            long r5 = (long) r5
            long r3 = r3 - r5
            r0.f58363n = r3
            r21.j1()
            r0.D0(r2)
        L_0x0117:
            ty.b$a r2 = ty.b.f77254a
            ty.b r2 = r2.a()
            if (r1 != 0) goto L_0x0121
            java.lang.String r1 = ""
        L_0x0121:
            long r3 = r0.f58363n
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = r0.f58359j
            r5 = 2
            r2.d(r5, r1, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.CommentFragment.i1(java.lang.String):void");
    }

    private final void initAdapter() {
        Context context;
        if (this.f58352c == null && (context = getContext()) != null) {
            com.transsion.postdetail.comment.n nVar = new com.transsion.postdetail.comment.n(this);
            r6.f h02 = nVar.h0();
            h02.z(true);
            h02.y(true);
            h02.D(new i(this));
            this.f58352c = nVar;
            RecyclerView recyclerView = this.f58350a;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
            }
            RecyclerView recyclerView2 = this.f58350a;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.f58352c);
            }
            RecyclerView recyclerView3 = this.f58350a;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(new u());
            }
        }
    }

    private final void initExposureHelper() {
        if (this.f58374y == null) {
            String str = this.G;
            if (str == null) {
                if (this.f58365p) {
                    str = PostDetailFragment.PAGE_NAME;
                } else {
                    str = VideoFragment.PAGE_NAME;
                }
            }
            sj.b bVar = new sj.b(0.6f, new c(this, str), false, 4, (DefaultConstructorMarker) null);
            bVar.n(2);
            this.f58374y = bVar;
            RecyclerView recyclerView = this.f58350a;
            if (recyclerView != null) {
                Intrinsics.e(bVar);
                recyclerView.addOnScrollListener(bVar);
            }
        }
    }

    private final void initViewModel() {
        CommentViewModel commentViewModel = (CommentViewModel) new v0((y0) this).a(CommentViewModel.class);
        commentViewModel.k().j(getViewLifecycleOwner(), new o(new k(this)));
        commentViewModel.l().j(getViewLifecycleOwner(), new o(new l(this)));
        commentViewModel.n().j(getViewLifecycleOwner(), new o(new m(this)));
        commentViewModel.m().j(getViewLifecycleOwner(), new o(new n()));
        commentViewModel.j().j(getViewLifecycleOwner(), new o(new b(this)));
        this.f58357h = commentViewModel;
    }

    private final void j1() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        int i11;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (appCompatTextView2 = jVar.f63394e) == null)) {
            if (this.f58365p) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            appCompatTextView2.setVisibility(i11);
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (appCompatTextView = jVar2.f63394e) == null)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String string = getString(R$string.comments);
            Intrinsics.g(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{com.transsion.baseui.util.j.a(this.f58363n)}, 1));
            Intrinsics.g(format, "format(...)");
            appCompatTextView.setText(format);
        }
        b bVar = this.f58373x;
        if (bVar != null) {
            bVar.a(this.f58363n);
        }
    }

    private final void k1(CommentListBean commentListBean) {
        initAdapter();
        com.transsion.postdetail.comment.n nVar = this.f58352c;
        if (nVar != null) {
            nVar.K1(commentListBean);
        }
    }

    private final void l1(String str, Function2 function2) {
        cw.c.f72861a.f(str, UploadFileType.OBJECT_NAME_IMAGE, true, new g(function2));
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        String str;
        com.transsion.postdetail.comment.n nVar;
        if (this.f58356g != null || (((nVar = this.f58352c) != null && (nVar == null || nVar.getItemCount() != 0)) || nh.m.f34545a.e())) {
            startLoading();
            CommentViewModel commentViewModel = this.f58357h;
            if (commentViewModel != null) {
                String str2 = this.f58359j;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = this.f58360k;
                String valueOf = String.valueOf(this.f58361l);
                int i11 = this.f58362m;
                String str4 = this.A;
                if (str4 == null) {
                    str = "";
                } else {
                    str = str4;
                }
                commentViewModel.h(str2, str3, "0", valueOf, i11, str);
                return;
            }
            return;
        }
        f1();
    }

    private final void showEmpty() {
        if (isAdded() && !isDetached() && !isRemoving()) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            DefaultView defaultView = new DefaultView(requireContext);
            defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DES);
            String string = getString(R$string.comment_empty);
            Intrinsics.g(string, "getString(...)");
            defaultView.setDescText(string);
            defaultView.setDefaultImage(R$drawable.icon_comment_empty);
            defaultView.setMinimumHeight(a0.a(250.0f));
            com.transsion.postdetail.comment.n nVar = this.f58352c;
            if (nVar != null) {
                nVar.Y0(defaultView);
            }
        }
    }

    public void E() {
        if (isAdded() && !isDetached() && !isRemoving()) {
            SelectImageActivity.a aVar = SelectImageActivity.f59382q;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            aVar.a(requireContext, 0, 1, (List) null);
        }
    }

    public final void E0(String str) {
        try {
            i1(str);
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message != null) {
                a.C0299a.f(lg.a.f27369a, "deleteComment", message, false, 4, (Object) null);
            }
        }
    }

    public void G(CommentBean commentBean) {
        CommentBean commentBean2;
        String str;
        String str2;
        m mVar = this.f58353d;
        if (mVar != null) {
            commentBean2 = mVar.i();
        } else {
            commentBean2 = null;
        }
        if (commentBean2 != null) {
            str = commentBean2.getCommentId();
        } else {
            str = null;
        }
        if (commentBean != null) {
            str2 = commentBean.getCommentId();
        } else {
            str2 = null;
        }
        if (!Intrinsics.c(str, str2)) {
            m mVar2 = this.f58353d;
            if (mVar2 != null) {
                mVar2.t();
            }
            m mVar3 = this.f58353d;
            if (mVar3 != null) {
                mVar3.v(commentBean);
            }
        }
        d1(commentBean);
        Y0(this, "reply", (String) null, 2, (Object) null);
    }

    /* renamed from: G0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void P(CommentBean commentBean) {
        c1(commentBean);
    }

    public void Q(CommentBean commentBean) {
        String uid;
        S0("跳转个人页面");
        if (!(commentBean == null || (uid = commentBean.getUid()) == null)) {
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", uid), requireContext(), (bg.c) null, 2, (Object) null);
        }
        Y0(this, "avatar_comment", (String) null, 2, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00b6, code lost:
        if (r6 == null) goto L_0x00a5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x012c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void S(android.text.Editable r25, com.transsion.moviedetailapi.bean.CommentBean r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            boolean r2 = r0.f58368s
            if (r2 == 0) goto L_0x0010
            uh.b$a r1 = uh.b.f35468a
            int r2 = com.transsion.postdetail.R$string.loding
            r1.d(r2)
            return
        L_0x0010:
            if (r1 != 0) goto L_0x0016
            java.lang.String r2 = "main"
        L_0x0014:
            r8 = r2
            goto L_0x0022
        L_0x0016:
            boolean r2 = r26.isSubComment()
            if (r2 == 0) goto L_0x001f
            java.lang.String r2 = "reply_reply"
            goto L_0x0014
        L_0x001f:
            java.lang.String r2 = "main_reply"
            goto L_0x0014
        L_0x0022:
            com.transsion.postdetail.helper.a r3 = com.transsion.postdetail.helper.a.f57755a
            java.lang.String r2 = r0.f58359j
            java.lang.String r14 = ""
            if (r2 != 0) goto L_0x002c
            r4 = r14
            goto L_0x002d
        L_0x002c:
            r4 = r2
        L_0x002d:
            java.lang.String r2 = r0.G
            if (r2 != 0) goto L_0x0037
            boolean r2 = r0.f58365p
            if (r2 == 0) goto L_0x0039
            java.lang.String r2 = "post_detail"
        L_0x0037:
            r6 = r2
            goto L_0x003c
        L_0x0039:
            java.lang.String r2 = "postdetail_video"
            goto L_0x0037
        L_0x003c:
            java.lang.String r7 = r0.B
            java.lang.String r9 = r0.C
            java.lang.String r10 = r0.D
            java.lang.String r11 = r0.E
            java.lang.String r12 = r0.F
            java.lang.String r13 = r0.H
            java.lang.String r5 = "comment_post"
            r3.h(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0.f58367r = r1
            long r2 = android.os.SystemClock.elapsedRealtime()
            r0.L = r2
            java.lang.String r2 = "发表评论"
            r0.S0(r2)
            com.transsion.postdetail.comment.g r2 = r0.f58355f
            r3 = 0
            if (r2 == 0) goto L_0x006a
            com.transsion.postdetail.comment.m r2 = r2.h()
            if (r2 == 0) goto L_0x006a
            java.util.List r2 = r2.j()
            goto L_0x006b
        L_0x006a:
            r2 = r3
        L_0x006b:
            if (r25 == 0) goto L_0x0071
            java.lang.CharSequence r3 = kotlin.text.StringsKt.n1(r25)
        L_0x0071:
            r4 = 1
            if (r3 == 0) goto L_0x007a
            int r5 = r3.length()
            if (r5 != 0) goto L_0x008a
        L_0x007a:
            if (r2 == 0) goto L_0x008a
            boolean r5 = r2.isEmpty()
            if (r5 != r4) goto L_0x008a
            uh.b$a r1 = uh.b.f35468a
            int r2 = com.transsion.postdetail.R$string.comment_empty_tips
            r1.d(r2)
            return
        L_0x008a:
            nh.m r5 = nh.m.f34545a
            boolean r5 = r5.e()
            if (r5 != 0) goto L_0x009a
            uh.b$a r1 = uh.b.f35468a
            int r2 = com.transsion.postdetail.R$string.check_error
            r1.d(r2)
            return
        L_0x009a:
            boolean r5 = r24.checkLogin()
            if (r5 != 0) goto L_0x00a1
            return
        L_0x00a1:
            java.lang.String r5 = "0"
            if (r1 != 0) goto L_0x00a8
        L_0x00a5:
            r17 = r5
            goto L_0x00c1
        L_0x00a8:
            java.lang.String r6 = r26.getRootCommentId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r5)
            if (r6 == 0) goto L_0x00bc
            java.lang.String r6 = r26.getCommentId()
            if (r6 != 0) goto L_0x00b9
            goto L_0x00a5
        L_0x00b9:
            r17 = r6
            goto L_0x00c1
        L_0x00bc:
            java.lang.String r6 = r26.getRootCommentId()
            goto L_0x00b9
        L_0x00c1:
            if (r1 != 0) goto L_0x00c6
        L_0x00c3:
            r18 = r5
            goto L_0x00da
        L_0x00c6:
            java.lang.String r6 = r26.getRootCommentId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r5)
            if (r6 == 0) goto L_0x00d1
            goto L_0x00c3
        L_0x00d1:
            java.lang.String r6 = r26.getCommentId()
            if (r6 != 0) goto L_0x00d8
            goto L_0x00c3
        L_0x00d8:
            r18 = r6
        L_0x00da:
            com.transsion.postdetail.bean.CommentBody r6 = new com.transsion.postdetail.bean.CommentBody
            java.lang.String r16 = java.lang.String.valueOf(r3)
            if (r1 == 0) goto L_0x00ec
            java.lang.String r1 = r26.getUid()
            if (r1 != 0) goto L_0x00e9
            goto L_0x00ec
        L_0x00e9:
            r19 = r1
            goto L_0x00ee
        L_0x00ec:
            r19 = r5
        L_0x00ee:
            java.lang.String r1 = r0.f58359j
            java.util.ArrayList r21 = new java.util.ArrayList
            r21.<init>()
            java.lang.String r22 = ""
            java.lang.String r23 = "POST"
            r15 = r6
            r20 = r1
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            r0.f58368s = r4
            com.transsion.postdetail.comment.g r1 = r0.f58355f
            if (r1 == 0) goto L_0x0108
            r1.l()
        L_0x0108:
            r1 = r2
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x012c
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0114
            goto L_0x012c
        L_0x0114:
            r1 = 0
            java.lang.Object r1 = r2.get(r1)
            com.transsion.publish.api.PhotoEntity r1 = (com.transsion.publish.api.PhotoEntity) r1
            java.lang.String r1 = r1.getLocalPath()
            if (r1 != 0) goto L_0x0122
            goto L_0x0123
        L_0x0122:
            r14 = r1
        L_0x0123:
            com.transsion.postdetail.ui.fragment.e r1 = new com.transsion.postdetail.ui.fragment.e
            r1.<init>(r6, r0)
            r0.l1(r14, r1)
            goto L_0x0135
        L_0x012c:
            com.transsion.postdetail.viewmodel.CommentViewModel r1 = r0.f58357h
            if (r1 == 0) goto L_0x0135
            java.lang.String r2 = r0.f58360k
            r1.s(r2, r6)
        L_0x0135:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.CommentFragment.S(android.text.Editable, com.transsion.moviedetailapi.bean.CommentBean):void");
    }

    public void T(qo.a aVar, int i11) {
        Intrinsics.h(aVar, "info");
        S0("加载更多");
        CommentViewModel commentViewModel = this.f58357h;
        if (commentViewModel != null) {
            commentViewModel.p(aVar, this.f58360k, String.valueOf(aVar.c()), this.f58362m);
        }
    }

    public final void Z0(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.M = function2;
    }

    public void afterTextChanged(Editable editable) {
        i0.a.a(this, editable);
    }

    public final void b1(b bVar) {
        this.f58373x = bVar;
    }

    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        i0.a.b(this, charSequence, i11, i12, i13);
    }

    public final void c1(CommentBean commentBean) {
        CommentDeleteDialogFragment commentDeleteDialogFragment;
        FragmentManager childFragmentManager;
        UserInfo i11;
        if (commentBean != null) {
            String content = commentBean.getContent();
            String str = null;
            if (content != null) {
                commentDeleteDialogFragment = CommentDeleteDialogFragment.f57558o.a(commentBean.getCommentId(), this.f58360k, content);
            } else {
                commentDeleteDialogFragment = null;
            }
            this.N = commentDeleteDialogFragment;
            try {
                if (isAdded() && (childFragmentManager = getChildFragmentManager()) != null) {
                    childFragmentManager.g0();
                    CommentDeleteDialogFragment commentDeleteDialogFragment2 = this.N;
                    if (commentDeleteDialogFragment2 != null && commentDeleteDialogFragment2.isAdded()) {
                        return;
                    }
                    if (childFragmentManager.k0("commentDelete") == null) {
                        String uid = commentBean.getUid();
                        ILoginApi loginApi = getLoginApi();
                        if (!(loginApi == null || (i11 = loginApi.i()) == null)) {
                            str = i11.getUserId();
                        }
                        boolean equals = TextUtils.equals(uid, str);
                        CommentDeleteDialogFragment commentDeleteDialogFragment3 = this.N;
                        if (commentDeleteDialogFragment3 != null) {
                            commentDeleteDialogFragment3.o0(new f(this));
                        }
                        CommentDeleteDialogFragment commentDeleteDialogFragment4 = this.N;
                        if (commentDeleteDialogFragment4 != null) {
                            commentDeleteDialogFragment4.q0(childFragmentManager, "commentDelete", equals);
                        }
                    } else {
                        return;
                    }
                }
                h1();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public final boolean d1(CommentBean commentBean) {
        ro.a g11;
        Editable editable;
        if (!isAdded() || isDetached() || isRemoving()) {
            return false;
        }
        if (this.f58355f == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            g.a c11 = new g.a(requireContext).d(300).c(this);
            m mVar = this.f58353d;
            if (mVar != null) {
                editable = mVar.h();
            } else {
                editable = null;
            }
            com.transsion.postdetail.comment.g a11 = c11.b(editable).e(commentBean).a();
            this.f58355f = a11;
            if (a11 != null) {
                a11.setOnDismissListener(new j(this));
            }
        }
        com.transsion.postdetail.comment.g gVar = this.f58355f;
        if (gVar == null || gVar.isShowing()) {
            return true;
        }
        com.transsion.postdetail.comment.g gVar2 = this.f58355f;
        if (gVar2 != null) {
            gVar2.j(this.K);
        }
        com.transsion.postdetail.comment.g gVar3 = this.f58355f;
        if (!(gVar3 == null || (g11 = gVar3.g()) == null)) {
            g11.i(commentBean);
        }
        com.transsion.postdetail.comment.g gVar4 = this.f58355f;
        if (gVar4 == null) {
            return true;
        }
        gVar4.show();
        return true;
    }

    public void f(Function1 function1) {
        this.f58358i = function1;
    }

    public void hideLoading() {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (recyclerView = jVar.f63392c) == null)) {
            jg.c.k(recyclerView);
        }
        j jVar2 = (j) getMViewBinding();
        if (jVar2 != null && (linearLayout = jVar2.f63393d) != null) {
            jg.c.g(linearLayout);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f58350a = (RecyclerView) view.findViewById(R$id.comment_list);
        initAdapter();
        W0();
        initExposureHelper();
        S0("onViewCreated");
        initViewModel();
        j1();
        I0();
        this.I = registerForActivityResult(new f.j(), new g(this));
    }

    public void lazyLoadData() {
        CommentListBean commentListBean = this.f58356g;
        if (commentListBean == null) {
            loadData();
        } else {
            B0(commentListBean);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f58359j = arguments.getString(GifImagePreviewActivity.POST_ID);
            String string = arguments.getString("TOPIC_TYPE");
            if (string == null) {
                string = CommentTopicType.POST.getValue();
            }
            this.f58360k = string;
            this.f58363n = arguments.getLong("comment_count");
            this.f58364o = arguments.getBoolean("show_download", true);
            this.f58365p = arguments.getBoolean("from_detail", false);
            this.A = arguments.getString("comment_id", "");
            this.B = arguments.getString(WebConstants.PAGE_FROM);
            this.C = arguments.getString("TRACK_ID");
            this.D = arguments.getString("PREVIOUS_TRACK_ID");
            this.E = arguments.getString("PREVIOUS_PAGE_VIDEO_ID");
            this.F = arguments.getString("UGC_VIDEO_ID");
            this.G = arguments.getString("PAGE_NAME");
            this.H = arguments.getString("COLLECTION_ID");
        }
        f fVar = new f(this);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, kotlinx.coroutines.y0.c().d(), false, fVar);
    }

    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        sj.b bVar = this.f58374y;
        if (!(bVar == null || (recyclerView = this.f58350a) == null)) {
            recyclerView.removeOnScrollListener(bVar);
        }
        this.f58374y = null;
        this.f58375z.clear();
    }

    public void onHiddenChanged(boolean z10) {
        sj.b bVar;
        super.onHiddenChanged(z10);
        if (z10 && (bVar = this.f58374y) != null) {
            bVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f58374y;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        S0("onTextChanged");
    }

    public boolean q() {
        return d1((CommentBean) null);
    }

    public void s(View view) {
        if (view != null && this.f58353d == null) {
            this.f58353d = new m(view, (Dialog) null, new SocialStatus(false, false, false, this.f58364o, 7, (DefaultConstructorMarker) null), false, 10, (DefaultConstructorMarker) null);
            ro.a aVar = new ro.a();
            aVar.h(300);
            aVar.f(this);
            aVar.g((Editable) null);
            m mVar = this.f58353d;
            if (mVar != null) {
                mVar.k(aVar);
            }
        }
    }

    public void startLoading() {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (recyclerView = jVar.f63392c) == null)) {
            jg.c.g(recyclerView);
        }
        j jVar2 = (j) getMViewBinding();
        if (jVar2 != null && (linearLayout = jVar2.f63393d) != null) {
            jg.c.k(linearLayout);
        }
    }

    public void updateCommentCount(long j11) {
        this.f58363n = j11;
        j1();
    }

    public void z(CommentBean commentBean) {
        String str;
        S0("点赞");
        if (commentBean != null && commentBean.getCommentId() != null) {
            String commentId = commentBean.getCommentId();
            Boolean likeStatu = commentBean.getLikeStatu();
            Boolean bool = Boolean.TRUE;
            CommentLikeBody commentLikeBody = new CommentLikeBody(commentId, Integer.valueOf(Intrinsics.c(likeStatu, bool) ^ true ? 1 : 0));
            CommentViewModel commentViewModel = this.f58357h;
            if (commentViewModel != null) {
                commentViewModel.q(commentLikeBody);
            }
            if (Intrinsics.c(commentBean.isHot(), bool)) {
                if (Intrinsics.c(commentBean.getLikeStatu(), bool)) {
                    str = "like_hot_comment";
                } else {
                    str = "dislike_hot_comment";
                }
            } else if (Intrinsics.c(commentBean.getLikeStatu(), bool)) {
                str = "like_comment";
            } else {
                str = "dislike_comment";
            }
            X0(str, commentBean.getCommentId());
            Function2 function2 = this.M;
            if (function2 != null) {
                Unit unit = (Unit) function2.invoke(commentBean.getCommentId(), commentBean.getLikeStatu());
            }
        }
    }

    /* compiled from: source */
    public static final class e implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommentFragment f58379a;

        e(CommentFragment commentFragment) {
            this.f58379a = commentFragment;
        }

        public void a(int i11) {
            com.transsion.postdetail.comment.g q02 = this.f58379a.f58355f;
            if (q02 != null) {
                CommentFragment commentFragment = this.f58379a;
                if (q02.isShowing() && commentFragment.f58366q) {
                    q02.dismiss();
                }
            }
        }

        public void b(int i11) {
        }
    }

    private final void S0(String str) {
    }
}
