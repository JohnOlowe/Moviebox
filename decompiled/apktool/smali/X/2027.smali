.class public final LX/2027;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final textRef:Ljava/lang/ref/WeakReference;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x32

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 53

    move-object/from16 v3, p1

    move-object/from16 v2, p0

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, v2, LX/2027;->textRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public static native ssso(Ljava/lang/Object;)Ljava/lang/ref/WeakReference;
.end method


# virtual methods
.method public native run()V
.end method
