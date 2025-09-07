package com.lcworld.haiwainet.cache.dao;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/25.
 * 描述
 */

public interface TransactionDao<T> {

    /**
     * 插入
     */
    public void insertColumn(T bean) throws Exception;

    /**
     * 批量插入
     */
    public void insertColumnList(List<T> list) throws Exception;

    /**
     * 查询
     */
    public List<T> queryColumn() throws Exception;

    /**
     * 更新
     */
    public T updateColumn(T bean) throws Exception;

    /**
     * 删除
     */
    public void deleteColumn(String code) throws Exception;

    /**
     * 异步插入
     */
    public void insertColumnAsync(T bean) throws Exception;
}