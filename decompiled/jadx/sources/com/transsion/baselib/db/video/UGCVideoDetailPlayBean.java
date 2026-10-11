package com.transsion.baselib.db.video;

import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0003\b\u0001\b\b\u0018\u0000 ©\u00012\u00020\u0001:\u0002ª\u0001B\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u0017\u0012\b\b\u0002\u0010!\u001a\u00020\u0017\u0012\b\b\u0002\u0010\"\u001a\u00020\u0017\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0000¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0017¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u00101J\u0010\u00103\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u00101J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u00101J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u00101J\u0010\u00108\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u00101J\u0012\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b=\u0010<J\u0012\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b>\u0010<J\u0012\u0010?\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b?\u0010<J\u0010\u0010@\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b@\u00104J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u00101J\u0012\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bD\u0010CJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u00101J\u0012\u0010F\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bF\u0010<J\u0010\u0010G\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\bG\u0010/J\u0010\u0010H\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bH\u00101J\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u00101J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u00101J\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u00101J\u0010\u0010L\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bL\u00104J\u0012\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bM\u0010CJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bN\u0010CJ\u0010\u0010O\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\bO\u0010/J\u0010\u0010P\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\bP\u0010/J\u0010\u0010Q\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\bQ\u0010/J\u0012\u0010R\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bR\u00101J\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u00101J\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u00101J\u0012\u0010U\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u00101J\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u00101J\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u00101J\u0012\u0010X\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bX\u00101Jª\u0003\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010 \u001a\u00020\u00172\b\b\u0002\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\"\u001a\u00020\u00172\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b[\u00101J\u0010\u0010\\\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\\\u00109J\u001a\u0010^\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b^\u0010_R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010`\u001a\u0004\ba\u00101R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010`\u001a\u0004\bb\u00101\"\u0004\bc\u0010dR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010e\u001a\u0004\bf\u00104\"\u0004\bg\u0010hR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010`\u001a\u0004\bi\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010`\u001a\u0004\bj\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\bk\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010l\u001a\u0004\bm\u00109R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010`\u001a\u0004\bn\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u0010o\u001a\u0004\bp\u0010<R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010o\u001a\u0004\bq\u0010<R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010o\u001a\u0004\br\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010o\u001a\u0004\bs\u0010<R\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010e\u001a\u0004\bt\u00104\"\u0004\bu\u0010hR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010`\u001a\u0004\bv\u00101\"\u0004\bw\u0010dR$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010x\u001a\u0004\by\u0010C\"\u0004\bz\u0010{R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010x\u001a\u0004\b|\u0010C\"\u0004\b}\u0010{R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010`\u001a\u0004\b~\u00101\"\u0004\b\u0010dR'\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0004\b\u0016\u0010o\u001a\u0005\b\u0001\u0010<\"\u0006\b\u0001\u0010\u0001R&\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u0001\u001a\u0005\b\u0001\u0010/\"\u0006\b\u0001\u0010\u0001R$\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010dR&\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010dR&\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010dR&\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010dR$\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001d\u0010e\u001a\u0005\b\u0001\u00104\"\u0005\b\u0001\u0010hR&\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001e\u0010x\u001a\u0005\b\u0001\u0010C\"\u0005\b\u0001\u0010{R&\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010x\u001a\u0005\b\u0001\u0010C\"\u0005\b\u0001\u0010{R&\u0010 \u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b \u0010\u0001\u001a\u0005\b\u0001\u0010/\"\u0006\b\u0001\u0010\u0001R&\u0010!\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b!\u0010\u0001\u001a\u0005\b\u0001\u0010/\"\u0006\b\u0001\u0010\u0001R&\u0010\"\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\"\u0010\u0001\u001a\u0005\b\u0001\u0010/\"\u0006\b\u0001\u0010\u0001R&\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b#\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010dR&\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b$\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010dR&\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b%\u0010`\u001a\u0005\b\u0001\u00101\"\u0005\b \u0001\u0010dR&\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b&\u0010`\u001a\u0005\b¡\u0001\u00101\"\u0005\b¢\u0001\u0010dR&\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b'\u0010`\u001a\u0005\b£\u0001\u00101\"\u0005\b¤\u0001\u0010dR&\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b(\u0010`\u001a\u0005\b¥\u0001\u00101\"\u0005\b¦\u0001\u0010dR&\u0010)\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b)\u0010`\u001a\u0005\b§\u0001\u00101\"\u0005\b¨\u0001\u0010d¨\u0006«\u0001"}, d2 = {"Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "", "", "collectionId", "ugcVideoId", "", "progress", "title", "coverUrl", "thumbnail", "", "position", "type", "cateLev1Id", "cateLev2Id", "cateLev3Id", "cateLev4Id", "timeStamp", "subtitleSelectId", "totalDuration", "subjectDurationSeconds", "averageHueLight", "subjectType", "", "hasDelete", "playMode", "downloadUrl", "downloadResid", "downloadFilePath", "downloadSize", "lastAdStartTimeStamp", "lastAdEndTimeStamp", "rewardPlayed", "rewardUnlock", "rewardFree", "ops", "uid", "userName", "userAvatar", "description", "videoStyle", "kidId", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toBusinessBean", "()Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "isSingleVideo", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "()I", "component8", "component9", "()Ljava/lang/Integer;", "component10", "component11", "component12", "component13", "component14", "component15", "()Ljava/lang/Long;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollectionId", "getUgcVideoId", "setUgcVideoId", "(Ljava/lang/String;)V", "J", "getProgress", "setProgress", "(J)V", "getTitle", "getCoverUrl", "getThumbnail", "I", "getPosition", "getType", "Ljava/lang/Integer;", "getCateLev1Id", "getCateLev2Id", "getCateLev3Id", "getCateLev4Id", "getTimeStamp", "setTimeStamp", "getSubtitleSelectId", "setSubtitleSelectId", "Ljava/lang/Long;", "getTotalDuration", "setTotalDuration", "(Ljava/lang/Long;)V", "getSubjectDurationSeconds", "setSubjectDurationSeconds", "getAverageHueLight", "setAverageHueLight", "getSubjectType", "setSubjectType", "(Ljava/lang/Integer;)V", "Z", "getHasDelete", "setHasDelete", "(Z)V", "getPlayMode", "setPlayMode", "getDownloadUrl", "setDownloadUrl", "getDownloadResid", "setDownloadResid", "getDownloadFilePath", "setDownloadFilePath", "getDownloadSize", "setDownloadSize", "getLastAdStartTimeStamp", "setLastAdStartTimeStamp", "getLastAdEndTimeStamp", "setLastAdEndTimeStamp", "getRewardPlayed", "setRewardPlayed", "getRewardUnlock", "setRewardUnlock", "getRewardFree", "setRewardFree", "getOps", "setOps", "getUid", "setUid", "getUserName", "setUserName", "getUserAvatar", "setUserAvatar", "getDescription", "setDescription", "getVideoStyle", "setVideoStyle", "getKidId", "setKidId", "Companion", "a", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoDetailPlayBean {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String SINGLE_VIDEO_PREFIX = "SINGLE_";
    private String averageHueLight;
    private final Integer cateLev1Id;
    private final Integer cateLev2Id;
    private final Integer cateLev3Id;
    private final Integer cateLev4Id;
    private final String collectionId;
    private final String coverUrl;
    private String description;
    private String downloadFilePath;
    private String downloadResid;
    private long downloadSize;
    private String downloadUrl;
    private boolean hasDelete;
    private String kidId;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private String ops;
    private String playMode;
    private final int position;
    private long progress;
    private boolean rewardFree;
    private boolean rewardPlayed;
    private boolean rewardUnlock;
    private Long subjectDurationSeconds;
    private Integer subjectType;
    private String subtitleSelectId;
    private final String thumbnail;
    private long timeStamp;
    private final String title;
    private Long totalDuration;
    private final String type;
    private String ugcVideoId;
    private String uid;
    private String userAvatar;
    private String userName;
    private String videoStyle;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public UGCVideoDetailPlayBean(String str, String str2, long j11, String str3, String str4, String str5, int i11, String str6, Integer num, Integer num2, Integer num3, Integer num4, long j12, String str7, Long l11, Long l12, String str8, Integer num5, boolean z10, String str9, String str10, String str11, String str12, long j13, Long l13, Long l14, boolean z11, boolean z12, boolean z13, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        String str20 = str9;
        Intrinsics.h(str, "collectionId");
        Intrinsics.h(str2, "ugcVideoId");
        Intrinsics.h(str20, "playMode");
        this.collectionId = str;
        this.ugcVideoId = str2;
        this.progress = j11;
        this.title = str3;
        this.coverUrl = str4;
        this.thumbnail = str5;
        this.position = i11;
        this.type = str6;
        this.cateLev1Id = num;
        this.cateLev2Id = num2;
        this.cateLev3Id = num3;
        this.cateLev4Id = num4;
        this.timeStamp = j12;
        this.subtitleSelectId = str7;
        this.totalDuration = l11;
        this.subjectDurationSeconds = l12;
        this.averageHueLight = str8;
        this.subjectType = num5;
        this.hasDelete = z10;
        this.playMode = str20;
        this.downloadUrl = str10;
        this.downloadResid = str11;
        this.downloadFilePath = str12;
        this.downloadSize = j13;
        this.lastAdStartTimeStamp = l13;
        this.lastAdEndTimeStamp = l14;
        this.rewardPlayed = z11;
        this.rewardUnlock = z12;
        this.rewardFree = z13;
        this.ops = str13;
        this.uid = str14;
        this.userName = str15;
        this.userAvatar = str16;
        this.description = str17;
        this.videoStyle = str18;
        this.kidId = str19;
    }

    public static /* synthetic */ UGCVideoDetailPlayBean copy$default(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, String str, String str2, long j11, String str3, String str4, String str5, int i11, String str6, Integer num, Integer num2, Integer num3, Integer num4, long j12, String str7, Long l11, Long l12, String str8, Integer num5, boolean z10, String str9, String str10, String str11, String str12, long j13, Long l13, Long l14, boolean z11, boolean z12, boolean z13, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i12, int i13, Object obj) {
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean2 = uGCVideoDetailPlayBean;
        int i14 = i12;
        return uGCVideoDetailPlayBean.copy((i14 & 1) != 0 ? uGCVideoDetailPlayBean2.collectionId : str, (i14 & 2) != 0 ? uGCVideoDetailPlayBean2.ugcVideoId : str2, (i14 & 4) != 0 ? uGCVideoDetailPlayBean2.progress : j11, (i14 & 8) != 0 ? uGCVideoDetailPlayBean2.title : str3, (i14 & 16) != 0 ? uGCVideoDetailPlayBean2.coverUrl : str4, (i14 & 32) != 0 ? uGCVideoDetailPlayBean2.thumbnail : str5, (i14 & 64) != 0 ? uGCVideoDetailPlayBean2.position : i11, (i14 & 128) != 0 ? uGCVideoDetailPlayBean2.type : str6, (i14 & 256) != 0 ? uGCVideoDetailPlayBean2.cateLev1Id : num, (i14 & 512) != 0 ? uGCVideoDetailPlayBean2.cateLev2Id : num2, (i14 & 1024) != 0 ? uGCVideoDetailPlayBean2.cateLev3Id : num3, (i14 & 2048) != 0 ? uGCVideoDetailPlayBean2.cateLev4Id : num4, (i14 & 4096) != 0 ? uGCVideoDetailPlayBean2.timeStamp : j12, (i14 & 8192) != 0 ? uGCVideoDetailPlayBean2.subtitleSelectId : str7, (i14 & 16384) != 0 ? uGCVideoDetailPlayBean2.totalDuration : l11, (i14 & 32768) != 0 ? uGCVideoDetailPlayBean2.subjectDurationSeconds : l12, (i14 & 65536) != 0 ? uGCVideoDetailPlayBean2.averageHueLight : str8, (i14 & 131072) != 0 ? uGCVideoDetailPlayBean2.subjectType : num5, (i14 & 262144) != 0 ? uGCVideoDetailPlayBean2.hasDelete : z10, (i14 & 524288) != 0 ? uGCVideoDetailPlayBean2.playMode : str9, (i14 & 1048576) != 0 ? uGCVideoDetailPlayBean2.downloadUrl : str10, (i14 & 2097152) != 0 ? uGCVideoDetailPlayBean2.downloadResid : str11, (i14 & 4194304) != 0 ? uGCVideoDetailPlayBean2.downloadFilePath : str12, (i14 & 8388608) != 0 ? uGCVideoDetailPlayBean2.downloadSize : j13, (i14 & 16777216) != 0 ? uGCVideoDetailPlayBean2.lastAdStartTimeStamp : l13, (33554432 & i14) != 0 ? uGCVideoDetailPlayBean2.lastAdEndTimeStamp : l14, (i14 & 67108864) != 0 ? uGCVideoDetailPlayBean2.rewardPlayed : z11, (i14 & ASTNode.NOJIT) != 0 ? uGCVideoDetailPlayBean2.rewardUnlock : z12, (i14 & ASTNode.DEOP) != 0 ? uGCVideoDetailPlayBean2.rewardFree : z13, (i14 & ASTNode.DISCARD) != 0 ? uGCVideoDetailPlayBean2.ops : str13, (i14 & 1073741824) != 0 ? uGCVideoDetailPlayBean2.uid : str14, (i14 & Integer.MIN_VALUE) != 0 ? uGCVideoDetailPlayBean2.userName : str15, (i13 & 1) != 0 ? uGCVideoDetailPlayBean2.userAvatar : str16, (i13 & 2) != 0 ? uGCVideoDetailPlayBean2.description : str17, (i13 & 4) != 0 ? uGCVideoDetailPlayBean2.videoStyle : str18, (i13 & 8) != 0 ? uGCVideoDetailPlayBean2.kidId : str19);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final Integer component10() {
        return this.cateLev2Id;
    }

    public final Integer component11() {
        return this.cateLev3Id;
    }

    public final Integer component12() {
        return this.cateLev4Id;
    }

    public final long component13() {
        return this.timeStamp;
    }

    public final String component14() {
        return this.subtitleSelectId;
    }

    public final Long component15() {
        return this.totalDuration;
    }

    public final Long component16() {
        return this.subjectDurationSeconds;
    }

    public final String component17() {
        return this.averageHueLight;
    }

    public final Integer component18() {
        return this.subjectType;
    }

    public final boolean component19() {
        return this.hasDelete;
    }

    public final String component2() {
        return this.ugcVideoId;
    }

    public final String component20() {
        return this.playMode;
    }

    public final String component21() {
        return this.downloadUrl;
    }

    public final String component22() {
        return this.downloadResid;
    }

    public final String component23() {
        return this.downloadFilePath;
    }

    public final long component24() {
        return this.downloadSize;
    }

    public final Long component25() {
        return this.lastAdStartTimeStamp;
    }

    public final Long component26() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component27() {
        return this.rewardPlayed;
    }

    public final boolean component28() {
        return this.rewardUnlock;
    }

    public final boolean component29() {
        return this.rewardFree;
    }

    public final long component3() {
        return this.progress;
    }

    public final String component30() {
        return this.ops;
    }

    public final String component31() {
        return this.uid;
    }

    public final String component32() {
        return this.userName;
    }

    public final String component33() {
        return this.userAvatar;
    }

    public final String component34() {
        return this.description;
    }

    public final String component35() {
        return this.videoStyle;
    }

    public final String component36() {
        return this.kidId;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.coverUrl;
    }

    public final String component6() {
        return this.thumbnail;
    }

    public final int component7() {
        return this.position;
    }

    public final String component8() {
        return this.type;
    }

    public final Integer component9() {
        return this.cateLev1Id;
    }

    public final UGCVideoDetailPlayBean copy(String str, String str2, long j11, String str3, String str4, String str5, int i11, String str6, Integer num, Integer num2, Integer num3, Integer num4, long j12, String str7, Long l11, Long l12, String str8, Integer num5, boolean z10, String str9, String str10, String str11, String str12, long j13, Long l13, Long l14, boolean z11, boolean z12, boolean z13, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        String str20 = str;
        Intrinsics.h(str20, "collectionId");
        Intrinsics.h(str2, "ugcVideoId");
        Intrinsics.h(str9, "playMode");
        return new UGCVideoDetailPlayBean(str20, str2, j11, str3, str4, str5, i11, str6, num, num2, num3, num4, j12, str7, l11, l12, str8, num5, z10, str9, str10, str11, str12, j13, l13, l14, z11, z12, z13, str13, str14, str15, str16, str17, str18, str19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCVideoDetailPlayBean)) {
            return false;
        }
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = (UGCVideoDetailPlayBean) obj;
        if (Intrinsics.c(this.collectionId, uGCVideoDetailPlayBean.collectionId) && Intrinsics.c(this.ugcVideoId, uGCVideoDetailPlayBean.ugcVideoId) && this.progress == uGCVideoDetailPlayBean.progress && Intrinsics.c(this.title, uGCVideoDetailPlayBean.title) && Intrinsics.c(this.coverUrl, uGCVideoDetailPlayBean.coverUrl) && Intrinsics.c(this.thumbnail, uGCVideoDetailPlayBean.thumbnail) && this.position == uGCVideoDetailPlayBean.position && Intrinsics.c(this.type, uGCVideoDetailPlayBean.type) && Intrinsics.c(this.cateLev1Id, uGCVideoDetailPlayBean.cateLev1Id) && Intrinsics.c(this.cateLev2Id, uGCVideoDetailPlayBean.cateLev2Id) && Intrinsics.c(this.cateLev3Id, uGCVideoDetailPlayBean.cateLev3Id) && Intrinsics.c(this.cateLev4Id, uGCVideoDetailPlayBean.cateLev4Id) && this.timeStamp == uGCVideoDetailPlayBean.timeStamp && Intrinsics.c(this.subtitleSelectId, uGCVideoDetailPlayBean.subtitleSelectId) && Intrinsics.c(this.totalDuration, uGCVideoDetailPlayBean.totalDuration) && Intrinsics.c(this.subjectDurationSeconds, uGCVideoDetailPlayBean.subjectDurationSeconds) && Intrinsics.c(this.averageHueLight, uGCVideoDetailPlayBean.averageHueLight) && Intrinsics.c(this.subjectType, uGCVideoDetailPlayBean.subjectType) && this.hasDelete == uGCVideoDetailPlayBean.hasDelete && Intrinsics.c(this.playMode, uGCVideoDetailPlayBean.playMode) && Intrinsics.c(this.downloadUrl, uGCVideoDetailPlayBean.downloadUrl) && Intrinsics.c(this.downloadResid, uGCVideoDetailPlayBean.downloadResid) && Intrinsics.c(this.downloadFilePath, uGCVideoDetailPlayBean.downloadFilePath) && this.downloadSize == uGCVideoDetailPlayBean.downloadSize && Intrinsics.c(this.lastAdStartTimeStamp, uGCVideoDetailPlayBean.lastAdStartTimeStamp) && Intrinsics.c(this.lastAdEndTimeStamp, uGCVideoDetailPlayBean.lastAdEndTimeStamp) && this.rewardPlayed == uGCVideoDetailPlayBean.rewardPlayed && this.rewardUnlock == uGCVideoDetailPlayBean.rewardUnlock && this.rewardFree == uGCVideoDetailPlayBean.rewardFree && Intrinsics.c(this.ops, uGCVideoDetailPlayBean.ops) && Intrinsics.c(this.uid, uGCVideoDetailPlayBean.uid) && Intrinsics.c(this.userName, uGCVideoDetailPlayBean.userName) && Intrinsics.c(this.userAvatar, uGCVideoDetailPlayBean.userAvatar) && Intrinsics.c(this.description, uGCVideoDetailPlayBean.description) && Intrinsics.c(this.videoStyle, uGCVideoDetailPlayBean.videoStyle) && Intrinsics.c(this.kidId, uGCVideoDetailPlayBean.kidId)) {
            return true;
        }
        return false;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final Integer getCateLev1Id() {
        return this.cateLev1Id;
    }

    public final Integer getCateLev2Id() {
        return this.cateLev2Id;
    }

    public final Integer getCateLev3Id() {
        return this.cateLev3Id;
    }

    public final Integer getCateLev4Id() {
        return this.cateLev4Id;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDownloadFilePath() {
        return this.downloadFilePath;
    }

    public final String getDownloadResid() {
        return this.downloadResid;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final boolean getHasDelete() {
        return this.hasDelete;
    }

    public final String getKidId() {
        return this.kidId;
    }

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPlayMode() {
        return this.playMode;
    }

    public final int getPosition() {
        return this.position;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final boolean getRewardFree() {
        return this.rewardFree;
    }

    public final boolean getRewardPlayed() {
        return this.rewardPlayed;
    }

    public final boolean getRewardUnlock() {
        return this.rewardUnlock;
    }

    public final Long getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getTotalDuration() {
        return this.totalDuration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getVideoStyle() {
        return this.videoStyle;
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
        int hashCode = ((((this.collectionId.hashCode() * 31) + this.ugcVideoId.hashCode()) * 31) + s.a(this.progress)) * 31;
        String str = this.title;
        int i35 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i36 = (hashCode + i11) * 31;
        String str2 = this.coverUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i37 = (i36 + i12) * 31;
        String str3 = this.thumbnail;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i38 = (((i37 + i13) * 31) + this.position) * 31;
        String str4 = this.type;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i39 = (i38 + i14) * 31;
        Integer num = this.cateLev1Id;
        if (num == null) {
            i15 = 0;
        } else {
            i15 = num.hashCode();
        }
        int i40 = (i39 + i15) * 31;
        Integer num2 = this.cateLev2Id;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i41 = (i40 + i16) * 31;
        Integer num3 = this.cateLev3Id;
        if (num3 == null) {
            i17 = 0;
        } else {
            i17 = num3.hashCode();
        }
        int i42 = (i41 + i17) * 31;
        Integer num4 = this.cateLev4Id;
        if (num4 == null) {
            i18 = 0;
        } else {
            i18 = num4.hashCode();
        }
        int a11 = (((i42 + i18) * 31) + s.a(this.timeStamp)) * 31;
        String str5 = this.subtitleSelectId;
        if (str5 == null) {
            i19 = 0;
        } else {
            i19 = str5.hashCode();
        }
        int i43 = (a11 + i19) * 31;
        Long l11 = this.totalDuration;
        if (l11 == null) {
            i20 = 0;
        } else {
            i20 = l11.hashCode();
        }
        int i44 = (i43 + i20) * 31;
        Long l12 = this.subjectDurationSeconds;
        if (l12 == null) {
            i21 = 0;
        } else {
            i21 = l12.hashCode();
        }
        int i45 = (i44 + i21) * 31;
        String str6 = this.averageHueLight;
        if (str6 == null) {
            i22 = 0;
        } else {
            i22 = str6.hashCode();
        }
        int i46 = (i45 + i22) * 31;
        Integer num5 = this.subjectType;
        if (num5 == null) {
            i23 = 0;
        } else {
            i23 = num5.hashCode();
        }
        int a12 = (((((i46 + i23) * 31) + e.a(this.hasDelete)) * 31) + this.playMode.hashCode()) * 31;
        String str7 = this.downloadUrl;
        if (str7 == null) {
            i24 = 0;
        } else {
            i24 = str7.hashCode();
        }
        int i47 = (a12 + i24) * 31;
        String str8 = this.downloadResid;
        if (str8 == null) {
            i25 = 0;
        } else {
            i25 = str8.hashCode();
        }
        int i48 = (i47 + i25) * 31;
        String str9 = this.downloadFilePath;
        if (str9 == null) {
            i26 = 0;
        } else {
            i26 = str9.hashCode();
        }
        int a13 = (((i48 + i26) * 31) + s.a(this.downloadSize)) * 31;
        Long l13 = this.lastAdStartTimeStamp;
        if (l13 == null) {
            i27 = 0;
        } else {
            i27 = l13.hashCode();
        }
        int i49 = (a13 + i27) * 31;
        Long l14 = this.lastAdEndTimeStamp;
        if (l14 == null) {
            i28 = 0;
        } else {
            i28 = l14.hashCode();
        }
        int a14 = (((((((i49 + i28) * 31) + e.a(this.rewardPlayed)) * 31) + e.a(this.rewardUnlock)) * 31) + e.a(this.rewardFree)) * 31;
        String str10 = this.ops;
        if (str10 == null) {
            i29 = 0;
        } else {
            i29 = str10.hashCode();
        }
        int i50 = (a14 + i29) * 31;
        String str11 = this.uid;
        if (str11 == null) {
            i30 = 0;
        } else {
            i30 = str11.hashCode();
        }
        int i51 = (i50 + i30) * 31;
        String str12 = this.userName;
        if (str12 == null) {
            i31 = 0;
        } else {
            i31 = str12.hashCode();
        }
        int i52 = (i51 + i31) * 31;
        String str13 = this.userAvatar;
        if (str13 == null) {
            i32 = 0;
        } else {
            i32 = str13.hashCode();
        }
        int i53 = (i52 + i32) * 31;
        String str14 = this.description;
        if (str14 == null) {
            i33 = 0;
        } else {
            i33 = str14.hashCode();
        }
        int i54 = (i53 + i33) * 31;
        String str15 = this.videoStyle;
        if (str15 == null) {
            i34 = 0;
        } else {
            i34 = str15.hashCode();
        }
        int i55 = (i54 + i34) * 31;
        String str16 = this.kidId;
        if (str16 != null) {
            i35 = str16.hashCode();
        }
        return i55 + i35;
    }

    public final boolean isSingleVideo() {
        return StringsKt.W(this.collectionId, SINGLE_VIDEO_PREFIX, false, 2, (Object) null);
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDownloadFilePath(String str) {
        this.downloadFilePath = str;
    }

    public final void setDownloadResid(String str) {
        this.downloadResid = str;
    }

    public final void setDownloadSize(long j11) {
        this.downloadSize = j11;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setHasDelete(boolean z10) {
        this.hasDelete = z10;
    }

    public final void setKidId(String str) {
        this.kidId = str;
    }

    public final void setLastAdEndTimeStamp(Long l11) {
        this.lastAdEndTimeStamp = l11;
    }

    public final void setLastAdStartTimeStamp(Long l11) {
        this.lastAdStartTimeStamp = l11;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPlayMode(String str) {
        Intrinsics.h(str, "<set-?>");
        this.playMode = str;
    }

    public final void setProgress(long j11) {
        this.progress = j11;
    }

    public final void setRewardFree(boolean z10) {
        this.rewardFree = z10;
    }

    public final void setRewardPlayed(boolean z10) {
        this.rewardPlayed = z10;
    }

    public final void setRewardUnlock(boolean z10) {
        this.rewardUnlock = z10;
    }

    public final void setSubjectDurationSeconds(Long l11) {
        this.subjectDurationSeconds = l11;
    }

    public final void setSubjectType(Integer num) {
        this.subjectType = num;
    }

    public final void setSubtitleSelectId(String str) {
        this.subtitleSelectId = str;
    }

    public final void setTimeStamp(long j11) {
        this.timeStamp = j11;
    }

    public final void setTotalDuration(Long l11) {
        this.totalDuration = l11;
    }

    public final void setUgcVideoId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.ugcVideoId = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUserAvatar(String str) {
        this.userAvatar = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setVideoStyle(String str) {
        this.videoStyle = str;
    }

    public final UGCVideoDetailPlayBean toBusinessBean() {
        String str;
        if (StringsKt.W(this.collectionId, SINGLE_VIDEO_PREFIX, false, 2, (Object) null)) {
            str = "";
        } else {
            str = this.collectionId;
        }
        return copy$default(this, str, (String) null, 0, (String) null, (String) null, (String) null, 0, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 0, (String) null, (Long) null, (Long) null, (String) null, (Integer) null, false, (String) null, (String) null, (String) null, (String) null, 0, (Long) null, (Long) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -2, 15, (Object) null);
    }

    public String toString() {
        String str = this.collectionId;
        String str2 = this.ugcVideoId;
        long j11 = this.progress;
        String str3 = this.title;
        String str4 = this.coverUrl;
        String str5 = this.thumbnail;
        int i11 = this.position;
        String str6 = this.type;
        Integer num = this.cateLev1Id;
        Integer num2 = this.cateLev2Id;
        Integer num3 = this.cateLev3Id;
        Integer num4 = this.cateLev4Id;
        long j12 = this.timeStamp;
        String str7 = this.subtitleSelectId;
        Long l11 = this.totalDuration;
        Long l12 = this.subjectDurationSeconds;
        String str8 = this.averageHueLight;
        Integer num5 = this.subjectType;
        boolean z10 = this.hasDelete;
        String str9 = this.playMode;
        String str10 = this.downloadUrl;
        String str11 = this.downloadResid;
        String str12 = str7;
        String str13 = this.downloadFilePath;
        long j13 = this.downloadSize;
        Long l13 = this.lastAdStartTimeStamp;
        Long l14 = this.lastAdEndTimeStamp;
        boolean z11 = this.rewardPlayed;
        boolean z12 = this.rewardUnlock;
        boolean z13 = this.rewardFree;
        String str14 = this.ops;
        String str15 = this.uid;
        String str16 = this.userName;
        String str17 = this.userAvatar;
        String str18 = this.description;
        String str19 = this.videoStyle;
        String str20 = this.kidId;
        return "UGCVideoDetailPlayBean(collectionId=" + str + ", ugcVideoId=" + str2 + ", progress=" + j11 + ", title=" + str3 + ", coverUrl=" + str4 + ", thumbnail=" + str5 + ", position=" + i11 + ", type=" + str6 + ", cateLev1Id=" + num + ", cateLev2Id=" + num2 + ", cateLev3Id=" + num3 + ", cateLev4Id=" + num4 + ", timeStamp=" + j12 + ", subtitleSelectId=" + str12 + ", totalDuration=" + l11 + ", subjectDurationSeconds=" + l12 + ", averageHueLight=" + str8 + ", subjectType=" + num5 + ", hasDelete=" + z10 + ", playMode=" + str9 + ", downloadUrl=" + str10 + ", downloadResid=" + str11 + ", downloadFilePath=" + str13 + ", downloadSize=" + j13 + ", lastAdStartTimeStamp=" + l13 + ", lastAdEndTimeStamp=" + l14 + ", rewardPlayed=" + z11 + ", rewardUnlock=" + z12 + ", rewardFree=" + z13 + ", ops=" + str14 + ", uid=" + str15 + ", userName=" + str16 + ", userAvatar=" + str17 + ", description=" + str18 + ", videoStyle=" + str19 + ", kidId=" + str20 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCVideoDetailPlayBean(java.lang.String r38, java.lang.String r39, long r40, java.lang.String r42, java.lang.String r43, java.lang.String r44, int r45, java.lang.String r46, java.lang.Integer r47, java.lang.Integer r48, java.lang.Integer r49, java.lang.Integer r50, long r51, java.lang.String r53, java.lang.Long r54, java.lang.Long r55, java.lang.String r56, java.lang.Integer r57, boolean r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, java.lang.String r62, long r63, java.lang.Long r65, java.lang.Long r66, boolean r67, boolean r68, boolean r69, java.lang.String r70, java.lang.String r71, java.lang.String r72, java.lang.String r73, java.lang.String r74, java.lang.String r75, java.lang.String r76, int r77, int r78, kotlin.jvm.internal.DefaultConstructorMarker r79) {
        /*
            r37 = this;
            r0 = r77
            r1 = r0 & 4
            r2 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            if (r1 == 0) goto L_0x000e
            r5 = r2
            goto L_0x0010
        L_0x000e:
            r5 = r40
        L_0x0010:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0016
            r1 = 0
            goto L_0x0018
        L_0x0016:
            r1 = r42
        L_0x0018:
            r8 = r0 & 16
            if (r8 == 0) goto L_0x001e
            r8 = 0
            goto L_0x0020
        L_0x001e:
            r8 = r43
        L_0x0020:
            r9 = r0 & 32
            if (r9 == 0) goto L_0x0026
            r9 = 0
            goto L_0x0028
        L_0x0026:
            r9 = r44
        L_0x0028:
            r10 = r0 & 64
            r11 = 0
            if (r10 == 0) goto L_0x002f
            r10 = r11
            goto L_0x0031
        L_0x002f:
            r10 = r45
        L_0x0031:
            r12 = r0 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L_0x0037
            r12 = 0
            goto L_0x0039
        L_0x0037:
            r12 = r46
        L_0x0039:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L_0x003f
            r13 = 0
            goto L_0x0041
        L_0x003f:
            r13 = r47
        L_0x0041:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L_0x0047
            r14 = 0
            goto L_0x0049
        L_0x0047:
            r14 = r48
        L_0x0049:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L_0x004f
            r15 = 0
            goto L_0x0051
        L_0x004f:
            r15 = r49
        L_0x0051:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x0057
            r2 = 0
            goto L_0x0059
        L_0x0057:
            r2 = r50
        L_0x0059:
            r3 = r0 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L_0x0060
            r18 = 0
            goto L_0x0062
        L_0x0060:
            r18 = r51
        L_0x0062:
            r3 = r0 & 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto L_0x0068
            r3 = 0
            goto L_0x006a
        L_0x0068:
            r3 = r53
        L_0x006a:
            r7 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r7 == 0) goto L_0x0070
            r7 = r4
            goto L_0x0072
        L_0x0070:
            r7 = r54
        L_0x0072:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r4 = r55
        L_0x007c:
            r20 = 65536(0x10000, float:9.1835E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x0085
            r20 = 0
            goto L_0x0087
        L_0x0085:
            r20 = r56
        L_0x0087:
            r21 = 131072(0x20000, float:1.83671E-40)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x0094
            r21 = 1
            java.lang.Integer r21 = java.lang.Integer.valueOf(r21)
            goto L_0x0096
        L_0x0094:
            r21 = r57
        L_0x0096:
            r22 = 262144(0x40000, float:3.67342E-40)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x009f
            r22 = r11
            goto L_0x00a1
        L_0x009f:
            r22 = r58
        L_0x00a1:
            r23 = 524288(0x80000, float:7.34684E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00ae
            com.transsion.baselib.utils.PlayMode r23 = com.transsion.baselib.utils.PlayMode.STREAM
            java.lang.String r23 = r23.getValue()
            goto L_0x00b0
        L_0x00ae:
            r23 = r59
        L_0x00b0:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00b9
            r24 = 0
            goto L_0x00bb
        L_0x00b9:
            r24 = r60
        L_0x00bb:
            r25 = 2097152(0x200000, float:2.938736E-39)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00c4
            r25 = 0
            goto L_0x00c6
        L_0x00c4:
            r25 = r61
        L_0x00c6:
            r26 = 4194304(0x400000, float:5.877472E-39)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00cf
            r26 = 0
            goto L_0x00d1
        L_0x00cf:
            r26 = r62
        L_0x00d1:
            r27 = 8388608(0x800000, float:1.1754944E-38)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00da
            r16 = 0
            goto L_0x00dc
        L_0x00da:
            r16 = r63
        L_0x00dc:
            r27 = 16777216(0x1000000, float:2.3509887E-38)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00e5
            r27 = 0
            goto L_0x00e7
        L_0x00e5:
            r27 = r65
        L_0x00e7:
            r28 = 33554432(0x2000000, float:9.403955E-38)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x00f0
            r28 = 0
            goto L_0x00f2
        L_0x00f0:
            r28 = r66
        L_0x00f2:
            r29 = 67108864(0x4000000, float:1.5046328E-36)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x00fb
            r29 = r11
            goto L_0x00fd
        L_0x00fb:
            r29 = r67
        L_0x00fd:
            r30 = 134217728(0x8000000, float:3.85186E-34)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x0106
            r30 = r11
            goto L_0x0108
        L_0x0106:
            r30 = r68
        L_0x0108:
            r31 = 268435456(0x10000000, float:2.524355E-29)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x010f
            goto L_0x0111
        L_0x010f:
            r11 = r69
        L_0x0111:
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x011a
            r31 = 0
            goto L_0x011c
        L_0x011a:
            r31 = r70
        L_0x011c:
            r32 = 1073741824(0x40000000, float:2.0)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x0125
            r32 = 0
            goto L_0x0127
        L_0x0125:
            r32 = r71
        L_0x0127:
            r33 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r33
            if (r0 == 0) goto L_0x012f
            r0 = 0
            goto L_0x0131
        L_0x012f:
            r0 = r72
        L_0x0131:
            r33 = r78 & 1
            if (r33 == 0) goto L_0x0138
            r33 = 0
            goto L_0x013a
        L_0x0138:
            r33 = r73
        L_0x013a:
            r34 = r78 & 2
            if (r34 == 0) goto L_0x0141
            r34 = 0
            goto L_0x0143
        L_0x0141:
            r34 = r74
        L_0x0143:
            r35 = r78 & 4
            if (r35 == 0) goto L_0x014a
            r35 = 0
            goto L_0x014c
        L_0x014a:
            r35 = r75
        L_0x014c:
            r36 = r78 & 8
            if (r36 == 0) goto L_0x0153
            r36 = 0
            goto L_0x0155
        L_0x0153:
            r36 = r76
        L_0x0155:
            r40 = r37
            r41 = r38
            r42 = r39
            r43 = r5
            r45 = r1
            r46 = r8
            r47 = r9
            r48 = r10
            r49 = r12
            r50 = r13
            r51 = r14
            r52 = r15
            r53 = r2
            r54 = r18
            r56 = r3
            r57 = r7
            r58 = r4
            r59 = r20
            r60 = r21
            r61 = r22
            r62 = r23
            r63 = r24
            r64 = r25
            r65 = r26
            r66 = r16
            r68 = r27
            r69 = r28
            r70 = r29
            r71 = r30
            r72 = r11
            r73 = r31
            r74 = r32
            r75 = r0
            r76 = r33
            r77 = r34
            r78 = r35
            r79 = r36
            r40.<init>(r41, r42, r43, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.UGCVideoDetailPlayBean.<init>(java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, long, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String, java.lang.Integer, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.Long, java.lang.Long, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
