package com.xsoin.babygrowth.core.data.repo;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e0\rH\u0016J\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/xsoin/babygrowth/core/data/repo/ChildrenRepositoryImpl;", "Lcom/xsoin/babygrowth/core/data/repo/ChildrenRepository;", "childDao", "Lcom/xsoin/babygrowth/core/data/db/dao/ChildDao;", "(Lcom/xsoin/babygrowth/core/data/db/dao/ChildDao;)V", "delete", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChild", "Lcom/xsoin/babygrowth/core/model/Child;", "observeChildren", "Lkotlinx/coroutines/flow/Flow;", "", "upsert", "child", "(Lcom/xsoin/babygrowth/core/model/Child;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public final class ChildrenRepositoryImpl implements com.xsoin.babygrowth.core.data.repo.ChildrenRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.xsoin.babygrowth.core.data.db.dao.ChildDao childDao = null;
    
    @javax.inject.Inject()
    public ChildrenRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.core.data.db.dao.ChildDao childDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.xsoin.babygrowth.core.model.Child>> observeChildren() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getChild(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.xsoin.babygrowth.core.model.Child> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object upsert(@org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.core.model.Child child, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}