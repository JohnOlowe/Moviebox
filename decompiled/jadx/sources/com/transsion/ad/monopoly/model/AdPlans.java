package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b}\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u0010.\u001a\u00020/\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\b\b\u0002\u00101\u001a\u00020/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b3\u00104J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00109J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00109J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00109J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\rHÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0002\u0010pJ\u0011\u0010£\u0001\u001a\u0004\u0018\u00010-HÆ\u0003¢\u0006\u0002\u0010uJ\n\u0010¤\u0001\u001a\u00020/HÆ\u0003J\n\u0010¥\u0001\u001a\u00020/HÆ\u0003J\n\u0010¦\u0001\u001a\u00020/HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0004\u0010¨\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010©\u0001J\u0007\u0010ª\u0001\u001a\u00020\u0006J\u0016\u0010«\u0001\u001a\u00020/2\n\u0010¬\u0001\u001a\u0005\u0018\u00010­\u0001HÖ\u0003J\n\u0010®\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010¯\u0001\u001a\u00020\u0003HÖ\u0001J\u001b\u0010°\u0001\u001a\u00030±\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010´\u0001\u001a\u00020\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00106\"\u0004\b<\u0010=R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00106\"\u0004\b?\u0010=R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00106\"\u0004\bA\u0010=R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\bB\u00109\"\u0004\bC\u0010DR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00106\"\u0004\bF\u0010=R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010:\u001a\u0004\bI\u00109R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010HR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bK\u0010HR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bL\u0010HR\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bM\u0010HR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bN\u0010HR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00106R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u00106R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00106R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00106R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010H\"\u0004\bT\u0010UR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00106R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00106R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00106R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u00106R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u00106R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u00106R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u00106R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u00106\"\u0004\bb\u0010=R\u001c\u0010$\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u00106\"\u0004\bd\u0010=R\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u00106\"\u0004\bf\u0010=R\u001c\u0010&\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u00106\"\u0004\bh\u0010=R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u001c\u0010)\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u00106\"\u0004\bn\u0010=R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0010\n\u0002\u0010s\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001e\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u0010\n\u0002\u0010x\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001a\u0010.\u001a\u00020/X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010y\"\u0004\bz\u0010{R\u0011\u00100\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b|\u0010yR\u0011\u00101\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b}\u0010yR\u001c\u00102\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00106\"\u0004\b\u0010=¨\u0006µ\u0001"}, d2 = {"Lcom/transsion/ad/monopoly/model/AdPlans;", "Landroid/os/Parcelable;", "id", "", "name", "sort", "", "advertiserName", "advertiserAvatar", "advertiserAvatarPath", "showedTimes", "showDate", "scenes", "", "displayTimes", "country", "brand", "denyBrand", "model", "denyModel", "filterClientVersion", "startTime", "endTime", "extraConfig", "adMaterialList", "Lcom/transsion/ad/monopoly/model/AdMaterialList;", "adPlanCreateTime", "adPlanUpdateTime", "adShowLevel", "appStarDesc", "appSizeDesc", "ctxEnableExpr", "ctxDisableExpr", "ctxAttributeConfig", "Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;", "dispatchTimeStart", "dispatchTimeEnd", "adSource", "extAdSlot", "extImage", "Lcom/transsion/ad/monopoly/model/MbAdImage;", "version", "bidEcpmCent", "", "ecpmCent", "", "isValid", "", "h5LinkPreload", "h5LinkOpenByCct", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/monopoly/model/MbAdImage;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;ZZZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getSort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAdvertiserName", "setAdvertiserName", "(Ljava/lang/String;)V", "getAdvertiserAvatar", "setAdvertiserAvatar", "getAdvertiserAvatarPath", "setAdvertiserAvatarPath", "getShowedTimes", "setShowedTimes", "(Ljava/lang/Integer;)V", "getShowDate", "setShowDate", "getScenes", "()Ljava/util/List;", "getDisplayTimes", "getCountry", "getBrand", "getDenyBrand", "getModel", "getDenyModel", "getFilterClientVersion", "getStartTime", "getEndTime", "getExtraConfig", "getAdMaterialList", "setAdMaterialList", "(Ljava/util/List;)V", "getAdPlanCreateTime", "getAdPlanUpdateTime", "getAdShowLevel", "getAppStarDesc", "getAppSizeDesc", "getCtxEnableExpr", "getCtxDisableExpr", "getCtxAttributeConfig", "()Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;", "setCtxAttributeConfig", "(Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;)V", "getDispatchTimeStart", "setDispatchTimeStart", "getDispatchTimeEnd", "setDispatchTimeEnd", "getAdSource", "setAdSource", "getExtAdSlot", "setExtAdSlot", "getExtImage", "()Lcom/transsion/ad/monopoly/model/MbAdImage;", "setExtImage", "(Lcom/transsion/ad/monopoly/model/MbAdImage;)V", "getVersion", "setVersion", "getBidEcpmCent", "()Ljava/lang/Double;", "setBidEcpmCent", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getEcpmCent", "()Ljava/lang/Long;", "setEcpmCent", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "()Z", "setValid", "(Z)V", "getH5LinkPreload", "getH5LinkOpenByCct", "getCountryCode", "setCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/monopoly/model/MbAdImage;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;ZZZLjava/lang/String;)Lcom/transsion/ad/monopoly/model/AdPlans;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdPlans implements Parcelable {
    public static final Parcelable.Creator<AdPlans> CREATOR = new a();
    private List<AdMaterialList> adMaterialList;
    private final String adPlanCreateTime;
    private final String adPlanUpdateTime;
    private final String adShowLevel;
    private String adSource;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private final String appSizeDesc;
    private final String appStarDesc;
    private Double bidEcpmCent;
    private final List<String> brand;
    private final List<String> country;
    private String countryCode;
    private CtxAttributeConfig ctxAttributeConfig;
    private final String ctxDisableExpr;
    private final String ctxEnableExpr;
    private final List<String> denyBrand;
    private final List<String> denyModel;
    private String dispatchTimeEnd;
    private String dispatchTimeStart;
    private final Integer displayTimes;
    private Long ecpmCent;
    private final String endTime;
    private String extAdSlot;
    private MbAdImage extImage;
    private final String extraConfig;
    private final String filterClientVersion;
    private final boolean h5LinkOpenByCct;
    private final boolean h5LinkPreload;

    /* renamed from: id  reason: collision with root package name */
    private final String f51519id;
    private boolean isValid;
    private final List<String> model;
    private final String name;
    private final List<String> scenes;
    private String showDate;
    private Integer showedTimes;
    private final Integer sort;
    private final String startTime;
    private String version;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final AdPlans createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            ArrayList<String> arrayList;
            ArrayList arrayList2;
            CtxAttributeConfig ctxAttributeConfig;
            MbAdImage mbAdImage;
            Double d11;
            Long l11;
            boolean z10;
            boolean z11;
            boolean z12;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            String readString6 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> createStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> createStringArrayList4 = parcel.createStringArrayList();
            ArrayList<String> createStringArrayList5 = parcel.createStringArrayList();
            ArrayList<String> createStringArrayList6 = parcel.createStringArrayList();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = createStringArrayList4;
                arrayList2 = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(readInt);
                arrayList = createStringArrayList4;
                int i11 = 0;
                while (i11 != readInt) {
                    arrayList3.add(AdMaterialList.CREATOR.createFromParcel(parcel2));
                    i11++;
                    readInt = readInt;
                }
                arrayList2 = arrayList3;
            }
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            String readString13 = parcel.readString();
            String readString14 = parcel.readString();
            String readString15 = parcel.readString();
            String readString16 = parcel.readString();
            String readString17 = parcel.readString();
            if (parcel.readInt() == 0) {
                ctxAttributeConfig = null;
            } else {
                ctxAttributeConfig = CtxAttributeConfig.CREATOR.createFromParcel(parcel2);
            }
            CtxAttributeConfig ctxAttributeConfig2 = ctxAttributeConfig;
            String readString18 = parcel.readString();
            String readString19 = parcel.readString();
            String readString20 = parcel.readString();
            String readString21 = parcel.readString();
            if (parcel.readInt() == 0) {
                mbAdImage = null;
            } else {
                mbAdImage = MbAdImage.CREATOR.createFromParcel(parcel2);
            }
            MbAdImage mbAdImage2 = mbAdImage;
            String readString22 = parcel.readString();
            if (parcel.readInt() == 0) {
                d11 = null;
            } else {
                d11 = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            return new AdPlans(readString, readString2, num, readString3, readString4, readString5, num2, readString6, createStringArrayList, num3, createStringArrayList2, createStringArrayList3, arrayList, createStringArrayList5, createStringArrayList6, readString7, readString8, readString9, readString10, arrayList2, readString11, readString12, readString13, readString14, readString15, readString16, readString17, ctxAttributeConfig2, readString18, readString19, readString20, readString21, mbAdImage2, readString22, d11, l11, z10, z11, z12, parcel.readString());
        }

        /* renamed from: b */
        public final AdPlans[] newArray(int i11) {
            return new AdPlans[i11];
        }
    }

    public AdPlans() {
        this((String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (Integer) null, (List) null, (List) null, (List) null, (List) null, (List) null, (String) null, (String) null, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (CtxAttributeConfig) null, (String) null, (String) null, (String) null, (String) null, (MbAdImage) null, (String) null, (Double) null, (Long) null, false, false, false, (String) null, -1, 255, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ AdPlans copy$default(AdPlans adPlans, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, String str6, List list, Integer num3, List list2, List list3, List list4, List list5, List list6, String str7, String str8, String str9, String str10, List list7, String str11, String str12, String str13, String str14, String str15, String str16, String str17, CtxAttributeConfig ctxAttributeConfig2, String str18, String str19, String str20, String str21, MbAdImage mbAdImage, String str22, Double d11, Long l11, boolean z10, boolean z11, boolean z12, String str23, int i11, int i12, Object obj) {
        AdPlans adPlans2 = adPlans;
        int i13 = i11;
        int i14 = i12;
        return adPlans.copy((i13 & 1) != 0 ? adPlans2.f51519id : str, (i13 & 2) != 0 ? adPlans2.name : str2, (i13 & 4) != 0 ? adPlans2.sort : num, (i13 & 8) != 0 ? adPlans2.advertiserName : str3, (i13 & 16) != 0 ? adPlans2.advertiserAvatar : str4, (i13 & 32) != 0 ? adPlans2.advertiserAvatarPath : str5, (i13 & 64) != 0 ? adPlans2.showedTimes : num2, (i13 & 128) != 0 ? adPlans2.showDate : str6, (i13 & 256) != 0 ? adPlans2.scenes : list, (i13 & 512) != 0 ? adPlans2.displayTimes : num3, (i13 & 1024) != 0 ? adPlans2.country : list2, (i13 & 2048) != 0 ? adPlans2.brand : list3, (i13 & 4096) != 0 ? adPlans2.denyBrand : list4, (i13 & 8192) != 0 ? adPlans2.model : list5, (i13 & 16384) != 0 ? adPlans2.denyModel : list6, (i13 & 32768) != 0 ? adPlans2.filterClientVersion : str7, (i13 & 65536) != 0 ? adPlans2.startTime : str8, (i13 & 131072) != 0 ? adPlans2.endTime : str9, (i13 & 262144) != 0 ? adPlans2.extraConfig : str10, (i13 & 524288) != 0 ? adPlans2.adMaterialList : list7, (i13 & 1048576) != 0 ? adPlans2.adPlanCreateTime : str11, (i13 & 2097152) != 0 ? adPlans2.adPlanUpdateTime : str12, (i13 & 4194304) != 0 ? adPlans2.adShowLevel : str13, (i13 & 8388608) != 0 ? adPlans2.appStarDesc : str14, (i13 & 16777216) != 0 ? adPlans2.appSizeDesc : str15, (i13 & ASTNode.PCTX_STORED) != 0 ? adPlans2.ctxEnableExpr : str16, (i13 & 67108864) != 0 ? adPlans2.ctxDisableExpr : str17, (i13 & ASTNode.NOJIT) != 0 ? adPlans2.ctxAttributeConfig : ctxAttributeConfig2, (i13 & ASTNode.DEOP) != 0 ? adPlans2.dispatchTimeStart : str18, (i13 & ASTNode.DISCARD) != 0 ? adPlans2.dispatchTimeEnd : str19, (i13 & 1073741824) != 0 ? adPlans2.adSource : str20, (i13 & Integer.MIN_VALUE) != 0 ? adPlans2.extAdSlot : str21, (i14 & 1) != 0 ? adPlans2.extImage : mbAdImage, (i14 & 2) != 0 ? adPlans2.version : str22, (i14 & 4) != 0 ? adPlans2.bidEcpmCent : d11, (i14 & 8) != 0 ? adPlans2.ecpmCent : l11, (i14 & 16) != 0 ? adPlans2.isValid : z10, (i14 & 32) != 0 ? adPlans2.h5LinkPreload : z11, (i14 & 64) != 0 ? adPlans2.h5LinkOpenByCct : z12, (i14 & 128) != 0 ? adPlans2.countryCode : str23);
    }

    public final String component1() {
        return this.f51519id;
    }

    public final Integer component10() {
        return this.displayTimes;
    }

    public final List<String> component11() {
        return this.country;
    }

    public final List<String> component12() {
        return this.brand;
    }

    public final List<String> component13() {
        return this.denyBrand;
    }

    public final List<String> component14() {
        return this.model;
    }

    public final List<String> component15() {
        return this.denyModel;
    }

    public final String component16() {
        return this.filterClientVersion;
    }

    public final String component17() {
        return this.startTime;
    }

    public final String component18() {
        return this.endTime;
    }

    public final String component19() {
        return this.extraConfig;
    }

    public final String component2() {
        return this.name;
    }

    public final List<AdMaterialList> component20() {
        return this.adMaterialList;
    }

    public final String component21() {
        return this.adPlanCreateTime;
    }

    public final String component22() {
        return this.adPlanUpdateTime;
    }

    public final String component23() {
        return this.adShowLevel;
    }

    public final String component24() {
        return this.appStarDesc;
    }

    public final String component25() {
        return this.appSizeDesc;
    }

    public final String component26() {
        return this.ctxEnableExpr;
    }

    public final String component27() {
        return this.ctxDisableExpr;
    }

    public final CtxAttributeConfig component28() {
        return this.ctxAttributeConfig;
    }

    public final String component29() {
        return this.dispatchTimeStart;
    }

    public final Integer component3() {
        return this.sort;
    }

    public final String component30() {
        return this.dispatchTimeEnd;
    }

    public final String component31() {
        return this.adSource;
    }

    public final String component32() {
        return this.extAdSlot;
    }

    public final MbAdImage component33() {
        return this.extImage;
    }

    public final String component34() {
        return this.version;
    }

    public final Double component35() {
        return this.bidEcpmCent;
    }

    public final Long component36() {
        return this.ecpmCent;
    }

    public final boolean component37() {
        return this.isValid;
    }

    public final boolean component38() {
        return this.h5LinkPreload;
    }

    public final boolean component39() {
        return this.h5LinkOpenByCct;
    }

    public final String component4() {
        return this.advertiserName;
    }

    public final String component40() {
        return this.countryCode;
    }

    public final String component5() {
        return this.advertiserAvatar;
    }

    public final String component6() {
        return this.advertiserAvatarPath;
    }

    public final Integer component7() {
        return this.showedTimes;
    }

    public final String component8() {
        return this.showDate;
    }

    public final List<String> component9() {
        return this.scenes;
    }

    public final AdPlans copy(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, String str6, List<String> list, Integer num3, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, String str7, String str8, String str9, String str10, List<AdMaterialList> list7, String str11, String str12, String str13, String str14, String str15, String str16, String str17, CtxAttributeConfig ctxAttributeConfig2, String str18, String str19, String str20, String str21, MbAdImage mbAdImage, String str22, Double d11, Long l11, boolean z10, boolean z11, boolean z12, String str23) {
        return new AdPlans(str, str2, num, str3, str4, str5, num2, str6, list, num3, list2, list3, list4, list5, list6, str7, str8, str9, str10, list7, str11, str12, str13, str14, str15, str16, str17, ctxAttributeConfig2, str18, str19, str20, str21, mbAdImage, str22, d11, l11, z10, z11, z12, str23);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPlans)) {
            return false;
        }
        AdPlans adPlans = (AdPlans) obj;
        if (Intrinsics.c(this.f51519id, adPlans.f51519id) && Intrinsics.c(this.name, adPlans.name) && Intrinsics.c(this.sort, adPlans.sort) && Intrinsics.c(this.advertiserName, adPlans.advertiserName) && Intrinsics.c(this.advertiserAvatar, adPlans.advertiserAvatar) && Intrinsics.c(this.advertiserAvatarPath, adPlans.advertiserAvatarPath) && Intrinsics.c(this.showedTimes, adPlans.showedTimes) && Intrinsics.c(this.showDate, adPlans.showDate) && Intrinsics.c(this.scenes, adPlans.scenes) && Intrinsics.c(this.displayTimes, adPlans.displayTimes) && Intrinsics.c(this.country, adPlans.country) && Intrinsics.c(this.brand, adPlans.brand) && Intrinsics.c(this.denyBrand, adPlans.denyBrand) && Intrinsics.c(this.model, adPlans.model) && Intrinsics.c(this.denyModel, adPlans.denyModel) && Intrinsics.c(this.filterClientVersion, adPlans.filterClientVersion) && Intrinsics.c(this.startTime, adPlans.startTime) && Intrinsics.c(this.endTime, adPlans.endTime) && Intrinsics.c(this.extraConfig, adPlans.extraConfig) && Intrinsics.c(this.adMaterialList, adPlans.adMaterialList) && Intrinsics.c(this.adPlanCreateTime, adPlans.adPlanCreateTime) && Intrinsics.c(this.adPlanUpdateTime, adPlans.adPlanUpdateTime) && Intrinsics.c(this.adShowLevel, adPlans.adShowLevel) && Intrinsics.c(this.appStarDesc, adPlans.appStarDesc) && Intrinsics.c(this.appSizeDesc, adPlans.appSizeDesc) && Intrinsics.c(this.ctxEnableExpr, adPlans.ctxEnableExpr) && Intrinsics.c(this.ctxDisableExpr, adPlans.ctxDisableExpr) && Intrinsics.c(this.ctxAttributeConfig, adPlans.ctxAttributeConfig) && Intrinsics.c(this.dispatchTimeStart, adPlans.dispatchTimeStart) && Intrinsics.c(this.dispatchTimeEnd, adPlans.dispatchTimeEnd) && Intrinsics.c(this.adSource, adPlans.adSource) && Intrinsics.c(this.extAdSlot, adPlans.extAdSlot) && Intrinsics.c(this.extImage, adPlans.extImage) && Intrinsics.c(this.version, adPlans.version) && Intrinsics.c(this.bidEcpmCent, adPlans.bidEcpmCent) && Intrinsics.c(this.ecpmCent, adPlans.ecpmCent) && this.isValid == adPlans.isValid && this.h5LinkPreload == adPlans.h5LinkPreload && this.h5LinkOpenByCct == adPlans.h5LinkOpenByCct && Intrinsics.c(this.countryCode, adPlans.countryCode)) {
            return true;
        }
        return false;
    }

    public final List<AdMaterialList> getAdMaterialList() {
        return this.adMaterialList;
    }

    public final String getAdPlanCreateTime() {
        return this.adPlanCreateTime;
    }

    public final String getAdPlanUpdateTime() {
        return this.adPlanUpdateTime;
    }

    public final String getAdShowLevel() {
        return this.adShowLevel;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final String getAdvertiserAvatar() {
        return this.advertiserAvatar;
    }

    public final String getAdvertiserAvatarPath() {
        return this.advertiserAvatarPath;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getAppSizeDesc() {
        return this.appSizeDesc;
    }

    public final String getAppStarDesc() {
        return this.appStarDesc;
    }

    public final Double getBidEcpmCent() {
        return this.bidEcpmCent;
    }

    public final List<String> getBrand() {
        return this.brand;
    }

    public final List<String> getCountry() {
        return this.country;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final CtxAttributeConfig getCtxAttributeConfig() {
        return this.ctxAttributeConfig;
    }

    public final String getCtxDisableExpr() {
        return this.ctxDisableExpr;
    }

    public final String getCtxEnableExpr() {
        return this.ctxEnableExpr;
    }

    public final List<String> getDenyBrand() {
        return this.denyBrand;
    }

    public final List<String> getDenyModel() {
        return this.denyModel;
    }

    public final String getDispatchTimeEnd() {
        return this.dispatchTimeEnd;
    }

    public final String getDispatchTimeStart() {
        return this.dispatchTimeStart;
    }

    public final Integer getDisplayTimes() {
        return this.displayTimes;
    }

    public final Long getEcpmCent() {
        return this.ecpmCent;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getExtAdSlot() {
        return this.extAdSlot;
    }

    public final MbAdImage getExtImage() {
        return this.extImage;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final String getFilterClientVersion() {
        return this.filterClientVersion;
    }

    public final boolean getH5LinkOpenByCct() {
        return this.h5LinkOpenByCct;
    }

    public final boolean getH5LinkPreload() {
        return this.h5LinkPreload;
    }

    public final String getId() {
        return this.f51519id;
    }

    public final List<String> getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public final String getShowDate() {
        return this.showDate;
    }

    public final Integer getShowedTimes() {
        return this.showedTimes;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        String str = this.f51519id;
        int i47 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i48 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i49 = (i48 + i12) * 31;
        Integer num = this.sort;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i50 = (i49 + i13) * 31;
        String str3 = this.advertiserName;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i51 = (i50 + i14) * 31;
        String str4 = this.advertiserAvatar;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i52 = (i51 + i15) * 31;
        String str5 = this.advertiserAvatarPath;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i53 = (i52 + i16) * 31;
        Integer num2 = this.showedTimes;
        if (num2 == null) {
            i17 = 0;
        } else {
            i17 = num2.hashCode();
        }
        int i54 = (i53 + i17) * 31;
        String str6 = this.showDate;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i55 = (i54 + i18) * 31;
        List<String> list = this.scenes;
        if (list == null) {
            i19 = 0;
        } else {
            i19 = list.hashCode();
        }
        int i56 = (i55 + i19) * 31;
        Integer num3 = this.displayTimes;
        if (num3 == null) {
            i20 = 0;
        } else {
            i20 = num3.hashCode();
        }
        int i57 = (i56 + i20) * 31;
        List<String> list2 = this.country;
        if (list2 == null) {
            i21 = 0;
        } else {
            i21 = list2.hashCode();
        }
        int i58 = (i57 + i21) * 31;
        List<String> list3 = this.brand;
        if (list3 == null) {
            i22 = 0;
        } else {
            i22 = list3.hashCode();
        }
        int i59 = (i58 + i22) * 31;
        List<String> list4 = this.denyBrand;
        if (list4 == null) {
            i23 = 0;
        } else {
            i23 = list4.hashCode();
        }
        int i60 = (i59 + i23) * 31;
        List<String> list5 = this.model;
        if (list5 == null) {
            i24 = 0;
        } else {
            i24 = list5.hashCode();
        }
        int i61 = (i60 + i24) * 31;
        List<String> list6 = this.denyModel;
        if (list6 == null) {
            i25 = 0;
        } else {
            i25 = list6.hashCode();
        }
        int i62 = (i61 + i25) * 31;
        String str7 = this.filterClientVersion;
        if (str7 == null) {
            i26 = 0;
        } else {
            i26 = str7.hashCode();
        }
        int i63 = (i62 + i26) * 31;
        String str8 = this.startTime;
        if (str8 == null) {
            i27 = 0;
        } else {
            i27 = str8.hashCode();
        }
        int i64 = (i63 + i27) * 31;
        String str9 = this.endTime;
        if (str9 == null) {
            i28 = 0;
        } else {
            i28 = str9.hashCode();
        }
        int i65 = (i64 + i28) * 31;
        String str10 = this.extraConfig;
        if (str10 == null) {
            i29 = 0;
        } else {
            i29 = str10.hashCode();
        }
        int i66 = (i65 + i29) * 31;
        List<AdMaterialList> list7 = this.adMaterialList;
        if (list7 == null) {
            i30 = 0;
        } else {
            i30 = list7.hashCode();
        }
        int i67 = (i66 + i30) * 31;
        String str11 = this.adPlanCreateTime;
        if (str11 == null) {
            i31 = 0;
        } else {
            i31 = str11.hashCode();
        }
        int i68 = (i67 + i31) * 31;
        String str12 = this.adPlanUpdateTime;
        if (str12 == null) {
            i32 = 0;
        } else {
            i32 = str12.hashCode();
        }
        int i69 = (i68 + i32) * 31;
        String str13 = this.adShowLevel;
        if (str13 == null) {
            i33 = 0;
        } else {
            i33 = str13.hashCode();
        }
        int i70 = (i69 + i33) * 31;
        String str14 = this.appStarDesc;
        if (str14 == null) {
            i34 = 0;
        } else {
            i34 = str14.hashCode();
        }
        int i71 = (i70 + i34) * 31;
        String str15 = this.appSizeDesc;
        if (str15 == null) {
            i35 = 0;
        } else {
            i35 = str15.hashCode();
        }
        int i72 = (i71 + i35) * 31;
        String str16 = this.ctxEnableExpr;
        if (str16 == null) {
            i36 = 0;
        } else {
            i36 = str16.hashCode();
        }
        int i73 = (i72 + i36) * 31;
        String str17 = this.ctxDisableExpr;
        if (str17 == null) {
            i37 = 0;
        } else {
            i37 = str17.hashCode();
        }
        int i74 = (i73 + i37) * 31;
        CtxAttributeConfig ctxAttributeConfig2 = this.ctxAttributeConfig;
        if (ctxAttributeConfig2 == null) {
            i38 = 0;
        } else {
            i38 = ctxAttributeConfig2.hashCode();
        }
        int i75 = (i74 + i38) * 31;
        String str18 = this.dispatchTimeStart;
        if (str18 == null) {
            i39 = 0;
        } else {
            i39 = str18.hashCode();
        }
        int i76 = (i75 + i39) * 31;
        String str19 = this.dispatchTimeEnd;
        if (str19 == null) {
            i40 = 0;
        } else {
            i40 = str19.hashCode();
        }
        int i77 = (i76 + i40) * 31;
        String str20 = this.adSource;
        if (str20 == null) {
            i41 = 0;
        } else {
            i41 = str20.hashCode();
        }
        int i78 = (i77 + i41) * 31;
        String str21 = this.extAdSlot;
        if (str21 == null) {
            i42 = 0;
        } else {
            i42 = str21.hashCode();
        }
        int i79 = (i78 + i42) * 31;
        MbAdImage mbAdImage = this.extImage;
        if (mbAdImage == null) {
            i43 = 0;
        } else {
            i43 = mbAdImage.hashCode();
        }
        int i80 = (i79 + i43) * 31;
        String str22 = this.version;
        if (str22 == null) {
            i44 = 0;
        } else {
            i44 = str22.hashCode();
        }
        int i81 = (i80 + i44) * 31;
        Double d11 = this.bidEcpmCent;
        if (d11 == null) {
            i45 = 0;
        } else {
            i45 = d11.hashCode();
        }
        int i82 = (i81 + i45) * 31;
        Long l11 = this.ecpmCent;
        if (l11 == null) {
            i46 = 0;
        } else {
            i46 = l11.hashCode();
        }
        int a11 = (((((((i82 + i46) * 31) + e.a(this.isValid)) * 31) + e.a(this.h5LinkPreload)) * 31) + e.a(this.h5LinkOpenByCct)) * 31;
        String str23 = this.countryCode;
        if (str23 != null) {
            i47 = str23.hashCode();
        }
        return a11 + i47;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final void setAdMaterialList(List<AdMaterialList> list) {
        this.adMaterialList = list;
    }

    public final void setAdSource(String str) {
        this.adSource = str;
    }

    public final void setAdvertiserAvatar(String str) {
        this.advertiserAvatar = str;
    }

    public final void setAdvertiserAvatarPath(String str) {
        this.advertiserAvatarPath = str;
    }

    public final void setAdvertiserName(String str) {
        this.advertiserName = str;
    }

    public final void setBidEcpmCent(Double d11) {
        this.bidEcpmCent = d11;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setCtxAttributeConfig(CtxAttributeConfig ctxAttributeConfig2) {
        this.ctxAttributeConfig = ctxAttributeConfig2;
    }

    public final void setDispatchTimeEnd(String str) {
        this.dispatchTimeEnd = str;
    }

    public final void setDispatchTimeStart(String str) {
        this.dispatchTimeStart = str;
    }

    public final void setEcpmCent(Long l11) {
        this.ecpmCent = l11;
    }

    public final void setExtAdSlot(String str) {
        this.extAdSlot = str;
    }

    public final void setExtImage(MbAdImage mbAdImage) {
        this.extImage = mbAdImage;
    }

    public final void setShowDate(String str) {
        this.showDate = str;
    }

    public final void setShowedTimes(Integer num) {
        this.showedTimes = num;
    }

    public final void setValid(boolean z10) {
        this.isValid = z10;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        String str = this.f51519id;
        String str2 = this.name;
        Integer num = this.sort;
        String str3 = this.advertiserName;
        String str4 = this.advertiserAvatar;
        String str5 = this.advertiserAvatarPath;
        Integer num2 = this.showedTimes;
        String str6 = this.showDate;
        List<String> list = this.scenes;
        Integer num3 = this.displayTimes;
        List<String> list2 = this.country;
        List<String> list3 = this.brand;
        List<String> list4 = this.denyBrand;
        List<String> list5 = this.model;
        List<String> list6 = this.denyModel;
        String str7 = this.filterClientVersion;
        String str8 = this.startTime;
        String str9 = this.endTime;
        String str10 = this.extraConfig;
        List<AdMaterialList> list7 = this.adMaterialList;
        String str11 = this.adPlanCreateTime;
        String str12 = this.adPlanUpdateTime;
        String str13 = this.adShowLevel;
        String str14 = this.appStarDesc;
        String str15 = this.appSizeDesc;
        String str16 = this.ctxEnableExpr;
        String str17 = this.ctxDisableExpr;
        CtxAttributeConfig ctxAttributeConfig2 = this.ctxAttributeConfig;
        String str18 = this.dispatchTimeStart;
        String str19 = this.dispatchTimeEnd;
        String str20 = this.adSource;
        String str21 = this.extAdSlot;
        MbAdImage mbAdImage = this.extImage;
        String str22 = this.version;
        Double d11 = this.bidEcpmCent;
        Long l11 = this.ecpmCent;
        boolean z10 = this.isValid;
        boolean z11 = this.h5LinkPreload;
        boolean z12 = this.h5LinkOpenByCct;
        String str23 = this.countryCode;
        return "AdPlans(id=" + str + ", name=" + str2 + ", sort=" + num + ", advertiserName=" + str3 + ", advertiserAvatar=" + str4 + ", advertiserAvatarPath=" + str5 + ", showedTimes=" + num2 + ", showDate=" + str6 + ", scenes=" + list + ", displayTimes=" + num3 + ", country=" + list2 + ", brand=" + list3 + ", denyBrand=" + list4 + ", model=" + list5 + ", denyModel=" + list6 + ", filterClientVersion=" + str7 + ", startTime=" + str8 + ", endTime=" + str9 + ", extraConfig=" + str10 + ", adMaterialList=" + list7 + ", adPlanCreateTime=" + str11 + ", adPlanUpdateTime=" + str12 + ", adShowLevel=" + str13 + ", appStarDesc=" + str14 + ", appSizeDesc=" + str15 + ", ctxEnableExpr=" + str16 + ", ctxDisableExpr=" + str17 + ", ctxAttributeConfig=" + ctxAttributeConfig2 + ", dispatchTimeStart=" + str18 + ", dispatchTimeEnd=" + str19 + ", adSource=" + str20 + ", extAdSlot=" + str21 + ", extImage=" + mbAdImage + ", version=" + str22 + ", bidEcpmCent=" + d11 + ", ecpmCent=" + l11 + ", isValid=" + z10 + ", h5LinkPreload=" + z11 + ", h5LinkOpenByCct=" + z12 + ", countryCode=" + str23 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f51519id);
        parcel.writeString(this.name);
        Integer num = this.sort;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.advertiserName);
        parcel.writeString(this.advertiserAvatar);
        parcel.writeString(this.advertiserAvatarPath);
        Integer num2 = this.showedTimes;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.showDate);
        parcel.writeStringList(this.scenes);
        Integer num3 = this.displayTimes;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeStringList(this.country);
        parcel.writeStringList(this.brand);
        parcel.writeStringList(this.denyBrand);
        parcel.writeStringList(this.model);
        parcel.writeStringList(this.denyModel);
        parcel.writeString(this.filterClientVersion);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.extraConfig);
        List<AdMaterialList> list = this.adMaterialList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (AdMaterialList writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeString(this.adPlanCreateTime);
        parcel.writeString(this.adPlanUpdateTime);
        parcel.writeString(this.adShowLevel);
        parcel.writeString(this.appStarDesc);
        parcel.writeString(this.appSizeDesc);
        parcel.writeString(this.ctxEnableExpr);
        parcel.writeString(this.ctxDisableExpr);
        CtxAttributeConfig ctxAttributeConfig2 = this.ctxAttributeConfig;
        if (ctxAttributeConfig2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ctxAttributeConfig2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.dispatchTimeStart);
        parcel.writeString(this.dispatchTimeEnd);
        parcel.writeString(this.adSource);
        parcel.writeString(this.extAdSlot);
        MbAdImage mbAdImage = this.extImage;
        if (mbAdImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mbAdImage.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.version);
        Double d11 = this.bidEcpmCent;
        if (d11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d11.doubleValue());
        }
        Long l11 = this.ecpmCent;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeInt(this.isValid ? 1 : 0);
        parcel.writeInt(this.h5LinkPreload ? 1 : 0);
        parcel.writeInt(this.h5LinkOpenByCct ? 1 : 0);
        parcel.writeString(this.countryCode);
    }

    public AdPlans(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, String str6, List<String> list, Integer num3, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, String str7, String str8, String str9, String str10, List<AdMaterialList> list7, String str11, String str12, String str13, String str14, String str15, String str16, String str17, CtxAttributeConfig ctxAttributeConfig2, String str18, String str19, String str20, String str21, MbAdImage mbAdImage, String str22, Double d11, Long l11, boolean z10, boolean z11, boolean z12, String str23) {
        this.f51519id = str;
        this.name = str2;
        this.sort = num;
        this.advertiserName = str3;
        this.advertiserAvatar = str4;
        this.advertiserAvatarPath = str5;
        this.showedTimes = num2;
        this.showDate = str6;
        this.scenes = list;
        this.displayTimes = num3;
        this.country = list2;
        this.brand = list3;
        this.denyBrand = list4;
        this.model = list5;
        this.denyModel = list6;
        this.filterClientVersion = str7;
        this.startTime = str8;
        this.endTime = str9;
        this.extraConfig = str10;
        this.adMaterialList = list7;
        this.adPlanCreateTime = str11;
        this.adPlanUpdateTime = str12;
        this.adShowLevel = str13;
        this.appStarDesc = str14;
        this.appSizeDesc = str15;
        this.ctxEnableExpr = str16;
        this.ctxDisableExpr = str17;
        this.ctxAttributeConfig = ctxAttributeConfig2;
        this.dispatchTimeStart = str18;
        this.dispatchTimeEnd = str19;
        this.adSource = str20;
        this.extAdSlot = str21;
        this.extImage = mbAdImage;
        this.version = str22;
        this.bidEcpmCent = d11;
        this.ecpmCent = l11;
        this.isValid = z10;
        this.h5LinkPreload = z11;
        this.h5LinkOpenByCct = z12;
        this.countryCode = str23;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AdPlans(java.lang.String r42, java.lang.String r43, java.lang.Integer r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.Integer r48, java.lang.String r49, java.util.List r50, java.lang.Integer r51, java.util.List r52, java.util.List r53, java.util.List r54, java.util.List r55, java.util.List r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, java.util.List r61, java.lang.String r62, java.lang.String r63, java.lang.String r64, java.lang.String r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, com.transsion.ad.monopoly.model.CtxAttributeConfig r69, java.lang.String r70, java.lang.String r71, java.lang.String r72, java.lang.String r73, com.transsion.ad.monopoly.model.MbAdImage r74, java.lang.String r75, java.lang.Double r76, java.lang.Long r77, boolean r78, boolean r79, boolean r80, java.lang.String r81, int r82, int r83, kotlin.jvm.internal.DefaultConstructorMarker r84) {
        /*
            r41 = this;
            r0 = r82
            r1 = r83
            r2 = r0 & 1
            if (r2 == 0) goto L_0x000a
            r2 = 0
            goto L_0x000c
        L_0x000a:
            r2 = r42
        L_0x000c:
            r4 = r0 & 2
            if (r4 == 0) goto L_0x0012
            r4 = 0
            goto L_0x0014
        L_0x0012:
            r4 = r43
        L_0x0014:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0020
            r5 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x0022
        L_0x0020:
            r5 = r44
        L_0x0022:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r45
        L_0x002a:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r46
        L_0x0032:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r47
        L_0x003a:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r48
        L_0x0042:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r49
        L_0x004a:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r50
        L_0x0052:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r51
        L_0x005a:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r52
        L_0x0062:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r53
        L_0x006a:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r54
        L_0x0072:
            r3 = r0 & 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto L_0x0078
            r3 = 0
            goto L_0x007a
        L_0x0078:
            r3 = r55
        L_0x007a:
            r16 = r3
            r3 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x0082
            r3 = 0
            goto L_0x0084
        L_0x0082:
            r3 = r56
        L_0x0084:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008e
            r17 = 0
            goto L_0x0090
        L_0x008e:
            r17 = r57
        L_0x0090:
            r18 = 65536(0x10000, float:9.1835E-41)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x0099
            r18 = 0
            goto L_0x009b
        L_0x0099:
            r18 = r58
        L_0x009b:
            r19 = 131072(0x20000, float:1.83671E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a4
            r19 = 0
            goto L_0x00a6
        L_0x00a4:
            r19 = r59
        L_0x00a6:
            r20 = 262144(0x40000, float:3.67342E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00af
            r20 = 0
            goto L_0x00b1
        L_0x00af:
            r20 = r60
        L_0x00b1:
            r21 = 524288(0x80000, float:7.34684E-40)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00ba
            r21 = 0
            goto L_0x00bc
        L_0x00ba:
            r21 = r61
        L_0x00bc:
            r22 = 1048576(0x100000, float:1.469368E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c5
            r22 = 0
            goto L_0x00c7
        L_0x00c5:
            r22 = r62
        L_0x00c7:
            r23 = 2097152(0x200000, float:2.938736E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d0
            r23 = 0
            goto L_0x00d2
        L_0x00d0:
            r23 = r63
        L_0x00d2:
            r24 = 4194304(0x400000, float:5.877472E-39)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00db
            r24 = 0
            goto L_0x00dd
        L_0x00db:
            r24 = r64
        L_0x00dd:
            r25 = 8388608(0x800000, float:1.1754944E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e6
            r25 = 0
            goto L_0x00e8
        L_0x00e6:
            r25 = r65
        L_0x00e8:
            r26 = 16777216(0x1000000, float:2.3509887E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f1
            r26 = 0
            goto L_0x00f3
        L_0x00f1:
            r26 = r66
        L_0x00f3:
            r27 = 33554432(0x2000000, float:9.403955E-38)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00fc
            r27 = 0
            goto L_0x00fe
        L_0x00fc:
            r27 = r67
        L_0x00fe:
            r28 = 67108864(0x4000000, float:1.5046328E-36)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x0107
            r28 = 0
            goto L_0x0109
        L_0x0107:
            r28 = r68
        L_0x0109:
            r29 = 134217728(0x8000000, float:3.85186E-34)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x0112
            r29 = 0
            goto L_0x0114
        L_0x0112:
            r29 = r69
        L_0x0114:
            r30 = 268435456(0x10000000, float:2.524355E-29)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x011d
            r30 = 0
            goto L_0x011f
        L_0x011d:
            r30 = r70
        L_0x011f:
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x0128
            r31 = 0
            goto L_0x012a
        L_0x0128:
            r31 = r71
        L_0x012a:
            r32 = 1073741824(0x40000000, float:2.0)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x0133
            r32 = 0
            goto L_0x0135
        L_0x0133:
            r32 = r72
        L_0x0135:
            r33 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r33
            if (r0 == 0) goto L_0x013d
            r0 = 0
            goto L_0x013f
        L_0x013d:
            r0 = r73
        L_0x013f:
            r33 = r1 & 1
            if (r33 == 0) goto L_0x0146
            r33 = 0
            goto L_0x0148
        L_0x0146:
            r33 = r74
        L_0x0148:
            r34 = r1 & 2
            if (r34 == 0) goto L_0x014f
            r34 = 0
            goto L_0x0151
        L_0x014f:
            r34 = r75
        L_0x0151:
            r35 = r1 & 4
            if (r35 == 0) goto L_0x0158
            r35 = 0
            goto L_0x015a
        L_0x0158:
            r35 = r76
        L_0x015a:
            r36 = r1 & 8
            if (r36 == 0) goto L_0x0161
            r36 = 0
            goto L_0x0163
        L_0x0161:
            r36 = r77
        L_0x0163:
            r37 = r1 & 16
            r38 = 0
            if (r37 == 0) goto L_0x016c
            r37 = r38
            goto L_0x016e
        L_0x016c:
            r37 = r78
        L_0x016e:
            r39 = r1 & 32
            if (r39 == 0) goto L_0x0175
            r39 = r38
            goto L_0x0177
        L_0x0175:
            r39 = r79
        L_0x0177:
            r40 = r1 & 64
            if (r40 == 0) goto L_0x017c
            goto L_0x017e
        L_0x017c:
            r38 = r80
        L_0x017e:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0184
            r1 = 0
            goto L_0x0186
        L_0x0184:
            r1 = r81
        L_0x0186:
            r42 = r41
            r43 = r2
            r44 = r4
            r45 = r5
            r46 = r6
            r47 = r7
            r48 = r8
            r49 = r9
            r50 = r10
            r51 = r11
            r52 = r12
            r53 = r13
            r54 = r14
            r55 = r15
            r56 = r16
            r57 = r3
            r58 = r17
            r59 = r18
            r60 = r19
            r61 = r20
            r62 = r21
            r63 = r22
            r64 = r23
            r65 = r24
            r66 = r25
            r67 = r26
            r68 = r27
            r69 = r28
            r70 = r29
            r71 = r30
            r72 = r31
            r73 = r32
            r74 = r0
            r75 = r33
            r76 = r34
            r77 = r35
            r78 = r36
            r79 = r37
            r80 = r39
            r81 = r38
            r82 = r1
            r42.<init>(r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.model.AdPlans.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.util.List, java.lang.Integer, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.ad.monopoly.model.CtxAttributeConfig, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.ad.monopoly.model.MbAdImage, java.lang.String, java.lang.Double, java.lang.Long, boolean, boolean, boolean, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
