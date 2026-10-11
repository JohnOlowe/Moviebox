.class final LX/2090;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final activity:Landroid/app/Activity;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x67

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2090;->activity:Landroid/app/Activity;

    return-void
.end method

.method public static native noso(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native scnn(Ljava/lang/Object;)V
.end method


# virtual methods
.method public native run()V
.end method
